package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.4Fa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC89414Fa implements InterfaceC49092El {
    public final int A00;
    public final long A01;
    public final C49102Em A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final InterfaceC880148d A06;

    public AbstractC89414Fa(C49102Em c49102Em, InterfaceC880148d interfaceC880148d, C49112En c49112En) throws C79383mU {
        int iIntValue;
        Integer num = c49112En.A02;
        if (num == null) {
            throw new C79383mU("Bad config");
        }
        if (num.intValue() != 1) {
            throw new C79383mU("Unsupported config version");
        }
        Integer num2 = c49112En.A01;
        this.A00 = (num2 == null || (iIntValue = num2.intValue()) <= 0) ? 10 : iIntValue;
        String str = c49112En.A05;
        if (str != null) {
            this.A05 = str;
        } else {
            this.A05 = XplatRemoteAsset.UNKNOWN;
        }
        String str2 = c49112En.A04;
        if (str2 != null) {
            this.A04 = str2;
        } else {
            this.A04 = XplatRemoteAsset.UNKNOWN;
        }
        this.A02 = c49102Em;
        StringBuilder sb = new StringBuilder();
        sb.append(c49112En.A03);
        sb.append(":");
        sb.append(num);
        this.A03 = sb.toString();
        this.A01 = c49112En.A00;
        this.A06 = interfaceC880148d;
    }

    @Override // p000X.InterfaceC49092El
    public int AYx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC49092El
    public String B6X() {
        return this.A05;
    }

    @Override // p000X.InterfaceC49092El
    public C49102Em B8V() {
        return this.A02;
    }

    @Override // p000X.InterfaceC49092El
    public long BF0() {
        return this.A01;
    }

    @Override // p000X.InterfaceC49092El
    public String BN1() {
        return this.A03;
    }

    @Override // p000X.InterfaceC49092El
    public void Cqz(String str, String str2) {
        this.A06.ClV(this, AbstractC10760Rg.A0x(C18M.A00(819), str2, ": ", str), this.A00);
    }

    @Override // p000X.InterfaceC49092El
    public String getName() {
        return this.A04;
    }
}
