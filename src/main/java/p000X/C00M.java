package p000X;

import java.io.File;

/* renamed from: X.00M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00M extends AbstractC23080uV {
    @Override // p000X.AbstractC23080uV
    public EnumC22360tE A02() {
        return EnumC22360tE.A0M;
    }

    @Override // p000X.AbstractC23080uV
    public Integer A03() {
        return C0RG.A00;
    }

    @Override // p000X.AbstractC23080uV
    public File[] A05(EnumC20320pd enumC20320pd, File file) {
        if (enumC20320pd == EnumC20320pd.LARGE_REPORT) {
            return new File[]{AnonymousClass001.A0F(file, "critical_native_app_death_early_prop.txt")};
        }
        return null;
    }

    @Override // p000X.AbstractC23080uV
    public C19700oY A01(EnumC20320pd enumC20320pd) {
        C19700oY c19700oYA00 = C19700oY.A00();
        AbstractC23080uV.A00(AbstractC19630oQ.A7P, c19700oYA00, C0RG.A0N, enumC20320pd.prefix);
        return c19700oYA00;
    }
}
