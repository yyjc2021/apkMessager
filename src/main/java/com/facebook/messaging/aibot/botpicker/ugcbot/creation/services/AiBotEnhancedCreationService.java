package com.facebook.messaging.aibot.botpicker.ugcbot.creation.services;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC26261CaW;
import p000X.AbstractC27814D5p;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass177;
import p000X.BD0;
import p000X.BD1;
import p000X.BD2;
import p000X.BD3;
import p000X.BD4;
import p000X.BD5;
import p000X.BD6;
import p000X.BD7;
import p000X.BD8;
import p000X.BD9;
import p000X.BDA;
import p000X.BDB;
import p000X.BDC;
import p000X.BDD;
import p000X.BDE;
import p000X.BDF;
import p000X.BDG;
import p000X.BDH;
import p000X.BDI;
import p000X.BE6;
import p000X.BE7;
import p000X.BE8;
import p000X.BEP;
import p000X.BEQ;
import p000X.BFK;
import p000X.BFL;
import p000X.BFM;
import p000X.BFN;
import p000X.BFP;
import p000X.BON;
import p000X.BOP;
import p000X.BRM;
import p000X.BSQ;
import p000X.BSa;
import p000X.BSd;
import p000X.BTE;
import p000X.BTM;
import p000X.BUo;
import p000X.BUp;
import p000X.C03R;
import p000X.C06T;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C118805ie;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C22381Akh;
import p000X.C22454Alu;
import p000X.C22456Alw;
import p000X.C22460Am0;
import p000X.C22613AoX;
import p000X.C23546BCl;
import p000X.C23547BCm;
import p000X.C23548BCn;
import p000X.C23549BCo;
import p000X.C23552BCr;
import p000X.C23553BCs;
import p000X.C23554BCt;
import p000X.C23555BCu;
import p000X.C23556BCv;
import p000X.C23557BCw;
import p000X.C23558BCx;
import p000X.C23559BCy;
import p000X.C23560BCz;
import p000X.C23587BEa;
import p000X.C23588BEb;
import p000X.C23890BPr;
import p000X.C23896BPy;
import p000X.C23949BSm;
import p000X.C23951BSo;
import p000X.C23954BSr;
import p000X.C23955BSs;
import p000X.C23959BSw;
import p000X.C23960BSx;
import p000X.C23962BSz;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27855DAk;
import p000X.C29009Dkz;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.CM1;
import p000X.CM2;
import p000X.CMC;
import p000X.CME;
import p000X.D57;
import p000X.D9M;
import p000X.EZI;
import p000X.EnumC25960CLg;
import p000X.EnumC25983CMd;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AiBotEnhancedCreationService {
    public C118805ie A00;
    public final C273418w A01 = AbstractC22354AkF.A0G();

    /* JADX WARN: Removed duplicated region for block: B:155:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C58472je A00(C22456Alw c22456Alw, BSd bSd, BSa bSa, C23960BSx c23960BSx) {
        String str;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        BSQ bsq;
        BSQ bsq2;
        BSQ bsq3;
        BSQ bsq4;
        if (bSd == null || (str = bSd.A05) == null) {
            str = bSa.A06;
        }
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(137);
        c58472jeA0H.A0A("name", c22456Alw.A0B);
        String str3 = c22456Alw.A0J;
        c58472jeA0H.A0A("intro", str3);
        c58472jeA0H.A07("update_capabilities", true);
        C22454Alu c22454Alu = c22456Alw.A04;
        List list = (List) c22454Alu.A01;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        Iterator it = list.iterator();
        while (true) {
            str2 = null;
            if (!it.hasNext()) {
                break;
            }
            C58472je c58472jeA00 = C23949BSm.A00(it);
            c58472jeA00.A0B("plugin_overrides", null);
            c58472jeA00.A0B("enabled_apps", C24750yX.A07("MESSENGER"));
            arrayListA1S.add(c58472jeA00);
        }
        c58472jeA0H.A0B("capabilities", arrayListA1S);
        List list2 = (List) c22454Alu.A03;
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list2);
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayListA1S2.add(AbstractC22364AkP.A0H(AbstractC22353AkE.A12(it2)));
        }
        c58472jeA0H.A0B("example_dialogue", arrayListA1S2);
        BTM btm = c22456Alw.A05;
        c58472jeA0H.A0A("description", btm != null ? btm.A03 : null);
        c58472jeA0H.A0A("tagline", str3);
        c58472jeA0H.A07("update_facts", true);
        String str4 = bSa.A03;
        c58472jeA0H.A0A("image_prompt", str4);
        c58472jeA0H.A0A("imagine_image_id", str);
        c58472jeA0H.A0A("new_persona_version_image_id", str);
        c58472jeA0H.A0B("facts", (List) c22454Alu.A05);
        c58472jeA0H.A0A("welcome_message", c22454Alu.A07);
        List list3 = (List) c22454Alu.A04;
        c58472jeA0H.A0A("icebreaker_prompt_1", list3.isEmpty() ? "" : (String) C18N.A0p(list3));
        c58472jeA0H.A0A("icebreaker_prompt_2", list3.isEmpty() ? "" : C18N.A0w(list3, 1));
        c58472jeA0H.A0A("icebreaker_prompt_3", list3.isEmpty() ? "" : (String) list3.get(2));
        c58472jeA0H.A0A("voice_id", (c23960BSx == null || (bsq4 = c23960BSx.A01) == null) ? null : bsq4.A03);
        c58472jeA0H.A0A("voice_selection_name", (c23960BSx == null || (bsq3 = c23960BSx.A01) == null) ? null : bsq3.A04);
        c58472jeA0H.A0A("voice_intensity", (c23960BSx == null || (bsq2 = c23960BSx.A01) == null) ? null : bsq2.A00);
        if (c23960BSx != null && (bsq = c23960BSx.A01) != null) {
            str2 = bsq.A02;
        }
        c58472jeA0H.A0A("voice_sentiment", str2);
        c58472jeA0H.A07("user_selected_parody", Boolean.valueOf(c22456Alw.A0W));
        c58472jeA0H.A07("user_uploaded_image", Boolean.valueOf(c22456Alw.A0N));
        List listA0g = null;
        if (bSd != null) {
            C03R c03r = bSd.A08;
            C03R c03r2 = bSd.A0A;
            C03R c03r3 = bSd.A07;
            C03R c03r4 = bSd.A09;
            if (c03r3 != null) {
                obj = c03r3.first;
                obj2 = c03r3.second;
            } else {
                obj = null;
                obj2 = null;
            }
            if (c03r4 != null) {
                obj3 = c03r4.first;
                obj4 = c03r4.second;
            } else {
                obj3 = null;
                obj4 = null;
            }
            List listA0g2 = (obj == null || obj2 == null) ? null : AbstractC22364AkP.A0g(obj, obj2);
            if (obj3 != null && obj4 != null) {
                listA0g = AbstractC22364AkP.A0g(obj3, obj4);
            }
            if (c03r2 != null) {
                boolean z = listA0g != null;
                boolean z2 = (c03r == null || listA0g2 == null) ? false : true;
                if (z || z2) {
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(135);
                    if (z && listA0g != null) {
                        c58472jeA0H2.A08("profile_picture_width", (Double) c03r2.first);
                        c58472jeA0H2.A0B("profile_picture_center", listA0g);
                    }
                    if (z2 && listA0g2 != null) {
                        AbstractC22364AkP.A0x(c58472jeA0H2, listA0g2, c03r);
                    }
                    c58472jeA0H.A06(c58472jeA0H2, "cropping_points");
                }
            }
        }
        String str5 = bSa.A08;
        if (str5 != null) {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str5, "style_id");
            C06T.A00(c06tA0Q, bSa.A04, "imagine_image_id");
            C06T.A00(c06tA0Q, str4, "style_prompt");
            AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "style_info");
        }
        return c58472jeA0H;
    }

    public static C23959BSw A01(String str, int i) {
        return new C23959BSw((C23955BSs) null, (BRM) null, (String) null, (String) null, (String) null, str, i);
    }

    public static String A02(Context context, String str, Throwable th) {
        String message = th.getMessage();
        return (message == null || !AbstractC18130li.A0V(message, "4288029", false)) ? str : context.getString(2132022296);
    }

    public static final List A03(String str, List list, Map map) {
        if (map.isEmpty() || map.get(str) != EnumC25983CMd.PUBLIC) {
            return C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((C23949BSm) obj).A03) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C18N.A1L(((C23949BSm) it.next()).A00, arrayListA1R);
        }
        return arrayListA1R;
    }

    public static void A04(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(new C23962BSz(((HT4) it.next()).A0t(-1676993315), 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0t;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        String strA0m;
        Context context2 = context;
        if (C22460Am0.A02(29, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 29);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C27855DAk.A02("avatar_generation_request_sent", 400895045);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezi, 0);
                graphQlQueryParamSetA0U.A01(ezi, "input");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BD2.class, "ImmersiveCreationUpdatePreviousFieldsAndFetchAvatarInfo", null, "input", "fbandroid", 47250181, 384, 3326232947L, 3326232947L, false, true));
                c99824lLA02.A04(C18N.A08(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(this.A01), fbUserSession), 72623125267285268L));
                objA00 = C22460Am0.A00(fbUserSession, c99824lLA02, context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t5 = C18N.A0t(context2, 2132022295);
        Throwable thA00 = C0AW.A00(objA0u);
        C23959BSw c23959BSwA01 = null;
        if (thA00 != null) {
            String strA02 = A02(context2, strA0t5, thA00);
            C24750yX.A0F(strA02);
            Integer num = thA00 instanceof CancellationException ? C0RG.A0C : C0RG.A01;
            C24750yX.A0G(num, 0);
            AbstractC26261CaW.A00(num, 400895045);
            return A01(strA02, 31);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BD1.class, 583976368, -1278590528)) != null) {
            String strA0m2 = ht4A0J.A0m();
            HT4 ht4A0F = AbstractC22363AkO.A0F(ht4A0J, BD0.class, -1043567561);
            if (ht4A0F != null) {
                strA0t = ht4A0F.A0t(1494782724);
                strA0t2 = ht4A0F.A0t(-1600778267);
                strA0t3 = ht4A0F.A0t(662274248);
                HT4 ht4A0I = AbstractC22364AkP.A0I(ht4A0F, C23560BCz.class, -154196080);
                if (ht4A0I != null) {
                    strA0t4 = ht4A0I.A0t(-1471857336);
                }
                if (strA0m2 != null || strA0m2.length() == 0 || strA0t == null || strA0t.length() == 0 || strA0t2 == null || strA0t2.length() == 0 || strA0t3 == null || strA0t3.length() == 0) {
                    Integer num2 = C0RG.A01;
                    C24750yX.A0G(num2, 0);
                    AbstractC26261CaW.A00(num2, 400895045);
                    c23959BSwA01 = A01(strA0t5, 30);
                } else {
                    C27855DAk.A01(400895045, (short) 467);
                    C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
                    BRM brm = new BRM();
                    brm.A04 = strA0m;
                    brm.A02 = null;
                    brm.A06 = null;
                    brm.A08 = strA0t;
                    brm.A07 = strA0t2;
                    brm.A03 = strA0t3;
                    brm.A05 = strA0t4;
                    brm.A00 = c22381Akh;
                    brm.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c23959BSwA01 = new C23959BSw((C23955BSs) null, brm, strA0m2, (String) null, (String) null, (String) null, 78);
                }
            } else {
                strA0t = null;
                strA0t2 = null;
                strA0t3 = null;
            }
            strA0t4 = null;
            strA0m = ht4A0F != null ? ht4A0F.A0m() : null;
            if (strA0m2 != null) {
                Integer num22 = C0RG.A01;
                C24750yX.A0G(num22, 0);
                AbstractC26261CaW.A00(num22, 400895045);
                c23959BSwA01 = A01(strA0t5, 30);
            }
        }
        if (c23959BSwA01 != null) {
            return c23959BSwA01;
        }
        Integer num3 = C0RG.A01;
        C24750yX.A0G(num3, 0);
        AbstractC26261CaW.A00(num3, 400895045);
        return A01(strA0t5, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        Context context2 = context;
        if (C22460Am0.A02(33, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 33);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezi, 0);
                graphQlQueryParamSetA0U.A01(ezi, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BD2.class, "ImmersiveCreationUpdatePreviousFieldsAndFetchAvatarInfo", null, "input", "fbandroid", 47250181, 384, 3326232947L, 3326232947L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132022295);
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 == null) {
            C27855DAk.A01.A04(C0RG.A00);
            return D57.A00;
        }
        String strA02 = A02(context2, strA0t, thA00);
        C24750yX.A0F(strA02);
        C27855DAk.A01.A04(thA00 instanceof CancellationException ? C0RG.A0C : C0RG.A01);
        C24750yX.A0G(strA02, 1);
        C23890BPr c23890BPr = new C23890BPr();
        c23890BPr.A00 = strA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23890BPr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:178:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0198 A[PHI: r5 r6 r7 r8 r9 r10 r13 r15 r31
      0x0198: PHI (r5v5 java.lang.String) = (r5v4 java.lang.String), (r5v8 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r6v11 java.lang.String) = (r6v10 java.lang.String), (r6v14 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r7v5 java.lang.String) = (r7v4 java.lang.String), (r7v8 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v6 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v6 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r10v3 java.lang.String) = (r10v2 java.lang.String), (r10v6 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r13v3 X.HT4) = (r13v2 X.HT4), (r13v7 X.HT4) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r15v3 java.lang.String) = (r15v2 java.lang.String), (r15v6 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0198: PHI (r31v2 java.lang.String) = (r31v1 java.lang.String), (r31v5 java.lang.String) binds: [B:231:0x0195, B:214:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x02d6  */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        Throwable th;
        Object objA0u;
        Object obj;
        Throwable thA00;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0l;
        String strA0j;
        String strA0l2;
        String strA0m;
        String strA0t;
        String strA0t2;
        String strA0t3;
        HT4 ht4A0I;
        String strA0t4;
        BSQ bsqA00;
        BFP bfp;
        Iterator it;
        Iterator it2;
        List listA0t;
        BFN bfn;
        Context context2 = context;
        ?? r5 = fbUserSession;
        if (C22613AoX.A03(20, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 20);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C27855DAk.A02("update_mutation_request_sent", 400886041);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(ezi, 0);
            graphQlQueryParamSetA0U.A01(ezi, "input");
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(r5, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BD9.class, "ImmersiveCreationUpdatePreviousFieldsAndFetchCompleteCreationInfo", null, "input", "fbandroid", -429925268, 384, 1057570109L, 1057570109L, false, true)));
                C22613AoX.A01(context2, r5, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                r5 = r5;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                obj = r5;
                String strA0t5 = C18N.A0t(context2, 2132022295);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                C27855DAk.A01.A04(C0RG.A01);
                return A01(strA0t5, 31);
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            r5 = c22613AoXA00.A02;
            context2 = (Context) c22613AoXA00.A01;
            try {
                C0AX.A01(objA00);
                r5 = r5;
            } catch (Throwable th3) {
                th = th3;
                objA0u = AbstractC22352AkD.A0u(th);
                obj = r5;
                String strA0t52 = C18N.A0t(context2, 2132022295);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                C27855DAk.A01.A04(C0RG.A01);
                return A01(strA0t52, 31);
            }
        }
        objA0u = (GraphQLResult) objA00;
        obj = r5;
        String strA0t522 = C18N.A0t(context2, 2132022295);
        thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            strA0t522 = A02(context2, strA0t522, thA00);
            C24750yX.A0F(strA0t522);
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BD8.class, 583976368, -1789496723)) != null) {
                C24750yX.A0G(obj, 0);
                String strA0m2 = ht4A0J.A0m();
                HT4 ht4A0F = AbstractC22363AkO.A0F(ht4A0J, BD7.class, -105036196);
                if (ht4A0F != null) {
                    strA0l = ht4A0F.A0l();
                    strA0j = ht4A0F.A0j();
                    strA0l2 = AbstractC22363AkO.A0l(ht4A0F);
                    if (strA0l2 == null) {
                        strA0l2 = ht4A0F.A0t(100361836);
                    }
                    strA0m = ht4A0F.A0m();
                    strA0t = ht4A0F.A0t(1494782724);
                    strA0t2 = ht4A0F.A0t(-1600778267);
                    strA0t3 = ht4A0F.A0t(662274248);
                    ht4A0I = AbstractC22364AkP.A0I(ht4A0F, BD6.class, 1607697389);
                    strA0t4 = ht4A0I != null ? ht4A0I.A0t(-1471857336) : null;
                    bfn = (BFN) ht4A0F.A0W(BFN.class, 1490472999, 42196336, 1110729959);
                    if (bfn != null) {
                        bsqA00 = null;
                        if (ht4A0F == null) {
                            bfp = null;
                        }
                        List listA03 = D9M.A03(bfp);
                        List listA0x = ht4A0I != null ? AbstractC165607oQ.A0x(ht4A0I, BD3.class, 1975729792, 167997861) : C17700kr.A00;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj2 : listA0x) {
                            HT4 ht42 = (HT4) obj2;
                            if (ht42.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2015820196) != null && ht42.A0t(-1260855231) != null) {
                                arrayListA0t.add(obj2);
                            }
                        }
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t));
                        it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it);
                            String strA0t6 = ht4A0V.A0t(-1260855231);
                            if (strA0t6 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Enum enumA0h = ht4A0V.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -2015820196);
                            if (enumA0h == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            linkedHashMapA0s.put(strA0t6, enumA0h);
                        }
                        EnumC25983CMd enumC25983CMd = ht4A0I != null ? (EnumC25983CMd) ht4A0I.A0h(EnumC25983CMd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -390933201) : null;
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        List listA0x2 = ht4A0I != null ? AbstractC165607oQ.A0x(ht4A0I, BD5.class, 1403067169, 1309437942) : C17700kr.A00;
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        for (Object obj3 : listA0x2) {
                            HT4 ht43 = (HT4) obj3;
                            if (ht43.A0t(-190336994) != null && ht43.A0h(CME.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1167392863) != null) {
                                arrayListA0t3.add(obj3);
                            }
                        }
                        it2 = arrayListA0t3.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                            String strValueOf = String.valueOf(ht4A0V2.A0t(-190336994));
                            String strA0t7 = ht4A0V2.A0t(1173902159);
                            CME cme = (CME) ht4A0V2.A0h(CME.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1167392863);
                            if (cme == null) {
                                throw AnonymousClass001.A0O();
                            }
                            arrayListA0t2.add(new C23949BSm(cme, strValueOf, strA0t7, ht4A0V2.getBooleanValue(-109284052)));
                        }
                        List listA0m = AbstractC12100Xa.A0m(arrayListA0t2);
                        if (ht4A0I == null || AbstractC165607oQ.A0x(ht4A0I, BD4.class, -204096905, -814351652).isEmpty()) {
                            listA0t = C17700kr.A00;
                        } else {
                            ImmutableList immutableListA0c = ht4A0I.A0c(-204096905, BD4.class, -814351652);
                            ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                            Iterator it3 = immutableListA0c.iterator();
                            while (it3.hasNext()) {
                                AbstractC22364AkP.A1B(arrayListA0y, it3);
                            }
                            listA0t = AnonymousClass001.A0t();
                            Iterator it4 = arrayListA0y.iterator();
                            while (it4.hasNext()) {
                                HT4 ht4A0V3 = AbstractC93734aB.A0V(it4);
                                String strA0l3 = ht4A0V3.A0l();
                                CMC cmc = (CMC) ht4A0V3.A0g(CMC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                                if (strA0l3 != null && cmc != null) {
                                    listA0t.add(new C23949BSm(cmc, strA0l3, ht4A0V3.A0j(), ht4A0V3.getBooleanValue(-109284052)));
                                }
                            }
                        }
                        if (strA0m2 != null || strA0m2.length() == 0 || strA0l == null || strA0l.length() == 0 || strA0j == null || strA0j.length() == 0 || strA0t == null || strA0t.length() == 0) {
                            C27855DAk.A01.A04(C0RG.A01);
                            return A01(strA0t522, 30);
                        }
                        C27855DAk.A01.A04(C0RG.A00);
                        C22381Akh c22381Akh = new C22381Akh(enumC25983CMd, (String) null, listA0m, (List) null, (List) null, listA0t, (List) null, linkedHashMapA0s, 472);
                        BTE bte = new BTE(bsqA00, strA0m2, listA03);
                        BRM brm = new BRM();
                        brm.A04 = strA0m;
                        brm.A02 = strA0j;
                        brm.A06 = strA0l2;
                        brm.A08 = strA0t;
                        brm.A07 = strA0t2;
                        brm.A03 = strA0t3;
                        brm.A05 = strA0t4;
                        brm.A00 = c22381Akh;
                        brm.A01 = bte;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return new C23959BSw((C23955BSs) null, brm, strA0m2, strA0l, (String) null, (String) null, 76);
                    }
                    bsqA00 = D9M.A00(bfn);
                    bfp = (BFP) ht4A0F.A0W(BFP.class, -781714344, 42196336, 461431403);
                    List listA032 = D9M.A03(bfp);
                    if (ht4A0I != null) {
                    }
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    while (r14.hasNext()) {
                    }
                    LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t4));
                    it = arrayListA0t4.iterator();
                    while (it.hasNext()) {
                    }
                    if (ht4A0I != null) {
                    }
                    ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                    if (ht4A0I != null) {
                    }
                    ArrayList arrayListA0t32 = AnonymousClass001.A0t();
                    while (r16.hasNext()) {
                    }
                    it2 = arrayListA0t32.iterator();
                    while (it2.hasNext()) {
                    }
                    List listA0m2 = AbstractC12100Xa.A0m(arrayListA0t22);
                    if (ht4A0I == null) {
                        listA0t = C17700kr.A00;
                    }
                    if (strA0m2 != null) {
                    }
                    C27855DAk.A01.A04(C0RG.A01);
                    return A01(strA0t522, 30);
                }
                strA0l = null;
                strA0j = null;
                strA0l2 = null;
                strA0m = null;
                strA0t = null;
                strA0t2 = null;
                strA0t3 = null;
                ht4A0I = null;
                if (ht4A0F != null) {
                    bfn = (BFN) ht4A0F.A0W(BFN.class, 1490472999, 42196336, 1110729959);
                    if (bfn != null) {
                    }
                    bfp = (BFP) ht4A0F.A0W(BFP.class, -781714344, 42196336, 461431403);
                }
                List listA0322 = D9M.A03(bfp);
                if (ht4A0I != null) {
                }
                ArrayList arrayListA0t42 = AnonymousClass001.A0t();
                while (r14.hasNext()) {
                }
                LinkedHashMap linkedHashMapA0s22 = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t42));
                it = arrayListA0t42.iterator();
                while (it.hasNext()) {
                }
                if (ht4A0I != null) {
                }
                ArrayList arrayListA0t222 = AnonymousClass001.A0t();
                if (ht4A0I != null) {
                }
                ArrayList arrayListA0t322 = AnonymousClass001.A0t();
                while (r16.hasNext()) {
                }
                it2 = arrayListA0t322.iterator();
                while (it2.hasNext()) {
                }
                List listA0m22 = AbstractC12100Xa.A0m(arrayListA0t222);
                if (ht4A0I == null) {
                }
                if (strA0m2 != null) {
                }
                C27855DAk.A01.A04(C0RG.A01);
                return A01(strA0t522, 30);
            }
        }
        C27855DAk.A01.A04(C0RG.A01);
        return A01(strA0t522, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        ArrayList arrayListA1R;
        Context context2 = context;
        if (C22460Am0.A02(34, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 34);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C27855DAk.A02("update_mutation_request_sent", 400886041);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezi, 0);
                graphQlQueryParamSetA0U.A01(ezi, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BDG.class, "ImmersiveCreationUpdatePreviousFieldsAndFetchNameSuggestionsAndProfileImage", null, "input", "fbandroid", -1473623707, 384, 2846430203L, 2846430203L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132022295);
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            strA0t = A02(context2, strA0t, thA00);
            C24750yX.A0F(strA0t);
        } else {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BDF.class, 583976368, 927773963)) != null) {
                HT4 ht4A0F = AbstractC22363AkO.A0F(ht4A0J, BDE.class, -1738702682);
                if (ht4A0F != null) {
                    HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0F, C23588BEb.class, -149509708, 817571163);
                    if (ht4A0K != null) {
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0K, C23587BEa.class, -1045614663, 872520974);
                        arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                        Iterator<E> it = immutableListA0x.iterator();
                        while (it.hasNext()) {
                            A04(arrayListA1R, it);
                        }
                    } else {
                        arrayListA1R = null;
                    }
                    String strA0t2 = ht4A0F.A0t(1494782724);
                    String strA0t3 = ht4A0F.A0t(-1600778267);
                    String strA0t4 = ht4A0F.A0t(662274248);
                    HT4 ht4A0I = AbstractC22364AkP.A0I(ht4A0F, BDD.class, 122809942);
                    String strA0t5 = ht4A0I != null ? ht4A0I.A0t(-1471857336) : null;
                    if (strA0t2 != null && strA0t2.length() != 0 && strA0t5 != null && strA0t5.length() != 0) {
                        C27855DAk.A01.A04(C0RG.A00);
                        List list = arrayListA1R;
                        if (arrayListA1R == null) {
                            list = C17700kr.A00;
                        }
                        return new C23954BSr(new C23951BSo(strA0t5, strA0t2, strA0t4, strA0t3, 0), (String) null, list, 24, false);
                    }
                }
                C27855DAk.A01.A04(C0RG.A01);
                return new C23954BSr((C23951BSo) null, strA0t, (List) null, 19, false);
            }
        }
        C27855DAk.A01.A04(C0RG.A01);
        return new C23954BSr((C23951BSo) null, strA0t, (List) null, 19, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A09(Context context, FbUserSession fbUserSession, EZI ezi, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4A0F;
        HT4 ht4A0K;
        HT4 ht4;
        Context context2 = context;
        if (C22460Am0.A02(35, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 35);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C27855DAk.A02("update_mutation_request_sent", 400886041);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(ezi, 0);
                graphQlQueryParamSetA0U.A01(ezi, "input");
                graphQlQueryParamSetA0U.A04("check_eligibility_for_profile_creation", Boolean.valueOf(z));
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BDC.class, "ImmersiveCreationUpdatePreviousFieldsAndFetchIntroSuggestions", null, "input", "fbandroid", -81842036, 384, 2957469781L, 2957469781L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132022295);
        Throwable thA00 = C0AW.A00(objA0u);
        HT4 ht4A0J = null;
        if (thA00 != null) {
            String strA02 = A02(context2, strA0t, thA00);
            C24750yX.A0F(strA02);
            C27855DAk.A01.A04(C0RG.A01);
            return new C23954BSr((C23951BSo) null, strA02, (List) C17700kr.A00, 18, false);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null) {
            ht4A0J = C18N.A0J(ht4, BDB.class, 583976368, -194421708);
        }
        if (ht4A0J == null || (ht4A0F = AbstractC22363AkO.A0F(ht4A0J, BDA.class, 415208997)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4A0F, BDI.class, 1626838131, 536435298)) == null) {
            C27855DAk.A01.A04(C0RG.A01);
            return new C23954BSr((C23951BSo) null, (String) null, (List) C17700kr.A00, 18, false);
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0K, BDH.class, -1045614663, 438757480);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            A04(arrayListA1R, it);
        }
        C27855DAk.A01.A04(C0RG.A00);
        return new C23954BSr((C23951BSo) null, (String) null, arrayListA1R, 2, ht4A0J.getBooleanValue(417240270));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0111  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0A(Context context, FbUserSession fbUserSession, C22456Alw c22456Alw, BSd bSd, BSa bSa, C23960BSx c23960BSx, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        Object objA0u;
        ?? A0v;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0t;
        Context context2 = context;
        if (C22613AoX.A03(18, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 18);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
            A0v = i2;
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            A0v = C18N.A0t(context2, 2132018277);
            String str2 = c22456Alw.A0G;
            if (str2 != null) {
                C22454Alu c22454Alu = c22456Alw.A04;
                Map map = (Map) c22454Alu.A00;
                String str3 = c22454Alu.A06;
                EnumC25983CMd enumC25983CMd = (EnumC25983CMd) map.get(str3);
                if ((enumC25983CMd != null ? enumC25983CMd.name() : null) != null) {
                    EZI ezi = new EZI(71);
                    ezi.A0A("persona_id", str2);
                    ezi.A0A("session_id", str);
                    ezi.A07("show_in_ig_profile_banner", false);
                    C58472je c58472jeA00 = A00(c22456Alw, bSd, bSa, c23960BSx);
                    c58472jeA00.A07("not_remixable", AbstractC22353AkE.A0q(c22456Alw.A0R));
                    ezi.A06(c58472jeA00, "attributes");
                    String strA0m = C18O.A0m(str3, map);
                    C24750yX.A0G(strA0m, 0);
                    ezi.A0A("audience", strA0m);
                    List listA03 = A03(str3, (List) c22454Alu.A02, map);
                    C24750yX.A0G(listA03, 0);
                    ezi.A0B("discoverable_apps", listA03);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A01(ezi, "input");
                    SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BE8.class, "MSGAIRemixQuickCreationV2Mutation", null, "input", "fbandroid", 492138590, 384, 1766649847L, 1766649847L, false, true)));
                    C22613AoX.A01(context2, A0v, c22613AoXA00, 1);
                    objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                    i2 = A0v;
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                }
            }
            return new BUp(A0v);
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        ?? r1 = (String) c22613AoXA00.A02;
        context2 = (Context) c22613AoXA00.A01;
        C0AX.A01(objA00);
        i2 = r1;
        objA0u = (GraphQLResult) objA00;
        A0v = i2;
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            String message = thA00.getMessage();
            if (message != null) {
                int i3 = !AbstractC18130li.A0V(message, "4288029", false) ? 2132018277 : 2132018278;
                A0v = AbstractC22353AkE.A0v(context2, i3);
            }
        } else {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) (objA0u instanceof C0AK ? null : objA0u);
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, BE7.class, -1038935783, 802238632)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, BE6.class, -28707597, -558159453)) != null && (strA0t = ht4A0J2.A0t(-1383249261)) != null) {
                String strA0t2 = ht4A0J2.A0t(-1562235024);
                BUo bUo = new BUo();
                bUo.A00 = strA0t;
                bUo.A01 = strA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUo;
            }
        }
        return new BUp(A0v);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0B(Context context, FbUserSession fbUserSession, C22456Alw c22456Alw, BSd bSd, BSa bSa, C23960BSx c23960BSx, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22613AoX c22613AoXA00;
        AiBotEnhancedCreationService aiBotEnhancedCreationService;
        Object objA0u;
        Throwable thA00;
        String strA0t;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        String strA0t2;
        Context context2 = context;
        if (C22613AoX.A03(17, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C27855DAk.A02("complete_ai_create_request_sent", 400898017);
            EZI ezi = new EZI(71);
            String str = c22456Alw.A0G;
            if (str == null) {
                str = "";
            }
            C24750yX.A0G(str, 0);
            ezi.A0A("persona_id", str);
            ezi.A07("show_in_ig_profile_banner", false);
            ezi.A06(A00(c22456Alw, bSd, bSa, c23960BSx), "attributes");
            C22454Alu c22454Alu = c22456Alw.A04;
            Map map = (Map) c22454Alu.A00;
            String str2 = c22454Alu.A06;
            String strA0m = C18O.A0m(str2, map);
            C24750yX.A0G(strA0m, 0);
            ezi.A0A("audience", strA0m);
            List listA03 = A03(str2, (List) c22454Alu.A02, map);
            C24750yX.A0G(listA03, 0);
            ezi.A0B("discoverable_apps", listA03);
            ezi.A07("opt_in_profile_creation", Boolean.valueOf(z));
            ezi.A07("is_anonymous_creator", Boolean.valueOf(c22456Alw.A0S));
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(ezi, "input");
            try {
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23554BCt.class, "ImmersiveCreationCompleteCreationMutation", null, "input", "fbandroid", -1811579497, 384, 2640099865L, 2640099865L, false, true)));
                C22613AoX.A01(this, context2, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                aiBotEnhancedCreationService = this;
            } catch (Throwable th) {
                th = th;
                aiBotEnhancedCreationService = this;
                objA0u = AbstractC22352AkD.A0u(th);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                Integer num = C0RG.A01;
                C24750yX.A0G(num, 0);
                AbstractC26261CaW.A00(num, 400898017);
                return new BUp(strA0t);
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            context2 = (Context) c22613AoXA00.A02;
            aiBotEnhancedCreationService = (AiBotEnhancedCreationService) c22613AoXA00.A01;
            try {
                C0AX.A01(objA00);
            } catch (Throwable th2) {
                th = th2;
                objA0u = AbstractC22352AkD.A0u(th);
                thA00 = C0AW.A00(objA0u);
                if (thA00 != null) {
                }
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                AbstractC26261CaW.A00(num2, 400898017);
                return new BUp(strA0t);
            }
        }
        objA0u = (GraphQLResult) objA00;
        thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            String message = thA00.getMessage();
            if (message != null) {
                int i3 = !AbstractC18130li.A0V(message, "4288029", false) ? 2132018277 : 2132018278;
                strA0t = AbstractC22353AkE.A0v(context2, i3);
            }
        } else {
            strA0t = C18N.A0t(context2, 2132018277);
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C23553BCs.class, 923516262, 1016682061)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C23552BCr.class, -28707597, 566198496)) != null && (strA0t2 = ht4A0J2.A0t(-1383249261)) != null) {
                C118805ie c118805ie = aiBotEnhancedCreationService.A00;
                if (c118805ie != null) {
                    c118805ie.A00();
                }
                Integer num3 = C0RG.A00;
                C24750yX.A0G(num3, 0);
                AbstractC26261CaW.A00(num3, 400898017);
                String strA0t3 = ht4A0J2.A0t(-1562235024);
                BUo bUo = new BUo();
                bUo.A00 = strA0t2;
                bUo.A01 = strA0t3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bUo;
            }
        }
        Integer num22 = C0RG.A01;
        C24750yX.A0G(num22, 0);
        AbstractC26261CaW.A00(num22, 400898017);
        return new BUp(strA0t);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0C(Context context, FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        BON bon;
        Context context2 = context;
        if (C22460Am0.A02(31, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 31);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C27855DAk.A02("initiate_ai_creation_request_sent", 400885141);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "input_description");
                C24750yX.A0G(str2, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, "configuration_type");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C23549BCo.class, "EnhancedCreationInitiateCreationMutation", null, "input", "fbandroid", -1410732157, 384, 3040097952L, 3040097952L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132022295);
        Throwable thA00 = C0AW.A00(objA0u);
        C23959BSw c23959BSwA01 = null;
        if (thA00 != null) {
            String message = thA00.getMessage();
            if (message != null && AbstractC22354AkF.A1a(message, "4288029")) {
                strA0t = context2.getString(2132022294);
            }
            C24750yX.A0F(strA0t);
            Integer num = thA00 instanceof CancellationException ? C0RG.A0C : C0RG.A01;
            C24750yX.A0G(num, 0);
            AbstractC26261CaW.A00(num, 400885141);
            return A01(strA0t, 31);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (bon = (BON) ht4.A0L(1865345030, BON.class, 28172696)) != null) {
            String strA0m = bon.A0m();
            C23548BCn c23548BCnA0w = bon.A0w();
            String strA0l = c23548BCnA0w != null ? c23548BCnA0w.A0l() : null;
            C23548BCn c23548BCnA0w2 = bon.A0w();
            String strA0l2 = c23548BCnA0w2 != null ? AbstractC22363AkO.A0l(c23548BCnA0w2) : null;
            C23548BCn c23548BCnA0w3 = bon.A0w();
            String strA0m2 = c23548BCnA0w3 != null ? c23548BCnA0w3.A0m() : null;
            C23548BCn c23548BCnA0w4 = bon.A0w();
            ImmutableList immutableListA0R = c23548BCnA0w4 != null ? AbstractC93764aE.A0R(c23548BCnA0w4, 1910764161) : null;
            C23548BCn c23548BCnA0w5 = bon.A0w();
            List listA0R = c23548BCnA0w5 != null ? AbstractC93764aE.A0R(c23548BCnA0w5, -1677750863) : C17700kr.A00;
            C23548BCn c23548BCnA0w6 = bon.A0w();
            ImmutableList immutableListA0R2 = c23548BCnA0w6 != null ? AbstractC93764aE.A0R(c23548BCnA0w6, -810875157) : null;
            C23548BCn c23548BCnA0w7 = bon.A0w();
            List listA0R2 = c23548BCnA0w7 != null ? AbstractC93764aE.A0R(c23548BCnA0w7, -2046209253) : C17700kr.A00;
            if (strA0m == null || strA0m.length() == 0 || strA0m2 == null || strA0m2.length() == 0 || immutableListA0R == null || immutableListA0R.isEmpty() || immutableListA0R2 == null || immutableListA0R2.isEmpty()) {
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                AbstractC26261CaW.A00(num2, 400885141);
                c23959BSwA01 = A01(strA0t, 30);
            } else {
                Integer num3 = C0RG.A00;
                C24750yX.A0G(num3, 0);
                AbstractC26261CaW.A00(num3, 400885141);
                c23959BSwA01 = new C23959BSw(new C23955BSs(strA0m, immutableListA0R, listA0R, immutableListA0R2, listA0R2), (BRM) null, strA0m, strA0l, strA0l2, (String) null, 80);
            }
        }
        if (c23959BSwA01 != null) {
            return c23959BSwA01;
        }
        Integer num4 = C0RG.A01;
        C24750yX.A0G(num4, 0);
        AbstractC26261CaW.A00(num4, 400885141);
        return A01(strA0t, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0D(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0K;
        Context context2 = context;
        if (C22460Am0.A02(30, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 30);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str, 0);
                graphQlQueryParamSetA0U.A06("creation_type", str);
                objA00 = C22460Am0.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23559BCy.class, null, "ImmersiveCreationInitialSuggestionQuery", null, "fbandroid", null, -1322266405, 0, 3011070737L, 3011070737L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132022295);
        if (C0AW.A00(objA0u) == null) {
            if (objA0u instanceof C0AK) {
                objA0u = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C23558BCx.class, -582417961, -534908154)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J, C23547BCm.class, -1972677405, -1972753842)) != null) {
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0K, C23546BCl.class, -1525319953, 1325264696);
                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                Iterator<E> it = immutableListA0x.iterator();
                while (it.hasNext()) {
                    A04(arrayListA1R, it);
                }
                return new C23954BSr((C23951BSo) null, (String) null, (List) arrayListA1R, 18, false);
            }
        }
        return new C23954BSr((C23951BSo) null, strA0t, (List) C17700kr.A00, 18, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0E(Context context, FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        Object objA0u;
        int i;
        HT4 ht4;
        BOP bop;
        Context context2 = context;
        if (C22460Am0.A02(32, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i2 = c22460Am0.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 32);
            }
        }
        Object objA00 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i3 = c22460Am0.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                C06T c06tA02 = anonymousClass067.A02();
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "persona_id");
                GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "input");
                objA00 = C22460Am0.A00(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BEQ.class, "MSGAIStudioImmersiveCreationSetDraftMutation", null, "input", "fbandroid", 357561519, 384, 2172394785L, 2172394785L, false, true)), context2, c22460Am0);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                context2 = (Context) c22460Am0.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        String strA0t = C18N.A0t(context2, 2132022295);
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            return A01(thA00.getMessage(), 31);
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (bop = (BOP) ht4.A0L(56760005, BOP.class, 2080812260)) == null) {
            i = 31;
        } else {
            String strA0m = bop.A0m();
            BEP bepA0w = bop.A0w();
            String strA0l = bepA0w != null ? bepA0w.A0l() : null;
            if (C24750yX.areEqual(strA0l, "PLACEHOLDER_NAME")) {
                strA0l = null;
            }
            BEP bepA0w2 = bop.A0w();
            String strA0t2 = bepA0w2 != null ? bepA0w2.A0t(100361836) : null;
            BEP bepA0w3 = bop.A0w();
            String strA0j = bepA0w3 != null ? bepA0w3.A0j() : null;
            BEP bepA0w4 = bop.A0w();
            String strA0m2 = bepA0w4 != null ? bepA0w4.A0m() : null;
            BEP bepA0w5 = bop.A0w();
            ImmutableList immutableListA0R = bepA0w5 != null ? AbstractC93764aE.A0R(bepA0w5, 1910764161) : null;
            BEP bepA0w6 = bop.A0w();
            List listA0R = bepA0w6 != null ? AbstractC93764aE.A0R(bepA0w6, -1677750863) : C17700kr.A00;
            BEP bepA0w7 = bop.A0w();
            ImmutableList immutableListA0R2 = bepA0w7 != null ? AbstractC93764aE.A0R(bepA0w7, -810875157) : null;
            BEP bepA0w8 = bop.A0w();
            List listA0R2 = bepA0w8 != null ? AbstractC93764aE.A0R(bepA0w8, -2046209253) : C17700kr.A00;
            if (strA0m != null && strA0m.length() != 0 && strA0m2 != null && strA0m2.length() != 0 && immutableListA0R != null && !immutableListA0R.isEmpty() && immutableListA0R2 != null && !immutableListA0R2.isEmpty()) {
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                AbstractC26261CaW.A00(num, 400885141);
                C23955BSs c23955BSs = new C23955BSs(strA0m, immutableListA0R, listA0R, immutableListA0R2, listA0R2);
                C22381Akh c22381Akh = new C22381Akh((EnumC25983CMd) null, (String) null, (List) null, (List) null, (List) null, (List) null, (List) null, (Map) null, 511);
                BRM brm = new BRM();
                brm.A04 = null;
                brm.A02 = strA0j;
                brm.A06 = null;
                brm.A08 = null;
                brm.A07 = null;
                brm.A03 = null;
                brm.A05 = null;
                brm.A00 = c22381Akh;
                brm.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C23959BSw(c23955BSs, brm, strA0m, strA0l, strA0t2, (String) null, 64);
            }
            Integer num2 = C0RG.A01;
            C24750yX.A0G(num2, 0);
            AbstractC26261CaW.A00(num2, 400885141);
            i = 30;
        }
        return A01(strA0t, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0F(FbUserSession fbUserSession, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, Function2 function2, Function2 function22) {
        C22613AoX c22613AoXA00;
        Object objA0u;
        Integer numA0k;
        Integer numA0k2;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0K;
        HT4 ht42;
        HT4 ht4A0J2;
        HT4 ht4A0K2;
        Integer numA0k3;
        Function2 function23 = function2;
        Function2 function24 = function22;
        if (C22613AoX.A03(19, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 19);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C24750yX.A0G(str, 0);
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "persona_id");
                C24750yX.A0G(str2, 0);
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str2, "uploaded_file");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(BFM.class, "UpdatePersonaImage", null, null, "fbandroid", 881646106, 0, 155088048L, 155088048L, false, true)));
                C22613AoX.A01(function23, function24, c22613AoXA00, 1);
                objA00 = C5L7.A00(settableFutureA0T, c22613AoXA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                function24 = (Function2) c22613AoXA00.A02;
                function23 = (Function2) c22613AoXA00.A01;
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        int i3 = 2132023717;
        Throwable thA00 = C0AW.A00(objA0u);
        String strA0m = null;
        if (thA00 != null) {
            String message = thA00.getMessage();
            if (message == null || !AbstractC22354AkF.A1a(message, "4288049")) {
                numA0k3 = AbstractC22352AkD.A0k(2132023716);
            } else {
                numA0k3 = AbstractC22352AkD.A0k(2132023714);
                i3 = 2132023715;
            }
            Integer numA0k4 = AbstractC22352AkD.A0k(i3);
            int iIntValue = numA0k3.intValue();
            int iIntValue2 = numA0k4.intValue();
            numA0k = AbstractC22352AkD.A0k(iIntValue);
            numA0k2 = AbstractC22352AkD.A0k(iIntValue2);
        } else {
            boolean z = objA0u instanceof C0AK;
            Object obj = objA0u;
            if (z) {
                obj = null;
            }
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
            String strA0n = (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (ht4A0J2 = C18N.A0J(ht42, BFL.class, -298626306, -1198486595)) == null || (ht4A0K2 = AbstractC165647oU.A0K(ht4A0J2, BFK.class, 546394818, 1701322956)) == null) ? null : ht4A0K2.A0n();
            if (strA0n != null) {
                if (z) {
                    objA0u = null;
                }
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) objA0u;
                if (abstractC1519679d2 != null && (ht4 = (HT4) abstractC1519679d2.A03) != null && (ht4A0J = C18N.A0J(ht4, BFL.class, -298626306, -1198486595)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J, BFK.class, 546394818, 1701322956)) != null) {
                    strA0m = ht4A0K.A0m();
                }
                if (strA0m != null) {
                    function23.invoke(strA0n, strA0m);
                    return C0Es.A00;
                }
            }
            numA0k = AbstractC22352AkD.A0k(2132023716);
            numA0k2 = AbstractC22352AkD.A0k(2132023717);
        }
        function24.invoke(numA0k, numA0k2);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0G(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009DkzA01;
        Object objA0u;
        HT4 ht4;
        HT4 ht4A0J;
        if (C29009Dkz.A03(26, interfaceC09350Kg)) {
            c29009DkzA01 = (C29009Dkz) interfaceC09350Kg;
            int i = c29009DkzA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009DkzA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009DkzA01 = C29009Dkz.A01(this, interfaceC09350Kg, 26);
            }
        }
        Object objA00 = c29009DkzA01.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009DkzA01.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                C27855DAk.A02("fetch_creation_configuration_request_sent", 400887964);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C24750yX.A0G(str, 0);
                graphQlQueryParamSetA0U.A06("creation_type", str);
                objA00 = C29009Dkz.A00(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23557BCw.class, null, "ImmersiveCreationConfigurationQuery", null, "fbandroid", null, 1097857869, 0, 1961732927L, 1961732927L, false, true)), c29009DkzA01);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            objA0u = (GraphQLResult) objA00;
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
        }
        if (C0AW.A00(objA0u) != null) {
            Integer num = C0RG.A01;
            C24750yX.A0G(num, 0);
            AbstractC26261CaW.A00(num, 400887964);
            return AbstractC27814D5p.A01();
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) objA0u;
        if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null || (ht4A0J = C18N.A0J(ht4, C23556BCv.class, -582417961, 504032530)) == null) {
            return null;
        }
        int intValue = ht4A0J.getIntValue(1577035054);
        String strValueOf = String.valueOf(ht4A0J.A0h(CM1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1932752118));
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J, C23555BCu.class, 109761319, 717972313);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (true) {
            EnumC25960CLg enumC25960CLg = null;
            if (!it.hasNext()) {
                break;
            }
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            EnumC25960CLg[] enumC25960CLgArrValues = EnumC25960CLg.values();
            int length = enumC25960CLgArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    EnumC25960CLg enumC25960CLg2 = enumC25960CLgArrValues[i3];
                    if (C24750yX.areEqual(enumC25960CLg2.stepName, String.valueOf(ht4A0V.A0h(CM2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1344834590)))) {
                        enumC25960CLg = enumC25960CLg2;
                        break;
                    }
                    i3++;
                }
            }
            arrayListA1R.add(enumC25960CLg);
        }
        if (intValue <= 0 || strValueOf == null || strValueOf.length() == 0 || arrayListA1R.isEmpty()) {
            Integer num2 = C0RG.A01;
            C24750yX.A0G(num2, 0);
            AbstractC26261CaW.A00(num2, 400887964);
            return AbstractC27814D5p.A01();
        }
        Integer num3 = C0RG.A00;
        C24750yX.A0G(num3, 0);
        AbstractC26261CaW.A00(num3, 400887964);
        C23896BPy c23896BPy = new C23896BPy();
        c23896BPy.A01 = strValueOf;
        c23896BPy.A00 = intValue;
        c23896BPy.A02 = arrayListA1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23896BPy;
    }
}
