package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Function;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* renamed from: X.27g */
/* loaded from: classes2.dex */
public final class C475527g {
    public final FbUserSession A00;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A06 = new C271818c(16755);
    public final C0M4 A01 = new C271818c(66354);

    public C475527g(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        Integer num = C1C7.A00;
        this.A03 = new C29931Lm(fbUserSession, 66145);
        this.A04 = new C29931Lm(fbUserSession, 65705);
        this.A07 = new C29931Lm(fbUserSession, 99116);
        this.A05 = new C29931Lm(fbUserSession, 65703);
        this.A02 = new C29931Lm(fbUserSession, 99198);
    }

    public static ImmutableList A00(C477928l c477928l, C475527g c475527g, InterfaceC90764Lk interfaceC90764Lk, ExecutorService executorService) {
        SettableFuture settableFuture = new SettableFuture();
        A03(c477928l, c475527g, new C62962t4(2, c475527g, settableFuture, interfaceC90764Lk, c477928l), executorService);
        try {
            return (ImmutableList) settableFuture.get();
        } catch (InterruptedException | ExecutionException e) {
            throw C18N.A0r("Error during orca contact list load: ", e);
        }
    }

    public static ImmutableList A01(C475527g c475527g, InterfaceC90764Lk interfaceC90764Lk, MailboxNullable mailboxNullable) {
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (mailboxNullable.value != null) {
            for (int i = 0; i < ((ECS) mailboxNullable.value).mResultSet.getCount(); i++) {
                builder.add(interfaceC90764Lk.Apy(c475527g.A00, mailboxNullable.value, i));
            }
        }
        return builder.build();
    }

    public static SettableFuture A02(C475527g c475527g, InterfaceC90764Lk interfaceC90764Lk, ImmutableList immutableList, long j) {
        HashSet hashSet = new HashSet();
        if (immutableList == null) {
            C2N6.A07(immutableList, "contactIdsToInclude");
            throw C0RU.createAndThrow();
        }
        if (!hashSet.contains("contactIdsToInclude")) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet = hashSet2;
            hashSet2.add("contactIdsToInclude");
        }
        C477928l c477928l = new C477928l(null, null, immutableList, null, -1, 60, null, null, null, hashSet, false, false, false, false, false, false, false);
        SettableFuture settableFuture = new SettableFuture();
        C30422EMl c30422EMl = new C30422EMl(c477928l, c475527g, interfaceC90764Lk, immutableList, settableFuture);
        ((ScheduledExecutorService) C272118f.A01(16431)).schedule(new RunnableC30423EMm(c477928l, c475527g, interfaceC90764Lk, c30422EMl, settableFuture), j, TimeUnit.MILLISECONDS);
        ((C23K) c475527g.A03.get()).A00(c30422EMl);
        A04(c475527g, immutableList);
        return settableFuture;
    }

    public static void A03(C477928l c477928l, C475527g c475527g, MailboxCallback mailboxCallback, ExecutorService executorService) {
        Executor executor = executorService;
        C478128n c478128n = (C478128n) c475527g.A05.get();
        ImmutableList immutableListA00 = c477928l.A00();
        ImmutableList immutableListA01 = c477928l.A01();
        boolean z = c477928l.A09;
        ImmutableList immutableListA02 = c477928l.A02();
        boolean z2 = c477928l.A0A;
        boolean z3 = c477928l.A08;
        boolean z4 = c477928l.A07;
        boolean z5 = c477928l.A06;
        Integer num = c477928l.A00;
        Long l = c477928l.A04;
        int iIntValue = c477928l.A02.intValue();
        int iIntValue2 = c477928l.A01.intValue();
        String str = c477928l.A05;
        Integer num2 = c477928l.A03;
        int i = c477928l.A0B ? SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : 0;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c478128n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C478328p(mailboxFutureImpl, c478128n, num, l, num2, str, immutableListA00, immutableListA01, immutableListA02, i, iIntValue, iIntValue2, false, z, z2, z3, z4, z5, true))) {
            mailboxFutureImpl.cancel(false);
        }
        if (executorService == null) {
            executor = (Executor) C272118f.A01(16422);
        }
        mailboxFutureImpl.addResultCallback(executor, mailboxCallback);
    }

    public static void A04(C475527g c475527g, Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Number number = (Number) it.next();
            MailboxFeature mailboxFeature = (MailboxFeature) c475527g.A04.get();
            long jLongValue = number.longValue();
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(2);
            MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
            if (!interfaceExecutorC879147rARm.CtE(new L9E(mailboxFeature, mailboxFutureImpl, null, 0, jLongValue))) {
                mailboxFutureImpl.A08();
            }
        }
    }

    public C2AH A05(String str, String str2, Collection collection) {
        C0M4 c0m4 = this.A02;
        ((G9E) c0m4.get()).A00(str2 == null ? null : (C31768EsK) ((G9E) c0m4.get()).A01.get(str2), "msys fetch started");
        final C31768EsK c31768EsK = str2 == null ? null : (C31768EsK) ((G9E) c0m4.get()).A01.get(str2);
        C1070651d c1070651d = (C1070651d) this.A07.get();
        String strA00 = C5Q9.A00(str);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Boolean boolA0g = C18N.A0g();
        Boolean boolValueOf = Boolean.valueOf(collection.contains(C26W.A0C));
        Boolean boolValueOf2 = Boolean.valueOf(collection.contains(C26W.A09));
        Boolean boolValueOf3 = Boolean.valueOf(!collection.contains(C26W.A0D));
        Boolean boolValueOf4 = Boolean.valueOf(collection.contains(C26W.A08));
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651d.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA03 = AbstractC62092re.A03(c1070751eA07, "loadSearchResults");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new Gy6(c1070751eA07, c1070651d, true, boolA0g, boolValueOf, boolA0g, boolA0g, boolA0g, boolValueOf2, boolValueOf3, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, boolA0g, true, boolA0g, boolA0g, boolA0g, boolValueOf4, true, true, 1, -1, arrayListA0t, strA00, iA03), false), iA03);
        return C2AA.A02(new Function() { // from class: X.3Uw
            /* JADX WARN: Removed duplicated region for block: B:44:0x015b  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x019c  */
            @Override // com.google.common.base.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                boolean z;
                C475527g c475527g = this;
                C31768EsK c31768EsK2 = c31768EsK;
                ECS ecs = (ECS) ((MailboxNullable) obj).value;
                if (c31768EsK2 != null && ecs != null) {
                    c31768EsK2.A00 = C18N.A04(ecs);
                    ((G9E) c475527g.A02.get()).A00(c31768EsK2, "msys fetch ended");
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                if (ecs != null) {
                    for (int i = 0; i < C18N.A04(ecs); i++) {
                        if (ecs.mResultSet.getString(i, 23) == null) {
                            C478028m c478028m = (C478028m) c475527g.A06.get();
                            FbUserSession fbUserSession = c475527g.A00;
                            C1CP c1cp = new C1CP();
                            String string = ecs.mResultSet.getString(i, 0);
                            Preconditions.checkNotNull(string);
                            c1cp.A04(string);
                            String string2 = ecs.mResultSet.getString(i, 2);
                            Preconditions.checkNotNull(string2);
                            c1cp.A0v = string2;
                            if (ecs.mResultSet.getString(i, 5) != null) {
                                String string3 = ecs.mResultSet.getString(i, 5);
                                Preconditions.checkNotNull(string3);
                                c1cp.A1O = string3;
                            }
                            C0C9 c0c9 = c478028m.A00;
                            String string4 = ecs.mResultSet.getString(i, 6);
                            String string5 = ecs.mResultSet.getString(i, 9);
                            Number nullableLong = ecs.mResultSet.getNullableLong(i, 10);
                            if (nullableLong == null) {
                                nullableLong = 0;
                            }
                            String strA04 = c0c9.A04(Long.valueOf(nullableLong.longValue()), string4, string5, false);
                            if (!Platform.stringIsNullOrEmpty(strA04)) {
                                PicSquareUrlWithSize picSquareUrlWithSizeA02 = AbstractC29281Ij.A02(fbUserSession, strA04);
                                Preconditions.checkNotNull(picSquareUrlWithSizeA02);
                                c1cp.A0h = new PicSquare(picSquareUrlWithSizeA02);
                            }
                            Double nullableDouble = ecs.mResultSet.getNullableDouble(i, 16);
                            if (nullableDouble != null) {
                                c1cp.A01 = nullableDouble.floatValue();
                            }
                            String string6 = ecs.mResultSet.getString(i, 3);
                            if (string6 != null) {
                                c1cp.A1X = string6;
                            }
                            boolean z2 = false;
                            c1cp.A1q = AnonymousClass001.A1P(ecs.mResultSet.getInteger(i, 31), 2);
                            c1cp.A2A = AnonymousClass001.A1P(ecs.mResultSet.getInteger(i, 31), 1);
                            C478028m.A03(c1cp, ecs.mResultSet.getInteger(i, 14));
                            c1cp.A0j = C2LF.A00(ecs.mResultSet.getNullableInteger(i, 36));
                            Long nullableLong2 = ecs.mResultSet.getNullableLong(i, 32);
                            if (nullableLong2 != null) {
                                c1cp.A0E = nullableLong2.longValue();
                            }
                            Long nullableLong3 = ecs.mResultSet.getNullableLong(i, 40);
                            if (nullableLong3 != null) {
                                c1cp.A0F = nullableLong3.longValue();
                            }
                            long[] jArr = new long[2];
                            jArr[0] = nullableLong2 == null ? 0L : nullableLong2.longValue();
                            jArr[1] = nullableLong3 != null ? nullableLong3.longValue() : 0L;
                            Capabilities capabilitiesA03 = Capabilities.A01.A03(jArr);
                            c1cp.A2J = capabilitiesA03.A00(26);
                            Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(i, 39);
                            if (nullableBoolean != null) {
                                boolean z3 = nullableBoolean.booleanValue();
                                c1cp.A23 = z3;
                                c1cp.A2M = capabilitiesA03.A00(23);
                                Long nullableLong4 = ecs.mResultSet.getNullableLong(i, 45);
                                if (nullableLong4 != null) {
                                    c1cp.A0G = nullableLong4.longValue();
                                }
                                c1cp.A1i = ecs.mResultSet.getBoolean(i, 46);
                                Integer nullableInteger = ecs.mResultSet.getNullableInteger(i, 55);
                                if (nullableInteger == null) {
                                    z = false;
                                    c1cp.A27 = z;
                                    if (nullableInteger != null && nullableInteger.intValue() == 22) {
                                        z2 = true;
                                    }
                                    c1cp.A2K = z2;
                                    builder.add((Object) new User(c1cp));
                                } else {
                                    int iIntValue = nullableInteger.intValue();
                                    if (iIntValue == 4) {
                                        c1cp.A1W = "NeoApprovedUser";
                                        c1cp.A2G = true;
                                    } else {
                                        z = true;
                                        if (iIntValue != 20) {
                                        }
                                        c1cp.A27 = z;
                                        if (nullableInteger != null) {
                                            z2 = true;
                                        }
                                        c1cp.A2K = z2;
                                        builder.add((Object) new User(c1cp));
                                    }
                                    z = false;
                                    c1cp.A27 = z;
                                    if (nullableInteger != null) {
                                    }
                                    c1cp.A2K = z2;
                                    builder.add((Object) new User(c1cp));
                                }
                            }
                        }
                    }
                }
                ((G9E) c475527g.A02.get()).A00(c31768EsK2, "msys contact list created");
                return builder.build();
            }
        }, new C2C3(c1070751eA07), (Executor) C272118f.A01(16422));
    }

    public SettableFuture A06(C477928l c477928l) {
        Object obj = this.A06.get();
        SettableFuture settableFuture = new SettableFuture();
        A03(c477928l, this, new C62962t4(2, this, settableFuture, obj, c477928l), null);
        return settableFuture;
    }

    public void A07(HNC hnc, ImmutableList immutableList) {
        A08(hnc, immutableList, false, false);
    }

    public void A08(HNC hnc, ImmutableList immutableList, boolean z, boolean z2) {
        C478128n c478128n = (C478128n) this.A05.get();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        int i = z ? SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE : 0;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c478128n.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
        if (!interfaceExecutorC879147rARm.CtE(new C478328p(mailboxFutureImpl, c478128n, null, null, null, null, immutableListM410of, immutableListM410of2, immutableList, i, 0, -1, false, false, false, false, false, false, true))) {
            mailboxFutureImpl.cancel(false);
        }
        mailboxFutureImpl.addResultCallback((Executor) C272118f.A01(z2 ? 16414 : 16422), new ECY(this, hnc, 8));
    }

    public void A09(Long l, String str) {
        MailboxFeature mailboxFeature = (MailboxFeature) this.A04.get();
        long jLongValue = l.longValue();
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeature);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        if (interfaceExecutorC879147rA0I.CtE(new L9E(mailboxFeature, mailboxFutureImplA04, str, 0, jLongValue))) {
            return;
        }
        mailboxFutureImplA04.A08();
    }
}
