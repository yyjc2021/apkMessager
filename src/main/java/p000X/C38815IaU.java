package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.cowatch.gen.CowatchAutoplayModel;
import com.facebook.rsys.cowatch.gen.CowatchAutoplaySimpleModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;

/* renamed from: X.IaU */
/* loaded from: classes8.dex */
public final class C38815IaU extends C8r3 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C42589KDj A08;

    public static final void A00(C38815IaU c38815IaU, String str) {
        CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel;
        CowatchAutoplayModel cowatchAutoplayModel = (CowatchAutoplayModel) AbstractC186988qx.A04(CowatchAutoplayModel.CONVERTER, AbstractC165637oT.A0k(c38815IaU.A07));
        CowatchPlayerApi cowatchPlayerApi = (CowatchPlayerApi) C273318u.A05(c38815IaU.A00, 66760);
        if (cowatchPlayerApi != null) {
            cowatchPlayerApi.updatePlaybackState(2, 0L);
        }
        C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(c38815IaU.A03);
        String str2 = (cowatchAutoplayModel == null || (cowatchAutoplaySimpleModel = cowatchAutoplayModel.autoplay) == null) ? null : cowatchAutoplaySimpleModel.mediaId;
        FbUserSession fbUserSession = C19p.A07;
        C118295hQ.A01(C273418w.A04(c118295hQ.A03), c118295hQ, "autoplay_success", str, null, str2);
        ((JYB) C273418w.A0D(c38815IaU.A04)).A00();
    }

    @Override // p000X.C8r3
    public void A0W() {
        ((C40561pr) C273418w.A0D(this.A07)).A02(this.A08);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C40561pr c40561pr = (C40561pr) C273418w.A0D(this.A07);
        C42589KDj c42589KDj = this.A08;
        c40561pr.A03(c42589KDj, C18170lm.A00);
        c42589KDj.CFc(AbstractC165637oT.A0k(this.A07));
    }

    public void A0b() {
        if (((JYG) C273418w.A0D(this.A02)).A07) {
            for (InterfaceC44304KuP interfaceC44304KuP : ((JYG) C273418w.A0D(this.A02)).A06) {
                if (interfaceC44304KuP instanceof C38808IaN) {
                    C38808IaN c38808IaN = (C38808IaN) interfaceC44304KuP;
                    if (c38808IaN.f2258$t == 0) {
                        ((C38816IaV) c38808IaN.A00).A0b();
                    }
                }
            }
        }
    }
}
