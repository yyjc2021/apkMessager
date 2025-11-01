package p000X;

/* renamed from: X.203 */
/* loaded from: classes2.dex */
public final class AnonymousClass203 {
    public final C1GB A00;
    public final C57162hE A01;
    public final C45901zy A02;
    public final U9Q A03;
    public final C42271tO A04;
    public final C4AD A05;
    public final InterfaceC874044y A06;
    public final String A07;
    public final String A08;
    public final boolean A09;

    public AnonymousClass203(C1GB c1gb, C57162hE c57162hE, C45901zy c45901zy, U9Q u9q, C42271tO c42271tO, C4AD c4ad, InterfaceC874044y interfaceC874044y, String str, String str2, boolean z) {
        C24750yX.A0G(str, 3);
        this.A02 = c45901zy;
        this.A00 = c1gb;
        this.A07 = str;
        this.A08 = str2;
        this.A04 = c42271tO;
        this.A05 = c4ad;
        this.A09 = z;
        this.A01 = c57162hE;
        this.A06 = interfaceC874044y;
        this.A03 = u9q;
        if (c45901zy == null) {
            if (c1gb == null) {
                throw new IllegalArgumentException("Either icon or component must be non-null");
            }
        } else if (c1gb != null) {
            throw new IllegalArgumentException("Only one of icon or component can be non-null");
        }
    }
}
