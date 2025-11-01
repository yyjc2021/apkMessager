package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.IbA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38848IbA extends KI8 {
    public MigColorScheme A00;

    public C38848IbA() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC22290AjA
    public int AYB(Context context) {
        return 0;
    }

    @Override // p000X.InterfaceC22290AjA
    public int Ab8(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A0K);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int AiL(Context context) {
        return this.A00.AwF();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int Ale(Context context) {
        return this.A00.BCT();
    }

    @Override // p000X.InterfaceC22207Ahi
    public int B8m(Context context) {
        return this.A00.AeB();
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8n(Context context, Integer num, boolean z) {
        AbstractC93754aD.A1K(context, num);
        return AbstractC22353AkE.A03(context, num == C0RG.A01 ? z ? EnumC41571rt.A02 : EnumC41571rt.A0K : EnumC41571rt.A0I);
    }

    @Override // p000X.InterfaceC22208Ahj
    public int B8p(Context context, FbUserSession fbUserSession, Integer num, boolean z) {
        C18P.A1J(context, num);
        return AbstractC22353AkE.A03(context, (num == C0RG.A01 && z) ? EnumC41571rt.A01 : EnumC41571rt.A1X);
    }

    @Override // p000X.InterfaceC22207Ahi
    public int BCm(Context context) {
        return this.A00.BCk();
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK4(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22353AkE.A03(context, EnumC41571rt.A2S);
    }

    @Override // p000X.InterfaceC22290AjA
    public int BK9(Context context) {
        C24750yX.A0G(context, 0);
        return C41601rw.A02.A02(context);
    }
}
