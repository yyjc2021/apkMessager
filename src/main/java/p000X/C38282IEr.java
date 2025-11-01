package p000X;

import java.util.List;

/* renamed from: X.IEr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38282IEr extends C0JW {
    public BTQ A00;
    public BTQ A01;
    public BTQ A02;
    public EnumC39786Iut A03;
    public EnumC39786Iut A04;
    public List A05;
    public List A06;
    public List A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkSwitchInfo(bluetoothSystemEvent=");
        sbA0k.append(this.A03);
        sbA0k.append(", wifiSystemEvent=");
        sbA0k.append(this.A04);
        sbA0k.append(", bleLinkSetupResult=");
        sbA0k.append(this.A00);
        sbA0k.append(", btcLinkSetupResult=");
        sbA0k.append(this.A01);
        sbA0k.append(", wifiDirectLinkSetupResult=");
        sbA0k.append(this.A02);
        sbA0k.append(", activeBleLinkLease=");
        sbA0k.append(this.A09);
        sbA0k.append(", activeBtcLinkLease=");
        sbA0k.append(this.A0A);
        sbA0k.append(", activeWifiDirectLinkLease=");
        sbA0k.append(this.A0B);
        sbA0k.append(", mwaWiFiLinkLeasesToCreate=");
        sbA0k.append(this.A07);
        sbA0k.append(", mwaWiFiLinkLeasesToDispose=");
        sbA0k.append(this.A08);
        sbA0k.append(", mwaBtcLinkLeasesToCreate=");
        sbA0k.append(this.A05);
        sbA0k.append(", mwaBtcLinkLeasesToDispose=");
        sbA0k.append(this.A06);
        sbA0k.append(", shouldDispose=");
        return AbstractC36440HSv.A0i(sbA0k, this.A0C);
    }
}
