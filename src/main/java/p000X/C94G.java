package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.common.translator.AbstractMsysMessagesCollectionTranslator;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;

/* renamed from: X.94G, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C94G implements MailboxCallback {

    /* renamed from: $t */
    public final int f644$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C94G(int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f644$t = i2;
        this.A01 = obj2;
        this.A04 = obj;
        this.A03 = obj3;
        this.A00 = i;
        this.A02 = obj4;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        if (this.f644$t != 0) {
            MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A03;
            C187168rJ c187168rJ = new C187168rJ(this, 13);
            String strA00 = AbstractC93724aA.A00(765);
            L7B l7b = C112715Pz.A00;
            MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, strA00, "SHIMTransportHybridThreadUpdateTypingIndicatorSettings", c187168rJ);
            return;
        }
        C183488kJ c183488kJ = (C183488kJ) obj;
        try {
            int i = 0;
            if (C18N.A04(c183488kJ.A05) == 0) {
                C18960nH.A0N("MsysLookupService", "Could not find thread with key %s. Returning empty FetchThreadResult", ((ThreadKey) this.A04).A0z());
                ((SettableFuture) this.A03).set(FetchThreadResult.A0C);
                return;
            }
            final C114285Ys c114285Ys = (C114285Ys) this.A01;
            int i2 = this.A00;
            FbUserSession fbUserSession = c114285Ys.A00;
            C45G c45gA00 = ((C2M5) C1C7.A04(fbUserSession, 65965)).A00(i2);
            ThreadKey threadKey = (ThreadKey) this.A04;
            AbstractMsysMessagesCollectionTranslator abstractMsysMessagesCollectionTranslatorA00 = ((C113105Sd) C1C7.A04(fbUserSession, 65966)).A00(threadKey);
            ImmutableList.Builder builder = ImmutableList.builder();
            c114285Ys.A02.get();
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36315885522725210L)) {
                while (true) {
                    C112345Ob c112345Ob = c183488kJ.A02;
                    if (i >= c112345Ob.mResultSet.getCount()) {
                        break;
                    }
                    builder.add((Object) new UserKey(EnumC27841Bf.FACEBOOK, c112345Ob.mResultSet.getString(i, 0)));
                    i++;
                }
            }
            ImmutableList immutableListBuild = builder.build();
            final C183498kK c183498kK = new C183498kK(threadKey, abstractMsysMessagesCollectionTranslatorA00, c45gA00, c183488kJ, (SettableFuture) this.A03);
            final ExecutorService executorService = (ExecutorService) this.A02;
            if (immutableListBuild.isEmpty()) {
                c183498kK.A00(RegularImmutableMap.A03);
                return;
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            C4GG it = immutableListBuild.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (hashSetA0x.contains(next)) {
                    C18960nH.A0E("MsysLookupService", "Duplicate key found in opFetchUsersByKeys input parameter");
                } else {
                    hashSetA0x.add(next);
                    builderA0x.add(next);
                }
            }
            C114325Yw c114325YwA00 = ((C114305Yu) c114285Ys.A06.get()).A00(builderA0x.build());
            C0M4 c0m4 = c114285Ys.A07;
            C2BK c2bk = (C2BK) c0m4.get();
            C2BW c2bw = (C2BW) c114285Ys.A05.get();
            c0m4.get();
            c114325YwA00.A01 = new C187188rL(c2bw.A00(C2BX.A00), c2bk, 0);
            c114325YwA00.A01(new U9W() { // from class: X.8j9
                @Override // p000X.U9W
                public void CXo(C2C1 c2c1) {
                    ImmutableMap immutableMapBuild = c2c1.A00;
                    if (immutableMapBuild == null) {
                        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(4);
                        C4GG it2 = c2c1.A02.iterator();
                        C24750yX.A0C(it2);
                        while (it2.hasNext()) {
                            User user = (User) it2.next();
                            builder2.put(user.A0n, user);
                        }
                        immutableMapBuild = builder2.build();
                        c2c1.A00 = immutableMapBuild;
                        C24750yX.A0F(immutableMapBuild);
                    }
                    executorService.execute(new C95j(c183498kK, immutableMapBuild));
                }

                @Override // p000X.U9W
                public void onFailure(Throwable th) {
                    executorService.execute(new C95j(c183498kK, null));
                }
            });
        } catch (Exception e) {
            ((AbstractC62992t9) this.A03).setException(e);
        }
    }
}
