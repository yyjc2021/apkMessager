package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.iabadscontext.IABAdsContext;
import com.facebook.iabadscontext.IABAdsMetaCheckoutDataExtension;
import com.facebook.iabadscontext.MetaCheckoutExperienceType;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.browser.model.MessengerInAppBrowserLaunchParam;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NEn {
    public final C273418w A01 = C273318u.A00(66216);
    public final C273418w A00 = AbstractC93734aB.A0d();

    public static final IABAdsContext A00(InterfaceC17960lN interfaceC17960lN, LvZ lvZ, User user) {
        int iA07 = (int) AbstractC93734aB.A07(interfaceC17960lN.now());
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(MJC.A08);
        Long nullableLong = lvZ.mResultSet.getNullableLong(0, 1);
        String strA06 = null;
        String string = nullableLong != null ? nullableLong.toString() : null;
        C08540Fu c08540FuA0E = C05A.A0E();
        if (user != null && (strA06 = user.A1W) == null) {
            strA06 = user.A06();
        }
        String strA0o = AbstractC22357AkI.A0o(lvZ, 0);
        Integer numValueOf = Integer.valueOf(iA07);
        C17700kr c17700kr = C17700kr.A00;
        MetaCheckoutExperienceType metaCheckoutExperienceType = MetaCheckoutExperienceType.A03;
        IABAdsMetaCheckoutDataExtension iABAdsMetaCheckoutDataExtension = new IABAdsMetaCheckoutDataExtension();
        iABAdsMetaCheckoutDataExtension.A00 = metaCheckoutExperienceType;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new IABAdsContext(null, null, iABAdsMetaCheckoutDataExtension, null, null, null, null, null, null, null, null, null, null, null, null, numValueOf, null, null, null, null, string, strA0o, strA06, null, null, null, immutableListA0y, c17700kr, c08540FuA0E, c08540FuA0E, null);
    }

    public ListenableFuture A01(FbUserSession fbUserSession, ThreadKey threadKey, MessengerInAppBrowserLaunchParam messengerInAppBrowserLaunchParam) {
        C24750yX.A0G(fbUserSession, 1);
        C1072752b c1072752b = (C1072752b) C1C7.A05(fbUserSession, 49244);
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341907988094884L);
        if (!c1072752b.A03(threadKey) || !zA1X) {
            return new C1FJ(messengerInAppBrowserLaunchParam);
        }
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A05(fbUserSession, 99120);
        long j = threadKey.A02;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(6, j, mailboxFeature, mailboxFutureImplA04), false);
        C2C3 c2c3 = new C2C3(mailboxFutureImplA04);
        L7T l7t = new L7T((Function1) new C29979E3u(16, messengerInAppBrowserLaunchParam, threadKey, this, c1072752b), 18);
        C1E5 c1e5 = C1E5.A01;
        C2AH c2ahA02 = C2AA.A02(l7t, c2c3, c1e5);
        C1E6.A0E(LFk.A00(this, 14), c2ahA02, c1e5);
        C24750yX.A0F(c2ahA02);
        return c2ahA02;
    }
}
