package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.plugins.threadview.orcavideomessageattachment.OrcaVideoMessageAttachment;

/* loaded from: classes5.dex */
public final class AE3 implements InterfaceC22170Agy {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C1GB A03;
    public final /* synthetic */ C41681s6 A04;
    public final /* synthetic */ InterfaceC22325Ajm A05;
    public final /* synthetic */ C178388a4 A06;
    public final /* synthetic */ C181488gO A07;
    public final /* synthetic */ boolean A08;

    public AE3(C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, C1GB c1gb, C41681s6 c41681s6, InterfaceC22325Ajm interfaceC22325Ajm, C178388a4 c178388a4, C181488gO c181488gO, boolean z) {
        this.A01 = fbUserSession;
        this.A04 = c41681s6;
        this.A07 = c181488gO;
        this.A05 = interfaceC22325Ajm;
        this.A00 = c0x0;
        this.A03 = c1gb;
        this.A08 = z;
        this.A06 = c178388a4;
        this.A02 = c273418w;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACX() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACi() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr, boolean z, boolean z2) {
        C8W1 c8w12 = c8w1;
        FbUserSession fbUserSession = this.A01;
        C41681s6 c41681s6 = this.A04;
        C181488gO c181488gO = this.A07;
        InterfaceC22325Ajm interfaceC22325Ajm = this.A05;
        C0X0 c0x0 = this.A00;
        C178518aJ c178518aJ = (C178518aJ) C273418w.A0D(this.A02);
        C1GB c1gb = this.A03;
        if (this.A08) {
            c8w12 = C8W1.REVEALED;
        }
        return OrcaVideoMessageAttachment.A00(c0x0, fbUserSession, c1gb, c41681s6, interfaceC22325Ajm, this.A06, c8w12, c178518aJ, c181488gO);
    }
}
