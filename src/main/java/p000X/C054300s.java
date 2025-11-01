package p000X;

import java.io.File;

/* renamed from: X.00s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C054300s extends AbstractC23080uV {
    @Override // p000X.AbstractC23080uV
    public EnumC22360tE A02() {
        return EnumC22360tE.A03;
    }

    @Override // p000X.AbstractC23080uV
    public Integer A03() {
        return C0RG.A00;
    }

    @Override // p000X.AbstractC23080uV
    public void A04(EnumC20320pd enumC20320pd, File file, File file2) throws NumberFormatException {
        if (file2 != null) {
            File file3 = new File(file2, "critical_anr_prop.txt");
            if (file3.exists()) {
                file3.renameTo(AnonymousClass001.A0F(file3.getParentFile(), "critical_suppl_anr_extra_prop.txt"));
            }
            File[] fileArrListFiles = file2.listFiles(new AnonymousClass183(this, 1));
            if (fileArrListFiles != null) {
                int i = -1;
                File file4 = null;
                for (File file5 : fileArrListFiles) {
                    try {
                        int i2 = Integer.parseInt(file5.getName().replace("large_", "").replace("_anr_prop.txt", ""));
                        if (i2 > i) {
                            file4 = file5;
                            i = i2;
                        }
                    } catch (NumberFormatException e) {
                        C18960nH.A0O("lacrima", "Invalid anr report name %s", file5.getName(), e);
                        AbstractC23000uN.A00().C3q("InvalidAnrPropFileName", e, null);
                    }
                }
                if (file4 != null && file4.exists()) {
                    file4.renameTo(AnonymousClass001.A0F(file4.getParentFile(), "large_suppl_anr_extra_prop.txt"));
                }
            }
        }
        super.A04(enumC20320pd, file, file2);
    }

    @Override // p000X.AbstractC23080uV
    public File[] A05(EnumC20320pd enumC20320pd, File file) {
        if (enumC20320pd == EnumC20320pd.LARGE_REPORT) {
            return new File[]{AnonymousClass001.A0F(file, "critical_anr_app_death_early_prop.txt")};
        }
        return null;
    }

    @Override // p000X.AbstractC23080uV
    public C19700oY A01(EnumC20320pd enumC20320pd) {
        C19700oY c19700oYA00 = C19700oY.A00();
        c19700oYA00.A0A(AbstractC19630oQ.A5J, "anr");
        AbstractC23080uV.A00(AbstractC19630oQ.A7P, c19700oYA00, C0RG.A00, enumC20320pd.prefix);
        return c19700oYA00;
    }
}
