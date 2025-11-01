package p000X;

/* renamed from: X.8KH */
/* loaded from: classes5.dex */
public final class C8KH implements InterfaceC21880Abz {
    public final int A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;

    public C8KH(C8KG c8kg) {
        this.A00 = c8kg.A00;
        this.A01 = c8kg.A01;
        this.A02 = c8kg.A02;
        this.A03 = c8kg.A03;
        this.A04 = c8kg.A04;
        this.A05 = c8kg.A05;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8KH) {
                C8KH c8kh = (C8KH) obj;
                if (this.A00 != c8kh.A00 || this.A01 != c8kh.A01 || this.A02 != c8kh.A02 || this.A03 != c8kh.A03 || this.A04 != c8kh.A04 || this.A05 != c8kh.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(this.A00 + 31, this.A01), this.A02), this.A03), this.A04), this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ActiveCallViewState{additionalBottomMarginForPromoView=");
        sbA0k.append(this.A00);
        sbA0k.append(", isLandscape=");
        sbA0k.append(this.A01);
        sbA0k.append(", shouldAlignNotificationToBottom=");
        sbA0k.append(this.A02);
        sbA0k.append(", shouldMoveNotificationToBottom=");
        sbA0k.append(this.A03);
        sbA0k.append(", showArEffectDebugOverlay=");
        sbA0k.append(this.A04);
        sbA0k.append(", showLobby=");
        return AbstractC165647oU.A0c(sbA0k, this.A05);
    }
}
