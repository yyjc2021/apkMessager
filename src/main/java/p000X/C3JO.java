package p000X;

/* renamed from: X.3JO */
/* loaded from: classes2.dex */
public final class C3JO {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = C273518x.A00(131142);
    public final C32061Xv A02 = (C32061Xv) C272118f.A01(65987);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final String A00() {
        boolean zEquals;
        String strBGH;
        String str = "m.";
        if (C18P.A1P(98448)) {
            C0M4 c0m4 = this.A00.A00;
            String strBGH2 = C18N.A0R(c0m4).BGH(C1E9.A0f);
            if (strBGH2 == null) {
                strBGH2 = "default";
            }
            switch (strBGH2.hashCode()) {
                case -1183762670:
                    if (strBGH2.equals("intern")) {
                        str = "m.intern.";
                        break;
                    }
                    break;
                case 99349:
                    if (strBGH2.equals("dev")) {
                        str = "m.dev.";
                        break;
                    }
                    break;
                case 1544803905:
                    zEquals = strBGH2.equals("default");
                    break;
                case 1865400007:
                    zEquals = strBGH2.equals("sandbox");
                    break;
            }
            if (zEquals && (strBGH = C18N.A0R(c0m4).BGH(C1E9.A0e)) != null && strBGH.length() != 0 && !"default".equals(strBGH)) {
                return AbstractC10760Rg.A0Z("m.", strBGH);
            }
        }
        return AnonymousClass001.A0e("facebook.com", AnonymousClass001.A0n(str));
    }
}
