package p000X;

import java.io.File;

/* renamed from: X.0uX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23100uX extends AbstractC23080uV {
    @Override // p000X.AbstractC23080uV
    public EnumC22360tE A02() {
        return EnumC22360tE.A04;
    }

    @Override // p000X.AbstractC23080uV
    public Integer A03() {
        return C0RG.A00;
    }

    @Override // p000X.AbstractC23080uV
    public void A04(EnumC20320pd enumC20320pd, File file, File file2) {
        if (file2 != null) {
            File file3 = new File(file2, "critical_anr_prop.txt");
            if (file3.exists()) {
                file3.renameTo(AnonymousClass001.A0F(file3.getParentFile(), "critical_suppl_anr_extra_prop.txt"));
            }
        }
        super.A04(enumC20320pd, file, file2);
    }

    @Override // p000X.AbstractC23080uV
    public C19700oY A01(EnumC20320pd enumC20320pd) {
        C19700oY c19700oYA00 = C19700oY.A00();
        c19700oYA00.A0A(AbstractC19630oQ.A5J, "anr");
        AbstractC23080uV.A00(AbstractC19630oQ.A7P, c19700oYA00, C0RG.A00, enumC20320pd.prefix);
        return c19700oYA00;
    }
}
