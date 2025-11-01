package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.Gqi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35361Gqi implements HQE {
    public static final Function A0B = new H75(12);
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public ClientDataSourceIdentifier A04;
    public C2B8 A05;
    public Function A06;
    public ImmutableList A07;
    public ImmutableList A08;
    public InterfaceC12750aj A09;
    public InterfaceC12750aj A0A;

    @Override // p000X.HQE
    public DataSourceIdentifier Aie() {
        return null;
    }

    @Override // p000X.HQE
    public /* bridge */ /* synthetic */ ImmutableList BAs(G65 g65, Object obj) {
        ImmutableList immutableListA00;
        ImmutableList immutableListA0n;
        ImmutableList immutableListA0n2;
        C30246EEu c30246EEuA03;
        String str = (String) obj;
        synchronized (this) {
            if (AbstractC29281Ij.A09(str)) {
                immutableListA0n2 = ImmutableList.m410of();
            } else {
                String strTrim = str.trim();
                G47 g47 = (G47) this.A02.get();
                FbUserSession fbUserSession = this.A01;
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C0M4 c0m4 = g47.A02;
                c0m4.get();
                int iA00 = ECG.A00();
                C81243pv c81243pvCfH = null;
                try {
                    try {
                        c81243pvCfH = ((HOL) g47.A04.get()).CfH();
                        C2L6 c2l6A0v = AbstractC93734aB.A0v();
                        c2l6A0v.A0r("query", strTrim);
                        C35700Gyz c35700Gyz = new C35700Gyz(g47);
                        ((GDB) c0m4.get()).A02("BlendedSearchMqttFetcher", "fetch", iA00);
                        C0M4 c0m42 = g47.A01;
                        long jA0D = C18P.A0D(c0m42);
                        GKF gkfA04 = c81243pvCfH.A04(c35700Gyz, c2l6A0v, "/universal_search_generative_ranking_publish_to_server", "/universal_search_generative_ranking_publish_to_client", 1000L);
                        long jA0D2 = C18P.A0D(c0m42);
                        g47.A03.get();
                        Object obj2 = gkfA04.A03;
                        int size = obj2 != null ? ((List) obj2).size() : 0;
                        int length = strTrim != null ? strTrim.length() : 0;
                        long j = jA0D2 - jA0D;
                        boolean z = gkfA04.A04;
                        FO1 fo1 = FO1.UNIVERSAL_SEARCH_QUERY;
                        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), "ranking_group_thread_creation_latency");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A5q(fo1, "surface_name");
                            c62112rgA0A.A6X("suggested_user_count", C18N.A0l(size));
                            c62112rgA0A.A6X("mqtt_latency", Long.valueOf(j));
                            c62112rgA0A.A5N("is_mqtt_successful", Boolean.valueOf(z));
                            c62112rgA0A.A6X("query_length", C18N.A0l(length));
                            c62112rgA0A.Beo();
                        }
                        if (obj2 != null && z) {
                            immutableListM410of = ImmutableList.copyOf((Collection) obj2);
                        }
                        ((GDB) c0m4.get()).A01(iA00);
                    } catch (RuntimeException e) {
                        ((GDB) c0m4.get()).A00(iA00);
                        C18960nH.A0S("BlendedSearchMqttFetcher", e, "onPublish failed.");
                        if (c81243pvCfH != null) {
                        }
                    }
                    c81243pvCfH.A07();
                    if (immutableListM410of.isEmpty()) {
                        immutableListA0n2 = ((C35321Gq3) this.A09.get()).A00(g65, strTrim);
                    } else {
                        ImmutableList.sortedCopyOf(new C36130HFu(this, 3), immutableListM410of);
                        if (immutableListM410of.isEmpty()) {
                            this.A08 = ImmutableList.m410of();
                            this.A07 = ImmutableList.m410of();
                        }
                        ImmutableList.Builder builder = ImmutableList.builder();
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        C4GG it = immutableListM410of.iterator();
                        while (it.hasNext()) {
                            FXw fXw = (FXw) it.next();
                            String str2 = fXw.A02;
                            int i = fXw.A01;
                            if (i == 0) {
                                builder.add((Object) str2);
                            } else if (i == 1) {
                                builder2.add((Object) str2);
                            }
                        }
                        this.A08 = builder.build();
                        this.A07 = builder2.build();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        ImmutableList immutableList = this.A08;
                        if (immutableList.isEmpty()) {
                            immutableListA00 = ImmutableList.m410of();
                        } else {
                            C57082h2 c57082h2 = (C57082h2) AbstractC272018e.A07(this.A00, 65763);
                            c57082h2.A00 = immutableList;
                            FbUserSession fbUserSession2 = this.A01;
                            C24750yX.A0G(fbUserSession2, 0);
                            ImmutableList immutableList2 = c57082h2.A00;
                            if (immutableList2 == null) {
                                immutableListA00 = ImmutableList.m410of();
                                C24750yX.A0F(immutableListA00);
                            } else {
                                immutableListA00 = C57082h2.A00(fbUserSession2, c57082h2, UserKey.A03(immutableList2));
                            }
                        }
                        C4GG it2 = immutableListA00.iterator();
                        while (it2.hasNext()) {
                            User userA0Z = C18N.A0Z(it2);
                            mapA0w.put(userA0Z.A17, userA0Z);
                        }
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        ImmutableList immutableList3 = this.A07;
                        if (immutableList3.isEmpty()) {
                            immutableListA0n = ImmutableList.m410of();
                        } else {
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) new C36721iF(A0B, immutableList3));
                            FbUserSession fbUserSession3 = this.A01;
                            Context context = this.A00;
                            immutableListA0n = ECH.A0n(((C100914nU) C1C7.A02(context, fbUserSession3, 49389)).A01(ImmutableSet.A08(immutableListCopyOf)), AbstractC88604Ay.A01(((GT2) AbstractC272018e.A07(context, 99426)).A08(immutableList3)).A03(this.A06).A04(Predicates.ObjectPredicate.NOT_NULL).A05());
                        }
                        C4GG it3 = immutableListA0n.iterator();
                        while (it3.hasNext()) {
                            ThreadSummary threadSummaryA0M = C18N.A0M(it3);
                            mapA0w2.put(C18O.A0g(threadSummaryA0M.A0i), threadSummaryA0M);
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        C4GG it4 = immutableListM410of.iterator();
                        while (it4.hasNext()) {
                            FXw fXw2 = (FXw) it4.next();
                            String str3 = fXw2.A02;
                            int i2 = fXw2.A01;
                            if (AnonymousClass001.A1O(i2)) {
                                if (mapA0w.containsKey(str3)) {
                                    User user = (User) mapA0w.get(str3);
                                    if (user.A10 == C0RG.A01) {
                                        c30246EEuA03 = C30246EEu.A03(null, this.A04, C51b.A07, user);
                                        builderA0x.add((Object) c30246EEuA03);
                                    }
                                } else {
                                    arrayListA0t.add(str3);
                                }
                            } else if (i2 == 1) {
                                if (mapA0w2.containsKey(str3)) {
                                    ThreadSummary threadSummary = (ThreadSummary) mapA0w2.get(str3);
                                    c30246EEuA03 = C30246EEu.A00(null, threadSummary, this.A04, C1070551c.A01(threadSummary));
                                    builderA0x.add((Object) c30246EEuA03);
                                } else {
                                    arrayListA0t2.add(str3);
                                }
                            }
                        }
                        immutableListA0n2 = ECH.A0n(builderA0x.build(), ((C35321Gq3) this.A0A.get()).A00(g65, strTrim));
                    }
                } catch (Throwable th) {
                    if (c81243pvCfH != null) {
                        c81243pvCfH.A07();
                    }
                    throw th;
                }
            }
        }
        return immutableListA0n2;
    }

    @Override // p000X.HQE
    public String getFriendlyName() {
        return "MqttDataSource";
    }

    public String toString() {
        return "MqttDataSource";
    }
}
