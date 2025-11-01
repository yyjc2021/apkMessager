package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8zJ */
/* loaded from: classes5.dex */
public final class C191208zJ {
    public BTM A00 = new BTM((Integer) null, (String) null, (String) null, (String) null, 15);
    public final C188518uc A01 = new C188518uc(this, 1);

    @NeverInline
    public C191208zJ() {
    }

    public static final void A00(C191208zJ c191208zJ, String str, String str2, String str3) {
        BTM btm;
        String str4 = str2;
        String str5 = str;
        if (str == null && str2 == null) {
            C78343kV.A03.A05("RtcBugReportMiscDataMapProvider", "No call IDs provided to add to bug report", C18N.A1Z());
            return;
        }
        if (!C24750yX.areEqual(str, c191208zJ.A00.A02) || str == null) {
            if (!C24750yX.areEqual(str2, c191208zJ.A00.A03) || str2 == null) {
                btm = new BTM((Integer) null, (String) null, str, str3, 5);
                c191208zJ.A00 = btm;
            } else if (str == null) {
                str5 = c191208zJ.A00.A02;
            }
        } else if (str2 == null) {
            str4 = c191208zJ.A00.A03;
        }
        btm = new BTM(c191208zJ.A00.A00, str3, str5, str4, 8);
        c191208zJ.A00 = btm;
    }
}
