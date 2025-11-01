package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadAndMaybeMessage;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Dne, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29131Dne extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1500$t;
    public final long A00;
    public final long A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29131Dne(Context context, Intent intent, FbUserSession fbUserSession, E9L e9l, DB8 db8, EnumC182918jA enumC182918jA, ThreadSummary threadSummary, int i, long j, long j2) {
        super(0);
        this.f1500$t = i;
        this.A08 = db8;
        this.A05 = fbUserSession;
        this.A06 = intent;
        this.A07 = threadSummary;
        this.A01 = j;
        this.A00 = j2;
        this.A02 = e9l;
        this.A04 = context;
        this.A03 = enumC182918jA;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ThreadKey threadKeyA05;
        EnumC28021Bz enumC28021Bz;
        DB8 db8 = (DB8) this.A08;
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A05;
        Intent intent = (Intent) this.A06;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b((ThreadSummary) this.A07);
        long j = this.A01;
        long j2 = this.A00;
        E9L e9l = (E9L) this.A02;
        Object obj = this.A03;
        InterfaceC76673fl interfaceC76673fl = db8.A01.A00.A00;
        C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A09(interfaceC76673fl, 83048);
        CommunityMessagingLoggerModel communityMessagingLoggerModel = (CommunityMessagingLoggerModel) intent.getParcelableExtra("logger");
        if (communityMessagingLoggerModel == null) {
            communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), String.valueOf(j), C18O.A0g(threadKeyA0b), null, "external", "messenger", "thread_open", null, null, null);
        }
        c22724AqU.A03(communityMessagingLoggerModel);
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) intent.getParcelableExtra("notifications_logger_model");
        if (communityMessagingNotificationsLoggerModel != null) {
            C5JW.A00((C5JW) AbstractC272018e.A09(interfaceC76673fl, 83072), communityMessagingNotificationsLoggerModel);
        }
        if (intent.getBooleanExtra("from_notification", false) && threadKeyA0b.A1I()) {
            ((CXE) AbstractC29061Hl.A05(interfaceC76673fl, anonymousClass473, 82793)).A00(C0RG.A0Y, threadKeyA0b.A04);
        }
        if (!intent.getBooleanExtra("from_notification", false)) {
            ((C22724AqU) AbstractC93744aC.A0f(db8.A01, 83048)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), String.valueOf(j), C18O.A0g(threadKeyA0b), null, "join_group_chat", "thread_invitation", "thread_join", null, null, null));
        }
        String strA00 = C18M.A00(57);
        String stringExtra = intent.getStringExtra(strA00);
        boolean zA1I = threadKeyA0b.A1I();
        if (zA1I) {
            threadKeyA05 = threadKeyA0b;
        } else {
            C273418w.A0G(db8.A07);
            threadKeyA05 = ThreadKey.A05(threadKeyA0b.A0w());
        }
        if (stringExtra != null && intent.getBooleanExtra("from_notification", false)) {
            threadKeyA05 = ThreadKey.A06(Long.parseLong(stringExtra));
        }
        if (threadKeyA0b.A06 == C2M9.A08) {
            threadKeyA05 = ThreadKey.A04(threadKeyA0b.A0w());
        }
        String stringExtra2 = intent.getStringExtra("messenger_communities_core_event_id_to_autoopen");
        Long lA0g = stringExtra2 != null ? AbstractC18180ln.A0g(stringExtra2) : null;
        C141006ie c141006ie = new C141006ie();
        c141006ie.A00(threadKeyA05);
        c141006ie.A04 = j;
        if (obj == EnumC182918jA.A02) {
            enumC28021Bz = EnumC28021Bz.A0b;
        } else if (intent.getBooleanExtra("from_notification", false)) {
            enumC28021Bz = EnumC28021Bz.A1o;
        } else {
            try {
                enumC28021Bz = (EnumC28021Bz) intent.getSerializableExtra("extra_thread_view_source");
                if (enumC28021Bz == null) {
                    enumC28021Bz = EnumC28021Bz.A1r;
                }
            } catch (Exception unused) {
                C18960nH.A0G("CommunityChannelsThreadViewOpener", "Failed to parse thread view source");
                enumC28021Bz = EnumC28021Bz.A1r;
            }
        }
        c141006ie.A0E = enumC28021Bz;
        c141006ie.A0A = (MessageDeepLinkInfo) intent.getParcelableExtra(AnonymousClass000.A00(70));
        String stringExtra3 = intent.getStringExtra(AnonymousClass000.A00(79));
        c141006ie.A09 = stringExtra3 != null ? NavigationTrigger.A03(stringExtra3) : null;
        c141006ie.A0F = null;
        ThreadAndMaybeMessage threadAndMaybeMessage = null;
        if (intent.getBooleanExtra("from_notification", false) && zA1I) {
            String stringExtra4 = intent.getStringExtra(AbstractC93724aA.A00(194));
            if (stringExtra4 != null) {
                threadAndMaybeMessage = new ThreadAndMaybeMessage(ThreadKey.A05(Long.parseLong(stringExtra4)), null);
            }
        } else {
            threadAndMaybeMessage = (!intent.getBooleanExtra("from_notification", false) || intent.getStringExtra(strA00) == null) ? (ThreadAndMaybeMessage) intent.getParcelableExtra(AbstractC76793hO.A00(157)) : new ThreadAndMaybeMessage(threadKeyA0b, null);
        }
        c141006ie.A0B = threadAndMaybeMessage;
        if (lA0g != null) {
            c141006ie.A05 = lA0g.longValue();
        }
        e9l.DAg(new ThreadViewParams(c141006ie));
        return C0Es.A00;
    }
}
