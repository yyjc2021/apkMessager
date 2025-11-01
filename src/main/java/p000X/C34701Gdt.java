package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gdt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34701Gdt implements C4EX {
    public Context A00;
    public FbUserSession A01;
    public C4G2 A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC76223ei A06;
    public C4LW A07;
    public Long A08;
    public boolean A09;

    public static final void A00(FbUserSession fbUserSession, C34701Gdt c34701Gdt) {
        FXs fXs = (FXs) C273418w.A0D(c34701Gdt.A04);
        Long l = c34701Gdt.A08;
        if (l == null) {
            throw AnonymousClass001.A0O();
        }
        long jLongValue = l.longValue();
        C24750yX.A0G(fbUserSession, 0);
        RunnableFutureC475227d runnableFutureC475227dA0A = C1E6.A0A(new O4Q(1, fbUserSession, Long.valueOf(jLongValue), fXs), C273418w.A0E(fXs.A02));
        C2AH c2ahA0Z = ECJ.A0Z(fXs.A02, ECW.A01(C36239HKp.A00, 37), runnableFutureC475227dA0A);
        C273418w.A0J(c34701Gdt.A05, c34701Gdt.A07, c2ahA0Z);
    }

    @Override // p000X.C4EX
    public void AEA() {
        ECH.A0k(this.A03).A01(this.A06);
        this.A09 = false;
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A02 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        Long lA0g = AbstractC18180ln.A0g(AbstractC22356AkH.A0v(obj));
        if (lA0g == null) {
            lA0g = ECI.A0s();
        }
        this.A08 = lA0g;
        ECH.A0k(this.A03).A00(this.A06);
        this.A09 = true;
        A00(this.A01, this);
    }
}
