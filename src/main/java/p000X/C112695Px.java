package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* renamed from: X.5Px */
/* loaded from: classes4.dex */
public final class C112695Px {
    public F7f A00;
    public C4GJ A01;
    public C131266Fs A02;
    public final C1Ae A03;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A06 = C273518x.A00(16413);
    public final C0M4 A04 = C273518x.A00(16436);

    public C112695Px(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A05 = C273318u.A03(interfaceC76673fl, 16441);
        this.A07 = C27791Ba.A00((Context) AbstractC272018e.A09(interfaceC76673fl, 66026), 65901);
    }

    public static final C131266Fs A00(FbUserSession fbUserSession, C112695Px c112695Px) {
        C131266Fs c131266Fs = c112695Px.A02;
        if (c131266Fs != null && c112695Px.A01 != null) {
            return c131266Fs;
        }
        C4GJ c4gj = (C4GJ) AbstractC93754aD.A0m(c112695Px.A03, fbUserSession, 16585);
        c112695Px.A01 = c4gj;
        MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
        if (c4gj == null) {
            C24750yX.A0O("alternateMailboxProvider");
            throw C0RU.createAndThrow();
        }
        C131266Fs c131266Fs2 = new C131266Fs(c4gj);
        c112695Px.A02 = c131266Fs2;
        return c131266Fs2;
    }

    public static final Executor A01(C112695Px c112695Px) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        Object obj = (mobileConfigUnsafeContext.Ac4(36316448163310727L) ? c112695Px.A05 : mobileConfigUnsafeContext.Ac4(36316448163245190L) ? c112695Px.A06 : c112695Px.A04).get();
        C24750yX.A0C(obj);
        return (Executor) obj;
    }

    public static final boolean A02(C7JK c7jk) {
        return c7jk != null && c7jk.A00 == 4096 && C24750yX.areEqual(c7jk.A01, "AdvancedCrypto");
    }

    public final ThreadSummary A03(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0I(fbUserSession, threadSummary);
        InterfaceC76673fl interfaceC76673fl = this.A03.A00.A00;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, fbUserSession, 68027);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        Number number = (Number) ((MailboxNullable) A00(fbUserSession, this).A01(null, threadKey.A04).get()).value;
        if (number == null) {
            return threadSummary;
        }
        return ((C5Q4) c29931Lm.get()).A06(ThreadKey.A01(number.longValue()));
    }

    public final SettableFuture A04(FbUserSession fbUserSession, User user, boolean z) {
        int i;
        C24750yX.A0G(user, 0);
        C24750yX.A0G(fbUserSession, 2);
        C02M.A05("ThreadCutoverHelper.resolveThreadKeyForChatWithUser", -988860079);
        try {
            SettableFuture settableFuture = new SettableFuture();
            C0M4 c0m4 = this.A07;
            C51S c51s = (C51S) c0m4.get();
            UserKey userKey = user.A0n;
            C24750yX.A0C(userKey);
            ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
            if (user.A0h != EnumC27841Bf.FACEBOOK) {
                settableFuture.set(threadKeyA00);
                i = -1633034067;
            } else if (user.A06) {
                settableFuture.set(((C51S) c0m4.get()).A03(AbstractC93734aB.A09(userKey.f3830id)));
                i = -1779857328;
            } else {
                InterfaceC76673fl interfaceC76673fl = this.A03.A00.A00;
                C273418w c273418wA01 = AbstractC29061Hl.A01(interfaceC76673fl, fbUserSession, 68027);
                try {
                    C1E6.A0E(new ENJ(fbUserSession, c273418wA01, this, threadKeyA00, user, settableFuture), ((C112705Py) C1C7.A03(interfaceC76673fl, fbUserSession, 82990)).A00(user, z), A01(this));
                } catch (IllegalArgumentException e) {
                    settableFuture.set(threadKeyA00);
                    C18960nH.A0R(ECE.A00(392), e, AnonymousClass001.A0Z(e, "resolve thread key error: ", AnonymousClass001.A0k()));
                }
                i = -1293353468;
            }
            C02M.A00(i);
            return settableFuture;
        } catch (Throwable th) {
            C02M.A00(1228895221);
            throw th;
        }
    }

    @NeverInline
    public final void A05(FbUserSession fbUserSession, MailboxCallback mailboxCallback, String str) {
        C131266Fs c131266FsA00 = A00(fbUserSession, this);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c131266FsA00.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new S0Y(c131266FsA00, mailboxFutureImplA04, str, 0), false);
        mailboxFutureImplA04.Cwv(A01(this)).D4A(mailboxCallback);
    }
}
