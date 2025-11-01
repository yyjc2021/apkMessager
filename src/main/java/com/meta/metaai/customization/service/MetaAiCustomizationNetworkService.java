package com.meta.metaai.customization.service;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BP0;
import p000X.BP1;
import p000X.BP2;
import p000X.BP3;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C23000AvB;
import p000X.C23870BOx;
import p000X.C23872BOz;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C25872CHs;
import p000X.C25874CHu;
import p000X.C27630Cyw;
import p000X.C27668Czd;
import p000X.C27669Cze;
import p000X.C27670Czf;
import p000X.C28024DIv;
import p000X.C28025DIw;
import p000X.C39433Iox;
import p000X.C4JT;
import p000X.C99824lL;
import p000X.CP2;
import p000X.CZ0;
import p000X.CZ9;
import p000X.D5R;
import p000X.D5V;
import p000X.DJ2;
import p000X.EBp;
import p000X.EBq;
import p000X.EBr;
import p000X.EBt;
import p000X.EBu;
import p000X.EBv;
import p000X.EnumC25987CMh;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;
import p000X.JGU;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MetaAiCustomizationNetworkService {
    public C4JT A00;

    public static final DJ2 A00() throws Exception {
        try {
            Object objA0n = AbstractC93754aD.A0n(C27670Czf.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.customization.graphql.MetaAiCustomizationGenAiSetModeMutation.Builder");
            return (DJ2) objA0n;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(D5R d5r, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(34, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 34);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                DJ2 dj2A00 = A00();
                String str = d5r.A00;
                GraphQlQueryParamSet graphQlQueryParamSet = dj2A00.A01;
                graphQlQueryParamSet.A06("instructions", str);
                graphQlQueryParamSet.A06("client_surface", "FB_MSGR");
                graphQlQueryParamSet.A03("trigger_admin_text");
                String str2 = d5r.A01;
                if (str2 != null) {
                    graphQlQueryParamSet.A06("response_length", str2);
                }
                C99824lL c99824lLA00 = DJ2.A00(dj2A00);
                C4JT c4jt = this.A00;
                C24750yX.A0F(c99824lLA00);
                c23000AvB.A00 = 1;
                if (AbstractC41827JoK.A01(c4jt, c99824lLA00, c23000AvB) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
        } catch (Exception unused) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(35, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 35);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                DJ2 dj2A00 = A00();
                dj2A00.A01.A06("persona_id", str);
                C99824lL c99824lLA00 = DJ2.A00(dj2A00);
                C4JT c4jt = this.A00;
                C24750yX.A0F(c99824lLA00);
                c23000AvB.A00 = 1;
                if (AbstractC41827JoK.A01(c4jt, c99824lLA00, c23000AvB) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
        } catch (Exception unused) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0057 A[PHI: r3 r6
      0x0057: PHI (r3v19 java.lang.String) = (r3v6 java.lang.String), (r3v21 java.lang.String) binds: [B:138:0x0055, B:136:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r6v8 java.lang.Object) = (r6v3 java.lang.Object), (r6v10 java.lang.Object) binds: [B:138:0x0055, B:136:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x011d A[PHI: r3 r6
      0x011d: PHI (r3v7 java.lang.String) = (r3v6 java.lang.String), (r3v19 java.lang.String) binds: [B:138:0x0055, B:140:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x011d: PHI (r6v4 java.lang.Object) = (r6v3 java.lang.Object), (r6v8 java.lang.Object) binds: [B:138:0x0055, B:140:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C23000AvB c23000AvB;
        Object obj;
        String strA0t;
        Object next;
        Object obj2;
        Object obj3;
        if (C23000AvB.A01(32, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 32);
            }
        }
        Object objA01 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            try {
                Object objA0n = AbstractC93754aD.A0n(C27669Cze.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.customization.graphql.MetaAICustomizationSettingsQuery.Builder");
                C28025DIw c28025DIw = (C28025DIw) objA0n;
                c28025DIw.A01.A06("surface", "MSGR_TEXT");
                InterfaceC89604Fx interfaceC89604FxACR = c28025DIw.ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                c23000AvB.A00 = 1;
                objA01 = AbstractC41827JoK.A01(this.A00, interfaceC89604FxACR, c23000AvB);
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
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        Object c25860CHg = (JGU) objA01;
        if (c25860CHg instanceof C25860CHg) {
            Object obj4 = (EBv) JGU.A01(c25860CHg);
            if (obj4 != null) {
                obj = (EBu) ((HT4) obj4).A0L(478157131, BP3.class, 1553969068);
                if (obj != null && (strA0t = ((HT4) obj).A0t(757376421)) != null) {
                    Enum enumA0h = ((HT4) obj).A0h(EnumC25987CMh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 529860772);
                    String string = enumA0h != null ? enumA0h.toString() : null;
                    D5R d5r = new D5R(strA0t, string);
                    List<Object> listA0q = (obj == null || (obj3 = (EBt) ((HT4) obj).A0L(-916091301, BP2.class, -24650194)) == null) ? C17700kr.A00 : AbstractC22354AkF.A0q((HT4) obj3, BP1.class, 1850381828);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    CZ9 cz9 = null;
                    for (Object obj5 : listA0q) {
                        if (obj5 != null && (obj2 = (EBr) ((HT4) obj5).A0T(BP0.class, -1267090339)) != null) {
                            HT4 ht4 = (HT4) obj2;
                            String strA0m = ht4.A0m();
                            Object obj6 = (EBq) ht4.A0L(-2045132926, C23872BOz.class, -1307303400);
                            String strA0l = obj6 != null ? ((HT4) obj6).A0l() : null;
                            String strA0t2 = ht4.A0t(2032294756);
                            Boolean boolA0n = AbstractC22355AkG.A0n(ht4, 1865823208);
                            Object obj7 = (EBq) ht4.A0L(-2045132926, C23872BOz.class, -1307303400);
                            ImmutableList immutableListA0R = obj7 != null ? AbstractC93764aE.A0R((HT4) obj7, 473390171) : null;
                            if (strA0m != null && strA0l != null) {
                                String strValueOf = String.valueOf(strA0t2);
                                C24750yX.A0G(strValueOf, 3);
                                CZ9 cz92 = new CZ9();
                                cz92.A00 = strA0m;
                                cz92.A01 = strA0l;
                                cz92.A02 = strValueOf;
                                cz92.A03 = immutableListA0R;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (C18O.A1Y(boolA0n, true)) {
                                    cz9 = cz92;
                                }
                                arrayListA0t.add(cz92);
                            }
                        }
                    }
                    if (cz9 == null) {
                        Iterator it = arrayListA0t.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (C24750yX.areEqual(((CZ9) next).A00, "867051314767696")) {
                                break;
                            }
                        }
                        cz9 = (CZ9) next;
                    }
                    D5V d5v = new D5V(cz9, C25874CHu.A00, cz9 == null ? C0RG.A0C : C0RG.A01, arrayListA0t);
                    C27630Cyw c27630Cyw = new C27630Cyw();
                    c27630Cyw.A01 = d5r;
                    c27630Cyw.A00 = d5v;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25860CHg = new C25860CHg(c27630Cyw);
                }
            } else {
                obj = null;
            }
            strA0t = "";
            if (obj != null) {
            }
        } else if (!(c25860CHg instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (c25860CHg instanceof C25860CHg) {
            return ((C25860CHg) c25860CHg).A00;
        }
        if (!(c25860CHg instanceof C39433Iox)) {
            throw C18N.A16();
        }
        CP2 cp2 = new CP2(((C39433Iox) c25860CHg).A00.toString());
        D5R d5r2 = new D5R("", null);
        C25872CHs c25872CHs = new C25872CHs();
        c25872CHs.A00 = cp2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        D5V d5v2 = new D5V(null, c25872CHs, null, C17700kr.A00);
        C27630Cyw c27630Cyw2 = new C27630Cyw();
        c27630Cyw2.A01 = d5r2;
        c27630Cyw2.A00 = d5v2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27630Cyw2;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(InterfaceC09350Kg interfaceC09350Kg) throws Exception {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(33, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 33);
            }
        }
        Object objA01 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            try {
                Object objA0n = AbstractC93754aD.A0n(C27668Czd.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.customization.graphql.FetchTextCustomizationInstructionPillsQuery.Builder");
                InterfaceC89604Fx interfaceC89604FxACR = ((C28024DIv) objA0n).ACR();
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                c23000AvB.A00 = 1;
                objA01 = AbstractC41827JoK.A01(this.A00, interfaceC89604FxACR, c23000AvB);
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
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        Object c25860CHg = (JGU) objA01;
        if (c25860CHg instanceof C25860CHg) {
            Object obj = (EBp) JGU.A01(c25860CHg);
            List<Object> listA0x = obj != null ? AbstractC165607oQ.A0x((HT4) obj, C23870BOx.class, -1759999414, -2096275329) : C17700kr.A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : listA0x) {
                if (obj2 != null) {
                    HT4 ht4 = (HT4) obj2;
                    String strA0t = ht4.A0t(3440953);
                    String strA0t2 = ht4.A0t(301526158);
                    if (strA0t != null && strA0t2 != null) {
                        CZ0 cz0 = new CZ0();
                        cz0.A01 = strA0t;
                        cz0.A00 = strA0t2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(cz0);
                    }
                }
            }
            c25860CHg = new C25860CHg(arrayListA0t);
        } else if (!(c25860CHg instanceof C39433Iox)) {
            throw C18N.A16();
        }
        if (c25860CHg instanceof C25860CHg) {
            return ((C25860CHg) c25860CHg).A00;
        }
        if (c25860CHg instanceof C39433Iox) {
            return C17700kr.A00;
        }
        throw C18N.A16();
    }
}
