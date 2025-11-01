package p000X;

import com.facebook.common.util.TriState;

/* renamed from: X.GDj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34226GDj {
    public final TriState A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C34226GDj(TriState triState, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.A05 = z;
        this.A06 = z2;
        this.A00 = triState;
        this.A01 = z3;
        this.A07 = z4;
        this.A04 = z5;
        this.A02 = z6;
        this.A03 = z7;
    }

    public boolean equals(Object obj) {
        C34226GDj c34226GDj;
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && (obj instanceof C34226GDj) && (c34226GDj = (C34226GDj) obj) != null && this.A05 == c34226GDj.A05 && this.A06 == c34226GDj.A06 && this.A00 == c34226GDj.A00 && this.A01 == c34226GDj.A01 && this.A07 == c34226GDj.A07 && this.A04 == c34226GDj.A04 && this.A02 == c34226GDj.A02 && this.A03 == c34226GDj.A03);
    }

    public int hashCode() {
        return ((((((((AnonymousClass002.A03(this.A00, (((10571 + (this.A05 ? 1 : 0)) * 31) + (this.A06 ? 1 : 0)) * 31) + (this.A01 ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A04 ? 1 : 0)) * 31) + (this.A02 ? 1 : 0)) * 31) + (this.A03 ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("[isLoggedIn=");
        sbA0k.append(this.A05);
        sbA0k.append(",isReceiver=");
        sbA0k.append(this.A06);
        sbA0k.append(",isOtherUserLoggedIn=");
        sbA0k.append(this.A00);
        sbA0k.append(",isAccountSwitchingSupported=");
        sbA0k.append(this.A01);
        sbA0k.append(",isShowingMessageNotification=");
        sbA0k.append(this.A07);
        sbA0k.append(",isChatHeadsEnabled=");
        sbA0k.append(this.A04);
        sbA0k.append(",isAdminLoggedIn=");
        sbA0k.append(this.A02);
        sbA0k.append(",isBusinessInboxEnabled=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0g(sbA0k, ']');
    }
}
