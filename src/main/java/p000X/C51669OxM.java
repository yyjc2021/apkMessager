package p000X;

import android.os.Handler;

/* renamed from: X.OxM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51669OxM extends R5S implements InterfaceC56140Rwf {
    public QHH A00;

    @Override // p000X.InterfaceC56140Rwf
    public InterfaceC55935Rsm AJG(Handler handler, InterfaceC22229Ai7 interfaceC22229Ai7, Integer num) {
        C24750yX.A0G(num, 0);
        C24750yX.A0H(interfaceC22229Ai7, 1, handler);
        P3F p3f = L6I.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = super.A00;
        InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt.AfJ(p3f);
        C24750yX.A0K(interfaceC56160RwzAfJ, "null cannot be cast to non-null type com.facebook.cameracore.litecamera.videocapture.internal.VideoCaptureControllerImpl");
        P2V p2v = (P2V) interfaceC56160RwzAfJ;
        InterfaceC22331Ajs interfaceC22331Ajs = (InterfaceC22331Ajs) interfaceC56103Rvt.AfK(InterfaceC22331Ajs.A00);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                return new R72(interfaceC56103Rvt.getContext(), handler, p2v.A0B, this.A00, interfaceC22331Ajs, interfaceC22229Ai7);
            }
            throw AbstractC10760Rg.A04("RecordingController type not supported: ", 1 - iIntValue != 0 ? "NORMAL" : "BOOMERANG");
        }
        QRD qrd = ((P2N) ((InterfaceC56148Rwn) InterfaceC56103Rvt.A01(interfaceC56103Rvt, InterfaceC56148Rwn.A01))).A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        InterfaceC55641Rm4 interfaceC55641Rm4 = qrd.A03;
        C24750yX.A0C(interfaceC55641Rm4);
        C53937QjI c53937QjI = ((C174808Dy) ((InterfaceC56131RwW) interfaceC56103Rvt.AfJ(InterfaceC56131RwW.A00))).A02;
        InterfaceC55790Rpg interfaceC55790Rpg = p2v.A0A;
        if (c53937QjI != null) {
            C24750yX.A0C(interfaceC55790Rpg);
            return AbstractC201939i8.A00(handler, c53937QjI.A02(interfaceC55641Rm4), interfaceC55790Rpg, interfaceC22331Ajs, interfaceC22229Ai7);
        }
        C24750yX.A0C(interfaceC55790Rpg);
        return AbstractC201929i7.A00(handler, interfaceC55790Rpg, interfaceC55641Rm4, interfaceC22331Ajs, interfaceC22229Ai7);
    }
}
