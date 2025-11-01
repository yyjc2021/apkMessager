package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gym, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35688Gym implements UAH {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ G56 A01;
    public final /* synthetic */ C46077Lpe A02;
    public final /* synthetic */ String A03;

    public C35688Gym(FbUserSession fbUserSession, G56 g56, C46077Lpe c46077Lpe, String str) {
        this.A01 = g56;
        this.A00 = fbUserSession;
        this.A03 = str;
        this.A02 = c46077Lpe;
    }

    @Override // p000X.UAH
    public void AAe(Context context, NNP nnp) throws JSONException, NumberFormatException {
        AbstractC93754aD.A1K(context, nnp);
        C34169GAk c34169GAk = (C34169GAk) C273418w.A0D(this.A01.A01);
        if (c34169GAk.A00 && c34169GAk.A00()) {
            CfL(context);
        }
    }

    @Override // p000X.UAH
    public void CfL(Context context) throws JSONException, NumberFormatException {
        C24750yX.A0G(context, 0);
        String str = this.A03;
        String str2 = this.A02.A05;
        G56 g56 = this.A01;
        C4MP c4mp = (C4MP) C273418w.A0D(g56.A03);
        C273418w.A0G(g56.A06);
        AbstractC272018e.A0F(c4mp);
        try {
            C47645Mlo c47645Mlo = new C47645Mlo((Ft6) AbstractC93744aC.A0a(101265));
            AbstractC272018e.A0D();
            C77173i9 c77173i9A00 = C41644Jl0.A00(str);
            NMA nma = new NMA(c47645Mlo, null, c77173i9A00, "LCF");
            nma.A05(c77173i9A00);
            AbstractC47004MaQ.A00(nma, 86, -2);
            if (str2 != null) {
                try {
                    if (AnonymousClass001.A1Q(C0C4.A04(str2), "fbrpc")) {
                        ((C48331MzR) C273418w.A0D(g56.A02)).A00(nma);
                    }
                } catch (Exception unused) {
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C48331MzR c48331MzR = (C48331MzR) C273418w.A0D(g56.A00);
            nma.A06("ALv1.1");
            if (nma.A03 != null && nma.A00 != null) {
                String strA00 = C55872ea.A00();
                ((C55872ea) c48331MzR.A00.get()).A0D(str2);
                nma.A06("ALv1.2");
                NMA.A00(nma, str2, "direct_install_ais", str2, "url", strA00);
                ((NFQ) c48331MzR.A01.get()).A01(nma, C1BN.A01(), Long.valueOf(AnonymousClass001.A06()));
            }
            ECH.A0K(g56.A05).A0M(context, AbstractC93734aB.A0F(str2), this.A00, "DirectInstallBloksActionsMsg.openApplication");
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.UAH
    public void D9e(String str) {
    }
}
