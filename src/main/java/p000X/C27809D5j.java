package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.D5j */
/* loaded from: classes6.dex */
public final class C27809D5j {
    public Context A00;
    public C0X0 A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C21D A07;
    public D5Q A08;

    public static final void A00(FbUserSession fbUserSession, C27809D5j c27809D5j, String str, String str2, int i) throws NumberFormatException {
        C24750yX.A0I(fbUserSession, str);
        if (str2 != null && C18N.A1X(AbstractC165617oR.A0Q(c27809D5j.A04), 72342500693648205L)) {
            c27809D5j.A06(fbUserSession, str, str2);
            return;
        }
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLoggerA0m.markerStart(89340499, iA03, "surface", AbstractC26407Ccy.A00(i));
        C273418w.A0G(c27809D5j.A02);
        DAB.A01(fbUserSession, new C28275DSv(quickPerformanceLoggerA0m, iA03, i, 0), i, Long.parseLong(str));
    }

    public static final void A01(FbUserSession fbUserSession, C27809D5j c27809D5j, String str, String str2, int i) throws NumberFormatException {
        boolean zA0V = C24750yX.A0V(fbUserSession, str);
        if (C18N.A1X(AbstractC165617oR.A0Q(c27809D5j.A04), 72342500693648205L)) {
            c27809D5j.A08(str, str2, null, null, null);
            return;
        }
        QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
        int iA03 = AbstractC08010Dg.A01.A03();
        quickPerformanceLoggerA0m.markerStart(89336617, iA03, "surface", AbstractC26407Ccy.A00(i));
        C273418w.A0G(c27809D5j.A02);
        DAB.A03(fbUserSession, new C28275DSv(quickPerformanceLoggerA0m, iA03, i, zA0V ? 1 : 0), i, Long.parseLong(str));
    }

    public final void A02(EnumC131656Hr enumC131656Hr, FbUserSession fbUserSession, String str) {
        AbstractC93764aE.A13(str, enumC131656Hr, fbUserSession);
        UserKey userKeyA0a = C18N.A0a(str);
        C27783D3z c27783D3z = C27783D3z.A00;
        Context context = this.A00;
        C24750yX.A0F(userKeyA0a);
        c27783D3z.A00(context, fbUserSession, userKeyA0a, C29979E3u.A00(enumC131656Hr, fbUserSession, this, userKeyA0a, 30));
    }

    public final void A03(FbUserSession fbUserSession, C22614AoY c22614AoY, MigColorScheme migColorScheme, String str, Function0 function0) {
        C24750yX.A0G(fbUserSession, 0);
        C28212DQk c28212DQk = new C28212DQk(fbUserSession, this, c22614AoY, str, function0);
        C0X0 c0x0 = this.A01;
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
        c32799FcAA00.A04 = migColorScheme;
        D5Q d5qA00 = D5Q.A00(c32799FcAA00, c28212DQk, AbstractC93734aB.A0y(new DQZ(EnumC34131dQ.A3j, C18N.A0t(this.A00, 2132030351), 60)));
        this.A08 = d5qA00;
        d5qA00.A03();
        c0x0.A0s();
        D5Q d5q = this.A08;
        if (d5q != null) {
            d5q.A02();
        }
    }

    public final void A04(FbUserSession fbUserSession, InterfaceC88804Cb interfaceC88804Cb, String str) {
        AbstractC93764aE.A13(fbUserSession, str, interfaceC88804Cb);
        UserKey userKeyA0a = C18N.A0a(str);
        C27783D3z c27783D3z = C27783D3z.A00;
        Context context = this.A00;
        C24750yX.A0F(userKeyA0a);
        c27783D3z.A00(context, fbUserSession, userKeyA0a, new C22549AnT(5, fbUserSession, interfaceC88804Cb, this));
    }

    public final void A05(FbUserSession fbUserSession, String str) {
        C24750yX.A0I(str, fbUserSession);
        UserKey userKeyA0a = C18N.A0a(str);
        C27783D3z c27783D3z = C27783D3z.A00;
        Context context = this.A00;
        C24750yX.A0F(userKeyA0a);
        c27783D3z.A00(context, fbUserSession, userKeyA0a, E3Z.A00(this, 3));
    }

    public final void A06(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(str2, 2);
        ((C477828k) C1C7.A02(null, fbUserSession, 82499)).A05(this.A00, str, str2, null, null);
    }

    public final void A07(FbUserSession fbUserSession, String str, String str2, Function0 function0, Function0 function02) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "people_you_may_know_id");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, "people_you_may_know_location");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        SettableFuture settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(BCH.class, "MsgrPeopleYouMayKnowBlacklistCoreMutation", null, "input", "fbandroid", -792942076, 384, 3844547545L, 3844547545L, false, zA0Q));
        C273418w.A0J(this.A03, new C28533DcN(function02, function0, 9), settableFutureA0h);
    }

    public final void A08(String str, String str2, String str3, Function0 function0, Function0 function02) {
        C24750yX.A0I(str, str2);
        C21D c21d = this.A07;
        Context context = this.A00;
        List listA07 = C24750yX.A07(str);
        C24750yX.A0G(context, 0);
        ((C477828k) AbstractC29061Hl.A06(c21d.A09, 82499)).A08(str2, str3, null, null, listA07, function0, function02);
    }
}
