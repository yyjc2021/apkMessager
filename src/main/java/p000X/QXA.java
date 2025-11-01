package p000X;

/* loaded from: classes10.dex */
public final class QXA {
    public float A00;
    public float A01;
    public float A02;
    public final float A03;
    public final float A04;
    public final InterfaceC56004Ru8 A05;
    public final InterfaceC55944Rsv A06;

    public QXA(InterfaceC56004Ru8 interfaceC56004Ru8, InterfaceC55944Rsv interfaceC55944Rsv, boolean z) {
        C24750yX.A0G(interfaceC56004Ru8, 2);
        this.A06 = interfaceC55944Rsv;
        this.A05 = interfaceC56004Ru8;
        float f = z ? 0.0f : 0.1f;
        this.A03 = f;
        this.A04 = 1.0f - f;
    }

    public static final void A00(QXA qxa) {
        qxa.A06.CMr((qxa.A01 * 0.4f) + (((qxa.A00 * qxa.A03) + (qxa.A02 * qxa.A04)) * 0.6f));
    }
}
