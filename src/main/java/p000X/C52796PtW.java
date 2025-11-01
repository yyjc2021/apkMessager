package p000X;

import com.facebook.exoplayer.monitor.VpsEventCallback;

/* renamed from: X.PtW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52796PtW {
    public C132756Mc A00;
    public InterfaceC111315Jt A01;
    public C53605QRf A02;
    public VpsEventCallback A03;
    public C155857Sj A04;
    public String A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    public final synchronized void A00() {
        C155857Sj c155857Sj;
        C53605QRf c53605QRf;
        if (this.A06 && (c155857Sj = this.A04) != null) {
            C132756Mc c132756Mc = c155857Sj.A01;
            VpsEventCallback vpsEventCallback = this.A03;
            if (vpsEventCallback != null && (c53605QRf = this.A02) != null) {
                AbstractC52985Pwn.A00(c132756Mc, this.A01, c53605QRf, vpsEventCallback, this.A05, 1L, this.A08, this.A07, false, true, this.A09);
                this.A02 = null;
            }
        }
    }
}
