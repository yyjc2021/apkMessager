package p000X;

/* renamed from: X.Lpu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46089Lpu extends C0JW {
    public final Object A00;
    public final String A01;
    public final boolean A02;

    public C46089Lpu(boolean z, String str, Object obj) {
        this.A00 = obj;
        this.A02 = z;
        this.A01 = str;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("XccuResult(result=");
        sbA0k.append(this.A00);
        sbA0k.append(", isSuccess=");
        sbA0k.append(this.A02);
        sbA0k.append(", error=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
