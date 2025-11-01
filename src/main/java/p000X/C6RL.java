package p000X;

import android.net.Uri;

/* renamed from: X.6RL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6RL implements C68G {
    public static final C6RL A00 = new C6RL();
    public static final InterfaceC21907AcR A01 = C6RM.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String strAjB;
        String str;
        C24750yX.A0G(c6d4, 6);
        if (c6dj != 0 && ((ECS) c6dj).mResultSet.getCount() != 0 && c6dj.AZp(0) == 7 && (strAjB = c6dj.AjB()) != null) {
            try {
                Uri uriA04 = C0C4.A04(strAjB);
                if (uriA04 != null && ((AbstractC139826gX.A03(uriA04) || AbstractC139826gX.A02(uriA04) || AbstractC83543uH.A00(uriA04) || AbstractC83543uH.A02(uriA04)) && (str = c6d4.A0P) != null && str.length() != 0)) {
                    return new C9IO(str, 6);
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
