package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickRepliesPlatformMetadata;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.ELp */
/* loaded from: classes7.dex */
public final class C30405ELp {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C1Ae A07;

    public C30405ELp(C1Ae c1Ae) {
        this.A07 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C273418w c273418wA03 = C273318u.A03(interfaceC76673fl, 66026);
        this.A02 = c273418wA03;
        this.A05 = C27791Ba.A00((Context) C273418w.A0D(c273418wA03), 69572);
        this.A03 = AbstractC165607oQ.A0O();
        this.A01 = C27791Ba.A00((Context) C273418w.A0D(this.A02), 101205);
        this.A04 = ECG.A0I();
        this.A06 = C18N.A0L();
        this.A00 = C273318u.A03(interfaceC76673fl, 131714);
    }

    public static final void A00(FbUserSession fbUserSession, InterfaceC36389HQo interfaceC36389HQo, C30405ELp c30405ELp, QuickReplyItem quickReplyItem, ThreadKey threadKey) {
        A6P a6p = (A6P) C273418w.A0D(c30405ELp.A05);
        String str = quickReplyItem.A0B;
        ImmutableMap immutableMapA03 = AbstractC126755xw.A03(new QuickRepliesPlatformMetadata(ImmutableList.m411of((Object) quickReplyItem)));
        C5QF c5qfA05 = A6P.A05(fbUserSession, threadKey, a6p, ECI.A0z(a6p), 0L);
        C5QF.A00(c5qfA05, str);
        c5qfA05.A0L(immutableMapA03);
        Message messageA0g = AbstractC93734aB.A0g(c5qfA05);
        if (quickReplyItem.A0C) {
            interfaceC36389HQo.C2M(messageA0g);
            return;
        }
        MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(c30405ELp.A04);
        String str2 = messageA0g.A1q;
        if (str2 == null) {
            throw AnonymousClass001.A0O();
        }
        C5QV c5qv = C5QV.A18;
        messagingPerformanceLoggerA0G.A0d(threadKey, str2, "text", c5qv.toString(), 0, messageA0g.A02, 0L, false);
        interfaceC36389HQo.CTS(c5qv, messageA0g);
    }

    public final void A01(C0X0 c0x0, FbUserSession fbUserSession, InterfaceC36389HQo interfaceC36389HQo, QuickReplyItem quickReplyItem, ThreadKey threadKey, ThreadKey threadKey2) {
        GJL gjl;
        EnumC32459FLb enumC32459FLb;
        String strA0L;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1J(quickReplyItem, c0x0);
        if (threadKey == null || threadKey2 == null || !C24750yX.areEqual(threadKey2.A0z(), threadKey.A0z())) {
            C273418w.A06(this.A03).DBI("QuickReplySendingManager", "Handle Quick Reply Selected: receive threadKey and composer thread are not the same ");
            return;
        }
        C8Y2 c8y2 = quickReplyItem.A02;
        if (c8y2 != null) {
            switch (c8y2.ordinal()) {
                case 1:
                    C77873ja c77873ja = new C77873ja();
                    c77873ja.A07 = C3jX.A0D;
                    AbstractC38141kx abstractC38141kx = quickReplyItem.A06;
                    c77873ja.A01(C0FA.A0J(abstractC38141kx != null ? abstractC38141kx.A0G("native_uri") : null, null));
                    CallToAction callToAction = new CallToAction(c77873ja);
                    gjl = new GJL();
                    gjl.A01 = c0x0;
                    gjl.A06 = threadKey;
                    enumC32459FLb = EnumC32459FLb.A0Q;
                    gjl.A03 = enumC32459FLb;
                    ((C34411GQb) C273418w.A0D(this.A01)).A03(fbUserSession, new CallToActionContextParams(gjl), callToAction);
                    return;
                case 3:
                    A6P a6p = (A6P) C273418w.A0D(this.A05);
                    AbstractC38141kx abstractC38141kx2 = quickReplyItem.A06;
                    String strA0J = C0FA.A0J(abstractC38141kx2 != null ? abstractC38141kx2.A0G("sticker_id") : null, null);
                    ImmutableMap immutableMapA03 = AbstractC126755xw.A03(new QuickRepliesPlatformMetadata(ImmutableList.m411of((Object) quickReplyItem)));
                    C5QF c5qfA05 = A6P.A05(fbUserSession, threadKey, a6p, ECI.A0z(a6p), 0L);
                    c5qfA05.A1w = strA0J;
                    c5qfA05.A0L(immutableMapA03);
                    Message messageA0g = AbstractC93734aB.A0g(c5qfA05);
                    MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(this.A04);
                    String str = messageA0g.A1q;
                    if (str == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C5QV c5qv = C5QV.A18;
                    messagingPerformanceLoggerA0G.A0d(threadKey, str, "sticker", c5qv.toString(), 0, messageA0g.A02, 0L, false);
                    interfaceC36389HQo.CTS(c5qv, messageA0g);
                    return;
                case 4:
                    interfaceC36389HQo.Bwt();
                    return;
                case 7:
                    ThreadKey threadKey3 = quickReplyItem.A04;
                    if (threadKey3 != null) {
                        interfaceC36389HQo.CFl(threadKey3);
                        return;
                    }
                    return;
                case 12:
                    AbstractC38141kx abstractC38141kx3 = quickReplyItem.A06;
                    if (abstractC38141kx3 == null) {
                        return;
                    }
                    AbstractC38141kx abstractC38141kxA0G = abstractC38141kx3.A0G("ad_id");
                    String strA0L2 = abstractC38141kxA0G != null ? abstractC38141kxA0G.A0L() : null;
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx3.A0G("lead_form_id");
                    if (abstractC38141kxA0G2 == null || (strA0L = abstractC38141kxA0G2.A0L()) == null) {
                        return;
                    }
                    ECF.A1Q(this.A07, 69330);
                    Context context = (Context) C273418w.A0D(this.A02);
                    C24750yX.A0G(context, 0);
                    N3I n3iA0D = AbstractC165607oQ.A0D(AbstractC165597oP.A00(465));
                    n3iA0D.A02(AbstractC165597oP.A00(561), strA0L);
                    n3iA0D.A02(AbstractC165597oP.A00(404), strA0L2);
                    n3iA0D.A02(AbstractC165597oP.A00(12), "messenger_thread_icebreaker");
                    AbstractC165607oQ.A1F(context, AbstractC76803hP.A06(), n3iA0D);
                    if (!C18N.A1V(C1DO.A0A, ECF.A0w(101010), 72340533598492060L) || strA0L2 == null) {
                        return;
                    }
                    break;
                case 13:
                    if (!C273418w.A0B(this.A06).Ac7(C1DM.A0S, false)) {
                        String strA0g = C18O.A0g(threadKey);
                        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                        C22534AnD c22534AnD = new C22534AnD(9, interfaceC36389HQo, fbUserSession, threadKey, this, quickReplyItem);
                        C22475AmF c22475AmF = new C22475AmF(this, 10);
                        N3I n3iA0D2 = AbstractC165607oQ.A0D("com.bloks.www.ctx.gbg.bic_nux");
                        n3iA0D2.A02("page_id", strA0g);
                        n3iA0D2.A02("user_id", str2);
                        n3iA0D2.A01(new C36871Heg(new C29963E3e(c22534AnD, 14)), "on_nux_choice_callback");
                        n3iA0D2.A01(new C36871Heg(new C29963E3e(c22475AmF, 15)), "on_nux_seen_callback");
                        C44827L7j.A02((Context) C273418w.A0D(this.A02), c0x0, null, (C44827L7j) C273418w.A0D(this.A00), n3iA0D2.A00(), 90, 48);
                        return;
                    }
                    break;
                case 14:
                    interfaceC36389HQo.CUT();
                    break;
            }
            A00(fbUserSession, interfaceC36389HQo, this, quickReplyItem, threadKey);
        }
        if (c8y2 == C8Y2.TEXT && (callToAction = quickReplyItem.A00) != null) {
            gjl = new GJL();
            gjl.A01 = c0x0;
            gjl.A06 = threadKey;
            enumC32459FLb = EnumC32459FLb.A0Q;
            gjl.A03 = enumC32459FLb;
            gjl.A03 = enumC32459FLb;
            ((C34411GQb) C273418w.A0D(this.A01)).A03(fbUserSession, new CallToActionContextParams(gjl), callToAction);
            return;
        }
        A00(fbUserSession, interfaceC36389HQo, this, quickReplyItem, threadKey);
    }
}
