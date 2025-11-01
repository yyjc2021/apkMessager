package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.pre.event.PRELoggingEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.1h7 */
/* loaded from: classes2.dex */
public final class C36071h7 {
    public ImmutableList A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final ExecutorService A06;
    public final ExecutorService A07;
    public final ExecutorService A08;
    public final Context A09;

    public C36071h7() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A09 = contextA00;
        this.A03 = C273318u.A01(contextA00, 82799);
        this.A02 = C273518x.A00(16403);
        this.A04 = C273518x.A00(16407);
        this.A01 = C273518x.A00(16406);
        this.A06 = (ExecutorService) AbstractC272018e.A05(16446);
        this.A07 = (ExecutorService) AbstractC272018e.A05(16428);
        this.A08 = (ExecutorService) AbstractC272018e.A05(16430);
        this.A05 = C273518x.A00(68262);
    }

    public static final ImmutableList A00(ImmutableList immutableList, Collection collection) {
        C0SN c0sn = new C0SN(immutableList.size());
        C4GG it = immutableList.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            UserKey userKey = ((User) it.next()).A0n;
            C24750yX.A0C(userKey);
            c0sn.add(userKey);
        }
        ImmutableList.Builder builder = new ImmutableList.Builder();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            UserKey userKey2 = (UserKey) it2.next();
            String str = userKey2.f3830id;
            if (str != null && str.length() != 0 && !c0sn.contains(userKey2)) {
                builder.add((Object) userKey2.f3830id);
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final void A01(FbUserSession fbUserSession, C36071h7 c36071h7, ImmutableList immutableList, SettableFuture settableFuture, Collection collection) {
        try {
            ImmutableList immutableListA00 = ((C22491AmV) C273418w.A0D(c36071h7.A03)).A00(fbUserSession, A00(immutableList, collection));
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(immutableList);
            settableFuture.set(C1C4.A02(builder, immutableListA00));
        } catch (InterruptedException | ExecutionException e) {
            PRELoggingEvent.A01(e);
            settableFuture.set(C1C4.A02(ImmutableList.builder(), immutableList));
        }
    }

    public static final void A02(final FbUserSession fbUserSession, final C36071h7 c36071h7, final ImmutableList immutableList, final SettableFuture settableFuture, final Collection collection) {
        Executor executorA0E;
        Runnable runnable;
        if (A00(immutableList, collection).isEmpty()) {
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.addAll(immutableList);
            settableFuture.set(builder.build());
            return;
        }
        switch (C26C.A00(C18N.A08(C31991Xn.A00(c36071h7.A05.A00), 72621484594102925L)).intValue()) {
            case 0:
                executorA0E = C273418w.A0E(c36071h7.A04);
                runnable = new Runnable() { // from class: X.3a5
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$9";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 1:
                executorA0E = C273418w.A0E(c36071h7.A02);
                runnable = new Runnable() { // from class: X.3a1
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$4";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 2:
                executorA0E = C273418w.A0E(c36071h7.A04);
                runnable = new Runnable() { // from class: X.3a2
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$5";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 3:
                executorA0E = C273418w.A0E(c36071h7.A01);
                runnable = new Runnable() { // from class: X.3a3
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$6";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 4:
                executorA0E = C273418w.A0E(c36071h7.A04);
                runnable = new Runnable() { // from class: X.3a4
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$8";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 5:
                executorA0E = c36071h7.A06;
                runnable = new Runnable() { // from class: X.3Zy
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 6:
                executorA0E = c36071h7.A07;
                runnable = new Runnable() { // from class: X.3Zz
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$2";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            case 7:
                executorA0E = c36071h7.A08;
                runnable = new Runnable() { // from class: X.3a0
                    public static final String __redex_internal_original_name = "SpecificUsersInboxTrayUrgentLoader$getFetchedUsersListWithUrgentLoad$3";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C36071h7 c36071h72 = c36071h7;
                        C36071h7.A01(fbUserSession, c36071h72, immutableList, settableFuture, collection);
                    }
                };
                break;
            default:
                throw C18N.A16();
        }
        executorA0E.execute(runnable);
    }

    public static final void A03(FbUserSession fbUserSession, C36071h7 c36071h7, SettableFuture settableFuture, Collection collection) {
        ((C4EL) AbstractC29061Hl.A06(fbUserSession, 98332)).BeT(fbUserSession, settableFuture, ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c36071h7.A05.A00.get())).Ac4(72340009620606855L) ? C26W.A01 : C26W.A00, collection);
    }
}
