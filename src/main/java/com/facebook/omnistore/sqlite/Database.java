package com.facebook.omnistore.sqlite;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.facebook.omnistore.OmnistoreIOException;
import java.io.Closeable;
import p000X.AbstractC058503g;
import p000X.AnonymousClass001;
import p000X.C59552mz;

/* loaded from: classes2.dex */
public class Database implements Closeable {
    public final C59552mz mDatabaseWrapper;
    public int mTransactionNestingDepth;

    public Database(SQLiteDatabase sQLiteDatabase) {
        this.mDatabaseWrapper = new C59552mz(sQLiteDatabase);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mDatabaseWrapper.A00.close();
    }

    public void exec(String str) throws OmnistoreIOException, SQLException {
        try {
            SQLiteDatabase sQLiteDatabaseA00 = this.mDatabaseWrapper.A00();
            AbstractC058503g.A00(-326336547);
            sQLiteDatabaseA00.execSQL(str);
            AbstractC058503g.A00(-1501505647);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public synchronized void execExclusiveTransaction(String str) {
        try {
            SQLiteDatabase sQLiteDatabaseA00 = this.mDatabaseWrapper.A00();
            AbstractC058503g.A00(715657945);
            sQLiteDatabaseA00.execSQL(str);
            AbstractC058503g.A00(439105871);
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public String getDatabaseFilename() {
        return this.mDatabaseWrapper.A00().getPath();
    }

    public synchronized boolean isInTransaction() {
        return AnonymousClass001.A1N(this.mTransactionNestingDepth);
    }

    public ReadStatement prepareRead(String str) {
        return new ReadStatement(str, this.mDatabaseWrapper);
    }

    public WriteStatement prepareWrite(String str) throws OmnistoreIOException {
        try {
            return new WriteStatement(this.mDatabaseWrapper.A00().compileStatement(str), this.mDatabaseWrapper.A00());
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }

    public synchronized void runInRootTransaction(Runnable runnable) {
        if (this.mTransactionNestingDepth != 0) {
            throw new RuntimeException() { // from class: X.3bJ
            };
        }
        runInTransaction(runnable);
    }

    public synchronized void runInTransaction(Runnable runnable) {
        try {
            AbstractC058503g.A01(this.mDatabaseWrapper.A00(), -1481933718);
            this.mTransactionNestingDepth++;
            try {
                runnable.run();
                this.mDatabaseWrapper.A00().setTransactionSuccessful();
                this.mTransactionNestingDepth--;
                AbstractC058503g.A03(this.mDatabaseWrapper.A00(), -1064148207);
            } catch (Throwable th) {
                this.mTransactionNestingDepth--;
                AbstractC058503g.A03(this.mDatabaseWrapper.A00(), 520471587);
                throw th;
            }
        } catch (SQLiteException e) {
            throw new OmnistoreIOException(e);
        }
    }
}
