package p000X;

/* renamed from: X.CyC */
/* loaded from: classes6.dex */
public final class C27591CyC {
    public long A00;
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A02 = AbstractC22354AkF.A0B();

    public final void A00(String str) {
        C273418w.A0C(this.A01).markerAnnotate(976894884, "cancel_reason", str);
        C273418w.A0C(this.A01).markerEnd(976894884, (short) 4);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str) {
        boolean zEquals;
        short s;
        switch (str.hashCode()) {
            case -1149187101:
                zEquals = str.equals("SUCCESS");
                s = 2;
                if (!zEquals) {
                    s = 51;
                    break;
                }
                break;
            case -368591510:
                zEquals = str.equals("FAILURE");
                s = 3;
                if (!zEquals) {
                }
                break;
            case 35394935:
                zEquals = str.equals("PENDING");
                s = 48;
                if (!zEquals) {
                }
                break;
            case 1980572282:
                zEquals = str.equals("CANCEL");
                s = 4;
                if (!zEquals) {
                }
                break;
        }
        C273418w.A0C(this.A01).markerEnd(976892663, s);
    }
}
