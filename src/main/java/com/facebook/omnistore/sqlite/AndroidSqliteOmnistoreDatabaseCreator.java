package com.facebook.omnistore.sqlite;

import com.facebook.jni.HybridData;
import com.facebook.omnistore.OmnistoreDatabaseCreator;
import p000X.AbstractC79513mj;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class AndroidSqliteOmnistoreDatabaseCreator {

    public interface DatabaseOpener {
        void deleteDatabaseFiles();

        String getHealthTrackerAbsoluteFilename();

        PreparedDatabase openDatabase(SchemaUpdater schemaUpdater);
    }

    /* loaded from: classes3.dex */
    public class OmnistoreDowngradeException extends AbstractC79513mj {
        public OmnistoreDowngradeException(String str) {
            super(str);
        }
    }

    public class PreparedDatabase {
        public final HybridData mHybridData;

        public PreparedDatabase(HybridData hybridData) {
            this.mHybridData = hybridData;
        }
    }

    public class SchemaUpdater {
        public final HybridData mHybridData;

        public SchemaUpdater(HybridData hybridData) {
            this.mHybridData = hybridData;
        }

        public native PreparedDatabase ensureDbSchema(Database database);
    }

    static {
        C20050pB.loadLibrary("omnistoresqliteandroid");
    }

    public static native OmnistoreDatabaseCreator makeDatabaseCreator(DatabaseOpener databaseOpener);
}
