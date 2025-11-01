package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;

/* renamed from: X.GdW */
/* loaded from: classes7.dex */
public final class C34678GdW implements CallerContextable {
    public static final String __redex_internal_original_name = "GroupThreadActionHandler";
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C113355Tl A09;
    public C32860FdX A0A;

    public static void A00(BaseBundle baseBundle, String str, String str2, String str3, String str4) {
        baseBundle.putString(AbstractC44809L6o.A00(47), str);
        baseBundle.putString("loading_text", str2);
        baseBundle.putString("operation_type", str3);
        baseBundle.putString("middle_option_button_text", str4);
    }

    public static void A01(Bundle bundle, Parcelable parcelable, Parcelable parcelable2, String str, String str2) {
        bundle.putParcelable("thread_summary", parcelable);
        bundle.putParcelable("user_key", parcelable2);
        bundle.putString("title_text", str);
        bundle.putString("body_text", str2);
    }

    public final void A02(C0X0 c0x0, FbUserSession fbUserSession, HQ1 hq1, ThreadSummary threadSummary, HO2 ho2) throws Resources.NotFoundException {
        C18O.A1K(fbUserSession, 0, c0x0);
        A03(c0x0, fbUserSession, hq1, threadSummary, ho2, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x017d A[PHI: r1
      0x017d: PHI (r1v16 com.facebook.messaging.model.threads.MarketplaceThreadUserData) = 
      (r1v15 com.facebook.messaging.model.threads.MarketplaceThreadUserData)
      (r1v14 com.facebook.messaging.model.threads.MarketplaceThreadUserData)
     binds: [B:165:0x01e2, B:149:0x017b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0252  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(C0X0 c0x0, FbUserSession fbUserSession, HQ1 hq1, ThreadSummary threadSummary, HO2 ho2, boolean z) throws Resources.NotFoundException {
        int i;
        String strA01;
        Context context;
        Resources resources;
        int i2;
        String str;
        AbstractC93764aE.A13(fbUserSession, c0x0, threadSummary);
        String strA0k = null;
        String string = null;
        FLU flu = null;
        boolean z2 = true;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        InterfaceC76673fl interfaceC76673fl = this.A01.A00.A00;
        UserKey userKey = (UserKey) AbstractC272018e.A09(interfaceC76673fl, 66272);
        C24750yX.A0G(userKey, 0);
        Context context2 = ((C34191GBt) C273418w.A0D(this.A07)).A00;
        boolean zA11 = threadKeyA0b.A11();
        if (zA11) {
            i = 2132034172;
        } else if (C2TH.A04(threadSummary)) {
            i = 2132034173;
        } else {
            i = 2132034171;
            if (C18N.A1X(C1CO.A03(), 72341147779144279L)) {
            }
        }
        String strA0t = C18N.A0t(context2, i);
        String strA0t2 = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132034170);
        String strA0t3 = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132034176);
        C113355Tl c113355Tl = this.A09;
        if (!c113355Tl.A07(threadSummary) || C2TH.A08(threadSummary) || !c113355Tl.A08(threadSummary) || C2P5.A04(threadSummary).size() <= 1) {
            if (zA11 && c113355Tl.A08(threadSummary) && C2P5.A04(threadSummary).size() > 1) {
                context = this.A00;
                strA0t = AbstractC93744aC.A0k(context.getResources(), 2132024594);
                resources = context.getResources();
                i2 = 2132024593;
            } else {
                String str2 = ((UserKey) AbstractC272018e.A09(interfaceC76673fl, 66272)).f3830id;
                C24750yX.A0C(str2);
                MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
                if (marketplaceThreadData != null) {
                    MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A01;
                    String str3 = marketplaceThreadUserData != null ? marketplaceThreadUserData.A08 : null;
                    MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A00;
                    String str4 = marketplaceThreadUserData2 != null ? marketplaceThreadUserData2.A08 : null;
                    if ((str3 == null || !str2.equalsIgnoreCase(str3)) && (str4 == null || !str2.equalsIgnoreCase(str4))) {
                    }
                } else if (threadSummary.A08 != 0 && C18N.A1X(C273418w.A09(this.A04), 36314992165004607L)) {
                    String str5 = ((UserKey) AbstractC272018e.A09(interfaceC76673fl, 66272)).f3830id;
                    C24750yX.A0C(str5);
                    String str6 = "";
                    if (marketplaceThreadData != null) {
                        MarketplaceThreadUserData marketplaceThreadUserData3 = marketplaceThreadData.A00;
                        MarketplaceThreadUserData marketplaceThreadUserData4 = marketplaceThreadUserData3;
                        if (marketplaceThreadUserData3 != null) {
                            MarketplaceThreadUserData marketplaceThreadUserData5 = marketplaceThreadData.A01;
                            if (!str5.equalsIgnoreCase(marketplaceThreadUserData5 != null ? marketplaceThreadUserData5.A08 : null)) {
                                marketplaceThreadUserData4 = marketplaceThreadData.A01;
                                if (marketplaceThreadUserData4 != null) {
                                    if (str5.equalsIgnoreCase(marketplaceThreadUserData3 != null ? marketplaceThreadUserData3.A08 : null)) {
                                    }
                                }
                            } else if (marketplaceThreadUserData4 != null && (str = marketplaceThreadUserData4.A07) != null) {
                                str6 = str;
                            }
                        }
                    }
                    boolean zA09 = c113355Tl.A09(threadSummary);
                    C34191GBt c34191GBt = (C34191GBt) C273418w.A0D(this.A07);
                    if (zA09) {
                        c34191GBt.A01(threadSummary);
                    } else {
                        c34191GBt.A00(threadSummary);
                    }
                    Context context3 = this.A00;
                    string = context3.getResources().getString(2132034161);
                    strA01 = AbstractC22359AkK.A11(context3.getResources(), str6, 2132034163);
                    strA0t = AbstractC93744aC.A0k(context3.getResources(), 2132034162);
                    strA0t2 = AbstractC93744aC.A0k(context3.getResources(), R.string.cancel);
                    strA0k = AbstractC93744aC.A0k(context3.getResources(), 2132034170);
                    flu = FLU.A04;
                } else if (ThreadKey.A0a(threadKeyA0b)) {
                    context = this.A00;
                    strA0t = AbstractC93744aC.A0k(context.getResources(), 2132019900);
                    resources = context.getResources();
                    i2 = 2132019899;
                } else {
                    boolean zA092 = c113355Tl.A09(threadSummary);
                    C34191GBt c34191GBt2 = (C34191GBt) C273418w.A0D(this.A07);
                    strA01 = zA092 ? c34191GBt2.A01(threadSummary) : c34191GBt2.A00(threadSummary);
                }
            }
            strA01 = AbstractC93744aC.A0k(resources, i2);
            strA0t2 = AbstractC93744aC.A0k(context.getResources(), 2132034170);
        } else {
            flu = z ? FLU.A03 : FLU.A05;
            strA0t = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132024597);
            C34191GBt c34191GBt3 = (C34191GBt) C273418w.A0D(this.A07);
            C5XY c5xyA00 = threadSummary.Aqk().A00();
            strA01 = Fk7.A00(C18N.A0F(c34191GBt3.A00), c5xyA00, new Object[0], 2132024595, 2132024596);
            strA0t2 = Fk7.A00(C18N.A0F(((C34191GBt) C273418w.A0D(this.A07)).A00), c5xyA00, new Object[0], 2132034403, 2132034404);
            string = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132020060);
            z2 = false;
        }
        if (!threadKeyA0b.equals(threadKeyA0b)) {
            throw C18N.A0k();
        }
        if ("remove_member".length() == 0) {
            throw AbstractC93744aC.A0V();
        }
        AdminActionDialogFragment adminActionDialogFragment = new AdminActionDialogFragment();
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKeyA0b);
        A01(bundleA0A, threadSummary, userKey, strA0t, strA01);
        A00(bundleA0A, strA0t2, strA0t3, "remove_member", string);
        bundleA0A.putSerializable("middle_option_type", flu);
        bundleA0A.putBoolean("show_cancel_button", z2);
        bundleA0A.putString("cancel_button_text", strA0k);
        bundleA0A.putLong("msys_participant_pk", -1L);
        adminActionDialogFragment.setArguments(bundleA0A);
        if (ho2 != null) {
            adminActionDialogFragment.A06 = ho2;
        }
        if (hq1 != null) {
            adminActionDialogFragment.A03 = new C35145GlK(hq1, this, 1);
        }
        adminActionDialogFragment.A0x(c0x0, "leaveThreadDialog");
    }

    public final void A04(C0X0 c0x0, FbUserSession fbUserSession, HQ1 hq1, ThreadSummary threadSummary, UserKey userKey, String str) {
        long j;
        AdminActionDialogFragment adminActionDialogFragment;
        C0A7 c0a7A0F;
        String str2;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, userKey, threadSummary, c0x0);
        C113355Tl c113355Tl = this.A09;
        if (!c113355Tl.A04(threadSummary)) {
            C18960nH.A0G(__redex_internal_original_name, StringFormatUtil.formatStrLocaleSafe("Showing admin dialog for a thread without admin support (%s)", AbstractC22352AkD.A0b(threadSummary).toString()));
            return;
        }
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
        while (true) {
            if (!c4ggA0e.hasNext()) {
                j = -1;
                break;
            }
            ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
            if (userKey.equals(threadParticipantA0j.A05.A0G)) {
                j = threadParticipantA0j.A04;
                break;
            }
        }
        if (threadKeyA0b.A11()) {
            C32145Ezl c32145Ezl = (C32145Ezl) C273418w.A0D(this.A05);
            c32145Ezl.A02(AbstractC93744aC.A0O(c32145Ezl.A00), "act_making_user_admin_in_group");
        }
        if (c113355Tl.A09(threadSummary)) {
            C34191GBt c34191GBt = (C34191GBt) C273418w.A0D(this.A07);
            C5XY c5xyA00 = threadSummary.Aqk().A00();
            String strA00 = Fk7.A00(C18N.A0F(c34191GBt.A00), c5xyA00, new Object[0], 2132017960, 2132017968);
            String strA002 = Fk7.A00(C18N.A0F(((C34191GBt) C273418w.A0D(this.A07)).A00), c5xyA00, new Object[]{str}, 2132017959, C2TH.A08(threadSummary) ? 2132017958 : 2132017967);
            String strA0t = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132017966);
            String strA0t2 = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132017948);
            if ("add_admins_to_group".length() == 0) {
                throw AbstractC93744aC.A0V();
            }
            adminActionDialogFragment = new AdminActionDialogFragment();
            Bundle bundleA0A = AbstractC22359AkK.A0A(threadKeyA0b);
            A01(bundleA0A, null, userKey, strA00, strA002);
            A00(bundleA0A, strA0t, strA0t2, "add_admins_to_group", null);
            bundleA0A.putSerializable("middle_option_type", null);
            bundleA0A.putBoolean("show_cancel_button", true);
            bundleA0A.putString("cancel_button_text", null);
            bundleA0A.putLong("msys_participant_pk", j);
            adminActionDialogFragment.setArguments(bundleA0A);
            adminActionDialogFragment.A03 = hq1;
            c0a7A0F = ECF.A0F(c0x0);
            str2 = "addAdminsDialog";
        } else {
            if (c113355Tl.A05(threadSummary)) {
                return;
            }
            C34191GBt c34191GBt2 = (C34191GBt) C273418w.A0D(this.A07);
            C5XY c5xyA002 = threadSummary.Aqk().A00();
            String strA003 = Fk7.A00(C18N.A0F(c34191GBt2.A00), c5xyA002, new Object[0], 2132019114, 2132019117);
            String strA004 = Fk7.A00(C18N.A0F(((C34191GBt) C273418w.A0D(this.A07)).A00), c5xyA002, new Object[0], 2132019113, 2132019116);
            String strA0t3 = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132019115);
            String strA0t4 = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132019112);
            if ("add_admins_to_group".length() == 0) {
                throw AbstractC93744aC.A0V();
            }
            adminActionDialogFragment = new AdminActionDialogFragment();
            Bundle bundleA0A2 = AbstractC22359AkK.A0A(threadKeyA0b);
            A01(bundleA0A2, null, userKey, strA003, strA004);
            A00(bundleA0A2, strA0t3, strA0t4, "add_admins_to_group", null);
            bundleA0A2.putSerializable("middle_option_type", null);
            bundleA0A2.putBoolean("show_cancel_button", true);
            bundleA0A2.putString("cancel_button_text", null);
            bundleA0A2.putLong("msys_participant_pk", j);
            adminActionDialogFragment.setArguments(bundleA0A2);
            adminActionDialogFragment.A03 = hq1;
            c0a7A0F = ECF.A0F(c0x0);
            str2 = "becomeAdminsDialog";
        }
        c0a7A0F.A0R(adminActionDialogFragment, str2);
        c0a7A0F.A07();
    }

    public final void A05(C0X0 c0x0, HQ1 hq1, ThreadSummary threadSummary, UserKey userKey, String str) {
        long j;
        Resources resourcesA0F;
        int i;
        int i2;
        Object[] objArr;
        AbstractC93764aE.A0j(0, userKey, threadSummary, c0x0);
        C113355Tl c113355Tl = this.A09;
        if (c113355Tl.A09(threadSummary)) {
            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
            C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
            while (true) {
                if (!c4ggA0e.hasNext()) {
                    j = -1;
                    break;
                }
                ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                if (userKey.equals(threadParticipantA0j.A05.A0G)) {
                    j = threadParticipantA0j.A04;
                    break;
                }
            }
            C34191GBt c34191GBt = (C34191GBt) C273418w.A0D(this.A07);
            C5XY c5xyA00 = threadSummary.Aqk().A00();
            String strA00 = Fk7.A00(C18N.A0F(c34191GBt.A00), c5xyA00, new Object[0], 2132031558, 2132031579);
            String strA0t = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132031578);
            String strA0t2 = C18N.A0t(((C34191GBt) C273418w.A0D(this.A07)).A00, 2132031542);
            if (C24750yX.areEqual(AbstractC93744aC.A0f(this.A01, 66272), userKey)) {
                boolean zA08 = c113355Tl.A08(threadSummary);
                resourcesA0F = ((C34191GBt) C273418w.A0D(this.A07)).A00.getResources();
                if (zA08) {
                    C24750yX.A0C(resourcesA0F);
                    i = 2132031601;
                    i2 = 2132031602;
                } else {
                    C24750yX.A0C(resourcesA0F);
                    i = 2132031599;
                    i2 = 2132031600;
                }
                objArr = new Object[0];
            } else {
                C34191GBt c34191GBt2 = (C34191GBt) C273418w.A0D(this.A07);
                boolean zA082 = C2TH.A08(threadSummary);
                resourcesA0F = C18N.A0F(c34191GBt2.A00);
                i = 2132031549;
                i2 = zA082 ? 2132031548 : 2132031550;
                objArr = new Object[]{str};
            }
            String strA002 = Fk7.A00(resourcesA0F, c5xyA00, objArr, i, i2);
            if ("remove_admins_from_group".length() == 0) {
                throw AbstractC93744aC.A0V();
            }
            AdminActionDialogFragment adminActionDialogFragment = new AdminActionDialogFragment();
            Bundle bundleA0A = AbstractC22359AkK.A0A(threadKeyA0b);
            A01(bundleA0A, null, userKey, strA00, strA002);
            A00(bundleA0A, strA0t, strA0t2, "remove_admins_from_group", null);
            bundleA0A.putSerializable("middle_option_type", null);
            bundleA0A.putBoolean("show_cancel_button", true);
            bundleA0A.putString("cancel_button_text", null);
            bundleA0A.putLong("msys_participant_pk", j);
            adminActionDialogFragment.setArguments(bundleA0A);
            adminActionDialogFragment.A03 = hq1;
            adminActionDialogFragment.A0x(c0x0, "removeAdminsDialog");
        }
    }

    public final void A06(FbUserSession fbUserSession, HP0 hp0, ThreadKey threadKey, UserKey userKey, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, threadKey);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, ((FbUserSessionImpl) fbUserSession).A00, "actor_id");
        C06T.A00(c06tA0Q, C18O.A0g(threadKey), "thread_fbid");
        C06T.A00(c06tA0Q, z ? "ACCEPT" : "DENY", "response");
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, userKey.f3830id, "user_id");
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
        C273418w.A0J(this.A08, EDM.A00(hp0, 23), ECI.A0p(C1O9.A02(fbUserSession), C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C30983EfA.class, "ApprovalQueueMutation", null, "input", "fbandroid", -1119198190, 192, 2664393392L, 2664393392L, false, zA0Q)), 303646520704038L));
    }
}
