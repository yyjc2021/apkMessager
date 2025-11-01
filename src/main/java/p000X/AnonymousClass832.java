package p000X;

import android.net.Uri;

/* renamed from: X.832 */
/* loaded from: classes5.dex */
public final class AnonymousClass832 {
    public InterfaceC76673fl A00;
    public final C0M4 A03 = new C271818c(16469);
    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 68889);
    public final C0M4 A02 = new C271918d((InterfaceC76673fl) null, 66203);

    public AnonymousClass832(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static Uri A00(Long l, String str) {
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        C06D.A02(uriA04);
        Integer numA10 = AbstractC93734aB.A10();
        String strConcat = "_extra_";
        while (uriA04.getQueryParameter(strConcat) != null) {
            strConcat = "_extra_".concat(numA10.toString());
            numA10 = Integer.valueOf(numA10.intValue() + 1);
        }
        return uriA04.buildUpon().appendQueryParameter(strConcat, Long.toString(l.longValue())).build();
    }

    public static boolean A01(AnonymousClass832 anonymousClass832, String str) {
        if (str == null) {
            str = "";
        }
        String[] strArrSplit = str.replaceAll("\\W+", " ").trim().split(" ");
        String country = ((C1D3) anonymousClass832.A03.get()).A04().getCountry();
        boolean z = false;
        for (String str2 : strArrSplit) {
            if (!str2.isEmpty()) {
                z = true;
            }
            if (str2.equals(country)) {
                return false;
            }
        }
        return z;
    }

    public boolean A02(C118275hO c118275hO) {
        if (c118275hO == null || c118275hO.A0t(1009578334) == null || c118275hO.A0t(1696235899) == null || A01(this, c118275hO.A0t(-1101902815))) {
            return false;
        }
        return C18N.A1X(C1CO.A08(), 36318599937275888L);
    }
}
