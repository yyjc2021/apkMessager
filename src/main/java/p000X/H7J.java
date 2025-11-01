package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.core.MsysFetchThreadListOperation;
import com.facebook.messaging.service.model.FetchMoreThreadsResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.facebook.user.model.UserIdentifier;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public final class H7J implements Function {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C32191F4q A04;
    public final /* synthetic */ InterfaceC90164Io A05;
    public final /* synthetic */ boolean A06;
    public final /* synthetic */ boolean A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public H7J(Context context, FbUserSession fbUserSession, C32191F4q c32191F4q, InterfaceC90164Io interfaceC90164Io, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = c32191F4q;
        this.A09 = z;
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A06 = z2;
        this.A08 = z3;
        this.A07 = z4;
        this.A05 = interfaceC90164Io;
        this.A01 = i;
        this.A00 = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Class<C32191F4q> cls;
        FN3 fn3;
        UserFbidIdentifier userFbidIdentifier;
        ImmutableCollection immutableCollectionM410of = (ImmutableCollection) obj;
        if (immutableCollectionM410of != null || this.A09) {
            if (immutableCollectionM410of == null) {
                immutableCollectionM410of = ImmutableList.m410of();
            }
            try {
                FbUserSession fbUserSession = this.A03;
                boolean z = this.A06;
                boolean z2 = this.A08;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (!this.A09) {
                    EnumC36231hP enumC36231hP = EnumC36231hP.A08;
                    if (z2) {
                        enumC36231hP = EnumC36231hP.A0F;
                    }
                    C37991kY c37991kYA00 = C37991kY.A00();
                    C34639Gcp c34639Gcp = (C34639Gcp) C1C7.A04(fbUserSession, 99761);
                    C0M4 c0m4 = c34639Gcp.A02;
                    C32674FVj c32674FVj = (C32674FVj) c0m4.get();
                    SettableFuture settableFutureA0f = C18N.A0f();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    F7p f7p = c32674FVj.A01;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7p, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, EDK.A01(f7p, mailboxFutureImplA04, 70), false);
                    mailboxFutureImplA04.Cwv(C18N.A14(c32674FVj.A00));
                    mailboxFutureImplA04.D4A(new C35631Gwg(jCurrentTimeMillis, settableFutureA0f, 0));
                    C32674FVj c32674FVj2 = (C32674FVj) c0m4.get();
                    SettableFuture settableFutureA0f2 = C18N.A0f();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    F7p f7p2 = c32674FVj2.A01;
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(f7p2, 0);
                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, EDK.A01(f7p2, mailboxFutureImplA042, 69), false);
                    mailboxFutureImplA042.Cwv(C18N.A14(c32674FVj2.A00));
                    mailboxFutureImplA042.D4A(new C35631Gwg(jCurrentTimeMillis2, settableFutureA0f2, 1));
                    MsysFetchThreadListOperation msysFetchThreadListOperationA00 = ((C30401Np) C1C7.A04(c34639Gcp.A00, 16581)).A00(EnumC28011By.A0M, EnumC28201Db.A02);
                    GJ6 gj6 = (GJ6) C2AA.A02(ECW.A00(c34639Gcp, 55), C1E6.A02(settableFutureA0f, settableFutureA0f2, C2AA.A02(new H75(13), C1E6.A09((msysFetchThreadListOperationA00 == null ? FetchMoreThreadsResult.A07 : msysFetchThreadListOperationA00.A02(null, 500, Long.MAX_VALUE)).A03.A01), c34639Gcp.A03)), c34639Gcp.A03).get();
                    Map map = (Map) c34639Gcp.A01(true, false).get();
                    HashSet hashSet = gj6.A03;
                    HashMap map2 = gj6.A00;
                    HashMap map3 = gj6.A01;
                    HashSet hashSet2 = gj6.A02;
                    C61652qu c61652quA00 = ((C36621i4) AbstractC272018e.A05(66044)).A00(enumC36231hP);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    float fMax = 1.0f;
                    ImmutableCollection immutableCollection = (ImmutableCollection) c61652quA00.A00;
                    if (immutableCollection != null) {
                        immutableCollection.size();
                        C4GG it = immutableCollection.iterator();
                        while (it.hasNext()) {
                            C4LD c4ld = (C4LD) it.next();
                            mapA0w.put(c4ld.A04, c4ld);
                            fMax = Math.max(fMax, c4ld.A00);
                        }
                    }
                    AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, hashSet);
                    AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, hashSet2);
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A05;
                    long jAxI = mobileConfigUnsafeContext.AxI(36594594556676469L);
                    long jA06 = AbstractC22355AkG.A06(fbUserSession);
                    boolean zAc4 = mobileConfigUnsafeContext.Ac4(2342155866781063133L);
                    C4GG it2 = immutableCollectionM410of.iterator();
                    while (it2.hasNext()) {
                        User user = (User) it2.next();
                        if (user != null && user.A0a.A02() != null) {
                            UserIdentifier userIdentifier = user.A0l;
                            if ((userIdentifier instanceof UserFbidIdentifier) && (userFbidIdentifier = (UserFbidIdentifier) userIdentifier) != null && userFbidIdentifier.A00 != null && !user.A0B() && (!mobileConfigUnsafeContext.Ac4(36312857566975960L) || (!AbstractC34394GLv.A02(user) && user.A02() == C2MA.NOT_BLOCKED))) {
                                arrayListA0t.add(new EUG(c37991kYA00, this, user, map2, mapA0w, map3, hashSet, hashSet2, map, fMax, jAxI, jA06, z, zAc4, z2));
                            }
                        }
                    }
                }
                ArrayList arrayListA01 = arrayListA0t;
                if (this.A07) {
                    if (!arrayListA0t.isEmpty()) {
                        C32191F4q c32191F4q = this.A04;
                        c32191F4q.A01 = arrayListA0t;
                        c32191F4q.A00 = System.currentTimeMillis();
                        final long jA0B = C18N.A0B(this.A05, 36594332543223979L);
                        c32191F4q.A03.schedule(new Runnable() { // from class: X.HD6
                            public static final String __redex_internal_original_name = "FetchContactsRequestHandler$1$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                H7J h7j = this.A01;
                                long j = jA0B;
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                C32191F4q c32191F4q2 = h7j.A04;
                                if (AbstractC93734aB.A07(jCurrentTimeMillis3 - c32191F4q2.A00) >= j) {
                                    c32191F4q2.A01 = null;
                                }
                            }
                        }, jA0B + 1, TimeUnit.SECONDS);
                    }
                    List list = this.A04.A01;
                    arrayListA01 = arrayListA0t;
                    if (list != null) {
                        arrayListA01 = GG0.A01(list, this.A01, this.A00);
                    }
                }
                String strA0T = C37991kY.A00().A0T(new EUK(this, arrayListA01));
                strA0T.getBytes(StandardCharsets.UTF_8);
                return GSH.success(strA0T);
            } catch (AbstractC79203mA e) {
                e = e;
                cls = C32191F4q.class;
                fn3 = FN3.A0U;
                C18960nH.A08(cls, fn3.message, e, new Object[0]);
                return GSH.error(fn3);
            } catch (InterruptedException | ExecutionException e2) {
                e = e2;
                cls = C32191F4q.class;
                fn3 = FN3.A0W;
                C18960nH.A08(cls, fn3.message, e, new Object[0]);
                return GSH.error(fn3);
            }
        }
        fn3 = FN3.A09;
        C18960nH.A02(C32191F4q.class, fn3.message);
        return GSH.error(fn3);
    }
}
