package p000X;

/* loaded from: classes10.dex */
public abstract class QCI {
    public static final int A00;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    static {
        int iA01;
        String property = System.getProperty("java.version");
        try {
            String[] strArrSplit = property.split("[._]");
            iA01 = AbstractC93734aB.A01(0, strArrSplit);
            if (iA01 == 1 && strArrSplit.length > 1) {
                iA01 = AbstractC93734aB.A01(1, strArrSplit);
            }
        } catch (NumberFormatException unused) {
            iA01 = -1;
        }
        if (iA01 == -1) {
            try {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                for (int i = 0; i < property.length(); i++) {
                    char cCharAt = property.charAt(i);
                    if (!Character.isDigit(cCharAt)) {
                        break;
                    }
                    sbA0k.append(cCharAt);
                }
                iA01 = Integer.parseInt(sbA0k.toString());
            } catch (NumberFormatException unused2) {
            }
            if (iA01 == -1) {
                iA01 = 6;
            }
        } else if (iA01 == -1) {
        }
        A00 = iA01;
    }
}
