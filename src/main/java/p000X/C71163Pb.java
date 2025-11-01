package p000X;

/* renamed from: X.3Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71163Pb implements U6R {
    public boolean A00;
    public boolean A01;
    public boolean A02;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[ ");
        sbA0k.append(AnonymousClass001.A0X(this));
        sbA0k.append(" dontSuspendDuringScroll: ");
        sbA0k.append(this.A00);
        sbA0k.append(" ignoreNativeAllocs: ");
        sbA0k.append(this.A02);
        sbA0k.append(" ignoreBackgroundGcs: ");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0e(" ]", sbA0k);
    }
}
