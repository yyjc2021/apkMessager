package p000X;

import android.content.Context;
import android.util.Base64;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.6Vx */
/* loaded from: classes4.dex */
public final class C135276Vx implements HRJ {
    public static final String A08 = EnumC54942ce.A08.toString();
    public final Context A00;
    public final C1Ae A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C135286Vy A05;
    public final C6W0 A06;
    public final C273418w A07;

    public C135276Vx(C1Ae c1Ae) {
        this.A01 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A05 = (C135286Vy) AbstractC272018e.A09(interfaceC76673fl, 83189);
        this.A02 = C273518x.A00(65727);
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A00 = context;
        this.A07 = C273318u.A03(interfaceC76673fl, 66203);
        this.A03 = C273518x.A00(99626);
        this.A04 = C273318u.A03(interfaceC76673fl, 65552);
        this.A06 = new C6W0(context);
    }

    public static GD9 A00(EnumC113335Tj enumC113335Tj, C135276Vx c135276Vx, EnumC113315Th enumC113315Th) {
        GD9 gd9 = new GD9();
        gd9.A00(A02(c135276Vx));
        gd9.A08 = enumC113315Th;
        gd9.A00 = enumC113335Tj;
        return gd9;
    }

    public static final FRXParams A01(FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, C135276Vx c135276Vx, ThreadKey threadKey, ThreadSummary threadSummary, UserKey userKey, EnumC113315Th enumC113315Th, String str, String str2, String str3, String str4) {
        FLV flv;
        EnumC32448FKq enumC32448FKq;
        if (C24750yX.areEqual(str2, "friend")) {
            flv = FLV.A06;
            enumC32448FKq = EnumC32448FKq.A03;
        } else if (C24750yX.areEqual(str2, "celebrity")) {
            flv = FLV.A02;
            enumC32448FKq = EnumC32448FKq.A02;
        } else {
            flv = FLV.A05;
            enumC32448FKq = EnumC32448FKq.A05;
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        HashSet hashSetA0e = AbstractC93764aE.A0e(ECE.A00(507), hashSetA0x, hashSetA0x);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) enumC32448FKq);
        C2N6.A07(immutableListM411of, "searchDataSourceTypes");
        FRXEvidencePrompt fRXEvidencePrompt = new FRXEvidencePrompt(flv, immutableListM411of, str4, str3, hashSetA0e);
        GD9 gd9A00 = A00(enumC113335Tj, c135276Vx, enumC113315Th);
        gd9A00.A0B = str;
        C2N6.A07(str, "objectId");
        gd9A00.A05 = threadSummary;
        gd9A00.A04 = threadKey;
        gd9A00.A07 = userKey;
        gd9A00.A0G = true;
        gd9A00.A01 = fRXEvidencePrompt;
        gd9A00.A0D = AbstractC158037b7.A01(fbUserSession, enumC113335Tj.serverLocation, enumC113315Th.serverEntryPoint);
        return new FRXParams(gd9A00);
    }

    public static final MigColorScheme A02(C135276Vx c135276Vx) {
        return (MigColorScheme) C273418w.A0D(c135276Vx.A07);
    }

    public static final UserKey A03(C135276Vx c135276Vx, ImmutableList immutableList) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            UserKey userKey = AbstractC93734aB.A0j(c4ggA0e).A05.A0G;
            String str = userKey.f3830id;
            if (str != null && !str.equals(((User) AbstractC93744aC.A0f(c135276Vx.A01, 66265)).A17)) {
                return userKey;
            }
        }
        return null;
    }

    public static final void A04(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, C135276Vx c135276Vx, ThreadKey threadKey, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, Integer num, String str) {
        UserKey userKeyA0a = C18N.A0a(str);
        String strA0T = ThreadKey.A0T(threadKey);
        C24750yX.A0C(strA0T);
        GD9 gd9A00 = A00(enumC113335Tj, c135276Vx, enumC113315Th);
        gd9A00.A0B = strA0T;
        gd9A00.A05 = threadSummary;
        gd9A00.A04 = threadKey;
        gd9A00.A07 = userKeyA0a;
        gd9A00.A01(num);
        FRXParams fRXParams = new FRXParams(gd9A00);
        c135276Vx.A05.A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, str);
        c135276Vx.A06.A03(c0x0, fbUserSession, fRXParams);
    }

    public static final void A05(C0X0 c0x0, EnumC113335Tj enumC113335Tj, C135276Vx c135276Vx, ThreadKey threadKey, String str) {
        GD9 gd9 = new GD9();
        gd9.A00(A02(c135276Vx));
        gd9.A08 = EnumC113315Th.A0M;
        gd9.A00 = enumC113335Tj;
        gd9.A0B = str;
        C2N6.A07(str, "objectId");
        gd9.A04 = threadKey;
        FRXParams fRXParams = new FRXParams(gd9);
        FbUserSession fbUserSession = C19p.A07;
        c135276Vx.A06.A03(c0x0, C273418w.A04(c135276Vx.A04), fRXParams);
    }

    @Override // p000X.HRJ
    public void A5R(InterfaceC36291HMr interfaceC36291HMr) {
        C24750yX.A0G(interfaceC36291HMr, 0);
        C6W0 c6w0 = this.A06;
        FeedbackReportFragment feedbackReportFragment = c6w0.A00;
        if (feedbackReportFragment != null) {
            feedbackReportFragment.A0w.add(interfaceC36291HMr);
        }
        if (c6w0.A00 == null) {
            C18960nH.A0G("FRXFragmentLauncher", "Callback should be added after calling showFRXForXXX().");
        }
    }

    @Override // p000X.HRJ
    public boolean BXM() {
        C6W0 c6w0 = this.A06;
        FeedbackReportFragment feedbackReportFragment = c6w0.A00;
        return (feedbackReportFragment != null && feedbackReportFragment.A0Z) || c6w0.A01;
    }

    @Override // p000X.HRJ
    public void D9m(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str, String str2, String str3) {
        GRW grw;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        C34153G9q c34153G9q = (C34153G9q) C273418w.A0D(this.A03);
        long j = threadKey.A04;
        Map map = c34153G9q.A01;
        synchronized (map) {
            Long lValueOf = Long.valueOf(j);
            WeakReference weakReference = (WeakReference) map.get(lValueOf);
            if (weakReference == null || (grw = (GRW) weakReference.get()) == null) {
                grw = new GRW(fbUserSession, c34153G9q, C18N.A1X(C273418w.A09(c34153G9q.A00), 36317659340157702L) ? (QuickPerformanceLogger) C272118f.A01(16494) : new AnonymousClass053(), j);
                map.put(lValueOf, AbstractC93734aB.A1C(grw));
            }
        }
        synchronized (grw) {
            if (GRW.A02(grw)) {
                grw.A01.markerStart(320997463);
                GRW.A00(grw, C0RG.A00);
            }
        }
        String strA0T = ThreadKey.A0T(threadKey);
        C24750yX.A0C(strA0T);
        UserKey userKeyA0R = ThreadKey.A0R(threadKey);
        GD9 gd9A00 = A00(enumC113335Tj, this, enumC113315Th);
        C2N6.A07(enumC113335Tj, "location");
        gd9A00.A0B = strA0T;
        gd9A00.A05 = threadSummary;
        gd9A00.A04 = threadKey;
        gd9A00.A07 = userKeyA0R;
        gd9A00.A02 = new ProactiveWarningParams(str3, str, str2);
        FRXParams fRXParams = new FRXParams(gd9A00);
        this.A05.A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, userKeyA0R != null ? userKeyA0R.f3830id : null);
        this.A06.A03(c0x0, fbUserSession, fRXParams);
    }

    @Override // p000X.HRJ
    public void D9n(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, EnumC113315Th enumC113315Th, String str) throws JSONException {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(threadKey, c0x0, str);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            jSONObjectA15.put("ad_client_token", str);
        } catch (JSONException unused) {
            C273418w.A06(this.A02).DBI("FRXFragmentLauncher", "Fetch RapidReportingPrompt for report_ad with json error.");
        }
        GD9 gd9A00 = A00(enumC113335Tj, this, enumC113315Th);
        gd9A00.A0B = str;
        gd9A00.A04 = threadKey;
        String strA0Z = AbstractC10760Rg.A0Z("ad_token:", str);
        Charset charset = AnonymousClass062.A05;
        String strEncodeToString = Base64.encodeToString(AbstractC93744aC.A1Z(strA0Z, charset), 0);
        gd9A00.A0B = strEncodeToString;
        C2N6.A07(strEncodeToString, "objectId");
        gd9A00.A01(C0RG.A00);
        gd9A00.A0A = Base64.encodeToString(AbstractC93744aC.A1Z(C24750yX.A03(jSONObjectA15), charset), 0);
        this.A06.A03(c0x0, fbUserSession, new FRXParams(gd9A00));
    }

    @Override // p000X.HRJ
    public void D9o(C0X0 c0x0, ThreadKey threadKey, Long l) {
        String string;
        boolean zA0V = C24750yX.A0V(c0x0, threadKey);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A04);
        UserKey userKeyA0R = ThreadKey.A0R(threadKey);
        GD9 gd9 = new GD9();
        gd9.A00(A02(this));
        gd9.A08 = EnumC113315Th.A0G;
        gd9.A00 = EnumC113335Tj.A0c;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        gd9.A0B = string;
        gd9.A0H = zA0V;
        gd9.A04 = threadKey;
        gd9.A07 = userKeyA0R;
        gd9.A0D = zA0V;
        this.A06.A03(c0x0, fbUserSessionA04, new FRXParams(gd9));
    }

    @Override // p000X.HRJ
    public void D9p(C0X0 c0x0, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, MigColorScheme migColorScheme, UserKey userKey, EnumC113315Th enumC113315Th, String str) {
        String str2 = str;
        GD9 gd9 = new GD9();
        gd9.A00(migColorScheme);
        gd9.A08 = enumC113315Th;
        gd9.A00 = enumC113335Tj;
        gd9.A0B = str;
        gd9.A07 = userKey;
        gd9.A01(C0RG.A0j);
        gd9.A04 = threadKey;
        FRXParams fRXParams = new FRXParams(gd9);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A04);
        C135286Vy c135286Vy = this.A05;
        if (C2L7.A01(str) == null) {
            str2 = null;
        }
        c135286Vy.A06(fbUserSessionA04, enumC113335Tj, threadKey, enumC113315Th, str2);
        this.A06.A03(c0x0, fbUserSessionA04, fRXParams);
    }

    @Override // p000X.HRJ
    public void D9q(C0X0 c0x0, InterfaceC36265HLr interfaceC36265HLr, InterfaceC36290HMq interfaceC36290HMq, ThreadKey threadKey, String str, String str2, String str3) {
        C24750yX.A0G(interfaceC36265HLr, 6);
        C5Rw c5Rw = (C5Rw) AbstractC93744aC.A0f(this.A01, 99300);
        FbUserSession fbUserSession = C19p.A07;
        c5Rw.A02(threadKey).A03(new C35076Gk9(c0x0, C273418w.A04(this.A04), interfaceC36265HLr, interfaceC36290HMq, this, threadKey, str3, str, str2));
    }

    @Override // p000X.HRJ
    public void D9r(C0X0 c0x0, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, UserKey userKey, EnumC113315Th enumC113315Th, String str) {
        C24750yX.A0I(c0x0, str);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A04);
        GD9 gd9A00 = A00(enumC113335Tj, this, enumC113315Th);
        gd9A00.A0B = str;
        gd9A00.A05 = threadSummary;
        gd9A00.A04 = threadSummary.A0i;
        gd9A00.A07 = userKey;
        gd9A00.A0D = AbstractC158037b7.A01(fbUserSessionA04, enumC113335Tj.serverLocation, enumC113315Th.serverEntryPoint);
        this.A06.A03(c0x0, fbUserSessionA04, new FRXParams(gd9A00));
    }

    @Override // p000X.HRJ
    public void D9s(C0X0 c0x0, FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        EnumC113335Tj enumC113335TjA00 = ((C113325Ti) AbstractC93744aC.A0f(this.A01, 67969)).A00(fbUserSession, threadSummary, C0RG.A00);
        if (enumC113335TjA00 != null) {
            this.A06.A03(c0x0, fbUserSession, new FRXParams(C7U7.A00(this.A00, fbUserSession, enumC113335TjA00, threadSummary, enumC113315Th)));
        }
    }

    @Override // p000X.HRJ
    public void D9t(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        String strA15 = AbstractC93734aB.A15(threadKey);
        EnumC113335Tj enumC113335Tj = EnumC113335Tj.A0j;
        UserKey userKeyA0R = ThreadKey.A0R(threadKey);
        GD9 gd9A00 = A00(enumC113335Tj, this, enumC113315Th);
        gd9A00.A0B = strA15;
        C2N6.A07(strA15, "objectId");
        gd9A00.A05 = threadSummary;
        gd9A00.A04 = threadKey;
        gd9A00.A07 = userKeyA0R;
        FRXParams fRXParams = new FRXParams(gd9A00);
        this.A05.A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, userKeyA0R != null ? userKeyA0R.f3830id : null);
        this.A06.A03(c0x0, fbUserSession, fRXParams);
    }

    @Override // p000X.HRJ
    public void D9u(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str) {
        AbstractC93764aE.A13(fbUserSession, str, threadKey);
        C24750yX.A0G(c0x0, 4);
        A04(c0x0, fbUserSession, EnumC113335Tj.A0O, this, threadKey, threadSummary, EnumC113315Th.A0M, C0RG.A00, str);
    }

    @Override // p000X.HRJ
    public void D9v(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th, String str) {
        AbstractC93764aE.A13(fbUserSession, str, enumC113315Th);
        C24750yX.A0G(c0x0, 5);
        Integer num = C0RG.A01;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        A04(c0x0, fbUserSession, enumC113335Tj, this, threadKey, threadSummary, enumC113315Th, num, str);
    }

    @Override // p000X.HRJ
    public void D9w(C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str) {
        AbstractC93764aE.A13(fbUserSession, str, threadKey);
        C24750yX.A0G(c0x0, 4);
        A04(c0x0, fbUserSession, EnumC113335Tj.A0Y, this, threadKey, threadSummary, EnumC113315Th.A0M, C0RG.A00, str);
    }

    @Override // p000X.HRJ
    public void D9x(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, String str) {
        C24750yX.A0I(fbUserSession, str);
        C24750yX.A0G(c0x0, 4);
        MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
        if (marketplaceThreadData == null) {
            throw AnonymousClass001.A0O();
        }
        String str2 = marketplaceThreadData.A05;
        if (str2 == null) {
            C18960nH.A0G("FRXFragmentLauncher", "forSaleItemID is null when launching FRX");
            return;
        }
        EnumC113315Th enumC113315Th = EnumC113315Th.A0E;
        Integer num = C0RG.A0C;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        A04(c0x0, fbUserSession, enumC113335Tj, this, threadKey, threadSummary, enumC113315Th, num, str);
        if (enumC113335Tj == EnumC113335Tj.A0P) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str2, "for_sale_item_id");
            C06T.A00(c06tA0Q, "MARK_AS_SOLD", "action");
            C06T.A00(c06tA0Q, "MESSENGER_BANNER", "surface_new");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "MESSENGER_THREAD_VIEW", "referral_surface");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C7HW.class, "MarketplaceC2CTransactionSurveyImpressionMutation", null, "input", "fbandroid", 705379096, 384, 2217360954L, 2217360954L, false, true));
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA02, 876431843082365L);
            c1obA02.A04(c99824lLA02);
        }
        if (enumC113335Tj == EnumC113335Tj.A0Q) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(C24750yX.A07(str));
            EZI ezi = new EZI(5);
            ezi.A0A("for_sale_item_id", str2);
            ezi.A0A("action", "MARK_AS_SOLD");
            ezi.A0A("surface", "MESSENGER_BANNER");
            ezi.A0A("referral_surface", "MESSENGER_THREAD_VIEW");
            ezi.A0B("candidate_buyer_ids", arrayListA0v);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C7HU.class, "MarketplaceC2CTransactionSelectBuyerImpressionMutation", null, "input", "fbandroid", 669707484, 384, 1084262572L, 1084262572L, false, true));
            C1OB c1obA022 = C1O9.A02(fbUserSession);
            AbstractC93734aB.A1N(c99824lLA022, 876431843082365L);
            c1obA022.A04(c99824lLA022);
        }
    }

    @Override // p000X.HRJ
    public void D9y(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadKey threadKey, String str) {
        C24750yX.A0G(str, 3);
        LiveData liveDataAU7 = ((E9N) C272118f.A01(65894)).AU7(threadKey);
        liveDataAU7.observeForever(new C34565Gbc(c0x0, liveDataAU7, fbUserSession, enumC113335Tj, this, threadKey, str));
    }

    @Override // p000X.HRJ
    public void D9z(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary) {
        C24750yX.A0I(fbUserSession, c0x0);
        DA0(c0x0, fbUserSession, enumC113335Tj, threadSummary, EnumC113315Th.A0M);
    }

    @Override // p000X.HRJ
    public void DA0(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        C24750yX.A0I(fbUserSession, c0x0);
        DA1(c0x0, fbUserSession, enumC113335Tj, null, threadSummary, enumC113315Th);
    }

    @Override // p000X.HRJ
    public void DA1(C0X0 c0x0, FbUserSession fbUserSession, EnumC113335Tj enumC113335Tj, Message message, ThreadSummary threadSummary, EnumC113315Th enumC113315Th) {
        if (threadSummary == null) {
            C18960nH.A0G("FRXFragmentLauncher", "ThreadSummary is null when launching FRX");
            return;
        }
        ThreadKey threadKey = threadSummary.A0i;
        ThreadKey threadKeyA0A = threadKey;
        if (threadKey.A14()) {
            threadKeyA0A = ThreadKey.A0A(threadKey.A04);
        }
        C24750yX.A0F(threadKeyA0A);
        String strA0T = ThreadKey.A0T(threadKeyA0A);
        C24750yX.A0C(strA0T);
        UserKey userKeyA0R = ThreadKey.A0R(threadKeyA0A);
        GD9 gd9A00 = A00(enumC113335Tj, this, enumC113315Th);
        gd9A00.A0B = strA0T;
        gd9A00.A05 = threadSummary;
        gd9A00.A04 = threadKeyA0A;
        gd9A00.A07 = userKeyA0R;
        gd9A00.A03 = message;
        FRXParams fRXParams = new FRXParams(gd9A00);
        this.A05.A06(fbUserSession, enumC113335Tj, threadKey, enumC113315Th, userKeyA0R != null ? userKeyA0R.f3830id : null);
        this.A06.A03(c0x0, fbUserSession, fRXParams);
    }
}
