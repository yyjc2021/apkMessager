package p000X;

/* renamed from: X.7T1, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7T1 {
    public double A00;
    public int A01;
    public long A02;
    public C7T0 A03;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{");
        sbA0k.append(this.A00);
        sbA0k.append(", bwe delta=");
        sbA0k.append(Math.round(this.A02 - this.A03.A00));
        sbA0k.append(" (C");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e(")}", sbA0k);
    }
}
