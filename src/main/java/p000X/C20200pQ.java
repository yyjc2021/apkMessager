package p000X;

import java.io.File;

/* renamed from: X.0pQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C20200pQ implements InterfaceC13230bV {
    public File A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0R;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        File fileA0F = AnonymousClass001.A0F(this.A00, "msys_crash_reporter_file");
        if (fileA0F.exists()) {
            c19700oY.A0B(C19690oW.A09, enumC20320pd, fileA0F);
        }
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
