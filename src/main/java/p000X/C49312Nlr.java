package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nlr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49312Nlr implements InterfaceC50452OTi {
    public Context A00;
    public MGE A01;
    public LZK A02;
    public InterfaceC50453OTj A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;

    @Override // p000X.InterfaceC50452OTi
    public void Bvm(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ((AbstractC36448HTg) C273418w.A0D(this.A09)).A08(this.A02);
        ((C46953MXv) C273418w.A0D(this.A04)).A00(fbUserSession, this.A01);
        InterfaceC50453OTj interfaceC50453OTj = this.A03;
        if (interfaceC50453OTj != null) {
            interfaceC50453OTj.Bqd(this.A01);
        }
    }
}
