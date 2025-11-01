package p000X;

import android.net.Uri;

/* renamed from: X.A0p */
/* loaded from: classes5.dex */
public final class C21061A0p {
    public final C273418w A00 = C273518x.A00(284);
    public final C273418w A02 = C273518x.A00(68528);
    public final C273418w A01 = C273318u.A00(69421);

    public static final Uri A00(C21061A0p c21061A0p, String str) {
        Uri uriA04 = null;
        if (str == null) {
            C273418w.A0G(c21061A0p.A01);
            if (C210179zS.A00()) {
                return null;
            }
            return Uri.EMPTY;
        }
        if (str.length() == 0) {
            C273418w.A0G(c21061A0p.A01);
            if (C210179zS.A00()) {
                return null;
            }
        }
        try {
            uriA04 = C0C4.A04(str);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }
}
