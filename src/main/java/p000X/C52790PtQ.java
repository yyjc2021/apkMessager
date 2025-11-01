package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.TextureView;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.PtQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52790PtQ {
    public Context A00;
    public Handler A01;
    public FbUserSession A02;
    public C205619pC A03;
    public InterfaceC56123RwO A04;
    public C52886Pv8 A05;
    public C139016fC A06;

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(TextureView textureView, int i, int i2) {
        this.A01 = AnonymousClass001.A09();
        QMV qmv = new QMV("messenger_voice_memo");
        qmv.A00(QDK.A03, textureView);
        qmv.A00(InterfaceC56126RwR.A03, Integer.valueOf(i));
        qmv.A00(InterfaceC56126RwR.A02, Integer.valueOf(i2));
        QSt qSt = QBc.A00;
        qmv.A00(qSt, this.A02);
        QWL qwl = new QWL(qmv);
        Context context = textureView.getContext();
        C24750yX.A0C(context);
        C52886Pv8 c52886Pv8A00 = C53699QXz.A00.A00(AbstractC22353AkE.A08(context), qwl, new R7I(), new C51252OoZ(C273318u.A00(67992), 2));
        this.A05 = c52886Pv8A00;
        String str = "cameraService";
        c52886Pv8A00.A00.AHj(null);
        C52886Pv8 c52886Pv8 = this.A05;
        if (c52886Pv8 != null) {
            c52886Pv8.A03();
            C52886Pv8 c52886Pv82 = this.A05;
            if (c52886Pv82 != null) {
                InterfaceC56123RwO interfaceC56123RwO = (InterfaceC56123RwO) c52886Pv82.A00(QV7.A00);
                this.A04 = interfaceC56123RwO;
                if (interfaceC56123RwO == 0) {
                    str = "audioCoordinator";
                } else {
                    InterfaceC56160Rwz interfaceC56160RwzAfJ = ((P37) interfaceC56123RwO).A00.AfJ(QV8.A00);
                    C24750yX.A0C(interfaceC56160RwzAfJ);
                    P2X p2x = (P2X) ((InterfaceC56132RwX) interfaceC56160RwzAfJ);
                    C53599QQx c53599QQx = p2x.A01;
                    if (c53599QQx == null) {
                        c53599QQx = new C53599QQx(44100.0f, 3, 4096, 2);
                        p2x.A01 = c53599QQx;
                    }
                    long[] jArr = new long[1];
                    p2x.A02 = ByteBuffer.allocateDirect(4096);
                    int iA02 = c53599QQx.A02(new C54345R1s(p2x), new float[]{1.0f}, jArr, 1, 2);
                    p2x.A00 = jArr[0];
                    if (iA02 != 0) {
                        C18960nH.A0E("BasicAudioPostProcessorComponent", "Couldn't initialize AudioPostProcessor");
                    }
                    C52886Pv8 c52886Pv83 = this.A05;
                    if (c52886Pv83 != null) {
                        P3H p3h = (P3H) ((InterfaceC56167Rx6) c52886Pv83.A01(InterfaceC56167Rx6.A01));
                        QSt qSt2 = QWL.A02;
                        InterfaceC56103Rvt interfaceC56103Rvt = ((P3M) p3h).A00;
                        Preconditions.checkNotNull(interfaceC56103Rvt);
                        Object objAfr = interfaceC56103Rvt.Afr(qSt2);
                        if (objAfr == null) {
                            throw AnonymousClass002.A05(qSt2, "Configuration is not available: ", AnonymousClass001.A0k());
                        }
                        String str2 = (String) objAfr;
                        C51777P2i c51777P2i = (C51777P2i) ((InterfaceC56137Rwc) p3h.A00.AfJ(InterfaceC56137Rwc.A00));
                        InterfaceC56103Rvt interfaceC56103Rvt2 = c51777P2i.A01;
                        FbUserSession fbUserSession = (FbUserSession) interfaceC56103Rvt2.Afr(qSt);
                        InterfaceC22254Aia interfaceC22254Aia = c51777P2i.A00;
                        if (fbUserSession == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C24750yX.A0G(interfaceC22254Aia, 2);
                        C52645Pqr c52645Pqr = new C52645Pqr();
                        c52645Pqr.A03 = interfaceC56103Rvt2;
                        c52645Pqr.A02 = interfaceC22254Aia;
                        c52645Pqr.A00 = fbUserSession;
                        c52645Pqr.A01 = C273318u.A00(83270);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        R32 r32 = new R32(p3h, str2);
                        c52645Pqr.A04 = "1007461146588175";
                        C24750yX.A0G(str2, 1);
                        if (c52645Pqr.A04 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        Integer num = C0RG.A00;
                        AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C29053DmF(c52645Pqr, r32, str2, null, 38), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2);
                        this.A06.A02.get();
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
