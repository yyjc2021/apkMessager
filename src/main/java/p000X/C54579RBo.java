package p000X;

import java.util.HashMap;

/* renamed from: X.RBo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54579RBo implements InterfaceC55826RqM {
    public final C54044Qmv A00;
    public final QYO A01;
    public final InterfaceC55825RqL A02;
    public final QNM A03;

    public C54579RBo(C54044Qmv c54044Qmv, QYO qyo, InterfaceC55825RqL interfaceC55825RqL) {
        HashMap mapA0E;
        C24750yX.A0H(qyo, 1, interfaceC55825RqL);
        this.A01 = qyo;
        this.A02 = interfaceC55825RqL;
        this.A00 = c54044Qmv;
        this.A03 = new QNM();
        PfR pfR = PfR.A05;
        if (c54044Qmv != null && (mapA0E = c54044Qmv.A0E(pfR)) != null && mapA0E.size() > 1 && !interfaceC55825RqL.BRb()) {
            throw new IllegalArgumentException("FrameRender should have media graph support for MediaComposition", new Throwable());
        }
    }

    @Override // p000X.InterfaceC55826RqM
    public InterfaceC56003Ru7 AK3() {
        return new C54575RBk(this);
    }

    @Override // p000X.InterfaceC55826RqM
    public InterfaceC56014RuK AKF() {
        return new C54578RBn(this);
    }
}
