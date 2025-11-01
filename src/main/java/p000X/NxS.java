package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;

/* loaded from: classes9.dex */
public final class NxS implements InterfaceC50840OfA {
    public C4EB A00;
    public C34820Gfu A01;
    public InterfaceC50841OfB A02;
    public N2Z A03;
    public AbstractC48678NGv A04;
    public final Context A05;
    public final C0M4 A06;
    public final MY2 A09;
    public final C48663NFh A0A;
    public final NjN A0C;
    public final NxR A0E;
    public final ExecutorService A0H;
    public final NvZ A0I;
    public final C6UO A0B = AbstractC36440HSv.A0Q();
    public final C48053Msn A0D = (C48053Msn) AbstractC272018e.A05(132121);
    public final C0M4 A08 = C271918d.A00(131714);
    public final C0M4 A07 = C271918d.A00(68409);
    public final C4LW A0F = LFk.A00(this, 35);
    public final C4LW A0G = LFk.A00(this, 36);

    public NxS(Context context) {
        this.A06 = ECF.A0U(context, 65619);
        NxR nxR = (NxR) AbstractC272018e.A07(context, 132123);
        N0I n0i = (N0I) C28231Dh.A01(context, 115295);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16421);
        NjN njNA0b = AbstractC44814L6t.A0b();
        C48663NFh c48663NFh = (C48663NFh) C272118f.A01(132092);
        NvZ nvZ = (NvZ) C28231Dh.A01(context, 132088);
        this.A05 = context;
        this.A0E = nxR;
        this.A09 = n0i.A01(MGg.A09);
        this.A0H = executorService;
        this.A0C = njNA0b;
        this.A0A = c48663NFh;
        this.A0I = nvZ;
        this.A03 = new N2Z(null, MLA.A0Q, null, null, null, null, null, null, null, null, null, null, null);
    }

    @Override // p000X.InterfaceC50840OfA
    public void BQi(FbUserSession fbUserSession, MVC mvc) {
        C1E6.A0D(new LGU(14, fbUserSession, mvc, this), this.A0I.BPp(this.A03, null, mvc.A00));
    }

    @Override // p000X.InterfaceC50840OfA
    public void Bqu() {
        this.A0B.A06(NEc.A00(this.A03, "back_click"));
    }

    @Override // p000X.OU9
    public void C38(C58462jc c58462jc) {
        String strA0o = c58462jc.A0o();
        Intent intentA0C = AbstractC93734aB.A0C();
        AbstractC44814L6t.A11(intentA0C, strA0o);
        this.A04.A03(intentA0C);
    }

    @Override // p000X.InterfaceC50840OfA
    public void D2e(AbstractC48678NGv abstractC48678NGv) {
        this.A04 = abstractC48678NGv;
        this.A0E.A06 = abstractC48678NGv;
    }

    public void finalize() {
        int iA03 = C0DX.A03(1452191639);
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C0DX.A09(1102903867, iA03);
    }
}
