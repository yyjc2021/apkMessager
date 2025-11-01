package com.meta.metaai.voicecard.conversationstarters.service;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C2OO;
import p000X.C39433Iox;
import p000X.C39693ItL;
import p000X.C39694ItM;
import p000X.C40326J9v;
import p000X.C40352JAv;
import p000X.C41081Jbq;
import p000X.C43306Kco;
import p000X.C4JT;
import p000X.CJF;
import p000X.D5S;
import p000X.EnumC39785Ius;
import p000X.EnumC39984Iy9;
import p000X.EnumC39997IyM;
import p000X.EnumC40009IyY;
import p000X.EnumC40085Izz;
import p000X.HT4;
import p000X.IDS;
import p000X.IDT;
import p000X.IDU;
import p000X.IDV;
import p000X.IDW;
import p000X.IDX;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.J0A;
import p000X.JGU;
import p000X.K8G;
import p000X.KPT;
import p000X.L5K;
import p000X.L5L;
import p000X.L5M;
import p000X.L5N;
import p000X.L5O;
import p000X.L5P;
import p000X.L5Q;
import p000X.PhK;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class MetaAiConversationStartersNetworkService {
    public C4JT A00;

    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(CJF cjf, InterfaceC09350Kg interfaceC09350Kg, int i) throws Exception {
        C43306Kco c43306KcoA01;
        String str;
        EnumC39785Ius enumC39785Ius;
        KPT kpt;
        EnumC40085Izz enumC40085Izz;
        int iOrdinal;
        Object obj;
        if (C43306Kco.A02(39, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i2 = c43306KcoA01.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(this, interfaceC09350Kg, 39);
            }
        }
        Object objA01 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c43306KcoA01.A00;
        if (i3 == 0) {
            C0AX.A01(objA01);
            long jA04 = AbstractC22355AkG.A04(i);
            C24750yX.A0G(cjf, 0);
            try {
                Object objA0n = AbstractC93754aD.A0n(C41081Jbq.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.voicecard.conversationstarters.graphql.UnifiedConversationStartersQuery.BuilderForUseCase");
                K8G k8g = (K8G) objA0n;
                int iOrdinal2 = cjf.ordinal();
                if (iOrdinal2 == 1) {
                    str = "META_AI_TEXT_STARTERS_STATIC";
                } else {
                    if (iOrdinal2 != 0) {
                        throw C18N.A16();
                    }
                    str = "META_AI_VOICE_AND_TEXT_STARTERS_STATIC";
                }
                k8g.A01.A06("use_case", C24750yX.A04(str));
                InterfaceC89604Fx interfaceC89604FxACR = k8g.ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(jA04);
                interfaceC89604FxACR.setFreshCacheAgeMs(jA04);
                c43306KcoA01.A01 = this;
                c43306KcoA01.A00 = 1;
                objA01 = AbstractC41827JoK.A01(this.A00, interfaceC89604FxACR, c43306KcoA01);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        Object objA18 = (JGU) objA01;
        if (objA18 instanceof C25860CHg) {
            Object obj2 = (L5Q) JGU.A01(objA18);
            List listA0q = (obj2 == null || (obj = (L5P) ((HT4) obj2).A0L(1901044378, IDX.class, 871445141)) == null) ? C17700kr.A00 : AbstractC22354AkF.A0q((HT4) obj, IDW.class, -1888595211);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = listA0q.iterator();
            long j = 0;
            while (it.hasNext()) {
                HT4 ht4 = (HT4) ((L5O) it.next());
                Object obj3 = (L5N) ht4.A0T(IDV.class, -1799936896);
                String strA0t = obj3 != null ? ((HT4) obj3).A0t(1915030487) : null;
                Object obj4 = (L5N) ht4.A0T(IDV.class, -1799936896);
                Enum enumA0h = obj4 != null ? ((HT4) obj4).A0h(PhK.A0U, 50511102) : null;
                Object obj5 = (L5N) ht4.A0T(IDV.class, -1799936896);
                if (obj5 != null) {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x((HT4) obj5, IDU.class, -1525319953, -1108677367);
                    if (immutableListA0x.isEmpty()) {
                        continue;
                    } else {
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator<E> it2 = immutableListA0x.iterator();
                        long j2 = 0;
                        long j3 = j;
                        while (it2.hasNext()) {
                            HT4 ht42 = (HT4) ((L5M) it2.next());
                            String strA0k = ht42.A0k();
                            String strA0m = ht42.A0m();
                            String strA0t2 = ht42.A0t(870694330);
                            C2OO c2oo = (C2OO) ht42.A0h(C2OO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1787459215);
                            EnumC39997IyM enumC39997IyM = (EnumC39997IyM) ht42.A0h(EnumC39997IyM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1634260894);
                            if (enumC39997IyM == null) {
                                enumC39785Ius = EnumC39785Ius.A04;
                            } else {
                                int iOrdinal3 = enumC39997IyM.ordinal();
                                if (iOrdinal3 == 2) {
                                    enumC39785Ius = EnumC39785Ius.A03;
                                } else if (iOrdinal3 != 3) {
                                    if (iOrdinal3 != 1) {
                                        throw AnonymousClass002.A05(enumC39997IyM, "Unsupported prompt mode: ", AnonymousClass001.A0k());
                                    }
                                    enumC39785Ius = EnumC39785Ius.A02;
                                }
                            }
                            Object obj6 = (L5K) ht42.A0L(1634130548, IDS.class, -1248733422);
                            String strA0n = obj6 != null ? ((HT4) obj6).A0n() : null;
                            Object obj7 = (L5L) ht42.A0L(-881276224, IDT.class, 1156737706);
                            String strA0n2 = obj7 != null ? ((HT4) obj7).A0n() : null;
                            EnumC40009IyY enumC40009IyY = (EnumC40009IyY) ht42.A0h(EnumC40009IyY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1513412133);
                            EnumC39984Iy9 enumC39984Iy9 = (EnumC39984Iy9) ht42.A0h(EnumC39984Iy9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1109722326);
                            Integer num = (enumC39984Iy9 == null || (iOrdinal = enumC39984Iy9.ordinal()) == 2 || iOrdinal != 1) ? C0RG.A01 : C0RG.A00;
                            if (strA0k != null && strA0m != null && strA0t2 != null) {
                                if (strA0n == null || strA0n.length() == 0) {
                                    kpt = null;
                                } else {
                                    kpt = new KPT();
                                    kpt.A00 = strA0n;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                                if (enumC40009IyY != null) {
                                    switch (enumC40009IyY.ordinal()) {
                                        case 1:
                                            enumC40085Izz = EnumC40085Izz.A02;
                                            break;
                                        case 2:
                                            enumC40085Izz = EnumC40085Izz.A03;
                                            break;
                                        case 3:
                                            enumC40085Izz = EnumC40085Izz.A04;
                                            break;
                                        case 4:
                                        default:
                                            enumC40085Izz = EnumC40085Izz.A05;
                                            break;
                                        case 5:
                                            enumC40085Izz = EnumC40085Izz.A06;
                                            break;
                                        case 6:
                                            enumC40085Izz = EnumC40085Izz.A07;
                                            break;
                                    }
                                    j++;
                                    C24750yX.A0G(num, 11);
                                    C40352JAv c40352JAv = new C40352JAv();
                                    c40352JAv.A07 = strA0m;
                                    c40352JAv.A0A = strA0k;
                                    c40352JAv.A08 = strA0t2;
                                    c40352JAv.A05 = enumC39785Ius;
                                    c40352JAv.A02 = c2oo;
                                    c40352JAv.A04 = kpt;
                                    c40352JAv.A03 = enumC40085Izz;
                                    c40352JAv.A09 = strA0n2;
                                    c40352JAv.A00 = j3;
                                    c40352JAv.A01 = j2;
                                    c40352JAv.A06 = num;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    j2++;
                                    j3 = j;
                                    arrayListA0t2.add(c40352JAv);
                                }
                            }
                        }
                        String string = enumA0h != null ? enumA0h.toString() : null;
                        C40326J9v c40326J9v = new C40326J9v();
                        c40326J9v.A00 = string;
                        c40326J9v.A01 = strA0t;
                        c40326J9v.A02 = arrayListA0t2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c40326J9v);
                    }
                }
            }
            objA18 = AbstractC36435HSq.A18(arrayListA0t);
        } else if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (objA18 instanceof C25860CHg) {
            return new D5S(C39694ItM.A00, (List) ((C25860CHg) objA18).A00);
        }
        if (!(objA18 instanceof C39433Iox)) {
            throw C18N.A16();
        }
        J0A j0a = new J0A(((C39433Iox) objA18).A00.toString());
        C39693ItL c39693ItL = new C39693ItL();
        c39693ItL.A00 = j0a;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new D5S(c39693ItL, C17700kr.A00);
    }
}
