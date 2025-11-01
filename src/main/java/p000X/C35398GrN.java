package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.GrN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35398GrN implements HR5 {
    public Context A00;
    public FbUserSession A01;
    public C51S A02;
    public C33320Fna A03;

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKi(PlatformSearchUserData platformSearchUserData, Object obj) {
        C32673FVi c32673FVi = (C32673FVi) obj;
        C24750yX.A0G(platformSearchUserData, 0);
        C35409GrZ c35409GrZ = new C35409GrZ(this.A01, this.A00);
        C1CP c1cpA0g = AbstractC22352AkD.A0g();
        c1cpA0g.A04(platformSearchUserData.A05);
        c1cpA0g.A0P = C1CR.A08;
        c1cpA0g.A0S = ((PlatformSearchData) platformSearchUserData).A01;
        c1cpA0g.A0h = ((PlatformSearchData) platformSearchUserData).A02;
        c1cpA0g.A1O = platformSearchUserData.A06;
        User userA11 = ECF.A11(c1cpA0g);
        InterfaceC36423HSd interfaceC36423HSd = c32673FVi != null ? c32673FVi.A00 : null;
        ListenableFuture listenableFutureDKw = c35409GrZ.DKw(userA11);
        if (listenableFutureDKw != null) {
            return C2AA.A02(new C30351EJj(interfaceC36423HSd, userA11, 8), listenableFutureDKw, ECI.A18());
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKk(ThreadSummary threadSummary, Object obj) {
        C51b c51b;
        C32673FVi c32673FVi = (C32673FVi) obj;
        C24750yX.A0G(threadSummary, 0);
        DataSourceIdentifier dataSourceIdentifier = null;
        InterfaceC36423HSd interfaceC36423HSd = c32673FVi != null ? c32673FVi.A00 : null;
        FOT fotA00 = AbstractC33352Fo7.A00(interfaceC36423HSd);
        String str = EG7.A00(interfaceC36423HSd).loggingName;
        double d = threadSummary.A00;
        Double dValueOf = Double.valueOf(d);
        if (interfaceC36423HSd == null) {
            interfaceC36423HSd = EL0.A11;
        }
        if (c32673FVi != null) {
            c51b = c32673FVi.A01.A08;
            C24750yX.A0B(c51b);
            dataSourceIdentifier = c32673FVi.A01.A07;
            C24750yX.A0B(dataSourceIdentifier);
        } else {
            c51b = C51b.A0T;
        }
        EnumC38231l6 enumC38231l6 = EnumC38231l6.A04;
        GsO gsO = new GsO();
        gsO.A02 = threadSummary;
        gsO.A01 = fotA00;
        gsO.A06 = null;
        gsO.A07 = str;
        if (dValueOf == null) {
            d = 0.0d;
        }
        gsO.A00 = d;
        gsO.A05 = interfaceC36423HSd;
        gsO.A04 = c51b;
        gsO.A03 = dataSourceIdentifier;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C1FJ(gsO);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKl(G3O g3o, Object obj) {
        return C1FJ.A01;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKm(C31757Es4 c31757Es4, Object obj) {
        return C1FJ.A01;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKq(MessageSearchMessageModel messageSearchMessageModel, Object obj) {
        return C1FJ.A01;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKs(MessageSearchThreadModel messageSearchThreadModel, Object obj) {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKx(User user, Object obj) {
        C32673FVi c32673FVi = (C32673FVi) obj;
        C24750yX.A0G(user, 0);
        InterfaceC36423HSd interfaceC36423HSd = c32673FVi != null ? c32673FVi.A00 : null;
        C51S c51s = this.A02;
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        return C2AA.A02(new EKH(3, interfaceC36423HSd, user, c32673FVi), c51s.A06(userKey), ECI.A18());
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DL7(C32731FaG c32731FaG) {
        return C1FJ.A01;
    }
}
