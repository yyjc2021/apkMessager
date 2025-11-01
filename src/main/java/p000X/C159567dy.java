package p000X;

import android.net.Uri;

/* renamed from: X.7dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159567dy implements InterfaceC163197k3 {
    public static final C159567dy A00 = new C159567dy();

    @Override // p000X.InterfaceC163197k3
    public String CgZ(C6DJ c6dj, String str) {
        boolean zA1W = AbstractC93744aC.A1W(str);
        String strAjB = c6dj.AjB();
        if (strAjB == null || strAjB.length() == 0) {
            return null;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strAjB);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 != null && C24750yX.areEqual(uriA04.getHost(), "www.instagram.com") && AbstractC18130li.A0V(str, "on Instagram", zA1W)) {
            return AbstractC18130li.A0C("\"", "\"", AbstractC18130li.A0H(str, "on Instagram: ", str));
        }
        return null;
    }
}
