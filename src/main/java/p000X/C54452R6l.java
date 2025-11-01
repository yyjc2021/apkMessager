package p000X;

import android.os.Handler;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.R6l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54452R6l implements InterfaceC55994Rtv {
    public long A00;
    public boolean A01;
    public final /* synthetic */ C51665OxI A02;

    public C54452R6l(C51665OxI c51665OxI) {
        this.A02 = c51665OxI;
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE0(C54137Qq0 c54137Qq0) {
        C51665OxI c51665OxI = this.A02;
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            LinkedHashMap linkedHashMap = C51665OxI.A0C;
            synchronized (linkedHashMap) {
                String string = c51665OxI.toString();
                String strB7f = AbstractC44810L6p.A01(interfaceC56158Rwx.B7f()) > 0 ? interfaceC56158Rwx.B7f() : XplatRemoteAsset.UNKNOWN;
                C24750yX.A0F(strB7f);
                linkedHashMap.put(string, strB7f);
                AbstractC93744aC.A1M(linkedHashMap.values(), "active_media_pipelines", mapA0w);
            }
            interfaceC56158Rwx.Bg6("media_pipeline_start", "MediaGraphControllerImpl", mapA0w, AbstractC165607oQ.A06(c54137Qq0));
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE2(C54137Qq0 c54137Qq0) {
        C51665OxI c51665OxI = this.A02;
        c51665OxI.A00 = 0;
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.Bg6(AbstractC165597oP.A00(598), "MediaGraphControllerImpl", null, AbstractC165607oQ.A06(c54137Qq0));
        }
        C54130Qpt c54130Qpt = c51665OxI.A07.A03.A09;
        C24750yX.A0C(c54130Qpt);
        Handler handler = c54130Qpt.A00;
        if (handler != null) {
            handler.removeMessages(1, c51665OxI);
        }
        Handler handler2 = c54130Qpt.A00;
        if (handler2 != null) {
            handler2.sendEmptyMessage(3);
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE3() {
        C51665OxI c51665OxI = this.A02;
        CountDownLatch countDownLatch = c51665OxI.A0B;
        c51665OxI.A0B = null;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        InterfaceC56103Rvt interfaceC56103Rvt = ((R5S) c51665OxI).A00;
        InterfaceC56157Rww interfaceC56157Rww = (InterfaceC56157Rww) interfaceC56103Rvt.AfK(InterfaceC56157Rww.A00);
        String str = (String) interfaceC56103Rvt.Afr(InterfaceC56062RvB.A0K);
        if (str != null) {
            interfaceC56157Rww.CkZ(str);
        }
        if (AbstractC22359AkK.A1Y(interfaceC56103Rvt.Afr(InterfaceC56062RvB.A0N))) {
            interfaceC56157Rww.CkZ(AbstractC10760Rg.A0V("OC-", interfaceC56103Rvt.hashCode()));
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE4(C54137Qq0 c54137Qq0) {
        C51665OxI c51665OxI = this.A02;
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            LinkedHashMap linkedHashMap = C51665OxI.A0C;
            synchronized (linkedHashMap) {
                linkedHashMap.remove(c51665OxI.toString());
                AbstractC93744aC.A1M(linkedHashMap.values(), "active_media_pipelines", mapA0w);
            }
            AbstractC44810L6p.A1M("frame_render_noop_counter", mapA0w, c51665OxI.A00);
            interfaceC56158Rwx.Bg6(AbstractC165597oP.A00(601), "MediaGraphControllerImpl", mapA0w, AbstractC165607oQ.A06(c54137Qq0));
        }
        C54130Qpt c54130Qpt = c51665OxI.A07.A03.A09;
        C24750yX.A0C(c54130Qpt);
        Handler handler = c54130Qpt.A00;
        if (handler != null) {
            handler.removeMessages(1, c51665OxI);
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE5(Exception exc) {
        C51665OxI c51665OxI = this.A02;
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            C51665OxI.A01(c51665OxI, new C51779P2k(31000, exc));
            if (!this.A01) {
                this.A01 = true;
                interfaceC56158Rwx.DBO("MediaGraphControllerImpl:onMediaGraphRenderError", exc, true);
            }
        }
        InterfaceC55628Rlq interfaceC55628Rlq = c51665OxI.A02;
        if (interfaceC55628Rlq != null) {
            interfaceC55628Rlq.CE1(new C51779P2k(31000, exc));
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE6() {
        long jNanoTime = System.nanoTime();
        C51665OxI c51665OxI = this.A02;
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.ClQ(jNanoTime, true);
        }
        InterfaceC55857RrA interfaceC55857RrA = c51665OxI.A09;
        if (interfaceC55857RrA != null) {
            interfaceC55857RrA.CEC();
        }
        InterfaceC55857RrA interfaceC55857RrA2 = c51665OxI.A09;
        if (interfaceC55857RrA2 != null) {
            interfaceC55857RrA2.CE7(jNanoTime - this.A00);
        }
        C54130Qpt c54130Qpt = c51665OxI.A07.A03.A09;
        C24750yX.A0C(c54130Qpt);
        c54130Qpt.A00(c51665OxI);
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE8() {
        this.A02.A00++;
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CE9() {
        if (this.A02.A04 != null) {
            System.nanoTime();
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CEB() {
        long jNanoTime = System.nanoTime();
        this.A00 = jNanoTime;
        C51665OxI c51665OxI = this.A02;
        InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.ClR(jNanoTime);
        }
        InterfaceC55857RrA interfaceC55857RrA = c51665OxI.A09;
        if (interfaceC55857RrA != null) {
            interfaceC55857RrA.CEA();
        }
    }

    @Override // p000X.InterfaceC55994Rtv
    public void CED(C54137Qq0 c54137Qq0) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A02.A04;
        if (interfaceC56158Rwx != null) {
            interfaceC56158Rwx.Bg6(AbstractC165597oP.A00(600), "MediaGraphControllerImpl", null, AbstractC165607oQ.A06(c54137Qq0));
        }
    }
}
