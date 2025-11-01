package p000X;

/* renamed from: X.HcN, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36735HcN {
    public final Object A00;
    public final Runnable A01;

    public C36735HcN(Runnable runnable, Object obj) {
        this.A00 = obj;
        this.A01 = runnable;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36735HcN) {
                C36735HcN c36735HcN = (C36735HcN) obj;
                if (!C24750yX.areEqual(this.A00, c36735HcN.A00) || !C24750yX.areEqual(this.A01, c36735HcN.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SubscribeResult(snapshot=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC76793hO.A00(246));
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
