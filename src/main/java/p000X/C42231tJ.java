package p000X;

import com.facebook.msys.mci.Database;

/* renamed from: X.1tJ */
/* loaded from: classes2.dex */
public final class C42231tJ implements C4GH {
    public final /* synthetic */ C4GH A00;
    public final /* synthetic */ C1V8 A01;

    public C42231tJ(C4GH c4gh, C1V8 c1v8) {
        this.A00 = c4gh;
        this.A01 = c1v8;
    }

    @Override // p000X.C4GH
    public Database.SchemaDeployer Asi() {
        return new C62312s1(this, 1);
    }

    @Override // p000X.C4GH
    public Database.SchemaDeployer B2G() {
        return this.A00.B2G();
    }

    @Override // p000X.C4GH
    public Database.SchemaDeployer B5H() {
        return this.A00.B5H();
    }

    @Override // p000X.C4GH
    public Database.VirtualTableModuleRegistrator BOE() {
        return this.A00.BOE();
    }
}
