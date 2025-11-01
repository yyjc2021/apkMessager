package p000X;

/* renamed from: X.1G8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1G8 {
    public static final C1G8 A03 = new C1G8("", -2, null);
    public final long A00;
    public final String A01;
    public final String A02;

    public C1G8(String str, long j, String str2) {
        this.A01 = str;
        this.A00 = j;
        this.A02 = str2;
    }

    public String toString() {
        String str = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A01);
        sbA0k.append(" : ");
        long j = this.A00;
        if (str == null) {
            sbA0k.append(j);
        } else {
            sbA0k.append(j);
            sbA0k.append(" : ");
            sbA0k.append(str);
        }
        return sbA0k.toString();
    }
}
