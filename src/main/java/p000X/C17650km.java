package p000X;

/* renamed from: X.0km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17650km {
    public final String[] A01 = new String[5];
    public int A00 = 0;

    public synchronized void A00(StringBuilder sb) {
        sb.append("Previously recorded ");
        int i = this.A00;
        sb.append(i);
        sb.append(" base apk paths.");
        if (i > 0) {
            sb.append(" Most recent ones:");
        }
        int i2 = 0;
        while (true) {
            String[] strArr = this.A01;
            if (i2 < 5) {
                int i3 = (this.A00 - i2) - 1;
                if (i3 >= 0) {
                    String str = strArr[i3 % 5];
                    sb.append("\n");
                    sb.append(str);
                    sb.append(" (");
                    sb.append(AnonymousClass001.A1V(str) ? "exists" : "does not exist");
                    sb.append(")");
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r0 = p000X.AnonymousClass001.A0o("Recording new base apk path: ");
        p000X.AnonymousClass001.A1I(r0, r6);
        A00(r0);
        android.util.Log.w("SoLoader", r0.toString());
        r1 = r5.A00;
        r4[r1 % 5] = r6;
        r2 = true;
        r5.A00 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A01(String str) {
        boolean z;
        String[] strArr = this.A01;
        z = false;
        int i = 0;
        while (true) {
            if (str.equals(strArr[i])) {
                break;
            }
            i++;
            if (i >= 5) {
                break;
            }
        }
        return z;
    }
}
