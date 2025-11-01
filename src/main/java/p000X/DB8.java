package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingCommunityType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public final class DB8 {
    public static final Set A0D = AbstractC23750vr.A07(19, 22, 24);
    public HTL A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C27618Cyj A0A;
    public C41121qz A0B;
    public MigColorScheme A0C;

    public static final long A00(Intent intent, String str) {
        Long lA0g;
        String stringExtra = intent.getStringExtra(str);
        if (stringExtra == null || (lA0g = AbstractC18180ln.A0g(stringExtra)) == null) {
            return 0L;
        }
        return lA0g.longValue();
    }

    public static final void A01(Context context, Intent intent, ViewGroup viewGroup, FbUserSession fbUserSession, DB8 db8, String str, String str2, int i, long j, long j2, boolean z) {
        String str3 = str2;
        CommunityChannelPrivacyType communityChannelPrivacyType = (CommunityChannelPrivacyType) AbstractC93744aC.A0h(CommunityChannelPrivacyType.reverseMap, i);
        if (communityChannelPrivacyType == null) {
            communityChannelPrivacyType = CommunityChannelPrivacyType.PUBLIC;
        }
        String str4 = "None";
        String stringExtra = intent.getStringExtra(AbstractC76793hO.A00(7));
        if (stringExtra != null && stringExtra.length() != 0) {
            str4 = stringExtra;
        }
        C273318u.A06(db8.A01.A00.A00, 82555);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(viewGroup);
        if (str2 == null) {
            str3 = "messenger";
        }
        C27553CxM.A00(fbUserSession, D03.A00(context, interfaceC875145mA00, communityChannelPrivacyType, null, str3, str, str4, String.valueOf(j), null, j2), z);
    }

    public static final void A02(Context context, Intent intent, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l, DB8 db8, EnumC182918jA enumC182918jA, ThreadKey threadKey, String str, int i, long j, long j2) {
        C272118f.A01(16398);
        C27558CxX c27558CxX = new C27558CxX(context, intent, c0x0, fbUserSession, e9l, db8, enumC182918jA, threadKey, str, i, j, j2);
        if (threadKey == null) {
            c27558CxX.A00(null);
            return;
        }
        AtomicReference atomicReference = new AtomicReference();
        LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(threadKey);
        DGK dgk = new DGK(2, liveDataAU7, c27558CxX, atomicReference);
        atomicReference.set(((AnonymousClass451) C272118f.A01(16399)).schedule(new RunnableC28796Dgv(liveDataAU7, dgk, c27558CxX), TimeUnit.SECONDS, C18N.A0B(C1CO.A08(), 36599095662482256L)));
        liveDataAU7.observeForever(dgk);
    }

    public static final void A03(Context context, FbUserSession fbUserSession, E9L e9l, DB8 db8, Community community, String str, String str2, boolean z) {
        CKX ckx;
        String str3 = community.A0T;
        C24750yX.A0C(str3);
        String str4 = str2;
        if (!z) {
            GA2 ga2 = (GA2) C273418w.A0D(db8.A05);
            EnumC35341fo enumC35341fo = EnumC35341fo.A06;
            if (str2 == null) {
                str4 = "external";
            }
            ga2.A00(fbUserSession, enumC35341fo, str3, str4);
        }
        if (C24750yX.areEqual(str, "admin_nux_gc_interstitial")) {
            ckx = CKX.A02;
        } else if (C24750yX.areEqual(str, "chat_entity_create_general_chat_interstitial")) {
            ckx = CKX.A03;
        } else if (z) {
            ckx = CKX.A0C;
        } else if (community.A0J != CommunityMessagingCommunityType.A03 || community.A0b) {
            ckx = CKX.A0B;
        } else {
            C272118f.A01(101186);
            ckx = C24750yX.areEqual(str2, CommunityMessagingJoinFlowEntrypoint.A0D.toString()) ? CKX.A07 : C24750yX.areEqual(str2, CommunityMessagingJoinFlowEntrypoint.A06.toString()) ? CKX.A05 : C24750yX.areEqual(str2, CommunityMessagingJoinFlowEntrypoint.A09.toString()) ? CKX.A09 : C24750yX.areEqual(str2, CommunityMessagingJoinFlowEntrypoint.A0L.toString()) ? CKX.A06 : C24750yX.areEqual(str2, CommunityMessagingJoinFlowEntrypoint.A0O.toString()) ? CKX.A08 : C24750yX.areEqual(str2, CommunityMessagingJoinFlowEntrypoint.A0K.toString()) ? CKX.A0A : CKX.A0I;
        }
        e9l.D9f(AbstractC26637Ch2.A00.A00(context, fbUserSession, community, ckx));
    }

    public static final void A04(Context context, FbUserSession fbUserSession, E7T e7t, DB8 db8, Executor executor, long j, long j2) {
        C52742Wq c52742Wq = (C52742Wq) AbstractC165617oR.A0m(db8.A01, fbUserSession, 65699);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        DTL dtl = new DTL(context, fbUserSession, e7t, db8, executor, atomicBoolean, j, j2);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c52742Wq, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, dtl);
        AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C59113TiQ(c52742Wq, mailboxFutureImplA06, mailboxFutureImplA04, 6, j2), false);
        ((ScheduledExecutorService) C272118f.A01(16426)).schedule(new RunnableC28706DfT(e7t, atomicBoolean), 3000L, TimeUnit.MILLISECONDS);
    }

    public static final void A05(Context context, FbUserSession fbUserSession, E7T e7t, DB8 db8, Executor executor, long j, long j2, boolean z) {
        if (j == 0 && j2 == 0) {
            return;
        }
        InterfaceC76673fl interfaceC76673fl = db8.A01.A00.A00;
        C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 65699);
        if (j2 > 0) {
            ((C30392ELa) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSession, 100309)).A02(null, j2).A01(new C28098DLs(context, fbUserSession, e7t, db8, executor, j, j2, z));
            return;
        }
        DTK dtk = new DTK(context, fbUserSession, e7t, db8, executor, j, j2, z);
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c273418wA01);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28276DSw(8, j, mailboxFeatureA0Z, mailboxFutureImplA04), false);
        mailboxFutureImplA04.Cwv(executor);
        mailboxFutureImplA04.D4A(dtk);
    }

    public static final void A06(Intent intent, DB8 db8, String str) {
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) intent.getParcelableExtra("notifications_logger_model");
        if (communityMessagingNotificationsLoggerModel != null) {
            C5JW c5jw = (C5JW) AbstractC93744aC.A0f(db8.A01, 83072);
            Long l = communityMessagingNotificationsLoggerModel.A04;
            Long l2 = communityMessagingNotificationsLoggerModel.A05;
            Long l3 = communityMessagingNotificationsLoggerModel.A07;
            String str2 = communityMessagingNotificationsLoggerModel.A0B;
            String str3 = communityMessagingNotificationsLoggerModel.A0C;
            Map mapA0x = C18O.A0x("reason", str);
            String strA00 = AbstractC76793hO.A00(426);
            C5JW.A00(c5jw, new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, null, l, l3, l2, null, strA00, "notification", str2, null, str3, null, mapA0x));
        }
    }

    public static final boolean A07(ViewGroup viewGroup, DB8 db8, boolean z) {
        if (!z) {
            return false;
        }
        AbstractC22357AkI.A0S(((C26797Cji) AbstractC93744aC.A0f(db8.A01, 82443)).A00).A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, "ia_inbox", "messenger", "manage_communities_hidden_community_popup", null, null, null));
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(viewGroup);
        C24750yX.A0G(interfaceC875145mA00, 0);
        if (!interfaceC875145mA00.Baj()) {
            return true;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("ARG_SHOW_HIDDEN_COMMUNITY_WARNING", true);
        C23373B5u c23373B5u = new C23373B5u();
        c23373B5u.setArguments(bundleA0G);
        interfaceC875145mA00.DA5(c23373B5u, C23373B5u.__redex_internal_original_name);
        return true;
    }

    public final void A08(Context context, Intent intent, ViewGroup viewGroup, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l) {
        String queryParameter;
        String queryParameter2;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(2, context, viewGroup, c0x0);
        Parcelable parcelableExtra = intent.getParcelableExtra("thread_key");
        if (parcelableExtra == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelableExtra;
        long jA00 = A00(intent, "group_id");
        long jA002 = A00(intent, "community_id");
        int intExtra = intent.getIntExtra(AbstractC93724aA.A00(322), 0);
        String str = "UNDEFINED";
        String stringExtra = intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
        if (stringExtra != null && stringExtra.length() != 0) {
            str = stringExtra;
        }
        Uri data = intent.getData();
        int intExtra2 = (data == null || (queryParameter2 = data.getQueryParameter("join_behavior")) == null) ? intent.getIntExtra("join_behavior", CL6.A03.intValue) : Integer.parseInt(queryParameter2);
        Uri data2 = intent.getData();
        if (data2 == null || (queryParameter = data2.getQueryParameter("thread_type")) == null) {
            intent.getIntExtra("thread_type", 0);
        } else {
            Integer.parseInt(queryParameter);
        }
        if (!intent.getBooleanExtra("from_notification", false)) {
            ((C22724AqU) AbstractC93744aC.A0f(this.A01, 83048)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(jA002), String.valueOf(jA00), C18O.A0g(threadKey), null, "chat_permalink_received", "thread_invitation", "chat_permalink_clicked", null, null, null));
        }
        if (jA00 > 0 || jA002 > 0) {
            A05(context, fbUserSession, new DLJ(context, intent, viewGroup, c0x0, fbUserSession, e9l, this, threadKey, str, intExtra, intExtra2, jA00, jA002), this, AbstractC93734aB.A1F(16398), jA00, jA002, true);
        } else {
            A02(context, intent, c0x0, fbUserSession, e9l, this, null, threadKey, str, intExtra2, jA00, jA002);
        }
    }

    public final void A09(Context context, Intent intent, ViewGroup viewGroup, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22360AkL.A1O(viewGroup, c0x0);
        long jA00 = A00(intent, "group_id");
        long jA002 = A00(intent, "community_id");
        if (Long.valueOf(jA00).equals(0) && Long.valueOf(jA002).equals(0)) {
            return;
        }
        intent.getSerializableExtra(Property.SYMBOL_Z_ORDER_SOURCE);
        intent.getStringExtra(Property.SYMBOL_Z_ORDER_SOURCE);
        A05(context, fbUserSession, new DLI(context, intent, viewGroup, c0x0, fbUserSession, e9l, this, jA00, jA002, A00(intent, "messenger_communities_core_event_id_to_autoopen"), intent.getBooleanExtra("is_request_to_join_selected", false)), this, AbstractC93734aB.A1F(16398), jA00, jA002, true);
    }
}
