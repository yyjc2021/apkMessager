package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.aistudio.home.data.AiStudioHomeDataRepository$fetchHomeData$3;
import com.meta.metaai.aistudio.home.service.AiStudioHomeNetworkService$fetchAisBySection$$inlined$map$1$2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jtx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42021Jtx {
    public C41610JkQ A00;
    public C0WC A01;
    public C0WC A02;
    public C0WC A03;
    public C0WF A04;

    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C42021Jtx c42021Jtx, EnumC39808IvF enumC39808IvF, EnumC39809IvG enumC39809IvG, Integer num, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2) {
        Object value;
        C41904JrQ c41904JrQ;
        boolean z3;
        String str2;
        String str3;
        if (enumC39809IvG != EnumC39809IvG.A03) {
            C0WF c0wf = c42021Jtx.A04;
            if (((C41904JrQ) c0wf.getValue()).A02.size() <= 1) {
                ((C41904JrQ) c0wf.getValue()).A02.size();
            }
        }
        C0WC c0wc = c42021Jtx.A03;
        do {
            value = c0wc.getValue();
            c41904JrQ = (C41904JrQ) value;
        } while (!c0wc.AH4(value, C41904JrQ.A00(z ? EnumC39956Ixd.A08 : EnumC39956Ixd.A04, c41904JrQ.A01, c41904JrQ.A02)));
        C41610JkQ c41610JkQ = c42021Jtx.A00;
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C34781ei.A02(c34781ei);
        C24750yX.A0G(fbUserSessionA02, 0);
        if (C34801ek.A00(fbUserSessionA02)) {
            z3 = C18N.A1X(C1CO.A03(), 72340211487216173L);
        }
        boolean zA00 = D1I.A00();
        boolean zA01 = D1I.A01();
        C24750yX.A0G(enumC39809IvG, 0);
        C24750yX.A0G(enumC39808IvF, 1);
        int i2 = 1;
        if (!z2) {
            i2 = 2;
            if (z) {
                i2 = 3;
            }
        }
        ((C40907JXk) c41610JkQ.A02.getValue()).A00(921179746, "fetch_characters_home_start");
        C40907JXk c40907JXk = (C40907JXk) c41610JkQ.A02.getValue();
        String strValueOf = String.valueOf(i2);
        QuickPerformanceLogger quickPerformanceLogger = c40907JXk.A00;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(921179746, "purpose", strValueOf);
        }
        try {
            Object objA0s = AbstractC36438HSt.A0s(C41027Jay.class);
            C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioUGCHomeQuery.BuilderForFirstPageSize");
            C42448K7y c42448K7y = (C42448K7y) objA0s;
            GraphQlQueryParamSet graphQlQueryParamSet = c42448K7y.A01;
            graphQlQueryParamSet.A05(AbstractC22351AkC.A00(59), 20);
            graphQlQueryParamSet.A05("first_per_section", 6);
            int iOrdinal = enumC39809IvG.ordinal();
            if (iOrdinal == 0) {
                str2 = "AI_HOME_MSGR";
            } else if (iOrdinal == 4) {
                str2 = "AI_HOME_FB";
            } else if (iOrdinal == 1) {
                str2 = "AI_HOME_IG";
            } else if (iOrdinal == 2) {
                str2 = "AI_HOME_IGOR";
            } else {
                if (iOrdinal != 3) {
                    throw C18N.A16();
                }
                str2 = "AI_HOME_WA";
            }
            graphQlQueryParamSet.A06("product", str2);
            int iOrdinal2 = enumC39808IvF.ordinal();
            if (iOrdinal2 == 1) {
                str3 = "GRIDVIEW";
            } else {
                if (iOrdinal2 != 0 && iOrdinal2 != 2 && iOrdinal2 != 3) {
                    throw C18N.A16();
                }
                str3 = "DEFAULT";
            }
            graphQlQueryParamSet.A06("layout_type", str3);
            graphQlQueryParamSet.A03("fetch_section_titles_only");
            graphQlQueryParamSet.A04("fetch_group_activity_section", Boolean.valueOf(z3));
            graphQlQueryParamSet.A04("fetch_welcome_message_video_intro_uri", Boolean.valueOf(zA00));
            graphQlQueryParamSet.A04("fetch_animated_profile_image_url", Boolean.valueOf(zA01));
            InterfaceC89604Fx interfaceC89604FxACR = c42448K7y.ACR();
            if (i2 != 3) {
                interfaceC89604FxACR.setFreshCacheAgeMs(C41610JkQ.A00(c41610JkQ, str));
                C24750yX.A0G(c41610JkQ.A01, 0);
                interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
            }
            interfaceC89604FxACR.setRequestPurpose(i2);
            Object objCollect = AbstractC41827JoK.A02(c41610JkQ.A00, interfaceC89604FxACR).collect(new C43258Kbm(new AiStudioHomeDataRepository$fetchHomeData$3(c42021Jtx, enumC39808IvF, enumC39809IvG, num, str, i, z, z2), c41610JkQ, 3), interfaceC09350Kg);
            C0AY c0ay = C0AY.A02;
            if (objCollect != c0ay) {
                objCollect = C0Es.A00;
            }
            return objCollect == c0ay ? objCollect : C0Es.A00;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    public static final Object A01(C42021Jtx c42021Jtx, EnumC39809IvG enumC39809IvG, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) throws Exception {
        int i;
        C0G7 c0g7A02;
        int i2;
        int i3;
        Object value;
        C41974Jss c41974Jss;
        if (str2 != null && str2.length() != 0) {
            C0WC c0wc = c42021Jtx.A02;
            do {
                value = c0wc.getValue();
                c41974Jss = (C41974Jss) value;
            } while (!c0wc.AH4(value, c41974Jss != null ? C41974Jss.A01(c41974Jss) : new C41974Jss(EnumC39956Ixd.A06, "RECENTS_SECTION_ID")));
        }
        EnumC39809IvG enumC39809IvG2 = EnumC39809IvG.A03;
        C41610JkQ c41610JkQ = c42021Jtx.A00;
        if (enumC39809IvG == enumC39809IvG2) {
            if (z2) {
                i3 = 1;
            } else {
                i3 = 2;
                if (z) {
                    i3 = 3;
                }
            }
            try {
                Object objA0n = AbstractC93754aD.A0n(C41026Jax.class);
                C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioRecentChatsQuery.BuilderForFirst");
                C42447K7x c42447K7x = (C42447K7x) objA0n;
                GraphQlQueryParamSet graphQlQueryParamSet = c42447K7x.A01;
                AbstractC22357AkI.A1B(graphQlQueryParamSet, 6);
                graphQlQueryParamSet.A06("after", str2);
                InterfaceC89604Fx interfaceC89604FxACR = c42447K7x.ACR();
                A06(interfaceC89604FxACR, c41610JkQ, str, i3);
                interfaceC89604FxACR.setRequestPurpose(i3);
                c0g7A02 = AbstractC41827JoK.A02(c41610JkQ.A00, interfaceC89604FxACR);
                i2 = 1;
            } catch (Exception e) {
                if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e);
                }
                throw e;
            }
        } else {
            if (z2) {
                i = 1;
            } else {
                i = 2;
                if (z) {
                    i = 3;
                }
            }
            try {
                Object objA0n2 = AbstractC93754aD.A0n(C41023Jau.class);
                C24750yX.A0K(objA0n2, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioContinueChattingQuery.BuilderForFirst");
                C42444K7u c42444K7u = (C42444K7u) objA0n2;
                GraphQlQueryParamSet graphQlQueryParamSet2 = c42444K7u.A01;
                AbstractC22357AkI.A1B(graphQlQueryParamSet2, 6);
                graphQlQueryParamSet2.A06("after", str2);
                InterfaceC89604Fx interfaceC89604FxACR2 = c42444K7u.ACR();
                A06(interfaceC89604FxACR2, c41610JkQ, str, i);
                interfaceC89604FxACR2.setRequestPurpose(i);
                c0g7A02 = AbstractC41827JoK.A02(c41610JkQ.A00, interfaceC89604FxACR2);
                i2 = 0;
            } catch (Exception e2) {
                if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                    throw AnonymousClass001.A0U(e2);
                }
                throw e2;
            }
        }
        Object objCollect = new C43250Kbc(c41610JkQ, str2, c0g7A02, i2).collect(new C43259Kbo(c42021Jtx, str2, 0), interfaceC09350Kg);
        return objCollect != C0AY.A02 ? C0Es.A00 : objCollect;
    }

    public static final Object A02(C42021Jtx c42021Jtx, Integer num, Integer num2, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2, boolean z3, boolean z4) throws Exception {
        Object objCollect;
        C0AY c0ay;
        int i;
        if (!C24750yX.areEqual(str, "RECENTS_SECTION_ID") && !C24750yX.areEqual(str, "featured_characters")) {
            if (C24750yX.areEqual(str, "YOUR_AIS")) {
                if (str3 != null && str3.length() != 0) {
                    A07(c42021Jtx, "YOUR_AIS", C43861KmX.A00);
                }
                C41610JkQ c41610JkQ = c42021Jtx.A00;
                if (z2) {
                    i = 1;
                } else {
                    i = 2;
                    if (z) {
                        i = 3;
                    }
                }
                try {
                    Object objA0n = AbstractC93754aD.A0n(C41028Jaz.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioYourAisQuery.BuilderForFirst");
                    C42449K7z c42449K7z = (C42449K7z) objA0n;
                    int iIntValue = num != null ? num.intValue() : 20;
                    GraphQlQueryParamSet graphQlQueryParamSet = c42449K7z.A01;
                    AbstractC22357AkI.A1B(graphQlQueryParamSet, iIntValue);
                    graphQlQueryParamSet.A06("after", str3);
                    InterfaceC89604Fx interfaceC89604FxACR = c42449K7z.ACR();
                    A06(interfaceC89604FxACR, c41610JkQ, str2, i);
                    interfaceC89604FxACR.setRequestPurpose(i);
                    objCollect = AbstractC41827JoK.A02(c41610JkQ.A00, interfaceC89604FxACR).collect(new C43254Kbh(c41610JkQ, new HT9(c42021Jtx, 13), str3, 4), interfaceC09350Kg);
                    c0ay = C0AY.A02;
                    if (objCollect != c0ay) {
                        objCollect = C0Es.A00;
                    }
                } catch (Exception e) {
                    if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e);
                    }
                    throw e;
                }
            } else {
                if (str3 != null && str3.length() != 0) {
                    A07(c42021Jtx, str, C43860KmW.A00);
                }
                C41610JkQ c41610JkQ2 = c42021Jtx.A00;
                C18O.A1O(str, 0, num2);
                int i2 = 1;
                boolean z5 = !(str3 == null || str3.length() == 0);
                if (!z2) {
                    i2 = 2;
                    if (z) {
                        i2 = 3;
                    }
                }
                try {
                    Object objA0n2 = AbstractC93754aD.A0n(C41024Jav.class);
                    C24750yX.A0K(objA0n2, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioFetchAisBySectionQuery.BuilderForSectionId");
                    C42445K7v c42445K7v = (C42445K7v) objA0n2;
                    GraphQlQueryParamSet graphQlQueryParamSet2 = c42445K7v.A01;
                    graphQlQueryParamSet2.A06("section_id", str);
                    AbstractC22357AkI.A1B(graphQlQueryParamSet2, num != null ? num.intValue() : 20);
                    graphQlQueryParamSet2.A06("after", str3);
                    graphQlQueryParamSet2.A04("fetch_welcome_message_video_intro_uri", Boolean.valueOf(z3));
                    graphQlQueryParamSet2.A04("fetch_animated_profile_image_url", Boolean.valueOf(z4));
                    InterfaceC89604Fx interfaceC89604FxACR2 = c42445K7v.ACR();
                    A06(interfaceC89604FxACR2, c41610JkQ2, str2, i2);
                    interfaceC89604FxACR2.setRequestPurpose(i2);
                    objCollect = AbstractC41827JoK.A02(c41610JkQ2.A00, interfaceC89604FxACR2).collect(new AiStudioHomeNetworkService$fetchAisBySection$$inlined$map$1$2(c41610JkQ2, num2, str3, str, new C43255Kbi(c42021Jtx, str, str3, 1), z5), interfaceC09350Kg);
                    c0ay = C0AY.A02;
                } catch (Exception e2) {
                    if ((e2 instanceof ClassNotFoundException) || (e2 instanceof IllegalAccessException) || (e2 instanceof InstantiationException) || (e2 instanceof InvocationTargetException) || (e2 instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e2);
                    }
                    throw e2;
                }
            }
            if (objCollect != c0ay) {
                objCollect = C0Es.A00;
            }
            if (objCollect == c0ay) {
                return objCollect;
            }
        }
        return C0Es.A00;
    }

    public static final Object A03(C42021Jtx c42021Jtx, Integer num, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Exception {
        C41610JkQ c41610JkQ = c42021Jtx.A00;
        C24750yX.A0G(str, 0);
        int iA00 = AbstractC165627oS.A00(z ? 1 : 0);
        try {
            Object objA0s = AbstractC36438HSt.A0s(C41025Jaw.class);
            C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiStudioFetchSceneBySectionQuery.BuilderForFirstPageSize");
            C42446K7w c42446K7w = (C42446K7w) objA0s;
            int iIntValue = num != null ? num.intValue() : 20;
            GraphQlQueryParamSet graphQlQueryParamSet = c42446K7w.A01;
            graphQlQueryParamSet.A05(AbstractC22351AkC.A00(59), Integer.valueOf(iIntValue));
            graphQlQueryParamSet.A05("first_per_section", Integer.valueOf(num != null ? num.intValue() : 20));
            graphQlQueryParamSet.A07("section_id_filters", C24750yX.A07(str));
            InterfaceC89604Fx interfaceC89604FxACR = c42446K7w.ACR();
            interfaceC89604FxACR.setFreshCacheAgeMs(C41610JkQ.A00(c41610JkQ, str2));
            C24750yX.A0G(c41610JkQ.A01, 0);
            interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
            interfaceC89604FxACR.setRequestPurpose(iA00);
            Object objCollect = AbstractC41827JoK.A02(c41610JkQ.A00, interfaceC89604FxACR).collect(new C43256Kbj(c41610JkQ, new C43259Kbo(c42021Jtx, str, 1), null, str, 0), interfaceC09350Kg);
            C0AY c0ay = C0AY.A02;
            if (objCollect != c0ay) {
                objCollect = C0Es.A00;
            }
            return objCollect != c0ay ? C0Es.A00 : objCollect;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    public static final Object A04(C42021Jtx c42021Jtx, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z, boolean z2) throws Exception {
        int i2;
        Object value;
        C41974Jss c41974Jss;
        if (str2 != null && str2.length() != 0) {
            C0WC c0wc = c42021Jtx.A01;
            do {
                value = c0wc.getValue();
                c41974Jss = (C41974Jss) value;
            } while (!c0wc.AH4(value, c41974Jss != null ? C41974Jss.A01(c41974Jss) : new C41974Jss(EnumC39956Ixd.A06, "featured_characters")));
        }
        C41610JkQ c41610JkQ = c42021Jtx.A00;
        Integer numA0k = AbstractC22352AkD.A0k(i);
        if (z2) {
            i2 = 1;
        } else {
            i2 = 2;
            if (z) {
                i2 = 3;
            }
        }
        try {
            Object objA0n = AbstractC93754aD.A0n(C41020Jar.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.meta.metaai.aistudio.home.graphql.AiFeaturedCharactersQuery.BuilderForFirst");
            C42443K7t c42443K7t = (C42443K7t) objA0n;
            GraphQlQueryParamSet graphQlQueryParamSet = c42443K7t.A01;
            graphQlQueryParamSet.A05("first", numA0k);
            graphQlQueryParamSet.A05("last", numA0k);
            graphQlQueryParamSet.A06("after", str2);
            graphQlQueryParamSet.A03("fetch_immersive_thread_theme");
            InterfaceC89604Fx interfaceC89604FxACR = c42443K7t.ACR();
            A06(interfaceC89604FxACR, c41610JkQ, str, i2);
            interfaceC89604FxACR.setRequestPurpose(i2);
            Object objCollect = AbstractC41827JoK.A02(c41610JkQ.A00, interfaceC89604FxACR).collect(new C43254Kbh(c41610JkQ, new HT9(c42021Jtx, 12), str2, 2), interfaceC09350Kg);
            C0AY c0ay = C0AY.A02;
            if (objCollect != c0ay) {
                objCollect = C0Es.A00;
            }
            return objCollect != c0ay ? C0Es.A00 : objCollect;
        } catch (Exception e) {
            if ((e instanceof ClassNotFoundException) || (e instanceof IllegalAccessException) || (e instanceof InstantiationException) || (e instanceof InvocationTargetException) || (e instanceof NoSuchMethodException)) {
                throw AnonymousClass001.A0U(e);
            }
            throw e;
        }
    }

    public static final InterfaceC60214UDw A05(InterfaceC60216UDy interfaceC60216UDy, InterfaceC60216UDy interfaceC60216UDy2) {
        int iA00 = C03S.A00(AnonymousClass177.A1Q(interfaceC60216UDy, 10));
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(iA00);
        for (Object obj : interfaceC60216UDy) {
            linkedHashMapA0s.put(((C40355JAy) obj).A07, obj);
        }
        LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMapA0s);
        int iA002 = C03S.A00(AnonymousClass177.A1Q(interfaceC60216UDy2, 10));
        if (iA002 < 16) {
            iA002 = 16;
        }
        LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(iA002);
        for (Object obj2 : interfaceC60216UDy2) {
            linkedHashMapA0s2.put(((C40355JAy) obj2).A07, obj2);
        }
        linkedHashMapA04.putAll(linkedHashMapA0s2);
        return TSj.A01(linkedHashMapA04.values());
    }

    public static void A06(InterfaceC89604Fx interfaceC89604Fx, C41610JkQ c41610JkQ, String str, int i) {
        if (i != 3) {
            interfaceC89604Fx.setFreshCacheAgeMs(C41610JkQ.A00(c41610JkQ, str));
            C24750yX.A0G(c41610JkQ.A01, 0);
            interfaceC89604Fx.setMaxToleratedCacheAgeMs(0L);
        }
    }

    public static final void A07(C42021Jtx c42021Jtx, String str, Function1 function1) {
        Object value;
        C41904JrQ c41904JrQA00;
        C0WC c0wc = c42021Jtx.A03;
        do {
            value = c0wc.getValue();
            c41904JrQA00 = (C41904JrQ) value;
            LinkedHashMap linkedHashMapA04 = C05A.A04(c41904JrQA00.A02);
            Object obj = linkedHashMapA04.get(str);
            if (obj != null) {
                linkedHashMapA04.put(str, function1.invoke(obj));
                c41904JrQA00 = C41904JrQ.A00(c41904JrQA00.A00, c41904JrQA00.A01, TSj.A03(linkedHashMapA04));
            }
        } while (!c0wc.AH4(value, c41904JrQA00));
    }

    public final C40355JAy A08(String str) {
        Object next;
        Collection<V> collectionValues = ((C41904JrQ) this.A04.getValue()).A02.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            AbstractC11850Vz.A05(((C41974Jss) it.next()).A06, arrayListA0t);
        }
        Iterator it2 = arrayListA0t.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (C24750yX.areEqual(((C40355JAy) next).A07, str)) {
                break;
            }
        }
        return (C40355JAy) next;
    }
}
