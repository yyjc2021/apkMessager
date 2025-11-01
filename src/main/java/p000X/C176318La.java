package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.call.gen.CallModel;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ScheduledFuture;

/* renamed from: X.8La */
/* loaded from: classes5.dex */
public final class C176318La {
    public ScheduledFuture A00;
    public ScheduledFuture A01;
    public final C0M4 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final Runnable A0A;
    public final Runnable A0B;
    public final FbUserSession A0C;
    public final C4H8 A0D;

    public C176318La(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0C = fbUserSession;
        this.A09 = C273518x.A00(16426);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65715);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 68187);
        this.A07 = C273518x.A00(66371);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 66479);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 69112);
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        C273318u.A01(contextA002, 69111);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68177);
        C187788sY c187788sY = new C187788sY(this, 6);
        this.A0D = c187788sY;
        this.A0A = new Runnable() { // from class: X.8Lb
            public static final String __redex_internal_original_name = "VideoChatLinkController$endMeetupIfAloneRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                ((C8BY) this.A00.A02.get()).A0e(1, "Auto end call if a meetup creator is alone and backgrounds without VCH");
            }
        };
        this.A0B = new Runnable() { // from class: X.8Lc
            public static final String __redex_internal_original_name = "VideoChatLinkController$incomingRingConnectingTimeoutRunnable$1";

            @Override // java.lang.Runnable
            public final void run() {
                C176318La c176318La = this.A00;
                C40611px c40611pxA0j = AbstractC165627oS.A0j(c176318La.A08);
                if (c40611pxA0j.A05) {
                    c40611pxA0j.A05 = false;
                    C40611px.A02(c40611pxA0j);
                }
                c176318La.A01 = null;
            }
        };
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 65714);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66419);
        ((InterfaceC89804Gu) c29931Lm.get()).A6Q(c187788sY);
    }

    public static final void A00(C176318La c176318La) {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176318La.A06.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        if (C8R2.A0D((CallModel) abstractC186988qxA01.A05(interfaceC881448s))) {
            A01(c176318La);
        }
    }

    @NeverInline
    public static final void A01(C176318La c176318La) {
        C40611px c40611px = (C40611px) c176318La.A08.A00.get();
        if (c40611px.A05) {
            c40611px.A05 = false;
            C40611px.A02(c40611px);
        }
        ScheduledFuture scheduledFuture = c176318La.A01;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            c176318La.A01 = null;
        }
    }

    public static final boolean A02(C176318La c176318La) {
        AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c176318La.A06.A00.get()).A01();
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qxA01.A05(interfaceC881448s);
        C40611px c40611px = (C40611px) c176318La.A08.A00.get();
        return c40611px.A01 != null && c40611px.A0F() && callModel != null && callModel.inCallState == 4;
    }

    public final void A03() {
        if (((C40531pn) this.A04.A00.get()).A0Q) {
            AbstractC165627oS.A0j(this.A08).A0A();
        }
    }

    public final void A04() {
        ListenableFuture listenableFutureA04;
        C0M4 c0m4 = this.A08.A00;
        if (AbstractC165627oS.A0n(c0m4) != null) {
            VideoChatLink videoChatLinkA0n = AbstractC165627oS.A0n(c0m4);
            C24750yX.A0F(videoChatLinkA0n);
            String str = videoChatLinkA0n.A0P;
            C24750yX.A0C(str);
            C0M4 c0m42 = this.A03.A00;
            C56332fO c56332fOA00 = C8JM.A00((C8JM) c0m42.get(), "link_revoke_attempt");
            if (c56332fOA00 != null) {
                c56332fOA00.A0C("links_link_url", str);
                c56332fOA00.A0C("reason", "user_revoke_personal_link");
                c56332fOA00.Beo();
            }
            C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. url: %s, reason: %s", "link_revoke_attempt", str, "user_revoke_personal_link");
            C199549bt c199549bt = (C199549bt) C273418w.A0D(this.A05);
            FbUserSession fbUserSession = this.A0C;
            String strA02 = ((C8JM) c0m42.get()).A08.A02();
            if (AbstractC18130li.A0Q(str)) {
                listenableFutureA04 = AbstractC165617oR.A0h(AnonymousClass001.A0L("linkUrl is null or empty"));
            } else {
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "room_hash");
                C06T.A00(c06tA0Q, "OWNER_END_ROOM", "reason");
                if (strA02 != null) {
                    C06T.A00(c06tA0Q, strA02, "funnel_session_id");
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GH.class, "EndRoomAndCall", null, "data", "fbandroid", 999981629, 192, 194168759L, 194168759L, false, true));
                AbstractC272018e.A09(c199549bt.A00.A00.A00, 66026);
                C1OB c1obA02 = C1O9.A02(fbUserSession);
                AbstractC93734aB.A1N(c99824lLA02, 322006035685628L);
                listenableFutureA04 = c1obA02.A04(c99824lLA02);
            }
            C273418w.A0J(this.A09, new AOH(str, this, 4), listenableFutureA04);
        }
    }

    public final void A05(String str, boolean z) {
        C0M4 c0m4 = this.A02;
        ((C8BY) c0m4.get()).A0e(1, str);
        if (z) {
            C8BY.A0H((C8BY) c0m4.get());
        }
        ((C40531pn) C273418w.A0D(this.A04)).A0D(false);
    }
}
