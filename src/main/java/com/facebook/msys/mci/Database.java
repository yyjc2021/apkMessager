package com.facebook.msys.mci;

import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.simplejni.NativeHolder;
import p000X.C1RM;
import p000X.C42151sz;

/* loaded from: classes2.dex */
public class Database {
    public final NativeHolder mNativeHolder;
    public final DatabaseConnection mReadWriteConnection;

    /* loaded from: classes3.dex */
    public class OpenCallback {
        public void onOpen(boolean z, Throwable th) {
            if (th != null) {
                throw new RuntimeException(th);
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface SchemaDeployer {
        int upgrade(SqliteHolder sqliteHolder);
    }

    /* loaded from: classes3.dex */
    public interface VirtualTableModuleRegistrator {
        int register(SqliteHolder sqliteHolder);
    }

    static {
        C42151sz.A00();
    }

    public Database(NativeHolder nativeHolder, DatabaseConnection databaseConnection) {
        this.mNativeHolder = nativeHolder;
        C1RM.A00(databaseConnection);
        this.mReadWriteConnection = databaseConnection;
    }
}
