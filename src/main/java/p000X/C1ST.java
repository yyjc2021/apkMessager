package p000X;

import android.content.Context;
import com.facebook.msys.mci.Database;
import com.facebook.msys.mci.sqliteholder.SqliteHolder;
import com.facebook.orca.msys.OrcaDatabaseSchemaDeployer;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.1ST */
/* loaded from: classes2.dex */
public final class C1ST implements C4GH {
    public final Context A00;
    public final LightweightQuickPerformanceLogger A01;
    public final boolean A02;

    public C1ST(Context context, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, boolean z) {
        this.A02 = z;
        this.A00 = context;
        this.A01 = lightweightQuickPerformanceLogger;
    }

    @Override // p000X.C4GH
    public Database.SchemaDeployer Asi() {
        return new C62312s1(this, 0);
    }

    @Override // p000X.C4GH
    public Database.SchemaDeployer B2G() {
        return new C62672sb(1);
    }

    @Override // p000X.C4GH
    public Database.SchemaDeployer B5H() {
        return new C62672sb(0);
    }

    @Override // p000X.C4GH
    public Database.VirtualTableModuleRegistrator BOE() {
        return new Database.VirtualTableModuleRegistrator() { // from class: X.2Js
            @Override // com.facebook.msys.mci.Database.VirtualTableModuleRegistrator
            public final int register(SqliteHolder sqliteHolder) {
                C20050pB.loadLibrary("orcaDatabaseSchemaDeployer-jni");
                return OrcaDatabaseSchemaDeployer.registerVirtualTableModuleFunctionsNative(sqliteHolder);
            }
        };
    }
}
