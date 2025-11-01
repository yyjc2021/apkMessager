package com.msys;

import com.facebook.msys.mcf.MsysError;
import com.facebook.msys.mci.AccountSession;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.mcftypeholder.McfTypeHolder;
import p000X.C0RU;

/* loaded from: classes11.dex */
public class MsysInfraMCFBridgeCallbacks {

    public abstract class MCIDatabaseConfigureCallback {
        public MCIDatabaseConfigureCallback() {
            throw C0RU.createAndThrow();
        }

        private void callbackJNI(SqliteHolder sqliteHolder, boolean z, McfTypeHolder mcfTypeHolder) {
            throw C0RU.createAndThrow();
        }
    }

    public abstract class MCIDatabaseFatalErrorHandler {
        public MCIDatabaseFatalErrorHandler() {
            throw C0RU.createAndThrow();
        }

        private void callbackJNI(MsysError msysError) {
            throw C0RU.createAndThrow();
        }
    }

    public abstract class MCIDatabaseInitializedCallback {
        public MCIDatabaseInitializedCallback() {
            throw C0RU.createAndThrow();
        }

        private void callbackJNI(SqliteHolder sqliteHolder) {
            throw C0RU.createAndThrow();
        }
    }

    public abstract class MCIDatabaseSchemaDeployer {
        public MCIDatabaseSchemaDeployer() {
            throw C0RU.createAndThrow();
        }

        private McfTypeHolder callbackJNI(SqliteHolder sqliteHolder) {
            throw C0RU.createAndThrow();
        }
    }

    public abstract class MCIDatabaseVirtualTableModuleRegistrator {
        public MCIDatabaseVirtualTableModuleRegistrator() {
            throw C0RU.createAndThrow();
        }

        private int callbackJNI(SqliteHolder sqliteHolder) {
            throw C0RU.createAndThrow();
        }
    }

    public abstract class MCIMailboxDatabaseOpenCallback {
        public MCIMailboxDatabaseOpenCallback() {
            throw C0RU.createAndThrow();
        }

        private void callbackJNI(boolean z, AccountSession accountSession, MsysError msysError) {
            throw C0RU.createAndThrow();
        }
    }
}
