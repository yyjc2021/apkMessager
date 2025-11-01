package com.facebook.messaging.inbox.jewel.data;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelClientNotificationDataSource;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelServerNotificationDataSource;
import com.facebook.messaging.inbox.jewel.plugins.mention.resultstransformer.MentionJewelResultsTransformer;
import com.facebook.messaging.inbox.jewel.plugins.privacycheckup.resultstransformer.PrivacyCheckupJewelResultsTransformer;
import com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer.ReplyReminderJewelResultsTransformer;
import com.facebook.messaging.inbox.jewel.plugins.replyreminder.resultstransformer.ReplyReminderJewelResultsTransformer$transformAll$1;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC061004r;
import p000X.AbstractC12100Xa;
import p000X.AbstractC122415pY;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC56223RyW;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass533;
import p000X.B2K;
import p000X.C02M;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CT;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0zg;
import p000X.C122425pZ;
import p000X.C122435pa;
import p000X.C122445pb;
import p000X.C122455pc;
import p000X.C122675pz;
import p000X.C123175r0;
import p000X.C123185r1;
import p000X.C123195r2;
import p000X.C123205r3;
import p000X.C158057bA;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C22451Alr;
import p000X.C22494AmY;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28140DNp;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C2KS;
import p000X.C35153GlS;
import p000X.C4C0;
import p000X.C4M9;
import p000X.C4YS;
import p000X.C57122h6;
import p000X.C5qI;
import p000X.C62112rg;
import p000X.C81123pj;
import p000X.C81133pk;
import p000X.C81143pl;
import p000X.EAC;
import p000X.EnumC122785qF;
import p000X.EnumC131656Hr;
import p000X.EnumC25962CLi;
import p000X.EnumC81693qi;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC93374Yx;
import p000X.S9W;

/* loaded from: classes3.dex */
public final class JewelDataProvider {
    public int A00;
    public Long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public long A05;
    public String A06;
    public String A07;
    public final Context A08;
    public final FbUserSession A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C81143pl A0H;
    public final Set A0I;
    public final Set A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C81123pj A0M;

    public JewelDataProvider(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A09 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A08 = contextA00;
        this.A0K = C273318u.A00(67974);
        this.A0D = AbstractC29061Hl.A00(contextA00, fbUserSession, 67961);
        this.A0C = C273518x.A00(131160);
        this.A0G = C273318u.A01(contextA00, 67054);
        this.A0L = AbstractC29061Hl.A00(contextA00, fbUserSession, 82343);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 131382);
        this.A0F = C273318u.A00(82697);
        this.A0E = C273318u.A00(82699);
        this.A0A = C273318u.A00(82698);
        this.A0M = new C81123pj(this);
        this.A0I = AbstractC061004r.A0G(new String[]{"marketplace_buyer_message_received_reminder", "msgr_e2ee_message_reminder", "messenger_community_digest", "messenger_om_missed_call"});
        this.A0J = new LinkedHashSet();
        this.A0H = new C81143pl(contextA00, fbUserSession, new C81133pk(this));
        this.A05 = -1L;
    }

    public static final EAC A00(JewelDataProvider jewelDataProvider, EnumC122785qF enumC122785qF) {
        EAC eac;
        int iOrdinal = enumC122785qF.ordinal();
        if (iOrdinal == 0) {
            eac = jewelDataProvider.A0H;
        } else if (iOrdinal == 1) {
            eac = (JewelClientNotificationDataSource) C273418w.A0D(jewelDataProvider.A0E);
        } else if (iOrdinal == 2) {
            eac = (JewelServerNotificationDataSource) C273418w.A0D(jewelDataProvider.A0F);
        } else {
            if (iOrdinal != 3) {
                throw new C0zg();
            }
            eac = (C28140DNp) C273418w.A0D(jewelDataProvider.A0A);
        }
        return eac;
    }

    public static final AnonymousClass533 A01(JewelDataProvider jewelDataProvider) {
        return (AnonymousClass533) jewelDataProvider.A0L.A00.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(C122675pz c122675pz, JewelDataProvider jewelDataProvider, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451Alr;
        Object l;
        if (C22451Alr.A01(47, interfaceC09350Kg)) {
            c22451Alr = (C22451Alr) interfaceC09350Kg;
            int i = c22451Alr.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451Alr.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451Alr = new C22451Alr(jewelDataProvider, interfaceC09350Kg, 47);
            }
        }
        Object objA00 = c22451Alr.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451Alr.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (c122675pz.A00 == C0RG.A01) {
                l = new Long(TimeUnit.MILLISECONDS.toMicros(C273418w.A00(jewelDataProvider.A0C)));
            } else {
                l = jewelDataProvider.A06;
                if (l == null) {
                    return C17700kr.A00;
                }
            }
            A01(jewelDataProvider).A00(true);
            JewelClientNotificationDataSource jewelClientNotificationDataSource = (JewelClientNotificationDataSource) C273418w.A0D(jewelDataProvider.A0E);
            FbUserSession fbUserSession = jewelDataProvider.A09;
            String string = l.toString();
            c22451Alr.A01 = jewelDataProvider;
            c22451Alr.A00 = 1;
            objA00 = jewelClientNotificationDataSource.A00(fbUserSession, string, c22451Alr, 20);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            jewelDataProvider = (JewelDataProvider) c22451Alr.A01;
            C0AX.A01(objA00);
        }
        List list = (List) objA00;
        C5qI c5qI = (C5qI) AbstractC12100Xa.A0X(list);
        jewelDataProvider.A06 = c5qI != null ? new Long(c5qI.A06).toString() : null;
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(C122675pz c122675pz, JewelDataProvider jewelDataProvider, InterfaceC09350Kg interfaceC09350Kg) {
        C4M9 c4m9;
        String str;
        if (interfaceC09350Kg instanceof C4M9) {
            c4m9 = (C4M9) interfaceC09350Kg;
            if (c4m9.f340$t == 0) {
                int i = c4m9.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c4m9.A00 = i - Integer.MIN_VALUE;
                } else {
                    c4m9 = new C4M9(jewelDataProvider, interfaceC09350Kg);
                }
            }
        }
        Object objA00 = c4m9.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c4m9.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (c122675pz.A00 == C0RG.A01) {
                str = "";
            } else {
                str = jewelDataProvider.A07;
                if (str == null) {
                    return C17700kr.A00;
                }
            }
            A01(jewelDataProvider).A00(true);
            JewelServerNotificationDataSource jewelServerNotificationDataSource = (JewelServerNotificationDataSource) C273418w.A0D(jewelDataProvider.A0F);
            Context context = jewelDataProvider.A08;
            FbUserSession fbUserSession = jewelDataProvider.A09;
            c4m9.A01 = jewelDataProvider;
            c4m9.A00 = 1;
            objA00 = jewelServerNotificationDataSource.A00(context, fbUserSession, str, c4m9, 20);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            jewelDataProvider = (JewelDataProvider) c4m9.A01;
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
        }
        List list = (List) objA00;
        C5qI c5qI = (C5qI) AbstractC12100Xa.A0X(list);
        jewelDataProvider.A07 = c5qI != null ? new Long(c5qI.A06).toString() : null;
        return list;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x003a, code lost:
    
        if (r1 == 0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x003c, code lost:
    
        if (0 != 0) goto L158;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:144:0x003c, B:145:0x003f], limit reached: 130 */
    /* JADX WARN: Path cross not found for [B:145:0x003f, B:144:0x003c], limit reached: 130 */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x01f7 A[RETURN] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.3pj] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26, types: [X.5qI] */
    /* JADX WARN: Type inference failed for: r1v27, types: [X.7bA] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:164:0x00b5 -> B:143:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(JewelDataProvider jewelDataProvider, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C123175r0 c123175r0;
        C123205r3 c123205r3;
        C1YE c1ye;
        char c;
        Iterator it;
        Collection arrayList;
        Iterator it2;
        List list2 = list;
        if (interfaceC09350Kg instanceof C123175r0) {
            c123175r0 = (C123175r0) interfaceC09350Kg;
            int i = c123175r0.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c123175r0.label = i - Integer.MIN_VALUE;
            } else {
                c123175r0 = new C123175r0(jewelDataProvider, interfaceC09350Kg);
            }
        }
        ?? A01 = c123175r0.result;
        C0AY c0ay = C0AY.A02;
        int i2 = c123175r0.label;
        if (i2 == 0) {
            if (A01 instanceof C0AK) {
                C0AX.A01(A01);
            }
            c123205r3 = new C123205r3((C123185r1) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_resultstransformer_JewelResultsTransformerInterfaceSpec", "All", new Object[]{jewelDataProvider.A09, jewelDataProvider.A0M}));
            C123195r2 c123195r2 = c123205r3.A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            c1ye = c123195r2.A07;
            c1ye.A05("messaging.inbox.jewel.resultstransformer.JewelResultsTransformerInterfaceSpec", "transformAll");
            try {
                int i3 = c123195r2.A00;
                if (i3 == -1) {
                    i3 = C123195r2.A02(c123195r2) ? 1 : 0;
                    if (C123195r2.A00(c123195r2)) {
                        i3++;
                    }
                    if (C123195r2.A01(c123195r2)) {
                        i3++;
                    }
                    c123195r2.A00 = i3;
                }
                ArrayList arrayList2 = new ArrayList(i3);
                if (C123195r2.A02(c123195r2)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.inbox.jewel.replyreminder.resultstransformer.ReplyReminderJewelResultsTransformer", "transformAll");
                    try {
                        try {
                            c = 1;
                            ReplyReminderJewelResultsTransformer replyReminderJewelResultsTransformer = c123195r2.A03;
                            C24750yX.A0G(list2, 0);
                            arrayList2.add(new ReplyReminderJewelResultsTransformer$transformAll$1(replyReminderJewelResultsTransformer, list2));
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, 820237276);
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } else {
                    c = 1;
                }
                if (C123195r2.A01(c123195r2)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.inbox.jewel.privacycheckup.resultstransformer.PrivacyCheckupJewelResultsTransformer", "transformAll");
                    while (c < 2) {
                        arrayList2.add(null);
                        c = 2;
                    }
                    PrivacyCheckupJewelResultsTransformer privacyCheckupJewelResultsTransformer = c123195r2.A02;
                    C24750yX.A0G(list2, 0);
                    arrayList2.add(new C35153GlS(privacyCheckupJewelResultsTransformer, list2));
                    C18P.A18(c1ye);
                }
                while (true) {
                    int size = arrayList2.size();
                    int i4 = c123195r2.A00;
                    if (i4 == -1) {
                        i4 = C123195r2.A02(c123195r2) ? 1 : 0;
                        if (C123195r2.A00(c123195r2)) {
                            i4++;
                        }
                        if (C123195r2.A01(c123195r2)) {
                            i4++;
                        }
                        c123195r2.A00 = i4;
                    }
                    if (size >= i4) {
                        break;
                    }
                    arrayList2.add(null);
                }
                c1ye.A00();
                it = arrayList2.iterator();
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        } else if (i2 == 1) {
            it = (Iterator) c123175r0.L$2;
            c123205r3 = (C123205r3) c123175r0.L$1;
            list2 = (List) c123175r0.L$0;
            C0AX.A01(A01);
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            it2 = (Iterator) c123175r0.L$2;
            arrayList = (Collection) c123175r0.L$1;
            c123205r3 = (C123205r3) c123175r0.L$0;
            C0AX.A01(A01);
        }
        while (it.hasNext()) {
            InterfaceC93374Yx interfaceC93374Yx = (InterfaceC93374Yx) it.next();
            if (interfaceC93374Yx != null) {
                c123175r0.L$0 = list2;
                c123175r0.L$1 = c123205r3;
                c123175r0.L$2 = it;
                c123175r0.label = 1;
                if (interfaceC93374Yx.DFa(c123175r0) == c0ay) {
                    return c0ay;
                }
            }
        }
        arrayList = new ArrayList();
        it2 = list2.iterator();
        if (!it2.hasNext()) {
            A01 = (C5qI) it2.next();
            String str = A01.A04;
            C123195r2 c123195r22 = c123205r3.A00.A00;
            AtomicInteger atomicInteger2 = C1Y5.A04;
            atomicInteger2.getAndIncrement();
            c1ye = c123195r22.A07;
            c1ye.A05("messaging.inbox.jewel.resultstransformer.JewelResultsTransformerInterfaceSpec", "transform");
            if (str.equals("messenger_mention") && C123195r2.A00(c123195r22)) {
                atomicInteger2.getAndIncrement();
                c1ye.A04("messaging.inbox.jewel.mention.resultstransformer.MentionJewelResultsTransformer", "transform");
                try {
                    try {
                        MentionJewelResultsTransformer mentionJewelResultsTransformer = c123195r22.A01;
                        c1ye.A00();
                        if (1 != 0) {
                            c123175r0.L$0 = c123205r3;
                            c123175r0.L$1 = arrayList;
                            c123175r0.L$2 = it2;
                            c123175r0.label = 2;
                            String strA02 = C158057bA.A00.A02(A01, AnonymousClass000.A00(243));
                            A01 = 0;
                            Boolean boolValueOf = strA02 != null ? Boolean.valueOf(Boolean.parseBoolean(strA02)) : null;
                            if (C24750yX.areEqual(boolValueOf, true)) {
                                A01 = MentionJewelResultsTransformer.A00(A01, mentionJewelResultsTransformer, c123175r0);
                            } else if (C24750yX.areEqual(boolValueOf, C18N.A0g())) {
                                A01 = MentionJewelResultsTransformer.A01(A01, mentionJewelResultsTransformer, c123175r0);
                            } else {
                                mentionJewelResultsTransformer.A01.A00(A01);
                            }
                            if (A01 == c0ay) {
                                return c0ay;
                            }
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            } else {
                c1ye.A00();
            }
            arrayList.add(A01);
            if (!it2.hasNext()) {
                return arrayList;
            }
        }
    }

    public static final void A05(JewelDataProvider jewelDataProvider) {
        jewelDataProvider.A0K.A00.get();
    }

    public static final void A06(JewelDataProvider jewelDataProvider) {
        boolean z = jewelDataProvider.A07() > 0;
        C0M4 c0m4 = jewelDataProvider.A0D.A00;
        if (z != (((C4C0) c0m4.get()).A00.A00 > 0)) {
            ((C57122h6) c0m4.get()).A02.D60(Integer.valueOf((int) jewelDataProvider.A07()));
        }
    }

    public final long A07() {
        return this.A0J.size() + this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c A[Catch: all -> 0x0069, TryCatch #0 {all -> 0x0069, blocks: (B:22:0x0008, B:24:0x000d, B:25:0x0010, B:27:0x002a, B:29:0x0041, B:30:0x005c), top: B:37:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A08() {
        int i;
        C02M.A05("JewelDataProvider.prefetch", -1948917953);
        try {
            if (this.A02) {
                this.A03 = true;
                i = 1565918548;
            } else {
                long jA00 = C273418w.A00(this.A0C);
                A05(this);
                if (C18N.A1X(C1CO.A0A(this.A09), 36323646523920755L)) {
                    long j = this.A05;
                    A05(this);
                    if (jA00 > j + C18N.A0B(C1CO.A08(), 36605121501076952L)) {
                        this.A05 = jA00;
                        AbstractC42681u7.A02(null, null, new C22494AmY(this, null, 20), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                        i = -1961615190;
                    } else {
                        this.A05 = jA00;
                        i = -249174894;
                    }
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1446633736);
            throw th;
        }
    }

    public final void A09(C5qI c5qI, EnumC25962CLi enumC25962CLi, int i, boolean z) {
        C24750yX.A0G(c5qI, 0);
        if (c5qI.A02()) {
            FbUserSession fbUserSession = this.A09;
            Long lValueOf = Long.valueOf(A07());
            String str = c5qI.A0A;
            String str2 = c5qI.A0B;
            String str3 = c5qI.A04;
            boolean z2 = !c5qI.A02();
            String str4 = enumC25962CLi != null ? enumC25962CLi.logTag : null;
            String strA00 = c5qI.A00();
            Long lValueOf2 = Long.valueOf(i);
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC122415pY.A01), AbstractC93724aA.A00(178));
            if (c62112rgA0A.isSampled()) {
                C2KO c2ko = z ? C2KO.A0a : C2KO.A0i;
                C122425pZ c122425pZ = new C122425pZ();
                c122425pZ.A01(C2KN.A0F, "major_surface");
                c122425pZ.A01(c2ko, "minor_surface");
                c122425pZ.A01(EnumC131656Hr.A0C, "entry_point");
                C122435pa c122435pa = new C122435pa();
                c122435pa.A06("count", lValueOf);
                C122445pb c122445pb = new C122445pb();
                c122445pb.A01(EnumC81693qi.A1A, "type");
                S9W s9w = new S9W();
                s9w.A07("id", str);
                s9w.A07(AbstractC56223RyW.A00(129), str2);
                s9w.A07(AbstractC56223RyW.A00(168), AbstractC122415pY.A00);
                s9w.A07("type", str3);
                s9w.A03("read_status", Boolean.valueOf(z2));
                s9w.A07("section", str4);
                s9w.A07("target_id", strA00);
                B2K b2k = new B2K();
                b2k.A06("absolute_position", lValueOf2);
                C122455pc c122455pc = new C122455pc();
                c122455pc.A01(C2KS.A0N, "type");
                c122455pc.A02(c122435pa, "badging");
                c122455pc.A02(c122445pb, "button");
                c122455pc.A02(s9w, C18M.A00(207));
                c122455pc.A02(b2k, "ranking");
                c62112rgA0A.A0C();
                C62112rg.A01(c122425pZ, c122455pc, c62112rgA0A);
                c62112rgA0A.Beo();
            }
            EnumC122785qF enumC122785qF = c5qI.A07;
            Iterator it = (enumC122785qF == EnumC122785qF.A02 ? C17700kr.A00 : C24750yX.A07(str)).iterator();
            while (it.hasNext()) {
                A0A(AnonymousClass001.A0h(it), C4YS.A00);
            }
            EAC eacA00 = A00(this, enumC122785qF);
            if (enumC122785qF.ordinal() != 0 || z) {
                eacA00.BiJ(this.A08, fbUserSession, c5qI);
            }
        }
    }

    public final void A0A(String str, Function1 function1) {
        Object value;
        ArrayList arrayListA1R;
        C24750yX.A0G(str, 0);
        C0WC c0wc = A01(this).A03;
        do {
            value = c0wc.getValue();
            List<C5qI> list = (List) value;
            arrayListA1R = AnonymousClass177.A1R(list);
            for (C5qI c5qI : list) {
                if (C24750yX.areEqual(c5qI.A0A, str)) {
                    String str2 = c5qI.A0A;
                    String str3 = c5qI.A0B;
                    String str4 = c5qI.A04;
                    EnumC122785qF enumC122785qF = c5qI.A07;
                    String str5 = c5qI.A05;
                    String str6 = c5qI.A03;
                    String str7 = c5qI.A0C;
                    String str8 = c5qI.A0D;
                    Integer num = c5qI.A08;
                    long j = c5qI.A06;
                    long j2 = c5qI.A01;
                    long j3 = c5qI.A00;
                    String str9 = c5qI.A0E;
                    String str10 = c5qI.A09;
                    String str11 = c5qI.A02;
                    C24750yX.A0G(str2, 0);
                    C24750yX.A0G(str3, 1);
                    C24750yX.A0J(str4, enumC122785qF);
                    C18P.A1K(str5, str6);
                    C24750yX.A0G(str7, 6);
                    C24750yX.A0G(num, 8);
                    c5qI = new C5qI(enumC122785qF, num, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, j, j2, j3);
                    function1.invoke(c5qI);
                }
                arrayListA1R.add(c5qI);
            }
        } while (!c0wc.AH4(value, arrayListA1R));
    }
}
