package com.facebook.messaging.presence.plugins.core.threadpresence.trigger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC182258hr;
import p000X.C0M4;
import p000X.C125295v3;
import p000X.C182888j7;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.EnumC28011By;

/* loaded from: classes4.dex */
public final class ThreadPresenceTrigger {
    public ThreadSummary A00;
    public boolean A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;

    public ThreadPresenceTrigger(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A07 = context;
        this.A03 = fbUserSession;
        this.A06 = C273318u.A00(67920);
        this.A05 = C273518x.A00(66115);
        this.A04 = C273318u.A00(68415);
    }

    public static final void A00(final FbUserSession fbUserSession, ThreadKey threadKey, ThreadPresenceTrigger threadPresenceTrigger, final int i) {
        final C125295v3 c125295v3;
        final String strA0g;
        final int i2;
        ScheduledExecutorService scheduledExecutorService;
        Runnable runnable;
        ThreadSummary threadSummary;
        ThreadKey threadKey2;
        threadKey.toString();
        ThreadSummary threadSummary2 = threadPresenceTrigger.A00;
        if ((threadSummary2 != null ? threadSummary2.A0c : null) != EnumC28011By.A0E) {
            if (AbstractC182258hr.A00(threadKey)) {
                c125295v3 = (C125295v3) threadPresenceTrigger.A05.A00.get();
                strA0g = String.valueOf(threadKey.A0w());
                i2 = 0;
            } else {
                if (threadSummary2 == null) {
                    return;
                }
                C0M4 c0m4 = threadPresenceTrigger.A05.A00;
                c0m4.get();
                ThreadSummary threadSummary3 = threadPresenceTrigger.A00;
                if (threadSummary3 == null || !ThreadKey.A0m(threadSummary3.A0i) || threadSummary3.A1B.size() > 10) {
                    return;
                }
                c125295v3 = (C125295v3) c0m4.get();
                strA0g = C18O.A0g(threadKey);
                i2 = 1;
            }
            scheduledExecutorService = (ScheduledExecutorService) c125295v3.A06.A00.get();
            runnable = new Runnable() { // from class: X.8j3
                public static final String __redex_internal_original_name = "ThreadPresenceManager$reportCoPresenceForUpi$1";

                @Override // java.lang.Runnable
                public final void run() throws NumberFormatException {
                    String str = strA0g;
                    if (str == null || str.length() == 0) {
                        return;
                    }
                    long j = Long.parseLong(str);
                    if (j > 0) {
                        C125295v3 c125295v32 = c125295v3;
                        FbUserSession fbUserSession2 = fbUserSession;
                        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession2;
                        if ((fbUserSessionImpl.A04 || !fbUserSessionImpl.A00.equalsIgnoreCase(str)) && !C125295v3.A02(fbUserSession2, c125295v32)) {
                            int i3 = i;
                            if (i3 == 0) {
                                c125295v32.A0E.set(true);
                                c125295v32.A01 = str;
                                C125295v3.A00(fbUserSession2, c125295v32, i2, i3, j);
                                return;
                            }
                            c125295v32.A0A.A00 = -1L;
                            c125295v32.A00 = null;
                            c125295v32.A01 = "";
                            C125295v3.A00(fbUserSession2, c125295v32, i2, i3, j);
                            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession2, 66587);
                            AFF aff = AFF.A00;
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, aff);
                            if (interfaceExecutorC879147rARm.CtE(new C187738sR(mailboxFeature, mailboxFutureImplA06, 0))) {
                                return;
                            }
                            mailboxFutureImplA06.cancel(false);
                        }
                    }
                }
            };
        } else {
            if (!((C182888j7) threadPresenceTrigger.A04.A00.get()).A00(fbUserSession) || (threadSummary = threadPresenceTrigger.A00) == null || (threadKey2 = threadSummary.A0g) == null) {
                return;
            }
            final long jA0w = threadKey2.A0w();
            if (Long.valueOf(jA0w) == null) {
                return;
            }
            C125295v3 c125295v32 = (C125295v3) threadPresenceTrigger.A05.A00.get();
            final long jA0w2 = threadKey.A0w();
            scheduledExecutorService = (ScheduledExecutorService) c125295v32.A06.A00.get();
            runnable = new Runnable() { // from class: X.8Wu
                public static final String __redex_internal_original_name = "ThreadPresenceManager$reportCoPresenceForCommunityChannel$1";

                @Override // java.lang.Runnable
                public final void run() {
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 98489);
                    PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(2919983818288001L));
                    C24750yX.A0C(privacyContextNewPrivacyContextNative);
                    long j = jA0w2;
                    int i3 = i;
                    long j2 = jA0w;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                    if (interfaceExecutorC879147rARm.CtE(new ENI(i3, 1, j2, j, mailboxFeature, mailboxFutureImpl, privacyContextNewPrivacyContextNative))) {
                        return;
                    }
                    mailboxFutureImpl.cancel(false);
                }
            };
        }
        scheduledExecutorService.schedule(runnable, 300L, TimeUnit.MILLISECONDS);
    }
}
