package p000X;

/* renamed from: X.IqC */
/* loaded from: classes8.dex */
public final class C39509IqC extends AbstractC40253J6q {
    public final JZE A00;
    public final String A01;
    public final boolean A02;
    public final boolean A03;

    public C39509IqC(JZE jze, String str, boolean z, boolean z2) {
        this.A00 = jze;
        this.A01 = str;
        this.A03 = z;
        this.A02 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39509IqC) {
                C39509IqC c39509IqC = (C39509IqC) obj;
                if (!C24750yX.areEqual(this.A00, c39509IqC.A00) || !C24750yX.areEqual(this.A01, c39509IqC.A01) || this.A03 != c39509IqC.A03 || this.A02 != c39509IqC.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(((AnonymousClass001.A00(this.A00) * 31) + AbstractC93734aB.A04(this.A01)) * 31, this.A03), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ResultScreen(generatedImageResponse=");
        sbA0k.append(this.A00);
        sbA0k.append(", displayPromptOverride=");
        sbA0k.append(this.A01);
        sbA0k.append(", actionButtonEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", enableResultImageFadeIn=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
