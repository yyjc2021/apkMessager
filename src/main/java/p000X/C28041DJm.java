package p000X;

import java.util.List;

/* renamed from: X.DJm */
/* loaded from: classes6.dex */
public final class C28041DJm implements InterfaceC55983Rtk {
    public final /* synthetic */ float A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ CKK A02;
    public final /* synthetic */ C52819Pty A03;
    public final /* synthetic */ C22628Aoq A04;
    public final /* synthetic */ String A05;

    public C28041DJm(CKK ckk, C52819Pty c52819Pty, C22628Aoq c22628Aoq, String str, float f, long j) {
        this.A05 = str;
        this.A02 = ckk;
        this.A01 = j;
        this.A00 = f;
        this.A03 = c52819Pty;
        this.A04 = c22628Aoq;
    }

    @Override // p000X.InterfaceC55983Rtk
    public List AiS() {
        return C17700kr.A00;
    }

    @Override // p000X.InterfaceC55983Rtk
    public C52819Pty Ana() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55983Rtk
    public boolean ApO() {
        return true;
    }

    @Override // p000X.InterfaceC55983Rtk
    public String Aug() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55983Rtk
    public String B3c() {
        return this.A04.A04;
    }

    @Override // p000X.InterfaceC55983Rtk
    public float B5A() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55983Rtk
    public float B5B() {
        return this.A00 * 100.0f;
    }

    @Override // p000X.InterfaceC55983Rtk
    public CKK BFV() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55983Rtk
    public long BJb() {
        return this.A01;
    }
}
