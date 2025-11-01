package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.util.Patterns;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import kotlin.jvm.functions.Function1;

/* renamed from: X.5w7 */
/* loaded from: classes4.dex */
public final class C5w7 {
    public static String A07;
    public static long A08;
    public static long A09;
    public final C273418w A02 = C273518x.A00(16518);
    public final C273418w A03 = C273318u.A00(49457);
    public final C273418w A01 = C273318u.A00(98361);
    public final C273418w A04 = C273518x.A00(65750);
    public final C273418w A05 = C273518x.A00(65727);
    public final C273418w A00 = C273518x.A00(68133);
    public final ImmutableList A06 = ImmutableList.m416of((Object) "com.facebook.katana", (Object) "com.facebook.wakizashi", (Object) "com.facebook.lite", (Object) "com.facebook.work", (Object) "com.facebook.workdev", (Object) "com.facebook.auth.login");

    public static final AnonymousClass877 A00(C113955Wf c113955Wf) {
        C186228pe c186228pe;
        Long lValueOf = (c113955Wf == null || (c186228pe = (C186228pe) c113955Wf.B09(C1295168c.A00)) == null) ? null : Long.valueOf(c186228pe.A00);
        for (AnonymousClass877 anonymousClass877 : AnonymousClass877.values()) {
            if (C24750yX.areEqual(lValueOf, Long.valueOf(anonymousClass877.mValue))) {
                return anonymousClass877;
            }
        }
        return null;
    }

    @NeverInline
    public static final EnumC125845w6 A01(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return EnumC125845w6.A0Y;
        }
        try {
            String upperCase = str.toUpperCase(Locale.ROOT);
            C24750yX.A0C(upperCase);
            return EnumC125845w6.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            return EnumC125845w6.A0Y;
        }
    }

    private final String A02(Uri uri) {
        String path;
        if (uri == null) {
            return "NULL";
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            return "INVALID_URI";
        }
        if (!scheme.equals("http") && !scheme.equals("https")) {
            return "INVALID_URI";
        }
        List<String> pathSegments = uri.getPathSegments();
        String string = uri.toString();
        C24750yX.A0C(string);
        if (!AbstractC18130li.A0V(string, "facebook", false)) {
            if (!C7UR.A00(uri)) {
                return "NOT_FB_CONTENT";
            }
            C24750yX.A0F(pathSegments);
            for (String str : pathSegments) {
                if (C24750yX.areEqual(str, "post")) {
                    return "META_AI_CONCORD_POST";
                }
                if (C24750yX.areEqual(str, "media-share")) {
                    return "META_AI_MEDIA_SHARE";
                }
            }
            return "NOT_FB_CONTENT";
        }
        if (pathSegments == null || pathSegments.size() < 2) {
            return "INVALID_URI";
        }
        if (C24750yX.areEqual(pathSegments.get(0), "share")) {
            return C24750yX.areEqual(pathSegments.get(1), "r") ? "FB_LS_REEL" : C24750yX.areEqual(pathSegments.get(1), "v") ? "FB_LS_VIDEO" : "FB_LS_OTHER";
        }
        if (C24750yX.areEqual(pathSegments.get(0), "watch") || C24750yX.areEqual(pathSegments.get(1), "videos")) {
            return "FB_VIDEO";
        }
        String host = uri.getHost();
        if (host != null) {
            String lowerCase = host.toLowerCase(Locale.ROOT);
            C24750yX.A0C(lowerCase);
            if ((lowerCase.equals("fbwat.ch") || lowerCase.endsWith(".fbwat.ch") || lowerCase.equals("fb.watch") || lowerCase.endsWith(".fb.watch")) && (path = uri.getPath()) != null && C24750yX.A0W("/", 1, path)) {
                return "FB_VIDEO";
            }
        }
        return C24750yX.areEqual(pathSegments.get(1), "reel") ? "FB_REEL" : "FB_OTHER";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String A03(InterfaceC22304AjR interfaceC22304AjR) {
        C138736ef c138736efAyI;
        HT4 ht4;
        String strA0t;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 != null || ((ht4A0J = C18N.A0J((HT4) interfaceC22304AjR, C58462jc.class, -348689706, -629983131)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 1890353972, -117048997)) != null && (c118265hNBG0 = (C118265hN) ht4A0J2.A0L(-1606223187, C118265hN.class, 1548097390)) != null)) {
            String strA0t2 = c118265hNBG0.A0t(116079);
            if (strA0t2 == null && (((c138736efAyI = c118265hNBG0.AyI()) == null || ((strA0t2 = c138736efAyI.A0t(752641086)) == null && (strA0t2 = c138736efAyI.A0t(-1976674033)) == null)) && ((ht4 = (HT4) c118265hNBG0.A0L(-2120982461, C121885oW.class, 423528630)) == null || ((strA0t2 = ht4.A0t(1852205030)) == null && (strA0t2 = ht4.A0t(-1190436537)) == null)))) {
                ImmutableList immutableListAXE = c118265hNBG0.AXE();
                C24750yX.A0C(immutableListAXE);
                Iterator<E> it = immutableListAXE.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ImmutableList immutableListA0c = c118265hNBG0.A0c(-1685376370, C121885oW.class, 423528630);
                        C24750yX.A0C(immutableListA0c);
                        Iterator<E> it2 = immutableListA0c.iterator();
                        do {
                            if (it2.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                                strA0t2 = ht4A0V.A0t(1852205030);
                                if (strA0t2 == null) {
                                    strA0t = ht4A0V.A0t(-1190436537);
                                }
                            } else {
                                C118275hO c118275hOA0y = c118265hNBG0.A0y();
                                if (c118275hOA0y != null) {
                                    Iterator it3 = AbstractC061004r.A0C(new InterfaceC22303AjQ[]{c118275hOA0y.A11(), c118275hOA0y.A0y(), c118275hOA0y.A0z(), c118275hOA0y.A10()}).iterator();
                                    while (it3.hasNext()) {
                                        HT4 ht42 = (HT4) ((InterfaceC22303AjQ) it3.next());
                                        strA0t2 = ht42.A0t(1852205030);
                                        if (strA0t2 == null) {
                                            String strA0t3 = ht42.A0t(-1190436537);
                                            if (strA0t3 != null) {
                                                return strA0t3;
                                            }
                                        }
                                    }
                                }
                            }
                        } while (strA0t == null);
                        return strA0t;
                    }
                    strA0t2 = AbstractC93734aB.A0V(it).A0o();
                    if (strA0t2 != null) {
                        break;
                    }
                }
            }
            return strA0t2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final LinkedHashMap A04(Context context, C5w7 c5w7, ThreadKey threadKey, C113955Wf c113955Wf, String str) throws PackageManager.NameNotFoundException {
        C186418px c186418px;
        Object obj;
        List list;
        Uri uri;
        String str2;
        PackageManager packageManager;
        String str3;
        PackageManager packageManager2;
        PackageManager packageManager3;
        PackageInfo packageInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (threadKey.A1P()) {
            String str4 = c113955Wf.A0A;
            if (str4 == null) {
                str4 = "";
            }
            linkedHashMap.put(TraceFieldType.ContentType, str4);
        }
        if (((C34781ei) C272118f.A01(67762)).A1T(String.valueOf(threadKey.A0w()))) {
            linkedHashMap.put("thread_session_id", ((C2JA) C272118f.A01(68515)).A01.toString());
            String strA05 = C6EI.A05(c113955Wf);
            if (strA05 != null) {
                linkedHashMap.put("bot_response_id", strA05);
            }
            Long lA03 = C6EI.A03(c113955Wf);
            if (lA03 != null) {
                linkedHashMap.put("subscription_id", String.valueOf(lA03.longValue()));
            }
        }
        Integer num = c113955Wf.A09;
        boolean z = true;
        if (num == null || num.intValue() != 1) {
            C186338pp c186338pp = (C186338pp) c113955Wf.B09(C130106Aj.A00);
            String str5 = null;
            if (c186338pp == null || (list = (List) c186338pp.A00) == null) {
                c186418px = null;
            } else {
                c186418px = (C186418px) AbstractC12100Xa.A0a(list, 0);
                if (c186418px != null) {
                    obj = c186418px.A00;
                }
                if (obj instanceof C130906Du) {
                    InterfaceC1519178w interfaceC1519178w = (InterfaceC1519178w) c186418px.A00;
                    C24750yX.A0K(interfaceC1519178w, "null cannot be cast to non-null type com.facebook.xapp.messaging.calltoaction.xma.GenericXmaAction");
                    str5 = ((C130906Du) interfaceC1519178w).A06;
                }
                if (C24750yX.areEqual(str5, C6FS.A0F.actionName)) {
                    linkedHashMap.put("client_side_play_button_overlay_shown", String.valueOf(c113955Wf.A06 instanceof C139006fA));
                    if (str != null) {
                        linkedHashMap.put("tap_surface", AbstractC10760Rg.A0V("cta_", Integer.parseInt(str) + 1));
                    }
                    InterfaceC1519178w interfaceC1519178w2 = c113955Wf.A04;
                    uri = interfaceC1519178w2 instanceof C130906Du ? ((C130906Du) interfaceC1519178w2).A00 : null;
                    if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341190728555124L)) {
                        linkedHashMap.put("video_content_type", c5w7.A02(uri));
                    }
                    if (context != null && uri != null && C7UR.A00(uri)) {
                        Comparator comparator = C8E0.A02;
                        packageManager = context.getPackageManager();
                        str3 = "com.facebook.stella_debug";
                        if (packageManager != null || !C0Nt.A05(packageManager, "com.facebook.stella_debug", false)) {
                            str3 = "com.facebook.stella";
                            if (packageManager != null || !C0Nt.A05(packageManager, "com.facebook.stella", false)) {
                                str3 = null;
                            }
                        }
                        packageManager2 = context.getPackageManager();
                        if (!((packageManager2 == null && C0Nt.A05(packageManager2, "com.facebook.stella", true)) || (packageManager2 != null && C0Nt.A05(packageManager2, "com.facebook.stella_debug", true))) || str3 == null) {
                            z = false;
                            linkedHashMap.put("is_c50_installed", String.valueOf(z));
                            linkedHashMap.put("is_c50_available", String.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343802068609221L)));
                        } else {
                            int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72625277045376777L);
                            boolean z2 = false;
                            String str6 = null;
                            try {
                                try {
                                    packageManager3 = context.getPackageManager();
                                } catch (Exception unused) {
                                }
                            } catch (PackageManager.NameNotFoundException unused2) {
                            }
                            if (packageManager3 != null && (packageInfo = packageManager3.getPackageInfo(str3, 0)) != null) {
                                str6 = packageInfo.versionName;
                                if (str6 != null && str6.length() != 0) {
                                    if (AbstractC93734aB.A01(0, C18N.A1b(new C03L("\\.").A04(str6, 2), 0)) >= iAxI) {
                                        z2 = true;
                                    }
                                }
                            }
                            if (!z2) {
                            }
                            linkedHashMap.put("is_c50_installed", String.valueOf(z));
                            linkedHashMap.put("is_c50_available", String.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343802068609221L)));
                        }
                    }
                    if (uri != null && GHH.A00(uri)) {
                        linkedHashMap.put("horizon_xma_type", "world_details");
                    }
                    if (C24750yX.areEqual(c113955Wf.A0E, "Phone number")) {
                        if (C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_FRONT)) {
                            str2 = "xma_call_cta";
                        } else if (C24750yX.areEqual(str, ConstantsKt.CAMERA_ID_BACK)) {
                            linkedHashMap.put("event_source", "xma_whatsapp_msg_cta");
                            if (context != null) {
                                try {
                                    context.getPackageManager().getPackageInfo("com.whatsapp", 0);
                                    linkedHashMap.put("event_destination", "app");
                                    return linkedHashMap;
                                } catch (PackageManager.NameNotFoundException unused3) {
                                    linkedHashMap.put("event_destination", "app_store");
                                    return linkedHashMap;
                                }
                            }
                        } else {
                            str2 = "xma";
                        }
                        linkedHashMap.put("event_source", str2);
                    }
                    return linkedHashMap;
                }
                linkedHashMap.put(TraceFieldType.ContentType, "ai_bot_search_plugin");
            }
            obj = null;
            if (obj instanceof C130906Du) {
            }
            if (C24750yX.areEqual(str5, C6FS.A0F.actionName)) {
            }
        } else {
            String str7 = c113955Wf.A0A;
            linkedHashMap.put(TraceFieldType.ContentType, str7 != null ? str7 : "");
        }
        if (str != null) {
            linkedHashMap.put("selected_items", str);
        }
        if (str != null) {
        }
        InterfaceC1519178w interfaceC1519178w22 = c113955Wf.A04;
        if (interfaceC1519178w22 instanceof C130906Du) {
        }
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341190728555124L)) {
        }
        if (context != null) {
            Comparator comparator2 = C8E0.A02;
            packageManager = context.getPackageManager();
            str3 = "com.facebook.stella_debug";
            if (packageManager != null) {
                str3 = "com.facebook.stella";
                if (packageManager != null) {
                    str3 = null;
                    packageManager2 = context.getPackageManager();
                    if (packageManager2 == null) {
                        if ((packageManager2 == null && C0Nt.A05(packageManager2, "com.facebook.stella", true)) || (packageManager2 != null && C0Nt.A05(packageManager2, "com.facebook.stella_debug", true))) {
                            z = false;
                            linkedHashMap.put("is_c50_installed", String.valueOf(z));
                            linkedHashMap.put("is_c50_available", String.valueOf(((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343802068609221L)));
                        }
                    } else {
                        if ((packageManager2 == null && C0Nt.A05(packageManager2, "com.facebook.stella", true)) || (packageManager2 != null && C0Nt.A05(packageManager2, "com.facebook.stella_debug", true))) {
                        }
                    }
                }
            }
        }
        if (uri != null) {
            linkedHashMap.put("horizon_xma_type", "world_details");
        }
        if (C24750yX.areEqual(c113955Wf.A0E, "Phone number")) {
        }
        return linkedHashMap;
    }

    public static final LinkedHashMap A05(C5w7 c5w7, Message message, Map map) {
        InterfaceC22304AjR interfaceC22304AjR;
        String strA03;
        Uri uriA01;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341190728555124L) && (interfaceC22304AjR = message.A09) != null && (strA03 = A03(interfaceC22304AjR)) != null && (uriA01 = C0C4.A01(new AnonymousClass154(), strA03)) != null) {
            linkedHashMap.put("video_content_type", c5w7.A02(uriA01));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A06(C113955Wf c113955Wf, String str) {
        List list;
        List list2;
        C142726lw c142726lw;
        List list3;
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(C69U.A00);
        if (c186288pk != null && (list = (List) c186288pk.A00) != null) {
            C186318pn c186318pn = (C186318pn) AbstractC12100Xa.A0V(list);
            InterfaceC21909AcT interfaceC21909AcT = c186318pn != null ? (InterfaceC21909AcT) c186318pn.A01 : null;
            if (!(interfaceC21909AcT instanceof C142726lw) || (c142726lw = (C142726lw) interfaceC21909AcT) == null || (list3 = c142726lw.A00) == null) {
                list2 = C17700kr.A00;
                if (!list2.isEmpty()) {
                    if (str == null) {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                        int i = 0;
                        for (Object obj : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            C193529Be c193529Be = new C193529Be();
                            c193529Be.A06("index", C18N.A0l(i));
                            C130906Du c130906Du = (C130906Du) ((C186318pn) obj).A00;
                            c193529Be.A07("id", String.valueOf(c130906Du != null ? c130906Du.A05 : null));
                            arrayListA1R.add(c193529Be);
                            i = i2;
                        }
                        if (!arrayListA1R.isEmpty()) {
                            return arrayListA1R;
                        }
                    } else {
                        Integer numA0e = AbstractC18180ln.A0e(str);
                        int iIntValue = numA0e != null ? numA0e.intValue() : -1;
                        C186318pn c186318pn2 = (C186318pn) AbstractC12100Xa.A0a(list2, iIntValue);
                        if (c186318pn2 != null) {
                            C193529Be c193529Be2 = new C193529Be();
                            c193529Be2.A06("index", C18N.A0l(iIntValue));
                            C130906Du c130906Du2 = (C130906Du) c186318pn2.A00;
                            c193529Be2.A07("id", String.valueOf(c130906Du2 != null ? c130906Du2.A05 : null));
                            return C24750yX.A07(c193529Be2);
                        }
                    }
                }
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj2 : list3) {
                    if (C194969Hl.A00(2, obj2)) {
                        arrayListA0t.add(obj2);
                    }
                }
                C194969Hl c194969Hl = (C194969Hl) AbstractC12100Xa.A0V(arrayListA0t);
                if (c194969Hl == null || (list2 = (List) c194969Hl.A00) == null) {
                }
                if (!list2.isEmpty()) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ac A[PHI: r8
      0x00ac: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v3 java.lang.String), (r8v3 java.lang.String) binds: [B:92:0x00a9, B:67:0x0048, B:69:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Map A07(Message message, String str) {
        boolean z;
        String strA0t;
        Integer numValueOf;
        String str2;
        C03R[] c03rArr;
        C118275hO c118275hOA0y;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y2;
        ThreadKey threadKey = message.A0V;
        String strValueOf = threadKey != null ? String.valueOf(threadKey.A0w()) : null;
        this.A00.A00.get();
        boolean zBooleanValue = ((Boolean) AbstractC272018e.A05(98344)).booleanValue();
        if (C24750yX.areEqual(strValueOf, "272444046603812")) {
            z = zBooleanValue;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y2 = c118265hNBG0.A0y()) == null) {
            strA0t = null;
            if (interfaceC22304AjR == null) {
                numValueOf = null;
            }
            if (strA0t == null && strA0t.equals("xma_open_contact_share_ai_bot")) {
                return C18O.A0x(TraceFieldType.ContentType, "ai_bot");
            }
            if (numValueOf == null && numValueOf.intValue() == 3008) {
                c03rArr = new C03R[1];
                str2 = "ai_bot_search_plugin";
            } else {
                str2 = "xma_gen_ai_reels_plugin";
                if (!C24750yX.areEqual(strA0t, "xma_gen_ai_reels_plugin")) {
                    c03rArr = new C03R[1];
                } else {
                    if (!z) {
                        return null;
                    }
                    c03rArr = new C03R[1];
                    str2 = "3p_api_upsell";
                }
            }
            c03rArr[0] = C18N.A17(TraceFieldType.ContentType, str2);
            LinkedHashMap linkedHashMapA07 = C05A.A07(c03rArr);
            if (str != null) {
                return linkedHashMapA07;
            }
            linkedHashMapA07.put("selected_items", str);
            return linkedHashMapA07;
        }
        strA0t = c118275hOA0y2.A0t(-2011102794);
        C118265hN c118265hNBG02 = interfaceC22304AjR.BG0();
        if (c118265hNBG02 != null && (c118275hOA0y = c118265hNBG02.A0y()) != null) {
            numValueOf = Integer.valueOf(c118275hOA0y.getIntValue(1208616083));
        }
        if (strA0t == null) {
        }
        if (numValueOf == null) {
            str2 = "xma_gen_ai_reels_plugin";
            if (!C24750yX.areEqual(strA0t, "xma_gen_ai_reels_plugin")) {
            }
        }
        c03rArr[0] = C18N.A17(TraceFieldType.ContentType, str2);
        LinkedHashMap linkedHashMapA072 = C05A.A07(c03rArr);
        if (str != null) {
        }
    }

    public static final C03R A08(FbUserSession fbUserSession, C5w7 c5w7, List list) {
        String str;
        boolean zAreEqual = false;
        String str2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) it.next();
                if (c5w7.A06.contains(firstPartySsoSessionInfo.A04.A03) && (str = firstPartySsoSessionInfo.A08) != null && str.length() != 0) {
                    zAreEqual = C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, str);
                    if (!zAreEqual) {
                        str2 = str;
                    }
                }
            }
        }
        return new C03R(str2, Boolean.valueOf(zAreEqual));
    }

    public static final void A09() {
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318230570481274L)) {
            A07 = AbstractC066106z.A00().toString();
        }
    }

    public static final void A0A(Context context, C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, FbUserSession fbUserSession, C5w7 c5w7, Message message, EnumC28021Bz enumC28021Bz, String str, Map map) {
        if (message.A09 != null) {
            ThreadKey threadKey = message.A0V;
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (threadKey != null) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36318428138583909L);
                boolean zA15 = threadKey.A15();
                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36318230571005565L);
                if (!zAc4) {
                    return;
                }
                if (zA15 && !zAc42) {
                    return;
                }
            }
            if (context == null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318428138649446L)) {
                A0C(c83w, enumC125845w6, enumC125855w8, fbUserSession, c5w7, message, enumC28021Bz, null, null, str, map);
            } else {
                C2AA.A02(new C187318rZ((Function1) new C184488m0(context, c83w, enumC125845w6, enumC125855w8, fbUserSession, c5w7, message, enumC28021Bz, str, map), 1), ((C56S) c5w7.A03.A00.get()).A03(fbUserSession, false, false), C1E5.A01);
            }
        }
    }

    public static final void A0B(Context context, C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, FbUserSession fbUserSession, C5w7 c5w7, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, C113955Wf c113955Wf, List list, Map map) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36318428138583909L);
        boolean zA15 = threadKey.A15();
        boolean zAc42 = mobileConfigUnsafeContext.Ac4(36318230571005565L);
        if (zAc4) {
            if (!zA15 || zAc42) {
                if (context == null || !((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318428138649446L)) {
                    A0D(c83w, enumC125845w6, enumC125855w8, fbUserSession, c5w7, threadKey, enumC28021Bz, c113955Wf, null, null, null, list, map);
                } else {
                    C2AA.A02(new C187318rZ((Function1) new AnonymousClass874(context, c83w, enumC125845w6, enumC125855w8, fbUserSession, c5w7, threadKey, enumC28021Bz, c113955Wf, list, map), 1), ((C56S) c5w7.A03.A00.get()).A03(fbUserSession, false, false), C1E5.A01);
                }
            }
        }
    }

    public static final void A0C(C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, FbUserSession fbUserSession, C5w7 c5w7, Message message, EnumC28021Bz enumC28021Bz, Boolean bool, String str, String str2, Map map) {
        Long lValueOf;
        AnonymousClass877 anonymousClass877;
        C9DD c9dd;
        Uri uriA01;
        C118275hO c118275hOA0y;
        String str3;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65831);
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if (interfaceC22304AjR != null) {
            LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
            String str4 = message.A0F().A00;
            if (str4 != null) {
                Matcher matcher = Patterns.WEB_URL.matcher(str4);
                if (matcher.find()) {
                    String queryParameter = C0C4.A04(matcher.group()).getQueryParameter("send_source");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (queryParameter.length() > 0) {
                        linkedHashMap.put("send_source", queryParameter);
                    }
                }
            }
            String str5 = null;
            if (bool != null) {
                lValueOf = Long.valueOf(bool.booleanValue() ? 1L : 0L);
            } else {
                lValueOf = null;
            }
            boolean zA0I = ((C45611zV) c5w7.A01.A00.get()).A0I();
            ThreadKey threadKey = message.A0V;
            boolean zA19 = threadKey != null ? threadKey.A19() : false;
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) c5w7.A02.A00.get();
            if (zA19) {
                C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "xma_events_e2ee");
                AnonymousClass875 anonymousClass875 = new AnonymousClass875();
                anonymousClass875.A00 = c62112rgA00;
                if (c62112rgA00.isSampled()) {
                    if (threadKey == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ((AnonymousClass876) C272118f.A01(66023)).A00(fbUserSession, threadKey, new C21752AZn(c83w, enumC125845w6, enumC125855w8, anonymousClass875, c5w7, c273418wA02, interfaceC22304AjR, message, enumC28021Bz, interfaceC90164IoA08, lValueOf, str, str2, linkedHashMap, zA0I));
                    return;
                }
                return;
            }
            C62112rg c62112rgA002 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "xma_events");
            if (c62112rgA002.isSampled()) {
                c62112rgA002.A5q(enumC125855w8, "event");
                c62112rgA002.A5q(c83w, "click_category");
                c62112rgA002.A5q(enumC125845w6, "click_target_type");
                c62112rgA002.A6X("fb_is_logged_in", lValueOf);
                c62112rgA002.A6X("fb_logged_out_id", str != null ? AbstractC18180ln.A0g(str) : null);
                c62112rgA002.A5N("is_facebook_installed", Boolean.valueOf(zA0I));
                c62112rgA002.A7f("message_id", message.A1f);
                ParticipantInfo participantInfo = message.A0L;
                c62112rgA002.A6X("message_sender_id", (participantInfo == null || (str3 = participantInfo.A0G.f3830id) == null) ? null : Long.valueOf(Long.parseLong(str3)));
                c62112rgA002.A7f("message_sent_time", String.valueOf(message.A05));
                c62112rgA002.A7f("thread_id", threadKey != null ? String.valueOf(threadKey.A0w()) : null);
                c62112rgA002.A7f("thread_key", threadKey != null ? threadKey.A0z() : null);
                AnonymousClass877[] anonymousClass877ArrValues = AnonymousClass877.values();
                int length = anonymousClass877ArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        anonymousClass877 = null;
                        break;
                    }
                    anonymousClass877 = anonymousClass877ArrValues[i];
                    C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
                    if (C24750yX.areEqual((c118265hNBG0 == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) ? null : Long.valueOf(c118275hOA0y.getIntValue(1208616083)), Long.valueOf(anonymousClass877.mValue))) {
                        break;
                    } else {
                        i++;
                    }
                }
                c62112rgA002.A5q(anonymousClass877, "tam_xma_content_type");
                c62112rgA002.A7f("error", str2);
                c62112rgA002.A6Z("extra", linkedHashMap);
                String strA03 = A03(interfaceC22304AjR);
                boolean z = false;
                if (strA03 != null && strA03.length() != 0 && (uriA01 = C0C4.A01(new AnonymousClass154(), strA03)) != null && ((C0CU.A03(uriA01) && !C0CU.A06(uriA01)) || AbstractC17990lQ.A00(uriA01))) {
                    z = true;
                }
                c62112rgA002.A5N("is_fb_content", Boolean.valueOf(z));
                XmaContentLoggingMetadata xmaContentLoggingMetadata = message.A0y;
                c62112rgA002.A7f("generic_content_model", (xmaContentLoggingMetadata == null || (c9dd = xmaContentLoggingMetadata.A00) == null) ? null : c9dd.A01.toString());
                if (((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36318230570481274L)) {
                    String str6 = A07;
                    if (str6 != null && enumC125855w8 != EnumC125855w8.XMA_IMPRESSION) {
                        str5 = str6;
                    }
                    c62112rgA002.A7f("click_id", str5);
                    c62112rgA002.A5N("has_url", Boolean.valueOf(A03(interfaceC22304AjR) != null));
                    c62112rgA002.A7f("entrypoint", String.valueOf(enumC28021Bz));
                    c62112rgA002.A7f("attribution_id_v2", ((C55592e6) c273418wA02.A00.get()).A0A());
                    c62112rgA002.A5N("forward", Boolean.valueOf(A0F(message)));
                }
                c62112rgA002.Beo();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.2rg] */
    public static final void A0D(C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, FbUserSession fbUserSession, C5w7 c5w7, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, C113955Wf c113955Wf, Boolean bool, String str, String str2, List list, Map map) {
        List list2;
        C9DD c9dd;
        C186288pk c186288pk;
        List list3;
        ?? A1R = list;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65831);
        String str3 = null;
        Long lValueOf = bool != null ? Long.valueOf(bool.booleanValue() ? 1L : 0L) : null;
        boolean zA0I = ((C45611zV) c5w7.A01.A00.get()).A0I();
        boolean zA15 = threadKey.A15();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) c5w7.A02.A00.get();
        if (zA15) {
            C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "xma_events_e2ee");
            AnonymousClass875 anonymousClass875 = new AnonymousClass875();
            anonymousClass875.A00 = c62112rgA00;
            if (c62112rgA00.isSampled()) {
                ((AnonymousClass876) C272118f.A01(66023)).A00(fbUserSession, threadKey, new C190918yo(c83w, enumC125845w6, enumC125855w8, anonymousClass875, c5w7, c273418wA02, threadKey, enumC28021Bz, interfaceC90164IoA08, c113955Wf, lValueOf, str, str2, map, zA0I));
                return;
            }
            return;
        }
        ?? A00 = C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "xma_events");
        if (A00.isSampled()) {
            A00.A5q(enumC125855w8, "event");
            A00.A5q(c83w, "click_category");
            A00.A5q(enumC125845w6, "click_target_type");
            A00.A6X("fb_is_logged_in", lValueOf);
            List listA07 = null;
            if (c113955Wf != null && (c186288pk = (C186288pk) c113955Wf.B09(C142736lx.A00)) != null && (list3 = (List) c186288pk.A00) != null && (!list3.isEmpty())) {
                listA07 = C24750yX.A07(EnumC40050IzQ.CITATION);
            }
            A00.A7u("xma_format", listA07);
            A00.A6X("fb_logged_out_id", str != null ? AbstractC18180ln.A0g(str) : null);
            A00.A5N("is_facebook_installed", Boolean.valueOf(zA0I));
            A00.A7f("message_id", ((AbstractC187088rA) c113955Wf).A08);
            String str4 = ((AbstractC187088rA) c113955Wf).A05.A06;
            C24750yX.A0F(str4);
            A00.A6X("message_sender_id", str4.length() > 0 ? C18O.A0c(str4) : null);
            A00.A7f("message_sent_time", String.valueOf(((AbstractC187088rA) c113955Wf).A02));
            A00.A7f("thread_id", C18O.A0g(threadKey));
            A00.A7f("thread_key", threadKey.A0z());
            AbstractC93734aB.A1K(AbstractC77253iK.A00(threadKey), A00);
            A00.A5q(A00(c113955Wf), "tam_xma_content_type");
            InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
            Uri uri = interfaceC1519178w instanceof C130906Du ? ((C130906Du) interfaceC1519178w).A00 : null;
            boolean z = false;
            if (uri != null && ((C0CU.A03(uri) && !C0CU.A06(uri)) || AbstractC17990lQ.A00(uri))) {
                z = true;
            }
            A00.A5N("is_fb_content", Boolean.valueOf(z));
            A00.A7f("error", str2);
            A00.A6Z("extra", map);
            XmaContentLoggingMetadata xmaContentLoggingMetadata = (XmaContentLoggingMetadata) c113955Wf.B09(C6AH.A00);
            A00.A7f("generic_content_model", (xmaContentLoggingMetadata == null || (c9dd = xmaContentLoggingMetadata.A00) == null) ? null : c9dd.A01.toString());
            if (list == null) {
                C186288pk c186288pk2 = (C186288pk) c113955Wf.B09(C69U.A00);
                A1R = 0;
                A1R = 0;
                A1R = 0;
                if (c186288pk2 != null && (list2 = (List) c186288pk2.A00) != null && !list2.isEmpty()) {
                    A1R = AnonymousClass177.A1R(list2);
                    int i = 0;
                    for (Object obj : list2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        C193529Be c193529Be = new C193529Be();
                        c193529Be.A06("index", C18N.A0l(i));
                        C130906Du c130906Du = (C130906Du) ((C186318pn) obj).A00;
                        c193529Be.A07("id", String.valueOf(c130906Du != null ? c130906Du.A05 : null));
                        A1R.add(c193529Be);
                        i = i2;
                    }
                }
            }
            A00.A7u("content_list", A1R);
            if (C18N.A1X(interfaceC90164IoA08, 36318230570481274L)) {
                String str5 = A07;
                if (str5 != null && enumC125855w8 != EnumC125855w8.XMA_IMPRESSION) {
                    str3 = str5;
                }
                A00.A7f("click_id", str3);
                A00.A7f("entrypoint", String.valueOf(enumC28021Bz));
                A00.A7f("attribution_id_v2", ((C55592e6) C273418w.A0D(c273418wA02)).A0A());
                C130736Db c130736Db = (C130736Db) c113955Wf.B09(C1299069p.A00);
                A00.A5N("forward", Boolean.valueOf(c130736Db != null && c130736Db.A04));
            }
            A00.A6Z("attribution_existence", AnonymousClass878.A00.A01(c113955Wf));
            A00.Beo();
        }
    }

    public static final boolean A0E(C5w7 c5w7) {
        long jNow = ((C0Js) c5w7.A04.A00.get()).now();
        if (jNow - A08 < ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36599705547314277L)) {
            C273418w.A06(c5w7.A05).DBI("XmaEventsLogger", AbstractC10760Rg.A0X("Duplicate click logged after ", jNow - A08, " ms"));
            return true;
        }
        A08 = jNow;
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0F(Message message) {
        boolean z;
        boolean z2;
        C24750yX.A0G(message, 0);
        String str = (String) message.A1B.get("action");
        if (str != null) {
            z = C24750yX.A0W("copy", 1, str);
        }
        Integer num = message.A1Q;
        if (num != null) {
            z2 = num.intValue() == 3;
        }
        return z || z2 || message.A2B;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0G(Context context, Intent intent, Message message) {
        FbUserSession fbUserSessionA02;
        EnumC125855w8 enumC125855w8;
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC93754aD.A0l(65552));
        if (message != null) {
            C24750yX.A0G(fbUserSessionA08, 0);
            PackageManager packageManager = context.getPackageManager();
            C273418w c273418w = C140926iV.A0P;
            C24750yX.A0F(packageManager);
            if (AbstractC33133FkW.A00(context, intent, packageManager)) {
                if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36318741671917719L)) {
                    fbUserSessionA02 = C1BN.A06((InterfaceC90234Iy) AbstractC93754aD.A0l(65552));
                    enumC125855w8 = EnumC125855w8.XMA_REDIRECT_TO_FB;
                } else {
                    ComponentName componentNameResolveActivity = intent.resolveActivity(packageManager);
                    if (!C24750yX.areEqual(componentNameResolveActivity != null ? componentNameResolveActivity.getPackageName() : null, "com.facebook.katana")) {
                        fbUserSessionA02 = C1BN.A02();
                        enumC125855w8 = EnumC125855w8.XMA_REDIRECT_TO_EXTERNAL_APP;
                    }
                }
            }
            A0A(context, null, null, enumC125855w8, fbUserSessionA02, this, message, null, null, A05(this, message, null));
        }
    }

    public void A0H(Context context, EnumC125845w6 enumC125845w6, FbUserSession fbUserSession, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, C113955Wf c113955Wf) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c113955Wf, 1);
        C24750yX.A0G(threadKey, 2);
        if (A0E(this)) {
            return;
        }
        A09();
        A0B(context, C83W.CLICK, enumC125845w6, EnumC125855w8.XMA_CLICK, fbUserSession, this, threadKey, enumC28021Bz, c113955Wf, null, A04(context, this, threadKey, c113955Wf, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(Context context, EnumC125845w6 enumC125845w6, Message message, EnumC28021Bz enumC28021Bz) {
        C118275hO c118275hOA0y;
        String strA0t;
        C118285hP c118285hPA11;
        C118265hN c118265hNBG0;
        C118285hP c118285hPA0y;
        C118265hN c118265hNBG02;
        EnumC125845w6 enumC125845w62 = enumC125845w6;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        EnumC125855w8 enumC125855w8 = EnumC125855w8.XMA_IMPRESSION;
        if (enumC125845w6 == null) {
            InterfaceC22304AjR interfaceC22304AjR = message.A09;
            enumC125845w62 = null;
            String strValueOf = String.valueOf((interfaceC22304AjR == null || (c118265hNBG02 = interfaceC22304AjR.BG0()) == null) ? null : c118265hNBG02.A0t(116079));
            if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null) {
                c118275hOA0y = null;
            } else {
                c118275hOA0y = c118265hNBG0.A0y();
                if (c118275hOA0y != null && (c118285hPA0y = c118275hOA0y.A0y()) != null) {
                    strA0t = c118285hPA0y.A0t(3575610);
                }
                if (C24750yX.areEqual(strA0t, "xma_rtc_new_audio_default")) {
                    enumC125845w62 = EnumC125845w6.A0T;
                } else {
                    if (!C24750yX.areEqual((c118275hOA0y == null || (c118285hPA11 = c118275hOA0y.A11()) == null) ? null : c118285hPA11.A0t(3575610), "xma_rtc_new_audio_default")) {
                        if (AbstractC141906kR.A00(strValueOf)) {
                            enumC125845w62 = EnumC125845w6.A0W;
                        }
                    }
                }
            }
            strA0t = null;
            if (C24750yX.areEqual(strA0t, "xma_rtc_new_audio_default")) {
            }
        }
        A0A(context, null, enumC125845w62, enumC125855w8, fbUserSessionA06, this, message, enumC28021Bz, null, A05(this, message, A07(message, null)));
    }

    public void A0J(Context context, FbUserSession fbUserSession, Message message) {
        C24750yX.A0G(fbUserSession, 0);
        if (message != null) {
            A0A(context, null, null, EnumC125855w8.XMA_REDIRECT_TO_IN_APP_BROWSER, fbUserSession, this, message, null, null, A05(this, message, null));
        }
    }

    public void A0K(Context context, FbUserSession fbUserSession, Message message, String str) {
        C24750yX.A0I(fbUserSession, message);
        if (A0E(this)) {
            return;
        }
        A09();
        A0A(context, C83W.CLICK, A01(str), EnumC125855w8.XMA_CLICK, fbUserSession, this, message, null, null, A05(this, message, A07(message, null)));
    }

    public void A0L(Context context, FbUserSession fbUserSession, Message message, String str, String str2) {
        C18O.A1M(fbUserSession, 0, str2);
        if (A0E(this)) {
            return;
        }
        A09();
        A0A(context, C83W.CLICK, A01(str), EnumC125855w8.XMA_CLICK, fbUserSession, this, message, null, null, A07(message, str2));
    }

    public void A0M(Context context, Message message, String str, String str2) {
        C83W c83wValueOf;
        FbUserSession fbUserSessionA02 = C1BN.A02();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36318230570481274L)) {
            long jA01 = C273418w.A01(this.A04);
            if (jA01 - A09 < mobileConfigUnsafeContext.AxI(36599705547445350L)) {
                C273418w.A06(this.A05).DBI("XmaEventsLogger", AbstractC10760Rg.A0X("Duplicate open in messenger event logged after ", jA01 - A09, " ms"));
                return;
            }
            A09 = jA01;
            EnumC125855w8 enumC125855w8 = EnumC125855w8.XMA_OPEN_IN_MESSENGER;
            EnumC125845w6 enumC125845w6A01 = str != null ? A01(str) : null;
            if (str2 != null) {
                c83wValueOf = null;
                if (!AbstractC18130li.A0Q(str2)) {
                    try {
                        c83wValueOf = C83W.valueOf(AbstractC93754aD.A0t(str2));
                    } catch (IllegalArgumentException unused) {
                    }
                }
            } else {
                c83wValueOf = null;
            }
            A0A(context, c83wValueOf, enumC125845w6A01, enumC125855w8, fbUserSessionA02, this, message, null, null, A05(this, message, null));
        }
    }
}
