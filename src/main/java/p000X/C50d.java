package p000X;

/* renamed from: X.50d, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C50d {
    public final Integer A00;
    public final boolean A01;
    public final boolean A02;

    public C50d(Integer num, boolean z, boolean z2) {
        this.A01 = z;
        this.A02 = z2;
        this.A00 = num;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TosFlow{shouldAcceptTos=");
        sbA0k.append(this.A01);
        sbA0k.append(", shouldShowExplicitTos=");
        sbA0k.append(this.A02);
        sbA0k.append(", reason=");
        sbA0k.append(AbstractC40451JEu.A00(this.A00));
        return AnonymousClass001.A0f(sbA0k);
    }
}
