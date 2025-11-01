package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.ads.inthreadwarning.plugins.reinstatedbanner.InThreadWarningReinstatedBanner;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.model.threads.ads.AdContextData;
import com.facebook.messaging.notify.plugins.mute.activitybanner.ThreadMutedActivityBanner;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.List;

/* renamed from: X.GaJ */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34486GaJ implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1789$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ViewOnClickListenerC34486GaJ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1789$t = i;
        this.A04 = obj5;
        this.A01 = obj3;
        this.A00 = obj;
        this.A03 = obj4;
        this.A02 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        ThreadKey threadKey;
        UserKey userKey;
        User userA00;
        switch (this.f1789$t) {
            case 0:
                iA05 = C0DX.A05(-182127986);
                InThreadWarningReinstatedBanner inThreadWarningReinstatedBanner = (InThreadWarningReinstatedBanner) this.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                AdContextData adContextData = (AdContextData) this.A00;
                ThreadKey threadKey2 = (ThreadKey) this.A02;
                String str = adContextData.A03;
                if (str != null) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "ad_id");
                    C06T.A00(c06tA0Q, C18O.A0g(threadKey2), "thread_id");
                    GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, "NO_WARNING", AbstractC93724aA.A00(1706));
                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "queryParams");
                    C273418w.A0J(inThreadWarningReinstatedBanner.A02, new EGA(3, threadKey2, inThreadWarningReinstatedBanner, fbUserSession), C1O9.A02(fbUserSession).A06(AbstractC62142rk.A00(graphQlQueryParamSetA0E, new C84803wu(C30929EeI.class, AbstractC93724aA.A00(677), null, null, "fbandroid", 1568626398, 0, 2904154739L, 2904154739L, false, true))));
                }
                ((LC1) this.A03).A00();
                i = -1361998994;
                break;
            case 1:
                iA05 = C0DX.A05(-143110383);
                ThreadSummary threadSummary = (ThreadSummary) this.A04;
                if (threadSummary != null) {
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    Context context = (Context) this.A00;
                    ThreadKey threadKey3 = (ThreadKey) this.A03;
                    C0X0 c0x0 = (C0X0) this.A02;
                    C34118G7t c34118G7t = (C34118G7t) AbstractC272018e.A05(100021);
                    c34118G7t.A00(context, c0x0);
                    c34118G7t.A00 = new C35140GlF(context, c0x0, fbUserSession2, threadKey3, threadSummary);
                }
                i = -1103890526;
                break;
            case 2:
                iA05 = C0DX.A05(871884933);
                ThreadSummary threadSummary2 = (ThreadSummary) this.A03;
                C273418w.A0G((C273418w) this.A00);
                InterfaceC30126E9m interfaceC30126E9m = (InterfaceC30126E9m) this.A02;
                if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                    GSY.A04(threadKey, ThreadKey.A0u(threadKey) ? "sms_thread_settings" : "thread_settings", AbstractC93724aA.A00(162));
                    interfaceC30126E9m.CZX(102);
                }
                i = -1946645478;
                break;
            case 3:
                C41681s6 c41681s6 = (C41681s6) this.A02;
                MigColorScheme migColorScheme = (MigColorScheme) this.A03;
                Object obj = this.A04;
                AbstractC272018e.A05(68401);
                CharSequence[] charSequenceArr = new CharSequence[2];
                boolean zA1Z = AbstractC22358AkJ.A1Z(C0RG.A00.intValue());
                Context context2 = c41681s6.A0C;
                charSequenceArr[zA1Z ? 1 : 0] = context2.getString(2132018705);
                charSequenceArr[AbstractC22358AkJ.A1Z(C0RG.A01.intValue()) ? 1 : 0] = context2.getString(2132021472);
                C24750yX.A0I(context2, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context2, migColorScheme);
                c23061AwO.A0M(2132025094);
                c23061AwO.A0N(GUS.A00(obj, 32), charSequenceArr);
                c23061AwO.A03();
                return;
            case 4:
                iA05 = C0DX.A05(22991043);
                C1722782t c1722782t = (C1722782t) this.A04;
                c1722782t.dismiss();
                C207949tw c207949tw = c1722782t.A01;
                if (c207949tw == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A0B(1461089580, iA05);
                    throw illegalStateExceptionA0O;
                }
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                C207949tw.A00(FOV.A01, c207949tw);
                ((C34424GQq) C273418w.A0D(c1722782t.A02)).A07((C0X0) this.A01, fbUserSession3, (ThreadSummary) this.A03, FNA.A0T, (User) this.A02);
                i = -2106766869;
                break;
            case 5:
                iA05 = C0DX.A05(2011680469);
                C24750yX.A0F(view);
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                ThreadSummary threadSummary3 = (ThreadSummary) this.A03;
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A02;
                C0X0 c0x02 = (C0X0) this.A01;
                if (AbstractC44921yC.A00(view).Baj() && (userKey = (UserKey) interfaceC12750aj.get()) != null && (userA00 = GF1.A00(threadSummary3, (C48332Ba) AbstractC29061Hl.A06(fbUserSession4, 65744), userKey)) != null) {
                    ((C34424GQq) AbstractC272018e.A07(AbstractC93734aB.A0B(view), 99573)).A06(c0x02, fbUserSession4, threadSummary3, FNA.A0c, null, userA00, false);
                }
                i = -1428168017;
                break;
            case 6:
                iA05 = C0DX.A05(221001839);
                ThreadMutedActivityBanner threadMutedActivityBanner = (ThreadMutedActivityBanner) this.A04;
                G3J g3j = (G3J) C273418w.A0D(threadMutedActivityBanner.A06);
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                ThreadKey threadKey4 = (ThreadKey) this.A02;
                if (C18N.A1X(C273418w.A09(g3j.A03), 36318307879696090L)) {
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(g3j.A02), "messenger_notification_banner_events");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("surface", "thread");
                        c62112rgA0A.A7f("mute_type", "thread_mute");
                        c62112rgA0A.A7f("action", "click");
                        c62112rgA0A.A7f("thread_id", threadKey4.A0z());
                        c62112rgA0A.A5q(AbstractC77253iK.A00(threadKey4), "thread_type");
                        c62112rgA0A.Beo();
                    }
                }
                ((LC1) this.A03).A00();
                C60P c60p = (C60P) this.A01;
                ((C40201pD) C273418w.A0D(threadMutedActivityBanner.A05)).A00("click", "android_button", "MuteThreadWarningNotification");
                ThreadSummary threadSummary4 = c60p.A02;
                ((C4HN) C273418w.A0D(threadMutedActivityBanner.A0A)).DGi(fbUserSession5, threadSummary4 != null ? threadSummary4.A0c : null, threadKey4, FL9.A06, null, null);
                i = -299263728;
                break;
            default:
                iA05 = C0DX.A05(1268733270);
                AbstractC33401Fp1.A00((FbUserSession) this.A04, (C41681s6) this.A02, (C6Y4) this.A01, (MigColorScheme) this.A03, (List) this.A00);
                i = 1066941374;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
