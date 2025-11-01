package p000X;

/* renamed from: X.J9s */
/* loaded from: classes8.dex */
public final class C40323J9s {
    public C41781JnR A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40323J9s) {
                C40323J9s c40323J9s = (C40323J9s) obj;
                if (!C24750yX.areEqual(this.A02, c40323J9s.A02) || !C24750yX.areEqual(this.A00, c40323J9s.A00) || !C24750yX.areEqual(this.A01, c40323J9s.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A02)) + C18P.A05(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("StackParams(screenName=");
        sbA0k.append(this.A02);
        sbA0k.append(", bottomSheetParams=");
        sbA0k.append(this.A00);
        sbA0k.append(", fromScreenName=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
