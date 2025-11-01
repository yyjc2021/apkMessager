package p000X;

/* renamed from: X.2SJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2SJ {
    public final int A00;
    public final C78063jw A01;
    public final C78453ki A02;
    public final C78483kl A03;
    public final C35801gd A04;
    public final C78073jx A05;
    public final C56512ft A06;
    public final C78463kj A07;
    public final C78473kk A08;

    public C2SJ(C2SI c2si) {
        this.A02 = c2si.A02;
        this.A07 = c2si.A07;
        this.A08 = c2si.A08;
        this.A06 = c2si.A06;
        this.A01 = c2si.A01;
        this.A04 = c2si.A04;
        this.A05 = c2si.A05;
        this.A03 = c2si.A03;
        this.A00 = c2si.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2SJ) {
                C2SJ c2sj = (C2SJ) obj;
                if (!C24750yX.areEqual(this.A02, c2sj.A02) || !C24750yX.areEqual(this.A07, c2sj.A07) || !C24750yX.areEqual(this.A08, c2sj.A08) || !C24750yX.areEqual(this.A06, c2sj.A06) || !C24750yX.areEqual(this.A01, c2sj.A01) || !C24750yX.areEqual(this.A04, c2sj.A04) || !C24750yX.areEqual(this.A05, c2sj.A05) || !C24750yX.areEqual(this.A03, c2sj.A03) || this.A00 != c2sj.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, ((C2N6.A04(this.A05, C2N6.A04(this.A04, C2N6.A04(this.A01, C2N6.A04(this.A06, C2N6.A04(this.A08, C2N6.A04(this.A07, C2N6.A04(this.A02, 1))))))) * 31) + 1237) * 31 * 31) * 31 * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FriendsInboxUnitItemViewModel{activeNowInboxItem=");
        sb.append(this.A02);
        sb.append(", combinedOnlineNowPogItem=");
        sb.append(this.A07);
        sb.append(", combinedSeeMorePogItem=");
        sb.append(this.A08);
        sb.append(", inboxCloseConnectionItem=");
        sb.append(this.A06);
        sb.append(", inboxMemoriesItem=");
        sb.append(this.A01);
        sb.append(", inboxStatusComposeItem=");
        sb.append(this.A04);
        sb.append(", inboxUnreadReelsItem=");
        sb.append(this.A05);
        sb.append(", isShouldBeAccessibilityFocused=");
        sb.append(false);
        sb.append(", montageInboxItem=");
        sb.append((Object) null);
        sb.append(", msplitContactItem=");
        sb.append((Object) null);
        sb.append(", notePromptItem=");
        sb.append(this.A03);
        sb.append(", nuxItem=");
        sb.append((Object) null);
        sb.append(", type=");
        sb.append(this.A00);
        sb.append("}");
        return sb.toString();
    }
}
