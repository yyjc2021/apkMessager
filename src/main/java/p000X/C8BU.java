package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: X.8BU */
/* loaded from: classes5.dex */
public final class C8BU {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final Context A04;

    public C8BU() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A03 = C27791Ba.A00(contextA00, 65585);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A00 = C273318u.A01(contextA002, 82799);
        this.A01 = C273518x.A00(65727);
        this.A02 = C273518x.A00(16433);
    }

    public User A00(FbUserSession fbUserSession, UserKey userKey) {
        User userA00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(userKey, 1);
        C8NI c8ni = (C8NI) C1C7.A02(null, fbUserSession, 67903);
        User userA002 = c8ni.A08.A00(userKey);
        if (userA002 != null) {
            return userA002;
        }
        Contact contact = (Contact) c8ni.A01.A00.AsH(userKey);
        if (contact != null) {
            return AbstractC1920093d.A01(contact);
        }
        AnonymousClass922 anonymousClass922 = (AnonymousClass922) C1C7.A02(null, fbUserSession, 66389);
        synchronized (anonymousClass922) {
            userA00 = (User) anonymousClass922.A01.AsH(userKey);
            if (userA00 == null) {
                userA00 = ((C48332Ba) anonymousClass922.A00.get()).A00(userKey);
            }
        }
        return userA00;
    }

    @NeverInline
    public ListenableFuture A01(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) this.A02.A00.get()).submit(new CallableC188238tw(3, immutableList, this, fbUserSession));
        C24750yX.A0C(listenableFutureSubmit);
        return listenableFutureSubmit;
    }

    public SettableFuture A02(final FbUserSession fbUserSession, final UserKey userKey) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(userKey, 1);
        final SettableFuture settableFuture = new SettableFuture();
        if (userKey.type != null && userKey.f3830id != null) {
            ((Executor) this.A02.A00.get()).execute(new Runnable() { // from class: X.985
                public static final String __redex_internal_original_name = "OrcaRtcThreadAndUserDataHandler$loadThreadTileDataFutureForUserKey$1";

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        FbUserSession fbUserSession2 = fbUserSession;
                        C8NI c8ni = (C8NI) AbstractC29061Hl.A06(fbUserSession2, 67903);
                        UserKey userKey2 = userKey;
                        User userA00 = c8ni.A00(userKey2);
                        if (userA00 == null) {
                            C22491AmV c22491AmV = (C22491AmV) C273418w.A0D(this.A00);
                            String str = userKey2.f3830id;
                            C24750yX.A0C(str);
                            ImmutableList immutableListA00 = c22491AmV.A00(fbUserSession2, C24750yX.A07(str));
                            userA00 = immutableListA00.isEmpty() ? null : (User) immutableListA00.get(0);
                        }
                        settableFuture.set(userA00 == null ? null : ((C36571hz) AbstractC29061Hl.A06(fbUserSession2, 16670)).A0S(userA00, EnumC51172Oe.A0T));
                    } catch (InterruptedException | ExecutionException e) {
                        settableFuture.setException(e);
                    }
                }
            });
            return settableFuture;
        }
        C273418w.A06(this.A01).DBI("OrcaRtcThreadAndUserDataHandler", "InvalidUserKey");
        settableFuture.setException(AnonymousClass001.A0L("Attempted to fetch invalid user key"));
        return settableFuture;
    }

    public String A03(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C5TN c5tnA04 = threadSummary == null ? null : ((C5TM) C1C7.A05(fbUserSession, 65584)).A04(threadSummary);
        if (c5tnA04 != null) {
            String str = c5tnA04.A03;
            if (str != null) {
                return str;
            }
            ImmutableList immutableList = c5tnA04.A02;
            if (!immutableList.isEmpty()) {
                return ((C125475vR) C273418w.A0D(this.A03)).A01(immutableList);
            }
        }
        return null;
    }
}
