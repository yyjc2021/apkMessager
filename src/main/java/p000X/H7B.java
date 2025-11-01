package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class H7B implements Function {

    /* renamed from: $t */
    public final int f2023$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public H7B(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2023$t = i;
        this.A02 = obj4;
        this.A03 = obj3;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // com.google.common.base.Function
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        boolean z;
        ImmutableList immutableListA01;
        switch (this.f2023$t) {
            case 0:
                if (AnonymousClass001.A1U(obj)) {
                    C45611zV c45611zV = (C45611zV) this.A02;
                    FbUserSession fbUserSession = (FbUserSession) this.A03;
                    Context context = (Context) this.A00;
                    ImmutableList immutableList = C45611zV.A0A;
                    c45611zV.A0F(context, null, fbUserSession, C0RG.A0O);
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                G2v g2v = (G2v) obj;
                GQG gqg = (GQG) this.A03;
                ImmutableCollection immutableCollection = (ImmutableCollection) this.A00;
                C24750yX.A0F(g2v);
                List list = (List) this.A02;
                List list2 = (List) this.A01;
                ImmutableList immutableList2 = g2v.A01;
                HashSet hashSetA0x = AnonymousClass001.A0x();
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        hashSetA0x.add(ECG.A14(it));
                    }
                }
                if (list2 != null) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        hashSetA0x2.add(ECG.A14(it2));
                    }
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(immutableCollection);
                ImmutableList.Builder builder = ImmutableList.builder();
                C06A c06aA0E = ECF.A0E(0);
                C06A c06aA0E2 = ECF.A0E(0);
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                boolean z2 = false;
                boolean z3 = false;
                while (c4ggA0e.hasNext()) {
                    FSz fSz = (FSz) c4ggA0e.next();
                    if (fSz instanceof F2s) {
                        if (!z2) {
                            boolean zIsEmpty = immutableList2.isEmpty();
                            if (gqg.A05.length() != 0 || z3 || zIsEmpty) {
                                F2s f2s = (F2s) fSz;
                                C24750yX.A0G(f2s, 0);
                                DataSourceIdentifier dataSourceIdentifier = f2s.A02;
                                if (!(dataSourceIdentifier == ClientDataSourceIdentifier.A07 || dataSourceIdentifier == ClientDataSourceIdentifier.A08)) {
                                    User user = f2s.A05;
                                    c06aA0E.put(user.A17, new F2s(f2s.A01, ClientDataSourceIdentifier.A0x, f2s.A03, f2s.A04, user));
                                }
                            }
                        }
                    } else if (fSz instanceof F2r) {
                        EL0 el0 = (EL0) ((F2r) fSz).A01;
                        if (el0 != null) {
                            AbstractC33240FmG abstractC33240FmG = AbstractC33240FmG.$redex_init_class;
                            int iOrdinal = el0.ordinal();
                            if (iOrdinal == 4) {
                                builder.add((Object) fSz);
                                arrayListA0v.remove(fSz);
                                z2 = true;
                            } else if (iOrdinal != 1) {
                                z2 = false;
                                z3 = true;
                            } else {
                                builder.add((Object) fSz);
                                arrayListA0v.remove(fSz);
                                z2 = false;
                            }
                        }
                    } else {
                        if (z2 && (fSz instanceof F2q)) {
                            builder.add((Object) fSz);
                        } else if (fSz instanceof F2q) {
                            F2q f2q = (F2q) fSz;
                            ThreadSummary threadSummary = f2q.A01;
                            if (threadSummary.A0i.A12()) {
                                C4GG c4ggA0e2 = C18N.A0e(threadSummary.A1B);
                                while (c4ggA0e2.hasNext()) {
                                    String strA11 = ECI.A11(c4ggA0e2);
                                    if (strA11 != null && !strA11.equals(gqg.A04)) {
                                        c06aA0E2.put(strA11, f2q);
                                    }
                                }
                            }
                        }
                        arrayListA0v.remove(fSz);
                    }
                }
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C4GG c4ggA0e3 = C18N.A0e(immutableList2);
                while (c4ggA0e3.hasNext()) {
                    String str = ((FVI) c4ggA0e3.next()).A01;
                    if (c06aA0E.get(str) == null) {
                        builder2.add((Object) str);
                    }
                }
                C57082h2 c57082h2 = (C57082h2) AbstractC93754aD.A0l(65763);
                c57082h2.A00 = builder2.build();
                FbUserSession fbUserSession2 = gqg.A00;
                C24750yX.A0G(fbUserSession2, 0);
                ImmutableList immutableList3 = c57082h2.A00;
                if (immutableList3 == null) {
                    immutableListA01 = ImmutableList.m410of();
                    C24750yX.A0F(immutableListA01);
                } else {
                    immutableListA01 = c57082h2.A01(fbUserSession2, UserKey.A03(immutableList3));
                }
                C4GG c4ggA0e4 = C18N.A0e(immutableListA01);
                while (c4ggA0e4.hasNext()) {
                    User userA0Z = C18N.A0Z(c4ggA0e4);
                    c06aA0E.put(userA0Z.A17, new F2s(null, ClientDataSourceIdentifier.A0x, ECF.A0t(userA0Z), EL0.A0X, userA0Z));
                }
                c06aA0E.keySet().removeAll(hashSetA0x2);
                c06aA0E2.keySet().removeAll(hashSetA0x2);
                C4GG c4ggA0e5 = C18N.A0e(immutableList2);
                while (c4ggA0e5.hasNext()) {
                    String str2 = ((FVI) c4ggA0e5.next()).A01;
                    Object obj2 = c06aA0E.get(str2);
                    if (obj2 != null && !hashSetA0x.contains(str2)) {
                        builder.add(obj2);
                        c06aA0E.remove(str2);
                    }
                    Object obj3 = c06aA0E2.get(str2);
                    if (obj3 != null) {
                        builder.add(obj3);
                        c06aA0E2.remove(str2);
                    }
                }
                Iterator itA0z = C18N.A0z(arrayListA0v);
                boolean z4 = false;
                while (itA0z.hasNext()) {
                    FSz fSz2 = (FSz) itA0z.next();
                    if (fSz2 instanceof F2s) {
                        F2s f2s2 = (F2s) fSz2;
                        C24750yX.A0G(f2s2, 0);
                        DataSourceIdentifier dataSourceIdentifier2 = f2s2.A02;
                        if (!(dataSourceIdentifier2 == ClientDataSourceIdentifier.A07 || dataSourceIdentifier2 == ClientDataSourceIdentifier.A08)) {
                            String str3 = f2s2.A05.A17;
                            if (c06aA0E.get(str3) != null && !hashSetA0x.contains(str3)) {
                                builder.add((Object) fSz2);
                                c06aA0E.remove(str3);
                            }
                            Object obj4 = c06aA0E2.get(str3);
                            if (obj4 != null && !hashSetA0x.contains(str3)) {
                                builder.add(obj4);
                                c06aA0E2.remove(str3);
                            }
                        }
                    }
                    if (!z4) {
                        Iterator itA0z2 = C18N.A0z(hashSetA0x);
                        while (itA0z2.hasNext()) {
                            Object objA0o = C18N.A0o(itA0z2);
                            if (c06aA0E.get(objA0o) != null) {
                                builder.add(c06aA0E.get(objA0o));
                                c06aA0E.remove(objA0o);
                            }
                            if (c06aA0E2.get(objA0o) != null) {
                                builder.add(c06aA0E2.get(objA0o));
                                c06aA0E2.remove(objA0o);
                            }
                        }
                        z4 = true;
                    }
                    builder.add((Object) fSz2);
                }
                Iterator it3 = c06aA0E.entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(it3);
                    Object key = entryA13.getKey();
                    builder.add(entryA13.getValue());
                    if (c06aA0E2.get(key) != null) {
                        builder.add(c06aA0E2.get(key));
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                C273418w.A0D(gqg.A02);
                if (C18N.A1X(C1CO.A08(), 36313948488605672L)) {
                    return immutableCollection;
                }
                C24750yX.A0F(immutableListBuild);
                return immutableListBuild;
            default:
                ImmutableCollection immutableCollection2 = (ImmutableCollection) obj;
                if (immutableCollection2 == null) {
                    return ImmutableList.m410of();
                }
                C06A c06aA0E3 = ECF.A0E(immutableCollection2.size());
                C4GG c4ggA0e6 = C18N.A0e(immutableCollection2);
                while (c4ggA0e6.hasNext()) {
                    ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e6);
                    if (threadSummaryA0M != null) {
                        C35467Gso c35467Gso = (C35467Gso) this.A03;
                        Context context2 = c35467Gso.A00;
                        C273318u.A05(context2, 99304);
                        if (new GKP(c35467Gso.A01, context2).A01(threadSummaryA0M)) {
                            ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummaryA0M);
                            if (ThreadKey.A0a(threadKeyA0b)) {
                                String strA0n = AbstractC93744aC.A0n(threadKeyA0b);
                                SettableFuture settableFutureA0f = C18N.A0f();
                                ((C52742Wq) C273418w.A0D(c35467Gso.A04)).A0F(new ECr(settableFutureA0f, 92), c35467Gso.A0A, threadKeyA0b.A04);
                                ECS ecs = (ECS) settableFutureA0f.get();
                                ImmutableList.Builder builder3 = ImmutableList.builder();
                                C2MQ c2mqA0n = ECF.A0n(threadSummaryA0M);
                                c2mqA0n.A21 = AbstractC22357AkI.A0z(ecs, 0);
                                String strA10 = AbstractC22357AkI.A10(ecs, 0);
                                if (strA10 != null && strA10.length() != 0) {
                                    Uri uriA04 = null;
                                    try {
                                        uriA04 = C0C4.A04(strA10);
                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                    }
                                    c2mqA0n.A0S = uriA04;
                                }
                                C273418w.A0G(c35467Gso.A09);
                                if (strA10 != null && strA10.length() != 0) {
                                    try {
                                        Uri uriA042 = C0C4.A04(strA10);
                                        if (uriA042 != null) {
                                            builder3.add((Object) uriA042);
                                        }
                                    } catch (SecurityException | UnsupportedOperationException unused2) {
                                    }
                                }
                                String strA0q = AbstractC22357AkI.A0q(ecs, 0);
                                if (strA0q != null && strA0q.length() != 0) {
                                    try {
                                        Uri uriA043 = C0C4.A04(strA0q);
                                        if (uriA043 != null) {
                                            builder3.add((Object) uriA043);
                                        }
                                    } catch (SecurityException | UnsupportedOperationException unused3) {
                                    }
                                }
                                c2mqA0n.A18 = builder3.build();
                                c06aA0E3.put(strA0n, ECF.A0q(c2mqA0n));
                            } else {
                                c06aA0E3.put(String.valueOf(threadKeyA0b.A15() ? threadKeyA0b.A0x() : threadKeyA0b.A0w()), threadSummaryA0M);
                            }
                        }
                    }
                }
                ImmutableList immutableList4 = (ImmutableList) this.A00;
                if (immutableList4 != null && !immutableList4.isEmpty()) {
                    C4GG c4ggA0e7 = C18N.A0e(immutableList4);
                    while (c4ggA0e7.hasNext()) {
                        ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e7);
                        C35467Gso c35467Gso2 = (C35467Gso) this.A03;
                        C24750yX.A0F(threadKeyA0m);
                        SettableFuture settableFutureA0f2 = C18N.A0f();
                        ((C52742Wq) C273418w.A0D(c35467Gso2.A04)).A0F(new ECr(settableFutureA0f2, 91), c35467Gso2.A0A, threadKeyA0m.A04);
                        try {
                            C32249F8a c32249F8a = (C32249F8a) settableFutureA0f2.get();
                            ImmutableList.Builder builder4 = ImmutableList.builder();
                            String string = c32249F8a.mResultSet.getString(0, 17);
                            String string2 = c32249F8a.mResultSet.getString(0, 18);
                            if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                                List listA0M = AbstractC18130li.A0M(string, new char[]{','}, 0);
                                List listA0M2 = AbstractC18130li.A0M(string2, new char[]{','}, 0);
                                int size = listA0M.size();
                                for (int i = 0; i < size; i++) {
                                    C79113lz c79113lzA0l = ECF.A0l();
                                    c79113lzA0l.A0A = UserKey.A00(C18O.A0c(C18N.A0w(listA0M, i)));
                                    c79113lzA0l.A0C = C2LF.A00(ECG.A0n(C18N.A0w(listA0M2, i)));
                                    builder4.add((Object) ECJ.A0J(c79113lzA0l));
                                }
                            }
                            C2MQ c2mq = new C2MQ();
                            c2mq.A0i = threadKeyA0m;
                            c2mq.A0g = ThreadKey.A05(c32249F8a.mResultSet.getLong(0, 13));
                            c2mq.A0c = EnumC28011By.A0E;
                            c2mq.A1s = AbstractC93734aB.A16(c32249F8a, 0, 1);
                            c2mq.A29 = true;
                            c2mq.A21 = AbstractC22357AkI.A0z(c32249F8a, 0);
                            c2mq.A0N = c32249F8a.mResultSet.getLong(0, 14);
                            c2mq.A0D(builder4.build());
                            String strA102 = AbstractC22357AkI.A10(c32249F8a, 0);
                            if (strA102 != null && strA102.length() != 0) {
                                Uri uriA044 = null;
                                try {
                                    uriA044 = C0C4.A04(strA102);
                                } catch (SecurityException | UnsupportedOperationException unused4) {
                                }
                                c2mq.A0S = uriA044;
                            }
                            C273418w.A0G(c35467Gso2.A09);
                            ImmutableList.Builder builder5 = ImmutableList.builder();
                            if (strA102 != null && strA102.length() != 0) {
                                try {
                                    Uri uriA045 = C0C4.A04(strA102);
                                    if (uriA045 != null) {
                                        builder5.add((Object) uriA045);
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused5) {
                                }
                            }
                            String strA0q2 = AbstractC22357AkI.A0q(c32249F8a, 0);
                            if (strA0q2 != null && strA0q2.length() != 0) {
                                try {
                                    Uri uriA046 = C0C4.A04(strA0q2);
                                    if (uriA046 != null) {
                                        builder5.add((Object) uriA046);
                                    }
                                } catch (SecurityException | UnsupportedOperationException unused6) {
                                }
                            }
                            c2mq.A18 = builder5.build();
                            if (strA0q2 != null && strA0q2.length() != 0) {
                                Uri uriA047 = null;
                                try {
                                    uriA047 = C0C4.A04(strA0q2);
                                } catch (SecurityException | UnsupportedOperationException unused7) {
                                }
                                c2mq.A0S = uriA047;
                            }
                            c06aA0E3.put(AbstractC93744aC.A0n(threadKeyA0m), ECF.A0q(c2mq));
                        } catch (Exception unused8) {
                            threadKeyA0m.toString();
                        }
                    }
                }
                ImmutableList.Builder builder6 = ImmutableList.builder();
                C4GG c4ggA0e8 = C18N.A0e((ImmutableCollection) this.A01);
                while (c4ggA0e8.hasNext()) {
                    ThreadKey threadKeyA0m2 = ECF.A0m(c4ggA0e8);
                    C0SJ c0sj = (C0SJ) this.A02;
                    Object obj5 = (c0sj == null || !c0sj.containsKey(threadKeyA0m2)) ? c06aA0E3.get(String.valueOf(threadKeyA0m2.A15() ? threadKeyA0m2.A0x() : threadKeyA0m2.A0w())) : c0sj.get(threadKeyA0m2);
                    if (obj5 != null) {
                        builder6.add(obj5);
                    }
                }
                return builder6.build();
        }
    }
}
