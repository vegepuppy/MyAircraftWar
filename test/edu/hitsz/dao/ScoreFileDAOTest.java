package edu.hitsz.dao;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScoreFileDAOTest {

    private ScoreFileDAO dao;
    private static final Path TEST_FILE = ScoreFileDAO.FILEPATH;

    @BeforeEach
    void setUp() throws IOException {
        dao = new ScoreFileDAO();
        // 确保测试前文件存在且为空（避免上次测试残留）
        Files.createDirectories(TEST_FILE.getParent()); // 创建 src/resources 目录（如果不存在）
        Files.deleteIfExists(TEST_FILE); // 删除旧文件
        Files.createFile(TEST_FILE);    // 创建空文件
    }

    @AfterEach
    void tearDown() throws IOException {
        // 可选：测试后清理文件（保留也可以，方便调试）
        // Files.deleteIfExists(TEST_FILE);
    }

    @Test
    void getAllEntries() {
        // 先添加两条记录
        dao.doAdd(new ScoreEntry("Alice", 100, "2025-10-11"));
        dao.doAdd(new ScoreEntry("Bob", 90, "2025-10-10"));

        List<ScoreEntry> entries = dao.getAllEntries();

        assertEquals(2, entries.size());
        assertEquals("Alice", entries.get(0).getPlayerName());
        assertEquals(100, entries.get(0).getScore());
        assertEquals("2025-10-11", entries.get(0).getTime());

        assertEquals("Bob", entries.get(1).getPlayerName());
        assertEquals(90, entries.get(1).getScore());
        assertEquals("2025-10-10", entries.get(1).getTime());
    }

    @Test
    void doAdd() {
        dao.doAdd(new ScoreEntry("Charlie", 85, "2025-10-09"));

        List<ScoreEntry> entries = dao.getAllEntries();

        assertEquals(1, entries.size());
        ScoreEntry entry = entries.get(0);
        assertEquals("Charlie", entry.getPlayerName());
        assertEquals(85, entry.getScore());
        assertEquals("2025-10-09", entry.getTime());
    }

    @Test
    void getAllEntries_emptyFile() {
        List<ScoreEntry> entries = dao.getAllEntries();
        assertTrue(entries.isEmpty(), "Empty file should return empty list");
    }
}