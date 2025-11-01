package p000X;

import java.io.File;

/* renamed from: X.03s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C059603s extends AbstractC23080uV {
    @Override // p000X.AbstractC23080uV
    public EnumC22360tE A02() {
        return EnumC22360tE.A0D;
    }

    @Override // p000X.AbstractC23080uV
    public Integer A03() {
        return C0RG.A01;
    }

    @Override // p000X.AbstractC23080uV
    public void A04(EnumC20320pd enumC20320pd, File file, File file2) {
        if (enumC20320pd == EnumC20320pd.LARGE_REPORT) {
            super.A04(enumC20320pd, file, file2);
        }
    }

    @Override // p000X.AbstractC23080uV
    public C19700oY A01(EnumC20320pd enumC20320pd) {
        C19700oY c19700oYA00 = C19700oY.A00();
        AbstractC23080uV.A00(AbstractC19630oQ.A7P, c19700oYA00, C0RG.A0C, enumC20320pd.prefix);
        return c19700oYA00;
    }
}
