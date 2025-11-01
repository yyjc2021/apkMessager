package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.matchedmessage.MessageMatchRange;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.google.common.collect.ImmutableList;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.6CR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6CR {
    public static final C6CR A00 = new C6CR();

    /* JADX WARN: Removed duplicated region for block: B:136:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x035e A[PHI: r1 r7
      0x035e: PHI (r1v26 java.util.Map) = (r1v25 java.util.Map), (r1v28 java.util.Map) binds: [B:154:0x0381, B:148:0x035c] A[DONT_GENERATE, DONT_INLINE]
      0x035e: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v2 java.lang.String) binds: [B:154:0x0381, B:148:0x035c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HeterogeneousMap A00(C186238pf c186238pf, C186278pj c186278pj, C186398pv c186398pv, ThreadKey threadKey, C6BA c6ba, C130476Cb c130476Cb, Capabilities capabilities, C6CQ c6cq, C6CY c6cy, C6CZ c6cz, C130526Cg c130526Cg, C130466Ca c130466Ca, C61K c61k, C130536Ch c130536Ch, C130516Cf c130516Cf, C6CX c6cx, C130546Ci c130546Ci, InterfaceC164647mX interfaceC164647mX, InterfaceC164647mX interfaceC164647mX2, InterfaceC164647mX interfaceC164647mX3, List list, List list2, Map map, boolean z) {
        Map map2;
        BTO bto;
        Map map3;
        List list3;
        ContextualMessageEntity contextualMessageEntity;
        Object next;
        HighlightsTabMetadata highlightsTabMetadata;
        Object next2;
        C5W2 c5w2;
        int i;
        C186398pv c186398pv2 = c186398pv;
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        C35821gg c35821ggA00 = C35811gf.A00();
        if (capabilities.A00(46)) {
            AnonymousClass289 anonymousClass289 = C142676lq.A01;
            String str = ((AbstractC187088rA) interfaceC164647mX).A08;
            C24750yX.A0G(str, 0);
            EnumC142686lr enumC142686lr = (EnumC142686lr) c130466Ca.A00.get(str);
            if (enumC142686lr == null) {
                enumC142686lr = EnumC142686lr.A02;
            }
            C142676lq c142676lq = new C142676lq();
            c142676lq.A00 = enumC142686lr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass289, c142676lq);
        } else {
            C130466Ca c130466Ca2 = C130466Ca.A01;
            if (!C24750yX.areEqual(c130466Ca, c130466Ca2)) {
                synchronized (c61k) {
                    C0M4 c0m4 = c61k.A00.A00;
                    if (!C24750yX.areEqual(((C1279661a) c0m4.get()).Aid(threadKey).A02.get(), c130466Ca2)) {
                        ((C1279661a) c0m4.get()).Aid(threadKey).A01.A00(c130466Ca2);
                    }
                }
            }
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str2 = abstractC187088rA.A08;
        if (C24750yX.areEqual(str2, c6cz.A00) && (interfaceC164647mX instanceof C5W2)) {
            byte[] bArr = (byte[]) C6E1.A00(AbstractC130916Dv.A00(new C21279AFi(c6ba, interfaceC164647mX), ZonePolicy.A0F), C0RG.A0H);
            List<MessageMatchRange> list4 = c6cz.A01;
            ArrayList arrayList = new ArrayList();
            for (MessageMatchRange messageMatchRange : list4) {
                int i2 = messageMatchRange.A01;
                if (i2 >= 0 && (i = messageMatchRange.A00) >= 0 && i2 + i <= bArr.length) {
                    Charset charset = AnonymousClass062.A05;
                    arrayList.add(new MessageMatchRange(new String(bArr, i2, i, charset).length(), new String(bArr, 0, i2, charset).length()));
                }
            }
            c35821ggA00.A01(C169317vk.A01, new C169317vk(arrayList));
        }
        c35821ggA00.A01(C6ET.A01, C6EU.A00(interfaceC164647mX));
        c35821ggA00.A01(C6EZ.A01, new C6EZ(threadKey.A06.ordinal()));
        c35821ggA00.A01(C130966Ea.A01, new C130966Ea(c130476Cb));
        if (interfaceC164647mX2 != null) {
            AnonymousClass289 anonymousClass2892 = C142746ly.A01;
            C142746ly c142746ly = new C142746ly();
            c142746ly.A00 = interfaceC164647mX2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2892, c142746ly);
        }
        if (C24750yX.areEqual(interfaceC164647mX2, interfaceC164647mX)) {
            AnonymousClass289 anonymousClass2893 = C142756lz.A01;
            if (c186398pv == null) {
                c186398pv2 = new C186398pv((List) null, 3);
            }
            C142756lz c142756lz = new C142756lz();
            c142756lz.A00 = c186398pv2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2893, c142756lz);
        }
        if (C24750yX.areEqual(interfaceC164647mX3, interfaceC164647mX)) {
            long j = ((AbstractC187088rA) interfaceC164647mX3).A02;
            Iterator it = list.iterator();
            int size = 0;
            while (it.hasNext()) {
                InterfaceC164647mX interfaceC164647mX4 = (InterfaceC164647mX) it.next();
                if (((AbstractC187088rA) interfaceC164647mX4).A02 < j) {
                    break;
                }
                if ((interfaceC164647mX4 instanceof C5W2) && (c5w2 = (C5W2) interfaceC164647mX4) != null) {
                    size += new C03L("\\s+").A04(AbstractC18130li.A0A(c5w2.A03).toString(), 0).size();
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((AbstractC187088rA) ((InterfaceC164647mX) obj)).A02 >= j) {
                    arrayList2.add(obj);
                }
            }
            c35821ggA00.A01(C168687uf.A04, new C168687uf(size, arrayList2.size(), abstractC187088rA.B09(C1296768s.A00) != null));
        }
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340211482038791L)) {
            AnonymousClass289 anonymousClass2894 = C130976Eb.A01;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    if ((it2.next() instanceof C5W2) && (i3 = i3 + 1) < 0) {
                        AbstractC16250gj.A1K();
                        throw C0RU.createAndThrow();
                    }
                }
                boolean z2 = i3 > 0;
                c35821ggA00.A01(anonymousClass2894, new C130976Eb(z2));
            }
        }
        if (z) {
            c35821ggA00.A01(C131046En.A00, C131046En.A01);
        }
        AnonymousClass289 anonymousClass2895 = C130986Ec.A01;
        C24750yX.A0G(str2, 0);
        C6Ed c6Ed = (C6Ed) c6cx.A00.get(str2);
        if (c6Ed == null) {
            c6Ed = C6Ed.A03;
        }
        c35821ggA00.A01(anonymousClass2895, new C130986Ec(c6Ed));
        AnonymousClass289 anonymousClass2896 = C6Ee.A01;
        C6Ef c6Ef = (C6Ef) c6cy.A00.get(str2);
        if (c6Ef == null) {
            c6Ef = C6Ef.A04;
        }
        c35821ggA00.A01(anonymousClass2896, new C6Ee(c6Ef));
        boolean zA0g = ThreadKey.A0g(threadKey);
        if (zA0g && abstractC187088rA.A0F && (highlightsTabMetadata = (HighlightsTabMetadata) interfaceC164647mX.B09(HighlightsTabMetadata.A04)) != null && highlightsTabMetadata.A00 == EnumC140076h0.BIRTHDAY) {
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
                if (!C24750yX.areEqual(next2, abstractC187088rA.A05)) {
                    break;
                }
            }
            C5W0 c5w0 = (C5W0) next2;
            if (c5w0 != null) {
                c35821ggA00.A01(C194949Hj.A01, new C194949Hj(c5w0.A0A));
            }
        }
        if (zA0g && abstractC187088rA.A0F) {
            Iterator it4 = list2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
                if (!C24750yX.areEqual(next, abstractC187088rA.A05)) {
                    break;
                }
            }
            C5W0 c5w02 = (C5W0) next;
            if (c5w02 != null) {
                c35821ggA00.A01(C6Eg.A01, new C6Eg(c5w02.A0A));
            }
        }
        AnonymousClass289 anonymousClass2897 = C6Eh.A01;
        C31771EsO c31771EsO = (C31771EsO) c130516Cf.A00.get(str2);
        c35821ggA00.A01(anonymousClass2897, new C6Eh((c31771EsO == null || !c31771EsO.A02) ? !c130516Cf.equals(C130516Cf.A01) ? C0RG.A01 : C0RG.A0C : C0RG.A00));
        if (str2.equals(c130526Cg.A00)) {
            AnonymousClass289 anonymousClass2898 = C170307xN.A01;
            C170307xN c170307xN = new C170307xN();
            c170307xN.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2898, c170307xN);
        }
        if (C24750yX.areEqual(c6cq != null ? c6cq.A02 : null, str2)) {
            c35821ggA00.A01(C6CQ.A03, c6cq);
        }
        C272118f.A01(68537);
        if (C1281061o.A00(threadKey)) {
            AnonymousClass289 anonymousClass2899 = C7JJ.A01;
            boolean zContains = c130536Ch.A00.contains(str2);
            C7JJ c7jj = new C7JJ();
            c7jj.A00 = zContains;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c35821ggA00.A01(anonymousClass2899, c7jj);
        }
        if (c186278pj != null && (map3 = (Map) c186278pj.A00) != null && (list3 = (List) map3.get(str2)) != null && (contextualMessageEntity = (ContextualMessageEntity) AbstractC12100Xa.A0V(list3)) != null) {
            AnonymousClass289 anonymousClass28910 = C169327vl.A02;
            if (c186238pf != null) {
                boolean z3 = c186238pf.A00;
                c35821ggA00.A01(anonymousClass28910, new C169327vl(contextualMessageEntity, z3));
            }
        }
        String str3 = abstractC187088rA.A0A;
        if (str3 == null) {
            map2 = c130546Ci.A00;
            str3 = str2;
            if (map2.get(str2) != null) {
                AnonymousClass289 anonymousClass28911 = C169437vw.A01;
                Boolean bool = (Boolean) map2.get(str3);
                C169437vw c169437vw = new C169437vw();
                c169437vw.A00 = bool;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35821ggA00.A01(anonymousClass28911, c169437vw);
            }
        } else {
            int length = str3.length();
            if (length > 0) {
                if (map != null && (bto = (BTO) map.get(str3)) != null) {
                    AnonymousClass289 anonymousClass28912 = C170347xR.A03;
                    long j2 = abstractC187088rA.A01;
                    C170347xR c170347xR = new C170347xR();
                    c170347xR.A02 = str3;
                    c170347xR.A01 = bto;
                    c170347xR.A00 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c35821ggA00.A01(anonymousClass28912, c170347xR);
                }
            } else if (length == 0) {
            }
            map2 = c130546Ci.A00;
            if (map2.get(str3) != null) {
            }
        }
        return c35821ggA00.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A01(Context context, FbUserSession fbUserSession, C186238pf c186238pf, C186278pj c186278pj, C186398pv c186398pv, ThreadKey threadKey, C61M c61m, C6BA c6ba, Capabilities capabilities, C6CQ c6cq, InterfaceC163997lP interfaceC163997lP, C61K c61k, C6CO c6co, List list, List list2, Map map) {
        C6CT c6ct;
        C6CV c6cv;
        C6CW c6cw;
        C6CX c6cx;
        C6CY c6cy;
        C6CZ c6cz;
        C130466Ca c130466Ca;
        C130476Cb c130476Cb;
        C130486Cc c130486Cc;
        InterfaceC164647mX interfaceC164647mX;
        C130496Cd c130496Cd;
        C130506Ce c130506Ce;
        C130516Cf c130516Cf;
        C130526Cg c130526Cg;
        C130536Ch c130536Ch;
        C130546Ci c130546Ci;
        AbstractC187088rA abstractC187088rA;
        AbstractC187598s8 abstractC187598s8A05;
        InterfaceC164647mX interfaceC164647mXA00;
        boolean z;
        C6Ed c6Ed;
        C186428py c186428py;
        String str;
        Integer num;
        C61Z c61z;
        C61Z c61z2;
        C61Z c61z3;
        C61Z c61z4;
        InterfaceC164647mX interfaceC164647mX2;
        C61Z c61z5;
        C61Z c61z6;
        C61Z c61z7;
        C61Z c61z8;
        C61Z c61z9;
        C61Z c61z10;
        C61Z c61z11;
        C61Z c61z12;
        C61Z c61z13;
        C61Z c61z14;
        C61Z c61z15;
        C24750yX.A0G(c6ba, 2);
        C24750yX.A0G(list2, 6);
        C24750yX.A0G(c61k, 9);
        C24750yX.A0G(c61m, 10);
        if (c6co == null || (c61z15 = c6co.A0E) == null || (c6ct = (C6CT) c61z15.A00) == null) {
            c6ct = C6CT.A01;
        }
        if (c6ct.A00 && c61m.A00(context, fbUserSession, threadKey, list2)) {
            return C17700kr.A00;
        }
        if (c6co == null || (c61z14 = c6co.A08) == null || (c6cv = (C6CV) c61z14.A00) == null) {
            c6cv = C6CV.A02;
        }
        if (c6co == null || (c61z13 = c6co.A05) == null || (c6cw = (C6CW) c61z13.A00) == null) {
            c6cw = C6CW.A05;
        }
        if (c6co == null || (c61z12 = c6co.A09) == null || (c6cx = (C6CX) c61z12.A00) == null) {
            c6cx = C6CX.A01;
        }
        if (c6co == null || (c61z11 = c6co.A04) == null) {
            c6cy = C6CY.A01;
        } else {
            C6CY c6cy2 = (C6CY) c61z11.A00;
            c6cy = c6cy2;
            if (c6cy2 == null) {
            }
        }
        if (c6co == null || (c61z10 = c6co.A07) == null) {
            c6cz = C6CZ.A02;
        } else {
            C6CZ c6cz2 = (C6CZ) c61z10.A00;
            c6cz = c6cz2;
            if (c6cz2 == null) {
            }
        }
        if (c6co == null || (c61z9 = c6co.A03) == null) {
            c130466Ca = C130466Ca.A01;
        } else {
            C130466Ca c130466Ca2 = (C130466Ca) c61z9.A00;
            c130466Ca = c130466Ca2;
            if (c130466Ca2 == null) {
            }
        }
        if (c6co == null || (c61z8 = c6co.A00) == null || (c130476Cb = (C130476Cb) c61z8.A00) == null) {
            c130476Cb = new C130476Cb(false, false, false, false);
        }
        if (c6co == null || (c61z7 = c6co.A01) == null || (c130486Cc = (C130486Cc) c61z7.A00) == null) {
            c130486Cc = C130486Cc.A01;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC164647mX = null;
                break;
            }
            interfaceC164647mX = (InterfaceC164647mX) it.next();
            if (!C6EI.A0H(interfaceC164647mX) && C6EI.A0A(interfaceC164647mX)) {
                break;
            }
        }
        if (c6co == null || (c61z6 = c6co.A06) == null || (c130496Cd = (C130496Cd) c61z6.A00) == null) {
            c130496Cd = C130496Cd.A01;
        }
        if (c6co == null || (c61z5 = c6co.A0D) == null || (c130506Ce = (C130506Ce) c61z5.A00) == null) {
            c130506Ce = C130506Ce.A02;
        }
        InterfaceC164647mX interfaceC164647mX3 = null;
        if (c130506Ce.A01) {
            Iterator it2 = list.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((AbstractC187088rA) ((InterfaceC164647mX) it2.next())).A02 != c130506Ce.A00) {
                    i++;
                } else {
                    do {
                        i--;
                        if (-1 >= i) {
                            break;
                        }
                        interfaceC164647mX2 = (InterfaceC164647mX) list.get(i);
                        if (!((AbstractC187088rA) interfaceC164647mX2).A0F || (interfaceC164647mX2 instanceof C130856Dp)) {
                            break;
                        }
                    } while (!(interfaceC164647mX2 instanceof C6EM));
                    interfaceC164647mX3 = interfaceC164647mX2;
                }
            }
        }
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323715243594318L);
        if (c6co == null || (c61z4 = c6co.A0C) == null) {
            c130516Cf = C130516Cf.A01;
        } else {
            C130516Cf c130516Cf2 = (C130516Cf) c61z4.A00;
            c130516Cf = c130516Cf2;
            if (c130516Cf2 == null) {
            }
        }
        if (c6co == null || (c61z3 = c6co.A02) == null) {
            c130526Cg = C130526Cg.A01;
        } else {
            C130526Cg c130526Cg2 = (C130526Cg) c61z3.A00;
            c130526Cg = c130526Cg2;
            if (c130526Cg2 == null) {
            }
        }
        if (c6co == null || (c61z2 = c6co.A0B) == null) {
            c130536Ch = C130536Ch.A01;
        } else {
            C130536Ch c130536Ch2 = (C130536Ch) c61z2.A00;
            c130536Ch = c130536Ch2;
            if (c130536Ch2 == null) {
            }
        }
        if (c6co == null || (c61z = c6co.A0A) == null || (c130546Ci = (C130546Ci) c61z.A00) == null) {
            c130546Ci = C130546Ci.A01;
        }
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            InterfaceC164647mX interfaceC164647mXA6k = (InterfaceC164647mX) obj;
            C6ER c6erAqm = interfaceC163997lP.Aqm(list, i2);
            C1297869d c1297869d = C1297869d.A00;
            C186288pk c186288pk = (C186288pk) interfaceC164647mXA6k.B09(c1297869d);
            if (c186288pk == null || c130486Cc.A00.contains(((AbstractC187088rA) interfaceC164647mXA6k).A08)) {
                C1298169g c1298169g = C1298169g.A00;
                C186408pw c186408pw = (C186408pw) interfaceC164647mXA6k.B09(c1298169g);
                if (c186408pw != null) {
                    InterfaceC164647mX interfaceC164647mX4 = (InterfaceC164647mX) c186408pw.A00;
                    C186288pk c186288pk2 = (C186288pk) interfaceC164647mX4.B09(c1297869d);
                    if (c186288pk2 != null && !c130486Cc.A00.contains(((AbstractC187088rA) interfaceC164647mX4).A08) && (interfaceC164647mXA6k instanceof AbstractC187088rA) && (abstractC187088rA = (AbstractC187088rA) interfaceC164647mXA6k) != null && (abstractC187598s8A05 = abstractC187088rA.A05()) != null) {
                        AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) c186288pk2.A00;
                        String str2 = c186408pw.A01;
                        C18O.A1K(abstractC187088rA2, 0, str2);
                        abstractC187598s8A05.A01(c1298169g, new C186408pw(abstractC187088rA2, str2));
                        interfaceC164647mXA00 = abstractC187598s8A05.A00();
                        if (interfaceC164647mXA00 != null) {
                        }
                    }
                }
                if (c186238pf != null) {
                    C130016Aa c130016Aa = C130016Aa.A00;
                    InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) interfaceC164647mXA6k.B09(c130016Aa);
                    if (inlineEntityMetadata != null) {
                        boolean z2 = inlineEntityMetadata.A01;
                        boolean z3 = c186238pf.A00;
                        if (z2 != z3) {
                            Map map2 = inlineEntityMetadata.A00;
                            C24750yX.A0G(map2, 0);
                            interfaceC164647mXA6k = interfaceC164647mXA6k.A6k(c130016Aa, new InlineEntityMetadata(map2, z3));
                        }
                    }
                }
                C24750yX.A0G(interfaceC164647mXA6k, 0);
                boolean zA02 = c6cv.equals(C6CV.A02) ? false : A02(interfaceC164647mXA6k, c6cv.A00, c6cv.A01);
                if (zAc4) {
                    if (!zA02 && i2 < list.size() - 1) {
                        InterfaceC164647mX interfaceC164647mX5 = (InterfaceC164647mX) list.get(i2);
                        InterfaceC164647mX interfaceC164647mX6 = (InterfaceC164647mX) list.get(i2 + 1);
                        long j = C6ES.A00;
                        C24750yX.A0G(interfaceC164647mX5, 0);
                        C24750yX.A0G(interfaceC164647mX6, 1);
                        if (Math.abs(((AbstractC187088rA) interfaceC164647mX5).A02 - ((AbstractC187088rA) interfaceC164647mX6).A02) >= C6ES.A00) {
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                HeterogeneousMap heterogeneousMapA00 = A00(c186238pf, c186278pj, c186398pv, threadKey, c6ba, c130476Cb, capabilities, c6cq, c6cy, c6cz, c130526Cg, c130466Ca, c61k, c130536Ch, c130516Cf, c6cx, c130546Ci, interfaceC164647mXA6k, interfaceC164647mX, interfaceC164647mX3, list, list2, map, z);
                boolean zA022 = c6cw.equals(C6CW.A05) ? false : A02(interfaceC164647mXA6k, c6cw.A01, c6cw.A02);
                Map map3 = c6cx.A00;
                String str3 = ((AbstractC187088rA) interfaceC164647mXA6k).A08;
                c6Ed = (C6Ed) map3.get(str3);
                if (c6Ed == null) {
                    c6Ed = C6Ed.A03;
                }
                boolean z4 = false;
                if ((interfaceC164647mXA6k instanceof C5W2) && !C24750yX.areEqual(c6Ed, C6Ed.A03)) {
                    String str4 = null;
                    c186428py = (C186428py) interfaceC164647mXA6k.B09(AnonymousClass692.A00);
                    str = null;
                    if (c186428py != null) {
                        str4 = c186428py.A01;
                        str = c186428py.A00;
                    }
                    if (!AbstractC29281Ij.A09(str) || str4 == null) {
                        num = c6Ed.A00;
                        if (num != C0RG.A01 || num == C0RG.A0Y) {
                            if (A02(interfaceC164647mXA6k, c6Ed.A01, c6Ed.A02)) {
                                z4 = true;
                            }
                        }
                    } else {
                        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
                        if (C24750yX.areEqual(c1d3.A06(c1d3.A04()), c1d3.A06(C05D.A00(str4)))) {
                            if (Pattern.compile(".*@\\[00:00\\d].*").matcher(((C5W2) interfaceC164647mXA6k).A03).find() || str == null || !Pattern.compile(".*@\\[00:00\\d].*").matcher(str).find()) {
                            }
                        }
                    }
                }
                C130996Ei c130996Ei = (C130996Ei) c130496Cd.A00.get(str3);
                arrayList.add(new C131016Ek(interfaceC164647mXA6k, new C131006Ej(capabilities, heterogeneousMapA00, c6erAqm, zA02, zA022, z4, c130996Ei == null ? c130996Ei.A02 : false)));
                i2 = i3;
            } else {
                interfaceC164647mXA00 = (C142646ln) c186288pk.A00;
            }
            interfaceC164647mXA6k = interfaceC164647mXA00;
            if (c186238pf != null) {
            }
            C24750yX.A0G(interfaceC164647mXA6k, 0);
            if (c6cv.equals(C6CV.A02)) {
            }
            if (zAc4) {
            }
            HeterogeneousMap heterogeneousMapA002 = A00(c186238pf, c186278pj, c186398pv, threadKey, c6ba, c130476Cb, capabilities, c6cq, c6cy, c6cz, c130526Cg, c130466Ca, c61k, c130536Ch, c130516Cf, c6cx, c130546Ci, interfaceC164647mXA6k, interfaceC164647mX, interfaceC164647mX3, list, list2, map, z);
            if (c6cw.equals(C6CW.A05)) {
            }
            Map map32 = c6cx.A00;
            String str32 = ((AbstractC187088rA) interfaceC164647mXA6k).A08;
            c6Ed = (C6Ed) map32.get(str32);
            if (c6Ed == null) {
            }
            boolean z42 = false;
            if (interfaceC164647mXA6k instanceof C5W2) {
                String str42 = null;
                c186428py = (C186428py) interfaceC164647mXA6k.B09(AnonymousClass692.A00);
                str = null;
                if (c186428py != null) {
                }
                if (AbstractC29281Ij.A09(str)) {
                    num = c6Ed.A00;
                    if (num != C0RG.A01) {
                        if (A02(interfaceC164647mXA6k, c6Ed.A01, c6Ed.A02)) {
                        }
                    }
                }
            }
            C130996Ei c130996Ei2 = (C130996Ei) c130496Cd.A00.get(str32);
            arrayList.add(new C131016Ek(interfaceC164647mXA6k, new C131006Ej(capabilities, heterogeneousMapA002, c6erAqm, zA02, zA022, z42, c130996Ei2 == null ? c130996Ei2.A02 : false)));
            i2 = i3;
        }
        return arrayList;
    }

    public static final boolean A02(InterfaceC164647mX interfaceC164647mX, String str, String str2) {
        if (A03(interfaceC164647mX, str, str2)) {
            return true;
        }
        if (!(interfaceC164647mX instanceof C7MC)) {
            return false;
        }
        ImmutableList immutableList = ((C7MC) interfaceC164647mX).A00;
        if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
            return false;
        }
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            AbstractC187088rA abstractC187088rA = (AbstractC187088rA) it.next();
            C24750yX.A0F(abstractC187088rA);
            if (A03(abstractC187088rA, str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A03(InterfaceC164647mX interfaceC164647mX, String str, String str2) {
        if (str == null || str.length() == 0 || !C24750yX.areEqual(((AbstractC187088rA) interfaceC164647mX).A08, str)) {
            return (str2 == null || str2.length() == 0 || !str2.equals(((AbstractC187088rA) interfaceC164647mX).A0A)) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList A04(C130386Bn c130386Bn, List list, Map map, Function0 function0, boolean z) {
        Map mapA10;
        Collection collectionSingletonList;
        if (list == null) {
            list = C17700kr.A00;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            linkedHashMap.put(((AbstractC187088rA) ((InterfaceC164647mX) obj)).A0A, obj);
        }
        ImmutableList immutableList = c130386Bn.A0A;
        C24750yX.A0C(immutableList);
        long jNow = ((InterfaceC17960lN) C272118f.A01(131160)).now();
        if (z) {
            if (map != null) {
                mapA10 = C18N.A10();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (AbstractC203559l0.A00(AnonymousClass001.A01(entryA13.getValue()))) {
                        AbstractC93754aD.A1Q(entryA13, mapA10);
                    }
                }
                if (map.size() != mapA10.size()) {
                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("unexpected active typing stats in typing user status map", 408166470);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator itA122 = AnonymousClass001.A12(map);
                    while (itA122.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                        if (!AbstractC203559l0.A00(AnonymousClass001.A01(entryA132.getValue()))) {
                            AbstractC93754aD.A1Q(entryA132, linkedHashMapA10);
                        }
                    }
                    ArrayList arrayListA0u = AnonymousClass001.A0u(linkedHashMapA10.size());
                    Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                        AnonymousClass001.A1J(arrayListA0u, AnonymousClass001.A01(C18P.A0g(itA10)));
                    }
                    interfaceC09250JqACl.A8c("typing status", arrayListA0u.toString());
                    interfaceC09250JqACl.report();
                }
                if (mapA10.isEmpty()) {
                    ImmutableList immutableList2 = c130386Bn.A0C;
                    C24750yX.A0C(immutableList2);
                    ArrayList arrayList = new ArrayList();
                    Iterator<E> it = immutableList2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (mapA10.containsKey(((C5W0) next).A06)) {
                            arrayList.add(next);
                        }
                    }
                    ImmutableList immutableList3 = c130386Bn.A0B;
                    C24750yX.A0C(immutableList3);
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<E> it2 = immutableList3.iterator();
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (mapA10.containsKey(((C5W0) next2).A06)) {
                            arrayList2.add(next2);
                        }
                    }
                    List listA0m = AbstractC12100Xa.A0m(AbstractC12100Xa.A10(arrayList, arrayList2));
                    if (!listA0m.isEmpty()) {
                        String strValueOf = z ? ((C5W0) listA0m.get(0)).A06 : String.valueOf(jNow);
                        C24750yX.A0F(strValueOf);
                        C1520979q c1520979q = new C1520979q();
                        c1520979q.A03(strValueOf);
                        Object obj2 = listA0m.get(0);
                        C24750yX.A0C(obj2);
                        c1520979q.A02((C5W0) obj2);
                        c1520979q.A01 = listA0m;
                        c1520979q.A02 = true;
                        c1520979q.A0G = false;
                        Number number = (Number) mapA10.get(((C5W0) listA0m.get(0)).A06);
                        c1520979q.A00 = number != null ? number.intValue() : -1;
                        ((AbstractC187598s8) c1520979q).A02 = jNow;
                        ((AbstractC187598s8) c1520979q).A01 = jNow;
                        collectionSingletonList = Collections.singletonList(new C6EX(c1520979q));
                        C24750yX.A0C(collectionSingletonList);
                    }
                }
            }
            collectionSingletonList = C17700kr.A00;
        } else {
            mapA10 = map;
            if (map != null) {
                if (mapA10.isEmpty()) {
                    collectionSingletonList = C17700kr.A00;
                }
            }
        }
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it3 = immutableList.iterator();
            int i = 0;
            while (it3.hasNext()) {
                if (linkedHashMap.remove(((AbstractC187088rA) ((InterfaceC164647mX) it3.next())).A0A) != null && (i = i + 1) < 0) {
                    AbstractC16250gj.A1K();
                    throw C0RU.createAndThrow();
                }
            }
            if (i > 0) {
                function0.invoke();
            }
        }
        return AbstractC12100Xa.A0e(immutableList, AbstractC12100Xa.A0e(linkedHashMap.values(), collectionSingletonList));
    }
}
