package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.plugins.core.threadsettingsactionbutton.facebookprofile.ThreadSettingsFacebookProfileActionButton;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.GaQ */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34492GaQ implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1793$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public ViewOnClickListenerC34492GaQ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f1793$t = i;
        this.A06 = obj6;
        this.A00 = obj;
        this.A01 = obj3;
        this.A04 = obj4;
        this.A05 = obj5;
        this.A02 = obj2;
        this.A03 = obj7;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x021b  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f1793$t) {
            case 0:
                iA05 = C0DX.A05(-1577519496);
                ThreadSettingsFacebookProfileActionButton threadSettingsFacebookProfileActionButton = (ThreadSettingsFacebookProfileActionButton) this.A06;
                C5TV c5tv = threadSettingsFacebookProfileActionButton.A06;
                if (c5tv.A0P() && C18N.A1X(AbstractC165617oR.A0Q(threadSettingsFacebookProfileActionButton.A04), 72343308147566409L)) {
                    c5tv.A05();
                }
                HRZ hrz = (HRZ) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                hrz.BhK(fbUserSession, FND.A2u);
                User user = (User) this.A04;
                if (user == null) {
                    i = -636316804;
                    break;
                } else {
                    if (ThreadSettingsFacebookProfileActionButton.A08) {
                        threadSettingsFacebookProfileActionButton.A05.A03(EnumC81693qi.A1Q, C2KN.A0X, C2KO.A1E, C2KS.A06, C2KL.SINGLE_CLICK, AbstractC22358AkJ.A0B(user), false);
                    }
                    C273418w.A0G(threadSettingsFacebookProfileActionButton.A02);
                    if (!C5UL.A00(fbUserSession, user.A0n)) {
                        if (C18N.A1X(C1CO.A08(), 36325123994310786L)) {
                            ((C134926Uo) C272118f.A01(68487)).A01(EnumC131656Hr.A0r.toString());
                        }
                        ImmutableMap immutableMap = RegularImmutableMap.A03;
                        ThreadKey threadKey = (ThreadKey) this.A05;
                        ((C8VI) C273418w.A0D(threadSettingsFacebookProfileActionButton.A01)).A03((Context) this.A00, (C0X0) this.A03, threadSettingsFacebookProfileActionButton.A00, threadKey, user, ECG.A0g(threadKey, immutableMap, "thread_setting_view_profile", "button"));
                        i = 1962393065;
                        break;
                    }
                }
                break;
            case 1:
                iA05 = C0DX.A05(-217156979);
                G4o g4o = ((C34396GPh) this.A06).A00;
                if (g4o != null) {
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("primary_button_clicked", "true");
                    G4o.A00(g4o, mapA0w, C36190HIm.A00);
                    Context context = (Context) this.A00;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                    ThreadKey threadKey2 = (ThreadKey) this.A04;
                    ThreadSummary threadSummary = (ThreadSummary) this.A05;
                    C0X0 c0x0 = (C0X0) this.A02;
                    C51012Nm c51012Nm = (C51012Nm) this.A03;
                    C21j c21j = c51012Nm != null ? c51012Nm.A04 : null;
                    String strA0n = AbstractC93744aC.A0n(threadKey2);
                    String strA00 = C34396GPh.A00(fbUserSession2, threadSummary);
                    if (strA00 != null) {
                        String str = c21j == C21j.A0N ? "COMMON_COUNTRY_SCAMS" : "COMMON_ONLINE_SCAMS";
                        C44827L7j c44827L7jA06 = AbstractC76803hP.A06();
                        N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.bloks.mwb.scams.marketplace.ixt.interstitial");
                        n3iA0D.A02("other_user_id", strA00);
                        n3iA0D.A02("thread_id", strA0n);
                        n3iA0D.A02("intervention_scenario", str);
                        c44827L7jA06.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3iA0D.A00(), 75, 75);
                    }
                    i = -845834314;
                    break;
                } else {
                    C24750yX.A0O("safetyInterventionInteractionLogger");
                    throw C0RU.createAndThrow();
                }
            case 2:
                iA05 = C0DX.A05(-1335760450);
                C32822Fcp c32822Fcp = (C32822Fcp) this.A06;
                C34373GKj c34373GKj = (C34373GKj) C273418w.A0D(c32822Fcp.A05);
                ThreadSummary threadSummary2 = (ThreadSummary) this.A05;
                List list = (List) this.A01;
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(C18N.A0Z(it).A0n.f3830id);
                }
                c34373GKj.A01(threadSummary2, arrayListA1R);
                ((C26184CWs) C273418w.A0D(c32822Fcp.A08)).A00((Context) this.A02, (FbUserSession) this.A04, threadSummary2, "Block warning card dismissed");
                AbstractC22352AkD.A1R(this.A03);
                ((GLQ) this.A00).A04();
                GLQ.A01(threadSummary2);
                i = -971421065;
                break;
            default:
                iA05 = C0DX.A05(103991140);
                ReqContext reqContextA04 = C03H.A04("GroupThreadRestrictWarningCardModelGenerator", 0);
                C32762Fb8 c32762Fb8 = (C32762Fb8) this.A06;
                FbUserSession fbUserSession3 = (FbUserSession) this.A03;
                ThreadSummary threadSummary3 = (ThreadSummary) this.A05;
                FOX fox = (FOX) this.A02;
                List list2 = (List) this.A04;
                Context context2 = (Context) this.A00;
                Function0 function0 = (Function0) this.A01;
                try {
                    GSk.A03(fox, fbUserSession3, AbstractC22352AkD.A0b(threadSummary3), (GSk) C273418w.A0D(c32762Fb8.A01));
                    C34374GKk c34374GKk = (C34374GKk) C273418w.A0D(c32762Fb8.A02);
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(list2);
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R2.add(C18N.A0Z(it2).A0n.f3830id);
                    }
                    c34374GKk.A01(threadSummary3, arrayListA1R2);
                    ((C26184CWs) C273418w.A0D(c32762Fb8.A04)).A00(context2, fbUserSession3, threadSummary3, "Restrict warning card dismissed");
                    function0.invoke();
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = -1077201781;
                    break;
                } finally {
                }
        }
        C0DX.A0B(i, iA05);
    }
}
