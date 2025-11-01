package com.facebook.omnistore.sqlite;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteStatement;
import com.facebook.omnistore.OmnistoreIOException;
import java.io.Closeable;
import p000X.AbstractC058503g;

/* loaded from: classes2.dex */
public class WriteStatement implements Closeable {
    public final SQLiteDatabase mDatabase;
    public final SQLiteStatement mStatementUnsafe;

    public WriteStatement(SQLiteStatement sQLiteStatement, SQLiteDatabase sQLiteDatabase) {
        this.mDatabase = sQLiteDatabase;
        this.mStatementUnsafe = sQLiteStatement;
    }

    private SQLiteStatement getStatement() throws OmnistoreIOException {
        if (this.mDatabase.isOpen()) {
            return this.mStatementUnsafe;
        }
        throw new OmnistoreIOException("SQLite Database is closed");
    }

    public void bindBlob(int i, byte[] bArr) throws OmnistoreIOException {
        try {
            getStatement().bindBlob(i, bArr);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public void bindLong(int i, long j) throws OmnistoreIOException {
        try {
            getStatement().bindLong(i, j);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public void bindNull(int i) throws OmnistoreIOException {
        try {
            getStatement().bindNull(i);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public void bindString(int i, String str) throws OmnistoreIOException {
        try {
            getStatement().bindString(i, str);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws OmnistoreIOException {
        try {
            this.mStatementUnsafe.close();
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public void execute() throws OmnistoreIOException {
        try {
            SQLiteStatement statement = getStatement();
            AbstractC058503g.A00(1371922506);
            statement.execute();
            AbstractC058503g.A00(-2078742041);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public void reset() throws OmnistoreIOException {
        try {
            getStatement().clearBindings();
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }
}
