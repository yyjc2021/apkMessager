package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.rtc.incall.impl.vcl.RemoveUserInterstitialDialogFragment;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.9gc */
/* loaded from: classes5.dex */
public final class C201179gc {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public RemoveUserInterstitialDialogFragment A05;

    public final void A00(Context context, FbUserSession fbUserSession, UserKey userKey) {
        CallParticipant callParticipantA02;
        UserProfile userProfile;
        String str;
        AbstractC93754aD.A1K(context, fbUserSession);
        String str2 = "";
        if (userKey.f3830id != null) {
            CallModel callModelA01 = AbstractC186988qx.A01(((C40561pr) AbstractC93754aD.A0m(this.A00, fbUserSession, 68177)).A01());
            String str3 = userKey.f3830id;
            C24750yX.A0C(str3);
            if (callModelA01 != null && (callParticipantA02 = C8R2.A02(callModelA01, str3)) != null && (userProfile = callParticipantA02.userProfile) != null && (str = userProfile.name) != null) {
                str2 = str;
            }
        }
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        boolean zA0I = ((C40611px) C1C7.A03(interfaceC76673fl, fbUserSession, 66479)).A0I();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("user_key_to_remove", userKey);
        bundleA0G.putString("user_name_to_remove", str2);
        bundleA0G.putBoolean("is_meetup_link", zA0I);
        RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment = new RemoveUserInterstitialDialogFragment();
        removeUserInterstitialDialogFragment.setArguments(bundleA0G);
        this.A05 = removeUserInterstitialDialogFragment;
        removeUserInterstitialDialogFragment.A02 = new C9RS(context, fbUserSession, this, userKey);
        C8QY c8qy = (C8QY) C273418w.A0D(this.A01);
        RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment2 = this.A05;
        if (removeUserInterstitialDialogFragment2 == null) {
            throw AnonymousClass001.A0O();
        }
        c8qy.A00(removeUserInterstitialDialogFragment2, "remove_user_dialogs");
        C49W c49w = (C49W) C1C7.A03(interfaceC76673fl, fbUserSession, 65713);
        C200519em c200519em = (C200519em) C273418w.A0D(this.A03);
        String str4 = ((C40531pn) c49w).A0F;
        String str5 = userKey.f3830id;
        C24750yX.A0C(str5);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("server_session_id", str4);
        graphQlQueryParamSetA0U.A06("guest_id", str5);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C9GI.class, null, "RoomLinkCreatorForGuestQuery", null, "fbandroid", null, 1742345964, 0, 3723744007L, 3723744007L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C207099s2 c207099s2 = (C207099s2) C273418w.A0D(c200519em.A03);
        C08540Fu c08540FuA0E = C05A.A0E();
        C22472AmC c22472AmC = new C22472AmC(19, c84793wtA0F, c200519em, fbUserSession);
        C24750yX.A0G(c08540FuA0E, 1);
        C0M4 c0m4 = c207099s2.A01.A00;
        C18N.A0W(c0m4).markerStart(38273029);
        Iterator it = c08540FuA0E.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            C18N.A0W(c0m4).markerAnnotate(38273029, AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        ListenableFuture listenableFuture = (ListenableFuture) c22472AmC.invoke();
        C1E6.A0E(new C191138zB(c207099s2, 9), listenableFuture, C273418w.A0E(c207099s2.A00));
        C273418w.A0J(this.A04, new AON(0, AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 68187), this, listenableFuture, userKey), listenableFuture);
    }
}
