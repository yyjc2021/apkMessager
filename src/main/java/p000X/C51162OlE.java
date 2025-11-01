package p000X;

import android.os.Handler;

/* renamed from: X.OlE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51162OlE implements InterfaceC164897mw {
    public final /* synthetic */ C51153Ol5 A00;

    public C51162OlE(C51153Ol5 c51153Ol5) {
        this.A00 = c51153Ol5;
    }

    @Override // p000X.InterfaceC164897mw
    public void BqL(Exception exc) {
        AbstractC116545dq.A05("MediaCodecAudioRenderer", "Audio sink error", exc);
        C132396Ks c132396Ks = this.A00.A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RPW(c132396Ks, exc));
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void BqO(C133556Pg c133556Pg) {
        C132396Ks c132396Ks = this.A00.A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RunnableC133566Ph(c132396Ks, c133556Pg));
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void BqQ(C133556Pg c133556Pg) {
        C132396Ks c132396Ks = this.A00.A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new Ol0(c132396Ks, c133556Pg));
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void CIB() {
        InterfaceC55511Rjc interfaceC55511Rjc = this.A00.A07;
        if (interfaceC55511Rjc != null) {
            AbstractC50863Ofy.A1O(((C6P4) interfaceC55511Rjc).A00.A0L, 2);
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void CIC() {
        InterfaceC55511Rjc interfaceC55511Rjc = this.A00.A07;
        if (interfaceC55511Rjc != null) {
            ((C6P4) interfaceC55511Rjc).A00.A1A = true;
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void CLB() {
        C132396Ks c132396Ks = this.A00.A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RunnableC51150Ol1(c132396Ks));
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void CLD() {
        this.A00.A08 = true;
    }

    @Override // p000X.InterfaceC164897mw
    public void CUo(boolean z) {
        C132396Ks c132396Ks = this.A00.A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RunnableC133576Pi(c132396Ks, z));
        }
    }

    @Override // p000X.InterfaceC164897mw
    public void Cc0() {
        C132396Ks c132396Ks = this.A00.A0D;
        Handler handler = c132396Ks.A00;
        if (handler != null) {
            handler.post(new RLE(c132396Ks));
        }
    }
}
