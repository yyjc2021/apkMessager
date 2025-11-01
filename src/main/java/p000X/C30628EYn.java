package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EYn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30628EYn extends N1H {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C2NJ A03;
    public final /* synthetic */ GPd A04;
    public final /* synthetic */ InterfaceC36337HOm A05;
    public final /* synthetic */ GS6 A06;
    public final /* synthetic */ ThreadSummary A07;

    public C30628EYn(Context context, C0X0 c0x0, FbUserSession fbUserSession, C2NJ c2nj, GPd gPd, InterfaceC36337HOm interfaceC36337HOm, GS6 gs6, ThreadSummary threadSummary) {
        this.A06 = gs6;
        this.A02 = fbUserSession;
        this.A07 = threadSummary;
        this.A00 = context;
        this.A01 = c0x0;
        this.A04 = gPd;
        this.A03 = c2nj;
        this.A05 = interfaceC36337HOm;
    }

    @Override // p000X.N1H
    public void A01(OperationResult operationResult) {
        GS6 gs6 = this.A06;
        C1OF c1of = (C1OF) C273418w.A0D(gs6.A08);
        FbUserSession fbUserSession = this.A02;
        ThreadSummary threadSummary = this.A07;
        c1of.A0B(fbUserSession, ImmutableList.m411of((Object) threadSummary.A0i), "MuteOrLeaveChannelDialogUtils");
        Context context = this.A00;
        EEN een = (EEN) C273418w.A0D(gs6.A06);
        Context contextA08 = AbstractC22353AkE.A08(context);
        Object obj = threadSummary.A1s;
        if (obj == null) {
            obj = 2132019858;
        }
        een.A01(contextA08, new C152387Av(C18O.A0f(context, obj, 2132024647)));
        GPd gPd = this.A04;
        this.A03.A0F(threadSummary);
        GPd.A00(gPd, threadSummary, C0RG.A0C);
        InterfaceC36337HOm interfaceC36337HOm = this.A05;
        if (interfaceC36337HOm != null) {
            interfaceC36337HOm.CBc();
        }
    }

    @Override // p000X.N1H
    public void A02(ServiceException serviceException) throws Resources.NotFoundException {
        InterfaceC36337HOm interfaceC36337HOm = this.A05;
        if (interfaceC36337HOm != null) {
            interfaceC36337HOm.CBa();
        }
        GPd.A00(this.A04, this.A07, C0RG.A01);
        Context context = this.A00;
        GRP.A00(context);
        context.getResources().getString(2132026101);
    }
}
