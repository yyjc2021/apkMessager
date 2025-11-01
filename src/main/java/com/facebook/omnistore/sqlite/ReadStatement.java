package com.facebook.omnistore.sqlite;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.facebook.omnistore.OmnistoreIOException;
import java.io.Closeable;
import p000X.AnonymousClass001;
import p000X.C2n1;
import p000X.C59552mz;

/* loaded from: classes2.dex */
public class ReadStatement implements Closeable {
    public static final byte[] EMPTY_BLOB = new byte[0];
    public C2n1 mCursorWrapper;
    public final C59552mz mDatabaseWrapper;
    public final String mSql;

    public ReadStatement(String str, C59552mz c59552mz) {
        this.mSql = str;
        this.mDatabaseWrapper = c59552mz;
    }

    private Cursor assertCursor() throws OmnistoreIOException {
        C2n1 c2n1 = this.mCursorWrapper;
        if (c2n1 == null) {
            throw AnonymousClass001.A0T("Tried to read from null cursor. Did you forget to step()?");
        }
        Cursor cursor = c2n1.A00;
        if (cursor.isClosed()) {
            throw new OmnistoreIOException("SQLite cursor is closed.");
        }
        return cursor;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws OmnistoreIOException {
        try {
            C2n1 c2n1 = this.mCursorWrapper;
            if (c2n1 != null) {
                Cursor cursor = c2n1.A00;
                if (!cursor.isClosed()) {
                    cursor.close();
                }
                this.mCursorWrapper = null;
            }
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public byte[] getBlob(int i) throws OmnistoreIOException {
        try {
            byte[] blob = assertCursor().getBlob(i);
            return (blob != null || isNull(i)) ? blob : EMPTY_BLOB;
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public int getInt(int i) throws OmnistoreIOException {
        try {
            return assertCursor().getInt(i);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public long getLong(int i) throws OmnistoreIOException {
        try {
            return assertCursor().getLong(i);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public String getString(int i) throws OmnistoreIOException {
        try {
            return assertCursor().getString(i);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public boolean isNull(int i) throws OmnistoreIOException {
        try {
            return assertCursor().isNull(i);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public void reset() throws OmnistoreIOException {
        try {
            C2n1 c2n1 = this.mCursorWrapper;
            if (c2n1 != null) {
                Cursor cursor = c2n1.A00;
                if (!cursor.isClosed()) {
                    cursor.close();
                }
                this.mCursorWrapper = null;
            }
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public boolean step(String[] strArr) throws OmnistoreIOException {
        try {
            C2n1 c2n1 = this.mCursorWrapper;
            if (c2n1 == null) {
                c2n1 = new C2n1(this.mDatabaseWrapper.A00().rawQuery(this.mSql, strArr));
                this.mCursorWrapper = c2n1;
            }
            Cursor cursor = c2n1.A00;
            if (cursor.isClosed()) {
                throw new OmnistoreIOException("SQLite cursor is closed.");
            }
            if (!cursor.moveToNext()) {
                return false;
            }
            Cursor cursor2 = this.mCursorWrapper.A00;
            if (cursor2.isClosed()) {
                throw new OmnistoreIOException("SQLite cursor is closed.");
            }
            if (!cursor2.isNull(0)) {
                return true;
            }
            try {
                Cursor cursor3 = this.mCursorWrapper.A00;
                if (cursor3.isClosed()) {
                    throw new OmnistoreIOException("SQLite cursor is closed.");
                }
                cursor3.getBlob(0);
                return true;
            } catch (IllegalStateException unused) {
                return false;
            }
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }
}
