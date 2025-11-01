package p000X;

/* renamed from: X.0oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19790oh {
    public String A00(EnumC20320pd enumC20320pd, EnumC22360tE enumC22360tE) {
        if (!enumC22360tE.equals(EnumC22360tE.A0T) && !enumC22360tE.equals(EnumC22360tE.A0Q) && !enumC22360tE.equals(EnumC22360tE.A0P) && !enumC22360tE.equals(EnumC22360tE.A09) && !enumC22360tE.equals(EnumC22360tE.A05)) {
            boolean zEquals = enumC22360tE.equals(EnumC22360tE.A0C);
            EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
            if (zEquals) {
                if (enumC20320pd == enumC20320pd2) {
                }
            } else if (enumC20320pd != enumC20320pd2) {
                return null;
            }
            return "collector";
        }
        return "perf";
    }
}
