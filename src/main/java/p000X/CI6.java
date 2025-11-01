package p000X;

/* loaded from: classes6.dex */
public final class CI6 extends CIC {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CI6) && this.A00 == ((CI6) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("VoiceCardDismissed(isBackgroundingEnabled=", ')', this.A00);
    }
}
