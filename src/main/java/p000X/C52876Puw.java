package p000X;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Puw, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52876Puw {
    public AbstractC52734PsS A00;
    public QNN A01;
    public EnumC39776Iuj A02;
    public EnumC39776Iuj A03;
    public UUID A04;
    public UUID A05;
    public UUID A06;
    public UUID A07;
    public CompletableFuture A08;
    public AtomicBoolean A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52876Puw) {
                C52876Puw c52876Puw = (C52876Puw) obj;
                if (!C24750yX.areEqual(this.A00, c52876Puw.A00) || !C24750yX.areEqual(this.A05, c52876Puw.A05) || !C24750yX.areEqual(this.A04, c52876Puw.A04) || this.A03 != c52876Puw.A03 || this.A02 != c52876Puw.A02 || !C24750yX.areEqual(this.A09, c52876Puw.A09) || !C24750yX.areEqual(this.A01, c52876Puw.A01) || !C24750yX.areEqual(this.A07, c52876Puw.A07) || !C24750yX.areEqual(this.A06, c52876Puw.A06) || !C24750yX.areEqual(this.A08, c52876Puw.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass002.A03(this.A09, AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A03, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, C18N.A06(this.A00)))))) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A07)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AbstractC93734aB.A02(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SessionData(currentLink=");
        sbA0k.append(this.A00);
        sbA0k.append(", currentTxLinkId=");
        sbA0k.append(this.A05);
        sbA0k.append(", currentRxLinkId=");
        sbA0k.append(this.A04);
        sbA0k.append(", currentTxLinkType=");
        sbA0k.append(this.A03);
        sbA0k.append(", currentRxLinkType=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldSwitchInput=");
        sbA0k.append(this.A09);
        sbA0k.append(", inputRolloverData=");
        sbA0k.append(this.A01);
        sbA0k.append(", txLinkToSwitchToId=");
        sbA0k.append(this.A07);
        sbA0k.append(", rxLinkToSwitchToId=");
        sbA0k.append(this.A06);
        sbA0k.append(", linkSwitchFuture=");
        return AnonymousClass001.A0a(this.A08, sbA0k);
    }
}
