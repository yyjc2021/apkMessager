package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import com.facebook.activation.otms.model.OTMSContextualEntrypoint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.798 */
/* loaded from: classes4.dex */
public abstract class AnonymousClass798 {
    public HOV A00() {
        if (this instanceof C145446qi) {
            return ((C145446qi) this).A03;
        }
        if (this instanceof C145396qd) {
            C145396qd c145396qd = (C145396qd) this;
            C4MP c4mp = (C4MP) C273418w.A0D(c145396qd.A02.A00);
            final Context context = c145396qd.A00;
            final FbUserSession fbUserSession = c145396qd.A01;
            ThreadKey threadKey = c145396qd.A03.A00;
            C5OR.A00(threadKey);
            final ImmutableList immutableListA00 = C145386qc.A00(fbUserSession, threadKey);
            AbstractC272018e.A0F(c4mp);
            try {
                return new HOV(context, fbUserSession, immutableListA00) { // from class: X.6qm
                    public final Context A00;
                    public final FbUserSession A01;
                    public final C273418w A02;
                    public final C273418w A03;
                    public final C273418w A04;
                    public final C273418w A05;
                    public final C273418w A06;
                    public final C273418w A07;
                    public final List A08;

                    {
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        this.A00 = context;
                        this.A01 = fbUserSession;
                        this.A08 = immutableListA00;
                        this.A07 = C273318u.A01(context, 67143);
                        this.A05 = C273318u.A01(context, 67097);
                        this.A02 = C273318u.A00(68595);
                        this.A04 = C273318u.A00(65553);
                        this.A06 = C273318u.A00(83133);
                        this.A03 = C273518x.A00(284);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static final int A00(MigColorScheme migColorScheme, C5O9 c5o9) {
                        if (c5o9 != 0) {
                            ECS ecs = (ECS) c5o9;
                            if (ecs.mResultSet.getCount() > 0) {
                                C33291be c33291be = new C33291be();
                                c33291be.A01 = EnumC84453wE.A03;
                                c33291be.A00 = EnumC84453wE.A02;
                                EnumC84453wE enumC84453wE = (EnumC84453wE) migColorScheme.CsK(c33291be.A00());
                                int count = ecs.mResultSet.getCount();
                                for (int i = 0; i < count; i++) {
                                    if (C24750yX.areEqual(AbstractC114135Xg.A03(ecs.mResultSet.getInteger(i, 8)), enumC84453wE.text)) {
                                        return i;
                                    }
                                }
                            }
                        }
                        return 0;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:124:0x02c5, code lost:
                    
                        if (r4 != 153) goto L110;
                     */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:158:0x0395  */
                    /* JADX WARN: Removed duplicated region for block: B:176:0x0415 A[PHI: r11
                      0x0415: PHI (r11v11 java.lang.Integer) = (r11v10 java.lang.Integer), (r11v10 java.lang.Integer), (r11v9 java.lang.Integer), (r11v8 java.lang.Integer) binds: [B:155:0x038d, B:157:0x0393, B:153:0x0380, B:149:0x0376] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0132  */
                    /* JADX WARN: Type inference failed for: r0v10, types: [X.7jO] */
                    /* JADX WARN: Type inference failed for: r0v19, types: [X.6D5] */
                    /* JADX WARN: Type inference failed for: r0v34, types: [X.6D5] */
                    /* JADX WARN: Type inference failed for: r26v4, types: [java.lang.CharSequence] */
                    /* JADX WARN: Type inference failed for: r2v4, types: [X.6Cy] */
                    /* JADX WARN: Type inference failed for: r3v0, types: [X.AcA] */
                    /* JADX WARN: Type inference failed for: r6v2, types: [X.7ko] */
                    /* JADX WARN: Type inference failed for: r8v0 */
                    /* JADX WARN: Type inference failed for: r8v1, types: [X.5O9] */
                    /* JADX WARN: Type inference failed for: r8v4 */
                    /* JADX WARN: Type inference failed for: r8v5 */
                    @Override // p000X.HOV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) throws Resources.NotFoundException {
                        C112255Nq c112255Nq;
                        C112265Nr c112265Nr;
                        C5O7 c5o7;
                        ImmutableList immutableListA08;
                        boolean z;
                        String strA01;
                        String str;
                        long j;
                        long jLongValue;
                        String string;
                        String strA012;
                        int iA00;
                        HeterogeneousMap heterogeneousMapA00;
                        Integer nullableInteger;
                        C186318pn c186318pn = (C186318pn) obj;
                        Integer numValueOf = null;
                        Context context2 = this.A00;
                        ThreadViewColorScheme threadViewColorScheme = (ThreadViewColorScheme) C273318u.A05(context2, 66153);
                        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
                        C24750yX.A0C(migColorScheme);
                        if (c186318pn != null && (c112255Nq = (C112255Nq) c186318pn.A00) != null && (c112265Nr = c112255Nq.A00) != null && (c5o7 = (C5O7) c112265Nr.A04) != null) {
                            ?? r0 = c5o7.A04;
                            ECS ecs = (ECS) r0;
                            ECS ecs2 = 0;
                            ecs2 = 0;
                            if (ecs.mResultSet.getCount() > 0) {
                                Object obj3 = (C5O9) c186318pn.A01;
                                if (obj3 != null && ((ECS) obj3).mResultSet.getCount() > 0) {
                                    ecs2 = obj3;
                                }
                                int iA01 = C5OR.A01(r0);
                                String string2 = ecs.mResultSet.getString(0, 114);
                                ?? r3 = c5o7.A02;
                                ECS ecs3 = (ECS) r3;
                                boolean z2 = true;
                                if (ecs3.mResultSet.getCount() != 1 || (iA01 != 15 && iA01 != 1)) {
                                    z2 = false;
                                }
                                C0M4 c0m4 = this.A05.A00;
                                ?? r02 = (C6D5) c0m4.get();
                                FbUserSession fbUserSession2 = this.A01;
                                if (z2) {
                                    immutableListA08 = ImmutableList.m411of((Object) r02.A07(r3, 0, iA01));
                                    C24750yX.A0C(immutableListA08);
                                } else {
                                    immutableListA08 = r02.A08(fbUserSession2, r3, iA01);
                                }
                                if (!immutableListA08.isEmpty() || iA01 == 2 || iA01 == 18 || iA01 == 27 || iA01 == 152 || iA01 == 202) {
                                    boolean z3 = immutableListA08.size() == 1;
                                    Capabilities capabilitiesA00 = ((C130706Cy) this.A02.A00.get()).A00(r0, immutableListA08);
                                    C4A5 c4a5A03 = C1CO.A03();
                                    Long nullableLong = ecs.mResultSet.getNullableLong(0, 10);
                                    long jLongValue2 = nullableLong != null ? nullableLong.longValue() : 0L;
                                    C0M4 c0m42 = this.A03.A00;
                                    if (((C0C9) c0m42.get()).A05(jLongValue2)) {
                                        z = C18N.A1X(c4a5A03, 72342036837048479L);
                                    }
                                    String string3 = ecs.mResultSet.getString(0, 32);
                                    if (string3 == null || string3.length() == 0 || (ecs3.mResultSet.getCount() == 1 && (iA01 == 15 || iA01 == 1))) {
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        Iterator it = immutableListA08.iterator();
                                        while (it.hasNext()) {
                                            C5W0 c5w0 = (C5W0) it.next();
                                            C24750yX.A0F(c5w0);
                                            String str2 = c5w0.A08;
                                            if (str2 == null && (str2 = c5w0.A0A) == null) {
                                                str2 = c5w0.A07;
                                                C24750yX.A0C(str2);
                                            }
                                            arrayListA0t.add(str2);
                                        }
                                        if (!arrayListA0t.isEmpty()) {
                                            strA01 = ((C53762aQ) C273418w.A0D(this.A04)).A01(arrayListA0t);
                                        } else if (C18N.A04(ecs3) < 1 || !(iA01 == 2 || iA01 == 202)) {
                                            strA01 = "";
                                        } else {
                                            C5W0 c5w0A07 = ((C6D5) c0m4.get()).A07(r3, 0, iA01);
                                            strA01 = c5w0A07.A08;
                                            if (strA01 == null && (strA01 = c5w0A07.A0A) == null) {
                                                strA01 = c5w0A07.A07;
                                                C24750yX.A0C(strA01);
                                            }
                                        }
                                    } else {
                                        strA01 = ecs.mResultSet.getString(0, 32);
                                    }
                                    String strA04 = ((C0C9) c0m42.get()).A04(Long.valueOf(jLongValue2), ecs.mResultSet.getString(0, 8), ecs.mResultSet.getString(0, 9), z);
                                    String str3 = "";
                                    String str4 = "";
                                    if (z3) {
                                        str = ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A06;
                                        str3 = ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A0A;
                                    } else {
                                        str = "";
                                    }
                                    if (z3) {
                                        j = ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A02;
                                        C6D5 c6d5 = (C6D5) c0m4.get();
                                        String str5 = ((C5W0) AbstractC12100Xa.A0U(immutableListA08)).A06;
                                        C24750yX.A0C(str5);
                                        C02M.A05("ParticipantAdapterUtil.getLastSentTimestamp", 313402420);
                                        try {
                                            Long l = (Long) ((C78S) C1C7.A03(c6d5.A00.A00.A00, fbUserSession2, 69010)).A00.A00.get(new UserKey(EnumC27841Bf.FACEBOOK, str5));
                                            jLongValue = l != null ? l.longValue() : 0L;
                                            C02M.A00(2049025157);
                                        } catch (Throwable th) {
                                            C02M.A00(-906919008);
                                            throw th;
                                        }
                                    } else {
                                        j = 0;
                                        jLongValue = 0;
                                    }
                                    int i = threadViewColorScheme.A0C;
                                    C78U c78u = (C78U) this.A06.A00.get();
                                    if (r0 == 0 || (string = ecs.mResultSet.getString(0, 0)) == null) {
                                        string = str4;
                                    }
                                    C5W0 c5w02 = (C5W0) AbstractC12100Xa.A0V(immutableListA08);
                                    C24750yX.A0G(string, 2);
                                    c78u.A02.A00.get();
                                    if (C51682Qq.A01(string)) {
                                        strA012 = C18N.A0t(context2, 2132026265);
                                    } else {
                                        strA012 = str4;
                                        if (iA01 != 10) {
                                            if (iA01 != 15) {
                                                strA012 = str4;
                                                if (iA01 != 201) {
                                                    if (iA01 != 152) {
                                                        strA012 = str4;
                                                    }
                                                    C7BR c7br = C7BR.A00;
                                                    Long nullableLong2 = ecs.mResultSet.getNullableLong(0, 101);
                                                    string2 = c7br.A01(context2, nullableLong2 != null ? (int) nullableLong2.longValue() : 0);
                                                } else if (c5w02 != null) {
                                                    boolean zA1X = C18N.A1X(C273418w.A09(c78u.A01), 36326275043843090L);
                                                    Object objA0D = C273418w.A0D(c78u.A00);
                                                    strA012 = zA1X ? ((C34371GKh) objA0D).A01(context2, fbUserSession2, migColorScheme, (C5TO) c5w02.A02().A00(C5TO.A0D), C0RG.A01, string) : ((C34371GKh) objA0D).A02(fbUserSession2, (C5TO) c5w02.A02().A00(C5TO.A0D), string);
                                                }
                                            } else if (string2 == null) {
                                                string2 = str4;
                                            }
                                            strA012 = string2;
                                        } else if (c5w02 != null) {
                                            string2 = ((A2L) C273418w.A0D(c78u.A03)).A01(c5w02.A06);
                                            strA012 = str4;
                                            if (string2 != null) {
                                                strA012 = string2;
                                            }
                                        }
                                    }
                                    C145566qu c145566qu = (C145566qu) this.A07.A00.get();
                                    int iA002 = A00(migColorScheme, ecs2);
                                    if (ecs2 != 0) {
                                        ECS ecs4 = ecs2;
                                        String string4 = ecs4.mResultSet.getString(iA002, 34);
                                        if (string4 != null) {
                                            try {
                                                numValueOf = Integer.valueOf(Integer.parseInt((String) AbstractC12100Xa.A0U(AbstractC18130li.A0N(string4, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0))));
                                            } catch (NumberFormatException e) {
                                                C18960nH.A0H("TitleBarMailboxAdapter", "Error parsing color from gradient", e);
                                            }
                                        }
                                        Integer nullableInteger2 = ecs4.mResultSet.getNullableInteger(iA002, 22);
                                        if (nullableInteger2 == null || nullableInteger2.intValue() == 0) {
                                            nullableInteger2 = numValueOf;
                                            if ((numValueOf == null || numValueOf.intValue() == 0) && (nullableInteger2 = Integer.valueOf(ecs4.mResultSet.getInteger(iA002, 4))) != null && nullableInteger2.intValue() == 0) {
                                                iA00 = C145566qu.A00(c145566qu);
                                            } else if (nullableInteger2 != null) {
                                                iA00 = nullableInteger2.intValue();
                                            }
                                        }
                                    }
                                    int iIntValue = (ecs2 == 0 || (nullableInteger = ((ECS) ecs2).mResultSet.getNullableInteger(A00(migColorScheme, ecs2), 21)) == null) ? 0 : nullableInteger.intValue();
                                    String string5 = ecs.mResultSet.getString(0, 100);
                                    List list = this.A08;
                                    boolean zHasNext = list.iterator().hasNext();
                                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                    if (zHasNext) {
                                        C35821gg c35821ggA00 = C35811gf.A00();
                                        Iterator it2 = list.iterator();
                                        if (it2.hasNext()) {
                                            while (it2.hasNext()) {
                                                ?? r6 = (InterfaceC163657ko) it2.next();
                                                c35821ggA00.A02(r6.Auy(), r6.A4o(fbUserSession2, r3, r0, capabilitiesA00));
                                            }
                                        }
                                        heterogeneousMapA00 = c35821ggA00.A00();
                                    } else {
                                        heterogeneousMapA00 = C35811gf.A02();
                                    }
                                    return new C145606qy(capabilitiesA00, heterogeneousMapA00, immutableListA08, strA01, strA012, strA04, str, str3, string5, iA01, i, iA00, iIntValue, j, jLongValue);
                                }
                            }
                        }
                        int i2 = threadViewColorScheme.A0C;
                        int iA003 = C145566qu.A00((C145566qu) this.A07.A00.get());
                        ImmutableList immutableListM410of = ImmutableList.m410of();
                        Capabilities capabilities = Capabilities.A02;
                        Parcelable.Creator creator2 = HeterogeneousMap.CREATOR;
                        return new C145606qy(capabilities, C35811gf.A02(), immutableListM410of, null, null, null, null, null, null, 0, i2, iA003, 0, 0L, 0L);
                    }
                };
            } finally {
                AbstractC272018e.A0D();
            }
        }
        if (this instanceof C145456qj) {
            return (C87U) C273418w.A0D(((C145456qj) this).A01);
        }
        if (this instanceof C145526qq) {
            return (HOV) AbstractC272018e.A05(68730);
        }
        if (this instanceof C145536qr) {
            return (HOV) C273318u.A05(((C145536qr) this).A00, 148468);
        }
        if (!(this instanceof C145546qs)) {
            return C130336Bh.A00;
        }
        C145546qs c145546qs = (C145546qs) this;
        C273418w.A0G(c145546qs.A02);
        long j = c145546qs.A03.A00.A02;
        C159417db c159417db = new C159417db();
        c159417db.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c159417db;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0359  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC163977lN A01() {
        InterfaceC163977lN interfaceC163977lNA0q;
        InterfaceC163977lN interfaceC163977lNA00;
        OTMSContextualEntrypoint oTMSContextualEntrypoint;
        InterfaceC163977lN c112315Ny;
        List listA1H;
        C187238rR c187238rR;
        if (this instanceof C145446qi) {
            C145446qi c145446qi = (C145446qi) this;
            FbUserSession fbUserSession = c145446qi.A00;
            if (!C18P.A1Z(((C5OQ) AbstractC29061Hl.A06(fbUserSession, 69018)).A01)) {
                return new C112315Ny(new HOV() { // from class: X.7yx
                    @Override // p000X.HOV
                    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                        C112255Nq c112255Nq = (C112255Nq) obj;
                        C24750yX.A0G(c112255Nq, 0);
                        C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
                        return new C186318pn(c5o7 != null ? c5o7.A03 : null, c112255Nq);
                    }
                }, C112305Nx.A00, ((C112095Na) C273418w.A0D(c145446qi.A02)).A00(c145446qi.A04), C1E5.A01);
            }
            AbstractC272018e.A05(66181);
            MailboxThreadSourceKey mailboxThreadSourceKey = c145446qi.A04;
            ThreadKey threadKey = mailboxThreadSourceKey.A00;
            C24750yX.A0I(threadKey, fbUserSession);
            return new C5Nu(((C112095Na) C273418w.A0D(c145446qi.A02)).A00(mailboxThreadSourceKey), new C1282161z(fbUserSession, threadKey), C152357As.A00);
        }
        if (this instanceof C145396qd) {
            C145396qd c145396qd = (C145396qd) this;
            FbUserSession fbUserSession2 = c145396qd.A01;
            C112095Na c112095Na = (C112095Na) AbstractC29061Hl.A06(fbUserSession2, 68019);
            MailboxThreadSourceKey mailboxThreadSourceKey2 = c145396qd.A03;
            return new C5Nu(c112095Na.A00(mailboxThreadSourceKey2), C18P.A1Z(((C5NZ) AbstractC29061Hl.A06(fbUserSession2, 69013)).A01) ? new C5OF(fbUserSession2, mailboxThreadSourceKey2.A00) : C112275Ns.A00, C145466qk.A00);
        }
        if (this instanceof C144536oz) {
            return ((C144536oz) this).A02();
        }
        if (this instanceof C145506qo) {
            C145506qo c145506qo = (C145506qo) this;
            boolean zA1X = C18N.A1X(C1CO.A08(), 36319261363354755L);
            FbUserSession fbUserSession3 = c145506qo.A00;
            C112095Na c112095Na2 = (C112095Na) AbstractC29061Hl.A06(fbUserSession3, 68019);
            if (zA1X) {
                return ((HTL) C273418w.A0D(c145506qo.A02)).A1E(fbUserSession3, c112095Na2.A00(c145506qo.A03));
            }
            C4MP c4mp = (C4MP) C273418w.A0D(c145506qo.A01);
            InterfaceC112105Nb interfaceC112105NbA00 = c112095Na2.A00(c145506qo.A03);
            AbstractC272018e.A0F(c4mp);
            try {
                return new C5OL(fbUserSession3, interfaceC112105NbA00);
            } finally {
                AbstractC272018e.A0D();
            }
        }
        if (this instanceof C145456qj) {
            C145456qj c145456qj = (C145456qj) this;
            C273418w.A0G(c145456qj.A02);
            return new C5O4(c145456qj.A00, c145456qj.A03.A00, false);
        }
        if (this instanceof C145496qn) {
            C145496qn c145496qn = (C145496qn) this;
            final FbUserSession fbUserSession4 = c145496qn.A01;
            boolean zA1Z = C18P.A1Z(((C5NZ) AbstractC29061Hl.A06(fbUserSession4, 69013)).A01);
            boolean zA1Z2 = C18P.A1Z(((C5OQ) AbstractC29061Hl.A06(fbUserSession4, 69018)).A01);
            C112095Na c112095Na3 = (C112095Na) AbstractC29061Hl.A06(fbUserSession4, 68019);
            MailboxThreadSourceKey mailboxThreadSourceKey3 = c145496qn.A04;
            InterfaceC112105Nb interfaceC112105NbA002 = c112095Na3.A00(mailboxThreadSourceKey3);
            AbstractC272018e.A05(66181);
            ThreadKey threadKey2 = mailboxThreadSourceKey3.A00;
            boolean zA0Q = C24750yX.A0Q(0, threadKey2, fbUserSession4);
            C1282161z c1282161z = new C1282161z(fbUserSession4, threadKey2);
            C5OF c5of = new C5OF(fbUserSession4, threadKey2);
            if (zA1Z) {
                C24750yX.A0G(interfaceC112105NbA002, 0);
                if (zA1Z2) {
                    C161037gT c161037gT = C161037gT.A00;
                    C24750yX.A0G(c161037gT, 3);
                    listA1H = AbstractC16250gj.A1H(new C30271EFz(interfaceC112105NbA002), new C30271EFz(c5of), new EG2(c1282161z));
                    c187238rR = new C187238rR(c161037gT, 2);
                } else {
                    C161017gR c161017gR = C161017gR.A00;
                    C24750yX.A0G(c161017gR, 2);
                    listA1H = AbstractC16250gj.A1H(new C30271EFz(interfaceC112105NbA002), new C30271EFz(c5of));
                    c187238rR = new C187238rR(c161017gR, 0);
                }
            } else {
                if (!zA1Z2) {
                    c112315Ny = new C112315Ny(AnonymousClass744.A00, C112305Nx.A00, interfaceC112105NbA002, C1E5.A01);
                    final Context context = c145496qn.A00;
                    final int iA00 = C5OR.A00(threadKey2);
                    final List list = c145496qn.A06;
                    final HeterogeneousMap heterogeneousMap = c145496qn.A02;
                    C112315Ny c112315Ny2 = new C112315Ny(new HOV(context, fbUserSession4, heterogeneousMap, list, iA00) { // from class: X.745
                        public final int A00;
                        public final FbUserSession A01;
                        public final C273418w A02;
                        public final C273418w A03;
                        public final C273418w A04;
                        public final HeterogeneousMap A05;
                        public final List A06;
                        public final Context A07;

                        {
                            C24750yX.A0G(context, 2);
                            C24750yX.A0G(list, 4);
                            C24750yX.A0G(heterogeneousMap, 6);
                            this.A01 = fbUserSession4;
                            this.A07 = context;
                            this.A00 = iA00;
                            this.A06 = list;
                            this.A05 = heterogeneousMap;
                            this.A04 = C273318u.A01(context, 67097);
                            this.A02 = C273318u.A00(68595);
                            this.A03 = C273318u.A01(context, 81960);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
                        @Override // p000X.HOV
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                            int i;
                            Integer nullableInteger;
                            Integer nullableInteger2;
                            HeterogeneousMap heterogeneousMapA00;
                            String string;
                            Integer numValueOf;
                            Integer nullableInteger3;
                            Integer numValueOf2;
                            int iIntValue;
                            C186328po c186328po = (C186328po) obj;
                            C24750yX.A0G(c186328po, 0);
                            C112255Nq c112255Nq = (C112255Nq) c186328po.A00;
                            C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
                            Object obj3 = (C5O9) c186328po.A02;
                            Integer nullableInteger4 = null;
                            if (c5o7 != null) {
                                C112415Ol c112415Ol = c5o7.A06;
                                InterfaceC165077nI interfaceC165077nI = c112415Ol != null ? c112415Ol.A04 : null;
                                InterfaceC162797jO interfaceC162797jO = c5o7.A04;
                                ECS ecs = (ECS) interfaceC162797jO;
                                if (ecs.mResultSet.getCount() > 0) {
                                    C112375Oe c112375Oe = c5o7.A00;
                                    C0M4 c0m4 = this.A04.A00;
                                    C6D5 c6d5 = (C6D5) c0m4.get();
                                    FbUserSession fbUserSession5 = this.A01;
                                    InterfaceC21890AcA interfaceC21890AcA = c5o7.A02;
                                    ECS ecs2 = (ECS) interfaceC162797jO;
                                    ImmutableList immutableListA08 = c6d5.A08(fbUserSession5, interfaceC21890AcA, ecs2.mResultSet.getInteger(0, 1));
                                    C5W0 c5w0A06 = ((C6D5) c0m4.get()).A06(interfaceC21890AcA, ecs2.mResultSet.getInteger(0, 1));
                                    if (obj3 == null || ((ECS) obj3).mResultSet.getCount() <= 0) {
                                        obj3 = null;
                                    }
                                    Capabilities capabilitiesA00 = ((C130706Cy) this.A02.A00.get()).A00(interfaceC162797jO, immutableListA08);
                                    if (obj3 != null) {
                                        ECS ecs3 = (ECS) obj3;
                                        if (ecs3.mResultSet.getCount() > 0) {
                                            EnumC84453wE enumC84453wEAZM = ((EBM) this.A03.A00.get()).AZM();
                                            int count = ecs3.mResultSet.getCount();
                                            i = 0;
                                            while (i < count) {
                                                if (C24750yX.areEqual(AbstractC114135Xg.A03(ecs3.mResultSet.getInteger(i, 8)), enumC84453wEAZM.text)) {
                                                    break;
                                                }
                                                i++;
                                            }
                                            i = 0;
                                        } else {
                                            i = 0;
                                        }
                                    }
                                    InterfaceC161547hI interfaceC161547hI = (InterfaceC161547hI) c186328po.A01;
                                    EBM ebm = (EBM) this.A03.A00.get();
                                    int integer = ecs2.mResultSet.getInteger(0, 1);
                                    int i2 = 0;
                                    if (obj3 != null) {
                                        ECS ecs4 = (ECS) obj3;
                                        String string2 = ecs4.mResultSet.getString(i, 34);
                                        if (string2 != null) {
                                            try {
                                                numValueOf = Integer.valueOf(Integer.parseInt((String) AbstractC12100Xa.A0W(AbstractC18130li.A0N(string2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0))));
                                            } catch (NumberFormatException e) {
                                                C18960nH.A0H("ComposerThreadDataAdapter", "Error parsing color from gradient", e);
                                            }
                                            nullableInteger3 = ecs4.mResultSet.getNullableInteger(i, 25);
                                            if ((nullableInteger3 == null && (iIntValue = nullableInteger3.intValue()) != 0) || ((numValueOf != null && (iIntValue = numValueOf.intValue()) != 0) || ((numValueOf2 = Integer.valueOf(ecs4.mResultSet.getInteger(i, 4))) != null && (iIntValue = numValueOf2.intValue()) != 0))) {
                                                i2 = iIntValue;
                                            }
                                            nullableInteger4 = ecs4.mResultSet.getNullableInteger(i, 26);
                                            nullableInteger = ecs4.mResultSet.getNullableInteger(i, 31);
                                            nullableInteger2 = ecs4.mResultSet.getNullableInteger(i, 28);
                                        } else {
                                            numValueOf = null;
                                            nullableInteger3 = ecs4.mResultSet.getNullableInteger(i, 25);
                                            if (nullableInteger3 == null) {
                                                i2 = iIntValue;
                                                nullableInteger4 = ecs4.mResultSet.getNullableInteger(i, 26);
                                                nullableInteger = ecs4.mResultSet.getNullableInteger(i, 31);
                                                nullableInteger2 = ecs4.mResultSet.getNullableInteger(i, 28);
                                            } else {
                                                i2 = iIntValue;
                                                nullableInteger4 = ecs4.mResultSet.getNullableInteger(i, 26);
                                                nullableInteger = ecs4.mResultSet.getNullableInteger(i, 31);
                                                nullableInteger2 = ecs4.mResultSet.getNullableInteger(i, 28);
                                            }
                                        }
                                    } else {
                                        nullableInteger = null;
                                        nullableInteger2 = null;
                                    }
                                    MigComposerColorTheme migComposerColorThemeAWX = ebm.AWX(this.A05, nullableInteger4, nullableInteger, nullableInteger2, integer, i2);
                                    HashSet hashSet = new HashSet();
                                    ImmutableList.m410of();
                                    C142576lg c142576lg = null;
                                    if (c112375Oe != null && c112375Oe.mResultSet.getCount() > 0 && (string = c112375Oe.mResultSet.getString(0, 4)) != null) {
                                        c142576lg = new C142576lg(string);
                                    }
                                    List list2 = this.A06;
                                    boolean zHasNext = list2.iterator().hasNext();
                                    Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                                    if (zHasNext) {
                                        C35821gg c35821ggA00 = C35811gf.A00();
                                        Iterator it = list2.iterator();
                                        if (it.hasNext()) {
                                            while (it.hasNext()) {
                                                InterfaceC164047lU interfaceC164047lU = (InterfaceC164047lU) it.next();
                                                ThreadMetadata threadMetadataB03 = interfaceC162797jO.B03();
                                                C24750yX.A0G(interfaceC164047lU, 1);
                                                C24750yX.A0G(capabilitiesA00, 4);
                                                c35821ggA00.A02(interfaceC164047lU.Auy(), interfaceC164047lU.A4l(threadMetadataB03, interfaceC165077nI, interfaceC162797jO, capabilitiesA00, c5w0A06));
                                            }
                                        }
                                        heterogeneousMapA00 = c35821ggA00.A00();
                                    } else {
                                        heterogeneousMapA00 = C35811gf.A02();
                                    }
                                    if (!hashSet.contains("metadata")) {
                                        HashSet hashSet2 = new HashSet(hashSet);
                                        hashSet = hashSet2;
                                        hashSet2.add("metadata");
                                    }
                                    return new C186348pq(migComposerColorThemeAWX, interfaceC161547hI, capabilitiesA00, new C130886Ds(ecs.mResultSet.getNullableLong(0, 36), ecs.mResultSet.getNullableLong(0, 39), ecs.mResultSet.getString(0, 35)), new C60X(null, heterogeneousMapA00, c142576lg, immutableListA08, hashSet, 0), c112255Nq);
                                }
                            }
                            return new C186348pq(((EBM) this.A03.A00.get()).AWX(this.A05, null, null, null, this.A00, 0), C60V.A00, c112255Nq, 52);
                        }
                    }, C112305Nx.A00, c112315Ny, C1E5.A01);
                    List list2 = c145496qn.A05;
                    C24750yX.A0G(list2, 0);
                    return new C5Nu(c112315Ny2, new C5OI(list2), new C186598qI(c145496qn, 4));
                }
                C24750yX.A0G(interfaceC112105NbA002, 0);
                C7AY c7ay = C7AY.A00;
                C24750yX.A0G(c7ay, 2);
                listA1H = AbstractC16250gj.A1H(new C30271EFz(interfaceC112105NbA002), new EG2(c1282161z));
                c187238rR = new C187238rR(c7ay, zA0Q ? 1 : 0);
            }
            c112315Ny = new EG0(listA1H, c187238rR);
            final Context context2 = c145496qn.A00;
            final int iA002 = C5OR.A00(threadKey2);
            final List list3 = c145496qn.A06;
            final HeterogeneousMap heterogeneousMap2 = c145496qn.A02;
            C112315Ny c112315Ny22 = new C112315Ny(new HOV(context2, fbUserSession4, heterogeneousMap2, list3, iA002) { // from class: X.745
                public final int A00;
                public final FbUserSession A01;
                public final C273418w A02;
                public final C273418w A03;
                public final C273418w A04;
                public final HeterogeneousMap A05;
                public final List A06;
                public final Context A07;

                {
                    C24750yX.A0G(context2, 2);
                    C24750yX.A0G(list3, 4);
                    C24750yX.A0G(heterogeneousMap2, 6);
                    this.A01 = fbUserSession4;
                    this.A07 = context2;
                    this.A00 = iA002;
                    this.A06 = list3;
                    this.A05 = heterogeneousMap2;
                    this.A04 = C273318u.A01(context2, 67097);
                    this.A02 = C273318u.A00(68595);
                    this.A03 = C273318u.A01(context2, 81960);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
                @Override // p000X.HOV
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
                    int i;
                    Integer nullableInteger;
                    Integer nullableInteger2;
                    HeterogeneousMap heterogeneousMapA00;
                    String string;
                    Integer numValueOf;
                    Integer nullableInteger3;
                    Integer numValueOf2;
                    int iIntValue;
                    C186328po c186328po = (C186328po) obj;
                    C24750yX.A0G(c186328po, 0);
                    C112255Nq c112255Nq = (C112255Nq) c186328po.A00;
                    C5O7 c5o7 = (C5O7) c112255Nq.A00.A04;
                    Object obj3 = (C5O9) c186328po.A02;
                    Integer nullableInteger4 = null;
                    if (c5o7 != null) {
                        C112415Ol c112415Ol = c5o7.A06;
                        InterfaceC165077nI interfaceC165077nI = c112415Ol != null ? c112415Ol.A04 : null;
                        InterfaceC162797jO interfaceC162797jO = c5o7.A04;
                        ECS ecs = (ECS) interfaceC162797jO;
                        if (ecs.mResultSet.getCount() > 0) {
                            C112375Oe c112375Oe = c5o7.A00;
                            C0M4 c0m4 = this.A04.A00;
                            C6D5 c6d5 = (C6D5) c0m4.get();
                            FbUserSession fbUserSession5 = this.A01;
                            InterfaceC21890AcA interfaceC21890AcA = c5o7.A02;
                            ECS ecs2 = (ECS) interfaceC162797jO;
                            ImmutableList immutableListA08 = c6d5.A08(fbUserSession5, interfaceC21890AcA, ecs2.mResultSet.getInteger(0, 1));
                            C5W0 c5w0A06 = ((C6D5) c0m4.get()).A06(interfaceC21890AcA, ecs2.mResultSet.getInteger(0, 1));
                            if (obj3 == null || ((ECS) obj3).mResultSet.getCount() <= 0) {
                                obj3 = null;
                            }
                            Capabilities capabilitiesA00 = ((C130706Cy) this.A02.A00.get()).A00(interfaceC162797jO, immutableListA08);
                            if (obj3 != null) {
                                ECS ecs3 = (ECS) obj3;
                                if (ecs3.mResultSet.getCount() > 0) {
                                    EnumC84453wE enumC84453wEAZM = ((EBM) this.A03.A00.get()).AZM();
                                    int count = ecs3.mResultSet.getCount();
                                    i = 0;
                                    while (i < count) {
                                        if (C24750yX.areEqual(AbstractC114135Xg.A03(ecs3.mResultSet.getInteger(i, 8)), enumC84453wEAZM.text)) {
                                            break;
                                        }
                                        i++;
                                    }
                                    i = 0;
                                } else {
                                    i = 0;
                                }
                            }
                            InterfaceC161547hI interfaceC161547hI = (InterfaceC161547hI) c186328po.A01;
                            EBM ebm = (EBM) this.A03.A00.get();
                            int integer = ecs2.mResultSet.getInteger(0, 1);
                            int i2 = 0;
                            if (obj3 != null) {
                                ECS ecs4 = (ECS) obj3;
                                String string2 = ecs4.mResultSet.getString(i, 34);
                                if (string2 != null) {
                                    try {
                                        numValueOf = Integer.valueOf(Integer.parseInt((String) AbstractC12100Xa.A0W(AbstractC18130li.A0N(string2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0))));
                                    } catch (NumberFormatException e) {
                                        C18960nH.A0H("ComposerThreadDataAdapter", "Error parsing color from gradient", e);
                                    }
                                    nullableInteger3 = ecs4.mResultSet.getNullableInteger(i, 25);
                                    if ((nullableInteger3 == null && (iIntValue = nullableInteger3.intValue()) != 0) || ((numValueOf != null && (iIntValue = numValueOf.intValue()) != 0) || ((numValueOf2 = Integer.valueOf(ecs4.mResultSet.getInteger(i, 4))) != null && (iIntValue = numValueOf2.intValue()) != 0))) {
                                        i2 = iIntValue;
                                    }
                                    nullableInteger4 = ecs4.mResultSet.getNullableInteger(i, 26);
                                    nullableInteger = ecs4.mResultSet.getNullableInteger(i, 31);
                                    nullableInteger2 = ecs4.mResultSet.getNullableInteger(i, 28);
                                } else {
                                    numValueOf = null;
                                    nullableInteger3 = ecs4.mResultSet.getNullableInteger(i, 25);
                                    if (nullableInteger3 == null) {
                                        i2 = iIntValue;
                                        nullableInteger4 = ecs4.mResultSet.getNullableInteger(i, 26);
                                        nullableInteger = ecs4.mResultSet.getNullableInteger(i, 31);
                                        nullableInteger2 = ecs4.mResultSet.getNullableInteger(i, 28);
                                    } else {
                                        i2 = iIntValue;
                                        nullableInteger4 = ecs4.mResultSet.getNullableInteger(i, 26);
                                        nullableInteger = ecs4.mResultSet.getNullableInteger(i, 31);
                                        nullableInteger2 = ecs4.mResultSet.getNullableInteger(i, 28);
                                    }
                                }
                            } else {
                                nullableInteger = null;
                                nullableInteger2 = null;
                            }
                            MigComposerColorTheme migComposerColorThemeAWX = ebm.AWX(this.A05, nullableInteger4, nullableInteger, nullableInteger2, integer, i2);
                            HashSet hashSet = new HashSet();
                            ImmutableList.m410of();
                            C142576lg c142576lg = null;
                            if (c112375Oe != null && c112375Oe.mResultSet.getCount() > 0 && (string = c112375Oe.mResultSet.getString(0, 4)) != null) {
                                c142576lg = new C142576lg(string);
                            }
                            List list22 = this.A06;
                            boolean zHasNext = list22.iterator().hasNext();
                            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                            if (zHasNext) {
                                C35821gg c35821ggA00 = C35811gf.A00();
                                Iterator it = list22.iterator();
                                if (it.hasNext()) {
                                    while (it.hasNext()) {
                                        InterfaceC164047lU interfaceC164047lU = (InterfaceC164047lU) it.next();
                                        ThreadMetadata threadMetadataB03 = interfaceC162797jO.B03();
                                        C24750yX.A0G(interfaceC164047lU, 1);
                                        C24750yX.A0G(capabilitiesA00, 4);
                                        c35821ggA00.A02(interfaceC164047lU.Auy(), interfaceC164047lU.A4l(threadMetadataB03, interfaceC165077nI, interfaceC162797jO, capabilitiesA00, c5w0A06));
                                    }
                                }
                                heterogeneousMapA00 = c35821ggA00.A00();
                            } else {
                                heterogeneousMapA00 = C35811gf.A02();
                            }
                            if (!hashSet.contains("metadata")) {
                                HashSet hashSet2 = new HashSet(hashSet);
                                hashSet = hashSet2;
                                hashSet2.add("metadata");
                            }
                            return new C186348pq(migComposerColorThemeAWX, interfaceC161547hI, capabilitiesA00, new C130886Ds(ecs.mResultSet.getNullableLong(0, 36), ecs.mResultSet.getNullableLong(0, 39), ecs.mResultSet.getString(0, 35)), new C60X(null, heterogeneousMapA00, c142576lg, immutableListA08, hashSet, 0), c112255Nq);
                        }
                    }
                    return new C186348pq(((EBM) this.A03.A00.get()).AWX(this.A05, null, null, null, this.A00, 0), C60V.A00, c112255Nq, 52);
                }
            }, C112305Nx.A00, c112315Ny, C1E5.A01);
            List list22 = c145496qn.A05;
            C24750yX.A0G(list22, 0);
            return new C5Nu(c112315Ny22, new C5OI(list22), new C186598qI(c145496qn, 4));
        }
        if (!(this instanceof C145526qq)) {
            if (this instanceof AnonymousClass742) {
                AnonymousClass742 anonymousClass742 = (AnonymousClass742) this;
                ThreadKey threadKey3 = anonymousClass742.A02;
                if (threadKey3.A1P()) {
                    FbUserSession fbUserSession5 = anonymousClass742.A01;
                    if (C18N.A1X(C1CO.A03(), 72343595910178878L) || C18N.A1X(C1CO.A03(), 72343591615211577L) || C18N.A1X(C1CO.A08(), 36326549921750164L)) {
                        interfaceC163977lNA0q = ((HTL) AbstractC272018e.A05(632)).A0q(anonymousClass742.A00, fbUserSession5, threadKey3);
                        C24750yX.A0F(interfaceC163977lNA0q);
                    } else {
                        interfaceC163977lNA0q = C112275Ns.A00;
                    }
                }
                return interfaceC163977lNA0q;
            }
            if (!(this instanceof C145536qr)) {
                C145546qs c145546qs = (C145546qs) this;
                return ((C112095Na) AbstractC29061Hl.A06(c145546qs.A01, 68019)).A00(c145546qs.A03);
            }
            C145536qr c145536qr = (C145536qr) this;
            long j = c145536qr.A03.A02;
            C273418w.A0G(c145536qr.A02);
            Context context3 = c145536qr.A00;
            FbUserSession fbUserSession6 = c145536qr.A01;
            C18P.A1I(context3, fbUserSession6);
            FGG fgg = new FGG();
            fgg.A01 = context3;
            fgg.A03 = fbUserSession6;
            fgg.A00 = j;
            fgg.A04 = C273518x.A00(16414);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return fgg;
        }
        C145526qq c145526qq = (C145526qq) this;
        MailboxThreadSourceKey mailboxThreadSourceKey4 = c145526qq.A03;
        ThreadKey threadKey4 = mailboxThreadSourceKey4.A00;
        FbUserSession fbUserSession7 = c145526qq.A02;
        C273418w.A0G(AbstractC29061Hl.A02(fbUserSession7, 164042));
        boolean zA1X2 = C18N.A1X(C1CO.A03(), 72343969572333849L);
        if (threadKey4.A1J()) {
            AbstractC272018e.A05(163994);
            interfaceC163977lNA00 = C209859yg.A00(C18P.A0H().getApplicationContext(), fbUserSession7, String.valueOf(threadKey4.A04));
        } else if (threadKey4.A16() || threadKey4.A1G()) {
            AbstractC272018e.A05(163990);
            interfaceC163977lNA00 = GFH.A00(C18P.A0H(), fbUserSession7, threadKey4);
        } else if (threadKey4.A1B()) {
            AbstractC272018e.A05(67879);
            if (C18N.A1X(C1CO.A0A(fbUserSession7), 36323586394313041L)) {
                AbstractC272018e.A05(163989);
                interfaceC163977lNA00 = new C9WQ(fbUserSession7);
            } else if (threadKey4.A1P()) {
                if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36319136811334635L)) {
                    interfaceC163977lNA00 = ((C186188pa) AbstractC272018e.A05(453)).A06(C18P.A0H(), fbUserSession7, threadKey4);
                } else if (ThreadKey.A0q(threadKey4)) {
                    interfaceC163977lNA00 = new C56337S1g(c145526qq.A00, c145526qq.A01, fbUserSession7, threadKey4, mailboxThreadSourceKey4, Boolean.valueOf(zA1X2), new C187988su(c145526qq, 3));
                } else {
                    boolean zA0W = ThreadKey.A0W(threadKey4);
                    if (zA0W && ((oTMSContextualEntrypoint = c145526qq.A01) != null || AnonymousClass748.A00.A00(fbUserSession7))) {
                        AbstractC272018e.A05(163991);
                        interfaceC163977lNA00 = new SN1(c145526qq.A00, oTMSContextualEntrypoint, fbUserSession7, mailboxThreadSourceKey4);
                    } else if (zA0W && zA1X2) {
                        AbstractC272018e.A05(163993);
                        interfaceC163977lNA00 = TI6.A00(c145526qq.A00, fbUserSession7, threadKey4);
                    } else {
                        interfaceC163977lNA00 = C112275Ns.A00;
                    }
                }
            }
        }
        return interfaceC163977lNA00;
    }
}
