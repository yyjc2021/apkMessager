package p000X;

import android.net.Uri;

/* renamed from: X.6Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130176Aq implements C68G {
    public static final C130176Aq A00 = new C130176Aq();
    public static final InterfaceC21907AcR A01 = C130186Ar.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        String strAjB;
        if (c6dj != 0 && ((ECS) c6dj).mResultSet.getBoolean(0, 16) && (strAjB = c6dj.AjB()) != null) {
            try {
                Uri uriA04 = C0C4.A04(strAjB);
                if (uriA04 != null && C139896gf.A00.A00(uriA04)) {
                    return new C169717wQ(true);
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
