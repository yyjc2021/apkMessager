package p000X;

/* renamed from: X.3JS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JS {
    public final int A00;
    public final Exception A01;
    public final Integer A02;

    public C3JS(Exception exc, Integer num, int i) {
        this.A00 = i;
        this.A01 = exc;
        this.A02 = num;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("resultCode ");
        sbA0k.append(this.A00);
        Integer num = this.A02;
        if (num != null) {
            sbA0k.append(" | errorCode ");
            sbA0k.append(num.intValue());
        }
        Exception exc = this.A01;
        if (exc != null) {
            sbA0k.append(" | exception ");
            AnonymousClass001.A1H(sbA0k, exc);
        }
        return C24750yX.A03(sbA0k);
    }
}
