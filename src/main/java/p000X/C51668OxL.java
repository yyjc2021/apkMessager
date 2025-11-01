package p000X;

import android.os.Handler;

/* renamed from: X.OxL */
/* loaded from: classes10.dex */
public final class C51668OxL extends R5S implements InterfaceC56140Rwf {
    @Override // p000X.InterfaceC56140Rwf
    public InterfaceC55935Rsm AJG(Handler handler, InterfaceC22229Ai7 interfaceC22229Ai7, Integer num) {
        C24750yX.A0G(num, 0);
        C18P.A1I(interfaceC22229Ai7, handler);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            throw AbstractC10760Rg.A04("RecordingController type not supported: ", 1 - iIntValue != 0 ? "NORMAL" : "BOOMERANG");
        }
        Q6E q6e = InterfaceC22331Ajs.A00;
        InterfaceC56103Rvt interfaceC56103Rvt = this.A00;
        InterfaceC22331Ajs interfaceC22331Ajs = (InterfaceC22331Ajs) interfaceC56103Rvt.AfK(q6e);
        QRD qrd = ((P2N) ((InterfaceC56148Rwn) InterfaceC56103Rvt.A01(interfaceC56103Rvt, InterfaceC56148Rwn.A01))).A04;
        if (qrd == null) {
            C24750yX.A0O("arEngineHelper");
            throw C0RU.createAndThrow();
        }
        InterfaceC55641Rm4 interfaceC55641Rm4 = qrd.A03;
        C24750yX.A0C(interfaceC55641Rm4);
        InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt.AfJ(L6I.A00);
        C24750yX.A0K(interfaceC56160RwzAfJ, "null cannot be cast to non-null type com.facebook.cameracore.litecamera.videocapture.internal.VideoCaptureControllerImpl");
        InterfaceC55790Rpg interfaceC55790Rpg = ((P2V) interfaceC56160RwzAfJ).A0A;
        C24750yX.A0C(interfaceC55790Rpg);
        return AbstractC201929i7.A00(handler, interfaceC55790Rpg, interfaceC55641Rm4, interfaceC22331Ajs, interfaceC22229Ai7);
    }
}
