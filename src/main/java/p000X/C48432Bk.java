package p000X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.inject.FbInjector;
import com.facebook.location.platform.api.Location;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.2Bk */
/* loaded from: classes2.dex */
public final class C48432Bk {
    public int A00;
    public C48442Bl A01;
    public C48442Bl A02;
    public WeakReference A03;
    public final List A0A;
    public final Map A0G;
    public final C0M4 A05 = new C271818c(16518);
    public final C0M4 A06 = new C271818c(67292);
    public final C0M4 A07 = new C271818c(67293);
    public final C0M4 A0F = new C271918d(16425);
    public final C0M4 A04 = new C271818c(16795);
    public final C0M4 A09 = new C271818c(65723);
    public final C0M4 A0E = new C271818c(131160);
    public final C0M4 A08 = new C271818c(82101);
    public final Set A0B = C272118f.A02(31);
    public final Set A0C = AbstractC272018e.A0A(86);
    public final Set A0D = Collections.synchronizedSet(new HashSet());

    public C48432Bk() {
        ArrayList arrayList = new ArrayList();
        this.A0A = arrayList;
        this.A02 = new C48442Bl();
        this.A01 = new C48442Bl();
        this.A0G = new HashMap();
        this.A00 = 0;
        arrayList.addAll(C272118f.A02(32));
        Collections.sort(this.A0A, new C62812sp(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC83863v3 A00(Fragment fragment) {
        if (fragment instanceof InterfaceC83863v3) {
            return (InterfaceC83863v3) fragment;
        }
        Fragment fragment2 = fragment.mParentFragment;
        if (fragment2 != null && !(fragment2 instanceof HRL)) {
            return A00(fragment2);
        }
        LayoutInflater.Factory activity = fragment.getActivity();
        if (!(activity instanceof InterfaceC83863v3)) {
            return null;
        }
        InterfaceC83863v3 interfaceC83863v3 = (InterfaceC83863v3) activity;
        if (activity instanceof HRL) {
            return null;
        }
        return interfaceC83863v3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Activity activity) {
        String strB0w;
        String strAYw;
        if (activity instanceof InterfaceC48512Bs) {
            InterfaceC48512Bs interfaceC48512Bs = (InterfaceC48512Bs) activity;
            strB0w = !TextUtils.isEmpty(interfaceC48512Bs.B0w()) ? interfaceC48512Bs.B0w() : C03T.A00(activity.getClass());
        }
        this.A01.A06(Integer.valueOf(activity.hashCode()), "dest_fragment_hash_value");
        this.A01.A06(new WeakReference(activity), "dest_object_ref");
        Map map = null;
        if (activity instanceof InterfaceC83863v3) {
            String str = strB0w;
            try {
                strAYw = ((InterfaceC83863v3) activity).AYw();
            } catch (Exception e) {
                if (strB0w == null) {
                    str = StrictModeDI.empty;
                }
                C18960nH.A0K("NavigationLoggerV2", "%s#getAnalyticsName has an unexpected implementation", e, str);
                strAYw = null;
            }
        } else {
            strAYw = null;
        }
        if (activity instanceof InterfaceC83873v4) {
            Object objAYu = strB0w;
            try {
                objAYu = ((InterfaceC83873v4) activity).AYu();
                map = objAYu;
            } catch (Exception e2) {
                if (strB0w == null) {
                    objAYu = StrictModeDI.empty;
                }
                C18960nH.A0K("NavigationLoggerV2", "%s#getAnalyticsExtraData has an unexpected implementation", e2, objAYu);
                map = null;
            }
        }
        A03(strAYw, strB0w, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(Fragment fragment) {
        String strB0w;
        String strAYw;
        if (fragment == 0) {
            strB0w = null;
        } else if (fragment instanceof InterfaceC48512Bs) {
            InterfaceC48512Bs interfaceC48512Bs = (InterfaceC48512Bs) fragment;
            strB0w = !TextUtils.isEmpty(interfaceC48512Bs.B0w()) ? interfaceC48512Bs.B0w() : C03T.A00(fragment.getClass());
        }
        this.A01.A06(Integer.valueOf(fragment.hashCode()), "dest_fragment_hash_value");
        this.A01.A06(new WeakReference(fragment), "dest_object_ref");
        InterfaceC83863v3 interfaceC83863v3A00 = A00(fragment);
        Map mapAYu = null;
        if (interfaceC83863v3A00 != null) {
            String str = strB0w;
            try {
                strAYw = interfaceC83863v3A00.AYw();
            } catch (Exception e) {
                if (strB0w == null) {
                    str = StrictModeDI.empty;
                }
                C18960nH.A0K("NavigationLoggerV2", "%s#getAnalyticsName has an unexpected implementation", e, str);
                strAYw = null;
            }
        } else {
            strAYw = null;
        }
        if (interfaceC83863v3A00 instanceof InterfaceC83873v4) {
            String str2 = strB0w;
            try {
                mapAYu = ((InterfaceC83873v4) interfaceC83863v3A00).AYu();
            } catch (Exception e2) {
                if (strB0w == null) {
                    str2 = StrictModeDI.empty;
                }
                C18960nH.A0K("NavigationLoggerV2", "%s#getAnalyticsExtraData has an unexpected implementation", e2, str2);
                mapAYu = null;
            }
        }
        if (interfaceC83863v3A00 != null && interfaceC83863v3A00 != fragment) {
            HashMap map = mapAYu == null ? new HashMap() : new HashMap(mapAYu);
            mapAYu = map;
            map.put("use_inherited_metadata", true);
        }
        A03(strAYw, strB0w, mapAYu);
        this.A03 = new WeakReference(fragment);
    }

    public void A03(String str, String str2, Map map) {
        HashMap map2;
        Object obj;
        C48442Bl c48442Bl;
        C48442Bl c48442Bl2 = this.A01;
        c48442Bl2.A03 = str;
        c48442Bl2.A02 = str2;
        c48442Bl2.A01 = Long.valueOf(((InterfaceC17960lN) this.A0E.get()).now());
        c48442Bl2.A08(map);
        c48442Bl2.A08(this.A0G);
        Map map3 = c48442Bl2.A07;
        if (map3 == null) {
            map2 = null;
        } else {
            map2 = new HashMap();
            for (Map.Entry entry : map3.entrySet()) {
                C58522jm c58522jm = (C58522jm) entry.getValue();
                if (System.currentTimeMillis() - c58522jm.A00 < 10000 && (obj = c58522jm.A01) != null) {
                    map2.put(entry.getKey(), obj);
                }
            }
        }
        Map map4 = c48442Bl2.A06;
        if (map4 == null) {
            c48442Bl2.A06 = map2;
        } else if (map2 != null) {
            map4.putAll(map2);
        }
        c48442Bl2.A07 = null;
        C48442Bl c48442Bl3 = this.A01;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339288059806250L) || c48442Bl3.A05() == null || !"fb_e2ee".equals(c48442Bl3.A05().get("thread_transport_type"))) {
            c48442Bl = c48442Bl3;
        } else {
            c48442Bl = new C48442Bl();
            OY9 oy9 = AbstractC130926Dw.A00;
            if (oy9 == null) {
                oy9 = C130936Dx.A00;
            }
            if (oy9.isEnabled()) {
                c48442Bl.A00 = new ZonedValue(ZonePolicy.A0C, c48442Bl3);
            }
        }
        this.A01 = c48442Bl;
        Iterator it = this.A0A.iterator();
        while (it.hasNext()) {
            ((C4LJ) it.next()).CGq(c48442Bl);
        }
        C48442Bl c48442Bl4 = this.A01;
        ZonedValue zonedValue = c48442Bl4.A00;
        if (((C1SY) this.A06.get()).A02) {
            C56022ep c56022ep = new C56022ep(null, c48442Bl4.A03, c48442Bl4.A02, null);
            C2TX c2tx = (C2TX) this.A04.get();
            synchronized (c2tx.A05) {
                c2tx.A00 = c56022ep;
                c2tx.A01 = zonedValue;
            }
        }
        ((C4C8) this.A0F.get()).Chn(new Runnable() { // from class: X.2Bu
            public static final String __redex_internal_original_name = "NavigationLoggerV2$$ExternalSyntheticLambda1";
            public final /* synthetic */ C48442Bl A01;

            public /* synthetic */ RunnableC48532Bu(C48442Bl c48442Bl5) {
                c48442Bl = c48442Bl5;
            }

            /* JADX WARN: Removed duplicated region for block: B:1941:0x129b  */
            /* JADX WARN: Removed duplicated region for block: B:1955:0x1325  */
            /* JADX WARN: Removed duplicated region for block: B:1958:0x1334  */
            /* JADX WARN: Removed duplicated region for block: B:1960:0x133b  */
            /* JADX WARN: Removed duplicated region for block: B:1965:0x1360  */
            /* JADX WARN: Removed duplicated region for block: B:1969:0x1376  */
            /* JADX WARN: Removed duplicated region for block: B:1985:0x13aa A[RETURN] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                HashMap map5;
                C1OD c1od;
                Map mapA05;
                String str3;
                Map map6;
                HashMap mapA0w;
                C48432Bk c48432Bk = this.A00;
                C48442Bl c48442Bl5 = c48442Bl;
                C0M4 c0m4 = c48432Bk.A06;
                if (((C1SY) c0m4.get()).A03) {
                    C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) c48432Bk.A05.get(), "navigation_v2");
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("source_module", c48442Bl5.A05);
                        c62112rgA0A.A7f("source_module_class", c48442Bl5.A04);
                        c62112rgA0A.A7f("dest_module", c48442Bl5.A03);
                        c62112rgA0A.A7f("dest_module_class", c48442Bl5.A02);
                        Map mapA052 = c48442Bl5.A05();
                        if (mapA052 == null) {
                            mapA0w = null;
                        } else {
                            mapA0w = AnonymousClass001.A0w();
                            Iterator itA12 = AnonymousClass001.A12(mapA052);
                            while (itA12.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                mapA0w.put(entryA13.getKey(), entryA13.getValue() == null ? "" : entryA13.getValue().toString());
                            }
                        }
                        c62112rgA0A.A6Z("extra_data", mapA0w);
                        c62112rgA0A.Beo();
                    }
                }
                int i = c48432Bk.A00;
                if (((C1SY) c0m4.get()).A05) {
                    C0M4 c0m42 = c48432Bk.A07;
                    c0m42.get();
                    if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131089)), 72342088376918243L)) {
                        C70423Kx c70423Kx = (C70423Kx) c48432Bk.A08.get();
                        InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) c48432Bk.A05.get();
                        boolean zA0Q = C24750yX.A0Q(0, interfaceC12540aG, c48442Bl5);
                        Object objA02 = c48442Bl5.A02("hasAdsData");
                        Long l = c48442Bl5.A01;
                        Boolean boolValueOf = Boolean.valueOf(zA0Q);
                        if (l == null) {
                            c1od = C24750yX.areEqual(objA02, boolValueOf) ? C1OD.A03 : C1OD.A02;
                        } else {
                            c1od = new C1OD(C24750yX.areEqual(objA02, boolValueOf) ? C0RG.A01 : C0RG.A00, l.longValue());
                        }
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) interfaceC12540aG, c1od, "navigation");
                        String str4 = (String) c48442Bl5.A02("nav_attribution_id_v2");
                        if (c62112rgA00.isSampled()) {
                            c62112rgA00.A6X("seq", Long.valueOf(i));
                            c62112rgA00.A7f("dest_module", c48442Bl5.A03);
                            c62112rgA00.A7f("dest_module_class", c48442Bl5.A02);
                            c62112rgA00.A7f("source_module", c48442Bl5.A05);
                            c62112rgA00.A7f("source_module_class", c48442Bl5.A04);
                            try {
                                String str5 = (String) c48442Bl5.A02("dest_module_uri");
                                if (str5 != null) {
                                    c62112rgA00.A7f("dest_module_uri", str5);
                                }
                                String str6 = (String) c48442Bl5.A02("click_point");
                                if (str6 != null) {
                                    c62112rgA00.A7f("click_point", str6);
                                }
                                C77173i9 c77173i9 = (C77173i9) c48442Bl5.A02("tracking");
                                if (c77173i9 != null) {
                                    Iterator it2 = c77173i9.iterator();
                                    C24750yX.A0C(it2);
                                    c62112rgA00.A7u("tracking", C09O.A03(C09O.A0A(C74983cI.A00, C0K9.A0C(it2))));
                                }
                                String str7 = (String) c48442Bl5.A02("event_trace_id");
                                if (str7 != null) {
                                    c62112rgA00.A7f("event_trace_id", str7);
                                }
                                String str8 = (String) c48442Bl5.A02("feed_unit_trace_info");
                                if (str8 != null) {
                                    c62112rgA00.A7f("feed_unit_trace_info", str8);
                                }
                                String str9 = (String) c48442Bl5.A02("has_submitted");
                                if (str9 != null) {
                                    c62112rgA00.A5N("has_submitted", Boolean.valueOf(Boolean.parseBoolean(str9)));
                                }
                                List list = (List) c48442Bl5.A02("tracking_nodes");
                                if (list != null) {
                                    c62112rgA00.A7u("tracking_nodes", list);
                                }
                                String str10 = (String) c48442Bl5.A02("dest_type");
                                if (str10 != null) {
                                    c62112rgA00.A7f("dest_type", str10);
                                }
                                String str11 = (String) c48442Bl5.A02("open_external_link_uri");
                                if (str11 != null) {
                                    c62112rgA00.A7f("open_external_link_uri", str11);
                                }
                                String str12 = (String) c48442Bl5.A02("open_external_link_endpoint");
                                if (str12 != null) {
                                    c62112rgA00.A7f("open_external_link_endpoint", str12);
                                }
                                String str13 = (String) c48442Bl5.A02("open_external_link_tracking_code");
                                if (str13 != null) {
                                    c62112rgA00.A7f("open_external_link_tracking_code", str13);
                                }
                                Map map7 = (Map) c48442Bl5.A02("open_external_link_extra_data");
                                if (map7 != null) {
                                    c62112rgA00.A7f("open_external_link_extra_data", map7.toString());
                                }
                                if (str4 != null) {
                                    c62112rgA00.A7f("nav_attribution_id_v2", str4);
                                }
                                String str14 = (String) c48442Bl5.A02("last_mm_open_app_trace_id");
                                if (str14 != null) {
                                    c62112rgA00.A7f("last_mm_open_app_trace_id", str14);
                                }
                                String str15 = (String) c48442Bl5.A02("most_recent_module");
                                if (str15 != null) {
                                    c62112rgA00.A7f("most_recent_module", str15);
                                }
                                String str16 = (String) c48442Bl5.A02("last_tracking_code");
                                if (str16 != null) {
                                    c62112rgA00.A7f("last_tracking_code", str16);
                                }
                                String strA00 = ECE.A00(152);
                                String str17 = (String) c48442Bl5.A02(strA00);
                                if (str17 != null) {
                                    c62112rgA00.A7f(strA00, str17);
                                }
                                Long l2 = (Long) c48442Bl5.A02("media_id");
                                if (l2 != null) {
                                    c62112rgA00.A6X("media_id", l2);
                                }
                                String str18 = (String) c48442Bl5.A02("radio_type");
                                if (str18 != null) {
                                    c62112rgA00.A7f("radio_type", str18);
                                }
                                if (((Integer) c48442Bl5.A02("item_index")) != null) {
                                    c62112rgA00.A6X("item_index", Long.valueOf(r0.intValue()));
                                }
                                List list2 = (List) c48442Bl5.A02("enabled_features");
                                if (list2 != null) {
                                    c62112rgA00.A7u("enabled_features", list2);
                                }
                                C2L6 c2l6 = (C2L6) c48442Bl5.A02("click_point_context");
                                if (c2l6 != null) {
                                    Iterator itA0Q = c2l6.A0Q();
                                    C24750yX.A0C(itA0Q);
                                    c62112rgA00.A6Z("click_point_context", C05A.A0C(C09O.A0A(C74973cH.A00, C0K9.A0C(itA0Q))));
                                }
                                Boolean bool = (Boolean) c48442Bl5.A02("suppress_obc");
                                if (bool != null) {
                                    c62112rgA00.A5N("suppress_obc", bool);
                                }
                                List list3 = (List) c48442Bl5.A02("promotions");
                                if (list3 != null) {
                                    c62112rgA00.A7u("promotions", list3);
                                }
                                String str19 = (String) c48442Bl5.A02("correlation_id");
                                if (str19 != null) {
                                    c62112rgA00.A7f("correlation_id", str19);
                                }
                                String str20 = (String) c48442Bl5.A02("trigger_id");
                                if (str20 != null) {
                                    c62112rgA00.A7f("trigger_id", str20);
                                }
                                C2L6 c2l62 = (C2L6) c48442Bl5.A02("last_event_context");
                                if (c2l62 != null) {
                                    AbstractC64452vz<Map<Long, ? extends String>> abstractC64452vz = new AbstractC64452vz<Map<Long, ? extends String>>() { // from class: X.36A
                                    };
                                    AbstractC38141kx abstractC38141kxA0G = c2l62.A0G("tracking");
                                    if (abstractC38141kxA0G != null) {
                                        C47P c47p = (C47P) c70423Kx.A00.A00.get();
                                        map6 = (Map) C47P.A03(C38101kt.A02(null, C38101kt.A07, c47p._typeFactory, abstractC64452vz._type), c47p, abstractC38141kxA0G);
                                    } else {
                                        map6 = null;
                                    }
                                    C30I c30i = new C30I();
                                    AbstractC38141kx abstractC38141kxA0G2 = c2l62.A0G("event_trace_id");
                                    c30i.A07("event_trace_id", abstractC38141kxA0G2 != null ? abstractC38141kxA0G2.A0K() : null);
                                    String strA002 = AbstractC76793hO.A00(3);
                                    AbstractC38141kx abstractC38141kxA0G3 = c2l62.A0G(strA002);
                                    c30i.A03(strA002, abstractC38141kxA0G3 != null ? Boolean.valueOf(abstractC38141kxA0G3.A0S()) : null);
                                    c30i.A09("tracking", map6);
                                    AbstractC38141kx abstractC38141kxA0G4 = c2l62.A0G("trace_id");
                                    c30i.A07("trace_id", abstractC38141kxA0G4 != null ? abstractC38141kxA0G4.A0K() : null);
                                    AbstractC38141kx abstractC38141kxA0G5 = c2l62.A0G("graphql_comment_id");
                                    c30i.A07("graphql_comment_id", abstractC38141kxA0G5 != null ? abstractC38141kxA0G5.A0K() : null);
                                    c62112rgA00.A7h(c30i, "last_event_context");
                                }
                                String str21 = (String) c48442Bl5.A02("merchant_id");
                                if (str21 != null) {
                                    c62112rgA00.A6X("merchant_id", AbstractC18180ln.A0h(str21, 10));
                                }
                                Long l3 = (Long) c48442Bl5.A02("chat_device_seq_no");
                                if (l3 != null) {
                                    c62112rgA00.A6X("chat_device_seq_no", l3);
                                }
                                Object objA022 = c48442Bl5.A02("thread_id");
                                if (objA022 != null) {
                                    c62112rgA00.A7f("thread_id", objA022.toString());
                                }
                                String str22 = (String) c48442Bl5.A02(TraceFieldType.TransportType);
                                if (str22 != null) {
                                    c62112rgA00.A7f(TraceFieldType.TransportType, str22);
                                }
                                String strA003 = AbstractC22351AkC.A00(11);
                                Long l4 = (Long) c48442Bl5.A02(strA003);
                                if (l4 != null) {
                                    c62112rgA00.A6X(strA003, l4);
                                }
                                String strA004 = AbstractC76793hO.A00(39);
                                String str23 = (String) c48442Bl5.A02(strA004);
                                if (str23 != null) {
                                    c62112rgA00.A7f(strA004, str23);
                                }
                                String strA005 = AbstractC76793hO.A00(81);
                                String str24 = (String) c48442Bl5.A02(strA005);
                                if (str24 != null) {
                                    c62112rgA00.A7f(strA005, str24);
                                }
                                String str25 = (String) c48442Bl5.A02("profile_session_id");
                                if (str25 != null) {
                                    c62112rgA00.A7f("profile_session_id", str25);
                                }
                                c62112rgA00.A5N("from_ant", boolValueOf);
                                String str26 = (String) c48442Bl5.A02("user_id");
                                if (str26 != null) {
                                    c62112rgA00.A7f("user_id", str26);
                                }
                                String str27 = (String) c48442Bl5.A02("visitation_id");
                                if (str27 != null) {
                                    c62112rgA00.A7f("visitation_id", str27);
                                }
                                String str28 = (String) c48442Bl5.A02("uuid");
                                if (str28 != null) {
                                    c62112rgA00.A7f("uuid", str28);
                                }
                                Long l5 = (Long) c48442Bl5.A02("depth");
                                if (l5 != null) {
                                    c62112rgA00.A6X("depth", l5);
                                }
                                String str29 = (String) c48442Bl5.A02("username");
                                if (str29 != null) {
                                    c62112rgA00.A7f("username", str29);
                                }
                                String str30 = (String) c48442Bl5.A02("manual_logging_reason");
                                if (str30 != null) {
                                    c62112rgA00.A7f("manual_logging_reason", str30);
                                }
                                Boolean bool2 = (Boolean) c48442Bl5.A02("canonical");
                                if (bool2 != null) {
                                    c62112rgA00.A5N("canonical", bool2);
                                }
                                Boolean bool3 = (Boolean) c48442Bl5.A02("is_modal");
                                if (bool3 != null) {
                                    c62112rgA00.A5N("is_modal", bool3);
                                }
                                String str31 = (String) c48442Bl5.A02("thread_key");
                                if (str31 != null) {
                                    c62112rgA00.A7f("thread_key", str31);
                                }
                                Boolean bool4 = (Boolean) c48442Bl5.A02("use_inherited_metadata");
                                if (bool4 != null) {
                                    c62112rgA00.A7f("use_inherited_metadata", String.valueOf(bool4.booleanValue()));
                                }
                                String strA006 = AbstractC22351AkC.A00(179);
                                Object objA023 = c48442Bl5.A02(strA006);
                                if (objA023 != null) {
                                    c62112rgA00.A7f(strA006, objA023.toString());
                                }
                                String str32 = (String) c48442Bl5.A02("feed");
                                if (str32 != null) {
                                    c62112rgA00.A7f("feed", str32);
                                }
                                String str33 = (String) c48442Bl5.A02("view");
                                if (str33 != null) {
                                    c62112rgA00.A7f("view", str33);
                                }
                                String str34 = (String) c48442Bl5.A02("author_id");
                                if (str34 != null) {
                                    c62112rgA00.A6X("author_id", AbstractC18180ln.A0h(str34, 10));
                                }
                                String strA007 = AbstractC50862Ofx.A00(39);
                                String str35 = (String) c48442Bl5.A02(strA007);
                                if (str35 != null) {
                                    c62112rgA00.A6X(strA007, AbstractC18180ln.A0h(str35, 10));
                                }
                                Long l6 = (Long) c48442Bl5.A02("page_index");
                                if (l6 != null) {
                                    c62112rgA00.A6X("page_index", l6);
                                }
                                Long l7 = (Long) c48442Bl5.A02("row_index");
                                if (l7 != null) {
                                    c62112rgA00.A6X("row_index", l7);
                                }
                                String str36 = (String) c48442Bl5.A02("unread");
                                if (str36 != null) {
                                    c62112rgA00.A7f("unread", str36);
                                }
                                String str37 = (String) c48442Bl5.A02("launch_source");
                                if (str37 != null) {
                                    c62112rgA00.A7f("launch_source", str37);
                                }
                                String str38 = (String) c48442Bl5.A02("bookmark_id");
                                if (str38 != null) {
                                    c62112rgA00.A7f("bookmark_id", str38);
                                }
                                String strA008 = AbstractC22351AkC.A00(77);
                                String str39 = (String) c48442Bl5.A02(strA008);
                                if (str39 != null) {
                                    c62112rgA00.A7f(strA008, str39);
                                }
                                if (((Integer) c48442Bl5.A02("relationship_type")) != null) {
                                    c62112rgA00.A6X("relationship_type", Long.valueOf(r0.intValue()));
                                }
                                String strA009 = AbstractC93724aA.A00(14);
                                String str40 = (String) c48442Bl5.A02(strA009);
                                if (str40 != null) {
                                    c62112rgA00.A7f(strA009, str40);
                                }
                                String str41 = (String) c48442Bl5.A02(Property.SYMBOL_Z_ORDER_SOURCE);
                                if (str41 != null) {
                                    c62112rgA00.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str41);
                                }
                                String str42 = (String) c48442Bl5.A02("uri_source");
                                if (str42 != null) {
                                    c62112rgA00.A7f("uri_source", str42);
                                }
                                String str43 = (String) c48442Bl5.A02("content_id");
                                if (str43 != null) {
                                    c62112rgA00.A6X("content_id", AbstractC18180ln.A0h(str43, 10));
                                }
                                if (((Integer) c48442Bl5.A02("jewel_count")) != null) {
                                    c62112rgA00.A6X("jewel_count", Long.valueOf(r0.intValue()));
                                }
                                String str44 = (String) c48442Bl5.A02("story_id");
                                if (str44 != null) {
                                    c62112rgA00.A7f("story_id", str44);
                                }
                                Long l8 = (Long) c48442Bl5.A02("num_comments");
                                if (l8 != null) {
                                    c62112rgA00.A6X("num_comments", l8);
                                }
                                String str45 = (String) c48442Bl5.A02("trigger");
                                if (str45 != null) {
                                    c62112rgA00.A7f("trigger", str45);
                                }
                                String str46 = (String) c48442Bl5.A02("action");
                                if (str46 != null) {
                                    c62112rgA00.A7f("action", str46);
                                }
                                String str47 = (String) c48442Bl5.A02("source_tab");
                                if (str47 != null) {
                                    c62112rgA00.A7f("source_tab", str47);
                                }
                                String str48 = (String) c48442Bl5.A02("search_session_id");
                                if (str48 != null) {
                                    c62112rgA00.A7f("search_session_id", str48);
                                }
                                String str49 = (String) c48442Bl5.A02("tab_session_id");
                                if (str49 != null) {
                                    c62112rgA00.A7f("tab_session_id", str49);
                                }
                                String str50 = (String) c48442Bl5.A02("position");
                                if (str50 != null) {
                                    c62112rgA00.A7f("position", str50);
                                }
                                String str51 = (String) c48442Bl5.A02("is_video");
                                if (str51 != null) {
                                    c62112rgA00.A7f("is_video", str51);
                                }
                                String str52 = (String) c48442Bl5.A02("notification_logging_data");
                                if (str52 != null) {
                                    c62112rgA00.A7f("notification_logging_data", str52);
                                }
                                String strA0010 = AbstractC44809L6o.A00(383);
                                Object objA024 = c48442Bl5.A02(strA0010);
                                if (objA024 != null) {
                                    c62112rgA00.A6X(strA0010, C70423Kx.A00(objA024));
                                }
                                String str53 = (String) c48442Bl5.A02("marketplace_id");
                                if (str53 != null) {
                                    c62112rgA00.A7f("marketplace_id", str53);
                                }
                                String str54 = (String) c48442Bl5.A02("marketplace_target_id");
                                if (str54 != null) {
                                    c62112rgA00.A7f("marketplace_target_id", str54);
                                }
                                String str55 = (String) c48442Bl5.A02("query");
                                if (str55 != null) {
                                    c62112rgA00.A7f("query", str55);
                                }
                                String str56 = (String) c48442Bl5.A02("search_ts_token");
                                if (str56 != null) {
                                    c62112rgA00.A7f("search_ts_token", str56);
                                }
                                Object objA025 = c48442Bl5.A02("group_id");
                                if (objA025 != null) {
                                    c62112rgA00.A7f("group_id", objA025.toString());
                                }
                                String str57 = (String) c48442Bl5.A02("objectID");
                                if (str57 != null) {
                                    c62112rgA00.A7f("objectID", str57);
                                }
                                String str58 = (String) c48442Bl5.A02("objectType");
                                if (str58 != null) {
                                    c62112rgA00.A7f("objectType", str58);
                                }
                                String str59 = (String) c48442Bl5.A02("chaining_session_id");
                                if (str59 != null) {
                                    c62112rgA00.A7f("chaining_session_id", str59);
                                }
                                Long l9 = (Long) c48442Bl5.A02("badge_count");
                                if (l9 != null) {
                                    c62112rgA00.A6X("badge_count", l9);
                                }
                                Long l10 = (Long) c48442Bl5.A02("contact_id");
                                if (l10 != null) {
                                    c62112rgA00.A6X("contact_id", l10);
                                }
                                Boolean bool5 = (Boolean) c48442Bl5.A02("app_in_background");
                                if (bool5 != null) {
                                    c62112rgA00.A5N("app_in_background", bool5);
                                }
                                String strA0011 = AbstractC76793hO.A00(26);
                                String str60 = (String) c48442Bl5.A02(strA0011);
                                if (str60 != null) {
                                    c62112rgA00.A7f(strA0011, str60);
                                }
                                String strA0012 = AbstractC36434HSp.A00(43);
                                String str61 = (String) c48442Bl5.A02(strA0012);
                                if (str61 != null) {
                                    c62112rgA00.A7f(strA0012, str61);
                                }
                                String str62 = (String) c48442Bl5.A02("marketplace_product_id");
                                if (str62 != null) {
                                    c62112rgA00.A7f("marketplace_product_id", str62);
                                }
                                String str63 = (String) c48442Bl5.A02("selected_type");
                                if (str63 != null) {
                                    c62112rgA00.A7f("selected_type", str63);
                                }
                                Object objA026 = c48442Bl5.A02("entry_point");
                                if (objA026 != null) {
                                    c62112rgA00.A6X("entry_point", C70423Kx.A00(objA026));
                                }
                                String str64 = (String) c48442Bl5.A02("graphql_comment_id");
                                if (str64 != null) {
                                    c62112rgA00.A7f("graphql_comment_id", str64);
                                }
                                String str65 = (String) c48442Bl5.A02("referrer");
                                if (str65 != null) {
                                    c62112rgA00.A7f("referrer", str65);
                                }
                                String str66 = (String) c48442Bl5.A02("search_product_source");
                                if (str66 != null) {
                                    c62112rgA00.A7f("search_product_source", str66);
                                }
                                String str67 = (String) c48442Bl5.A02("row_type");
                                if (str67 != null) {
                                    c62112rgA00.A7f("row_type", str67);
                                }
                                String strA0013 = AbstractC93724aA.A00(7);
                                String str68 = (String) c48442Bl5.A02(strA0013);
                                if (str68 != null) {
                                    c62112rgA00.A7f(strA0013, str68);
                                }
                                String strA0014 = AbstractC165597oP.A00(22);
                                String str69 = (String) c48442Bl5.A02(strA0014);
                                if (str69 != null) {
                                    c62112rgA00.A7f(strA0014, str69);
                                }
                                String str70 = (String) c48442Bl5.A02("local_call_id");
                                if (str70 != null) {
                                    c62112rgA00.A7f("local_call_id", str70);
                                }
                                Boolean bool6 = (Boolean) c48442Bl5.A02("spinners_visible");
                                if (bool6 != null) {
                                    c62112rgA00.A5N("spinners_visible", bool6);
                                }
                                String strA0015 = AbstractC50862Ofx.A00(4);
                                String str71 = (String) c48442Bl5.A02(strA0015);
                                if (str71 != null) {
                                    c62112rgA00.A7f(strA0015, str71);
                                }
                                String strA0016 = AbstractC93724aA.A00(439);
                                String str72 = (String) c48442Bl5.A02(strA0016);
                                if (str72 != null) {
                                    c62112rgA00.A7f(strA0016, str72);
                                }
                                Long l11 = (Long) c48442Bl5.A02("thread_fbid");
                                if (l11 != null) {
                                    c62112rgA00.A6X("thread_fbid", l11);
                                }
                                String str73 = (String) c48442Bl5.A02("viewee_id");
                                if (str73 != null) {
                                    c62112rgA00.A6X("viewee_id", AbstractC18180ln.A0h(str73, 10));
                                }
                                String str74 = (String) c48442Bl5.A02("associated_entity_id");
                                if (str74 != null) {
                                    c62112rgA00.A6X("associated_entity_id", AbstractC18180ln.A0h(str74, 10));
                                }
                                String str75 = (String) c48442Bl5.A02("contextual_profile_render_location");
                                if (str75 != null) {
                                    c62112rgA00.A7f("contextual_profile_render_location", str75);
                                }
                                PhJ phJ = (PhJ) c48442Bl5.A02("composer_initial_target_type");
                                if (phJ != null) {
                                    c62112rgA00.A7f("composer_initial_target_type", phJ.toString());
                                }
                                Object objA027 = c48442Bl5.A02("source_group_id");
                                if (objA027 != null) {
                                    c62112rgA00.A6X("source_group_id", C70423Kx.A00(objA027));
                                }
                                String str76 = (String) c48442Bl5.A02("thread_transport_type");
                                if (str76 != null) {
                                    c62112rgA00.A7f("thread_transport_type", str76);
                                }
                                String strA0017 = AbstractC93724aA.A00(1489);
                                String str77 = (String) c48442Bl5.A02(strA0017);
                                if (str77 != null) {
                                    c62112rgA00.A7f(strA0017, str77);
                                }
                                String str78 = (String) c48442Bl5.A02("referrer_method");
                                if (str78 != null) {
                                    c62112rgA00.A7f("referrer_method", str78);
                                }
                                String str79 = (String) c48442Bl5.A02("tab_change_action");
                                if (str79 != null) {
                                    c62112rgA00.A7f("tab_change_action", str79);
                                }
                                Long l12 = (Long) c48442Bl5.A02("tab_dest_position");
                                if (l12 != null) {
                                    c62112rgA00.A6X("tab_dest_position", l12);
                                }
                                Long l13 = (Long) c48442Bl5.A02("tab_src_position");
                                if (l13 != null) {
                                    c62112rgA00.A6X("tab_src_position", l13);
                                }
                                Long l14 = (Long) c48442Bl5.A02("page_id");
                                if (l14 != null) {
                                    c62112rgA00.A6X("page_id", l14);
                                }
                                String str80 = (String) c48442Bl5.A02("adID");
                                if (str80 != null) {
                                    c62112rgA00.A7f("adID", str80);
                                }
                                String str81 = (String) c48442Bl5.A02("entryPoint");
                                if (str81 != null) {
                                    c62112rgA00.A6X("entry_point", AbstractC18180ln.A0h(str81, 10));
                                }
                                String str82 = (String) c48442Bl5.A02("pnid");
                                if (str82 != null) {
                                    c62112rgA00.A7f("pnid", str82);
                                }
                                String strA0018 = AbstractC44809L6o.A00(46);
                                String str83 = (String) c48442Bl5.A02(strA0018);
                                if (str83 != null) {
                                    c62112rgA00.A7f(strA0018, str83);
                                }
                                String str84 = (String) c48442Bl5.A02("sub_surface_session_id");
                                if (str84 != null) {
                                    c62112rgA00.A7f("sub_surface_session_id", str84);
                                }
                                String str85 = (String) c48442Bl5.A02("app_id");
                                if (str85 != null) {
                                    c62112rgA00.A7f("app_id", str85);
                                }
                                String str86 = (String) c48442Bl5.A02("bmid");
                                if (str86 != null) {
                                    c62112rgA00.A7f("bmid", str86);
                                }
                                Long l15 = (Long) c48442Bl5.A02("account_id");
                                if (l15 != null) {
                                    c62112rgA00.A6X("account_id", l15);
                                }
                                String str87 = (String) c48442Bl5.A02("mobile_page");
                                if (str87 != null) {
                                    c62112rgA00.A7f("mobile_page", str87);
                                }
                                String str88 = (String) c48442Bl5.A02("keyword");
                                if (str88 != null) {
                                    c62112rgA00.A7f("keyword", str88);
                                }
                                Long l16 = (Long) c48442Bl5.A02("story_position");
                                if (l16 != null) {
                                    c62112rgA00.A6X("story_position", l16);
                                }
                                Long l17 = (Long) c48442Bl5.A02("postId");
                                if (l17 != null) {
                                    c62112rgA00.A6X("postId", l17);
                                }
                                String strA0019 = AbstractC50862Ofx.A00(239);
                                String str89 = (String) c48442Bl5.A02(strA0019);
                                if (str89 != null) {
                                    c62112rgA00.A7f(strA0019, str89);
                                }
                                String str90 = (String) c48442Bl5.A02("creation_session_id");
                                if (str90 != null) {
                                    c62112rgA00.A7f("creation_session_id", str90);
                                }
                                String str91 = (String) c48442Bl5.A02("ranked_comments");
                                if (str91 != null) {
                                    c62112rgA00.A7f("ranked_comments", str91);
                                }
                                String str92 = (String) c48442Bl5.A02("event_id");
                                if (str92 != null) {
                                    c62112rgA00.A6X("event_id", AbstractC18180ln.A0h(str92, 10));
                                }
                                String str93 = (String) c48442Bl5.A02("session_id");
                                if (str93 != null) {
                                    c62112rgA00.A7f("session_id", str93);
                                }
                                String str94 = (String) c48442Bl5.A02("notification_medium");
                                if (str94 != null) {
                                    c62112rgA00.A7f("notification_medium", str94);
                                }
                                Long l18 = (Long) c48442Bl5.A02("hashtag_id");
                                if (l18 != null) {
                                    c62112rgA00.A6X("hashtag_id", l18);
                                }
                                Long l19 = (Long) c48442Bl5.A02("game_id");
                                if (l19 != null) {
                                    c62112rgA00.A6X("game_id", l19);
                                }
                                String str95 = (String) c48442Bl5.A02("style");
                                if (str95 != null) {
                                    c62112rgA00.A7f("style", str95);
                                }
                                Object objA028 = c48442Bl5.A02("composer_configuration");
                                if (objA028 != null) {
                                    c62112rgA00.A7f("composer_configuration", objA028.toString());
                                }
                                String str96 = (String) c48442Bl5.A02("flow");
                                if (str96 != null) {
                                    c62112rgA00.A7f("flow", str96);
                                }
                                String str97 = (String) c48442Bl5.A02("final_destination");
                                if (str97 != null) {
                                    c62112rgA00.A7f("final_destination", str97);
                                }
                                String str98 = (String) c48442Bl5.A02("mc_browser_choice");
                                if (str98 != null) {
                                    c62112rgA00.A7f("mc_browser_choice", str98);
                                }
                                Long l20 = (Long) c48442Bl5.A02("group_fbid");
                                if (l20 != null) {
                                    c62112rgA00.A6X("group_fbid", l20);
                                }
                                String str99 = (String) c48442Bl5.A02("vs_id");
                                if (str99 != null) {
                                    c62112rgA00.A7f("vs_id", str99);
                                }
                                String str100 = (String) c48442Bl5.A02("algorithm");
                                if (str100 != null) {
                                    c62112rgA00.A7f("algorithm", str100);
                                }
                                String str101 = (String) c48442Bl5.A02("m_pk");
                                if (str101 != null) {
                                    c62112rgA00.A7f("m_pk", str101);
                                }
                                String strA0020 = AnonymousClass000.A00(249);
                                String str102 = (String) c48442Bl5.A02(strA0020);
                                if (str102 != null) {
                                    c62112rgA00.A7f(strA0020, str102);
                                }
                                String str103 = (String) c48442Bl5.A02(TraceFieldType.VideoId);
                                if (str103 != null) {
                                    c62112rgA00.A6X(TraceFieldType.VideoId, AbstractC18180ln.A0h(str103, 10));
                                }
                                String str104 = (String) c48442Bl5.A02("application_state");
                                if (str104 != null) {
                                    c62112rgA00.A7f("application_state", str104);
                                }
                                Long l21 = (Long) c48442Bl5.A02("m_t");
                                if (l21 != null) {
                                    c62112rgA00.A6X("m_t", l21);
                                }
                                String str105 = (String) c48442Bl5.A02("button");
                                if (str105 != null) {
                                    c62112rgA00.A7f("button", str105);
                                }
                                String str106 = (String) c48442Bl5.A02("navigation");
                                if (str106 != null) {
                                    c62112rgA00.A7f("navigation", str106);
                                }
                                String strA0021 = AbstractC93724aA.A00(1625);
                                String str107 = (String) c48442Bl5.A02(strA0021);
                                if (str107 != null) {
                                    c62112rgA00.A7f(strA0021, str107);
                                }
                                String str108 = (String) c48442Bl5.A02("page_type");
                                if (str108 != null) {
                                    c62112rgA00.A7f("page_type", str108);
                                }
                                String str109 = (String) c48442Bl5.A02("story_fbid");
                                if (str109 != null) {
                                    c62112rgA00.A6X("story_fbid", AbstractC18180ln.A0h(str109, 10));
                                }
                                String str110 = (String) c48442Bl5.A02("prior_module");
                                if (str110 != null) {
                                    c62112rgA00.A7f("prior_module", str110);
                                }
                                String str111 = (String) c48442Bl5.A02("prior_submodule");
                                if (str111 != null) {
                                    c62112rgA00.A7f("prior_submodule", str111);
                                }
                                String strA0022 = AbstractC76793hO.A00(683);
                                String str112 = (String) c48442Bl5.A02(strA0022);
                                if (str112 != null) {
                                    c62112rgA00.A7f(strA0022, str112);
                                }
                                Long l22 = (Long) c48442Bl5.A02("activity_stack_size");
                                if (l22 != null) {
                                    c62112rgA00.A6X("activity_stack_size", l22);
                                }
                                String str113 = (String) c48442Bl5.A02("process");
                                if (str113 != null) {
                                    c62112rgA00.A7f("process", str113);
                                }
                                String str114 = (String) c48442Bl5.A02("tap_point");
                                if (str114 != null) {
                                    c62112rgA00.A7f("tap_point", str114);
                                }
                                String strA0023 = AbstractC44809L6o.A00(12);
                                String str115 = (String) c48442Bl5.A02(strA0023);
                                if (str115 != null) {
                                    c62112rgA00.A7f(strA0023, str115);
                                }
                                String str116 = (String) c48442Bl5.A02("page_tab");
                                if (str116 != null) {
                                    c62112rgA00.A7f("page_tab", str116);
                                }
                                String str117 = (String) c48442Bl5.A02("first_entry_point");
                                if (str117 != null) {
                                    c62112rgA00.A7f("first_entry_point", str117);
                                }
                                String str118 = (String) c48442Bl5.A02("channel_id");
                                if (str118 != null) {
                                    c62112rgA00.A7f("channel_id", str118);
                                }
                                Long l23 = (Long) c48442Bl5.A02("dest_fragment_hash");
                                if (l23 != null) {
                                    c62112rgA00.A6X("dest_fragment_hash", l23);
                                }
                                String strA0024 = AbstractC36434HSp.A00(113);
                                String str119 = (String) c48442Bl5.A02(strA0024);
                                if (str119 != null) {
                                    c62112rgA00.A7f(strA0024, str119);
                                }
                                Long l24 = (Long) c48442Bl5.A02("is_preview");
                                if (l24 != null) {
                                    c62112rgA00.A6X("is_preview", l24);
                                }
                                Long l25 = (Long) c48442Bl5.A02("app_uid");
                                if (l25 != null) {
                                    c62112rgA00.A6X("app_uid", l25);
                                }
                                Long l26 = (Long) c48442Bl5.A02("feed_position");
                                if (l26 != null) {
                                    c62112rgA00.A6X("feed_position", l26);
                                }
                                String strA0025 = AbstractC76793hO.A00(223);
                                String str120 = (String) c48442Bl5.A02(strA0025);
                                if (str120 != null) {
                                    c62112rgA00.A7f(strA0025, str120);
                                }
                                Boolean bool7 = (Boolean) c48442Bl5.A02("disable_swipe_to_dismiss");
                                if (bool7 != null) {
                                    c62112rgA00.A5N("disable_swipe_to_dismiss", bool7);
                                }
                                String strA0026 = AbstractC44809L6o.A00(138);
                                String str121 = (String) c48442Bl5.A02(strA0026);
                                if (str121 != null) {
                                    c62112rgA00.A7f(strA0026, str121);
                                }
                                Boolean bool8 = (Boolean) c48442Bl5.A02("is_ad");
                                if (bool8 != null) {
                                    c62112rgA00.A5N("is_ad", bool8);
                                }
                                String str122 = (String) c48442Bl5.A02("thread_session_id");
                                if (str122 != null) {
                                    c62112rgA00.A7f("thread_session_id", str122);
                                }
                                String str123 = (String) c48442Bl5.A02("ad_id");
                                if (str123 != null) {
                                    c62112rgA00.A7f("ad_id", str123);
                                }
                                Long l27 = (Long) c48442Bl5.A02("timestamp");
                                if (l27 != null) {
                                    c62112rgA00.A6X("timestamp", l27);
                                }
                                String strA0027 = AbstractC76793hO.A00(141);
                                Long l28 = (Long) c48442Bl5.A02(strA0027);
                                if (l28 != null) {
                                    c62112rgA00.A6X(strA0027, l28);
                                }
                                String str124 = (String) c48442Bl5.A02("device_serial");
                                if (str124 != null) {
                                    c62112rgA00.A7f("device_serial", str124);
                                }
                                String str125 = (String) c48442Bl5.A02("composer_extension");
                                if (str125 != null) {
                                    c62112rgA00.A7f("composer_extension", str125);
                                }
                                String strA0028 = AbstractC76793hO.A00(232);
                                Long l29 = (Long) c48442Bl5.A02(strA0028);
                                if (l29 != null) {
                                    c62112rgA00.A6X(strA0028, l29);
                                }
                                String str126 = (String) c48442Bl5.A02("ecp_product_type");
                                if (str126 != null) {
                                    c62112rgA00.A7f("ecp_product_type", str126);
                                }
                                String str127 = (String) c48442Bl5.A02("ndid");
                                if (str127 != null) {
                                    c62112rgA00.A7f("ndid", str127);
                                }
                                String str128 = (String) c48442Bl5.A02("ad_tracking_token");
                                if (str128 != null) {
                                    c62112rgA00.A7f("ad_tracking_token", str128);
                                }
                                String str129 = (String) c48442Bl5.A02("is_ads_traffic");
                                if (str129 != null) {
                                    c62112rgA00.A7f("is_ads_traffic", str129);
                                }
                                String str130 = (String) c48442Bl5.A02("conference_name");
                                if (str130 != null) {
                                    c62112rgA00.A7f("conference_name", str130);
                                }
                                String strA0029 = AbstractC93724aA.A00(443);
                                Long l30 = (Long) c48442Bl5.A02(strA0029);
                                if (l30 != null) {
                                    c62112rgA00.A6X(strA0029, l30);
                                }
                                Boolean bool9 = (Boolean) c48442Bl5.A02("is_internal_build");
                                if (bool9 != null) {
                                    c62112rgA00.A5N("is_internal_build", bool9);
                                }
                                String strA0030 = AnonymousClass000.A00(29);
                                String str131 = (String) c48442Bl5.A02(strA0030);
                                if (str131 != null) {
                                    c62112rgA00.A7f(strA0030, str131);
                                }
                                Long l31 = (Long) c48442Bl5.A02("server_thread_key");
                                if (l31 != null) {
                                    c62112rgA00.A6X("server_thread_key", l31);
                                }
                                Boolean bool10 = (Boolean) c48442Bl5.A02("realtime");
                                if (bool10 != null) {
                                    c62112rgA00.A5N("realtime", bool10);
                                }
                                Long l32 = (Long) c48442Bl5.A02("fbid");
                                if (l32 != null) {
                                    c62112rgA00.A6X("fbid", l32);
                                }
                                String str132 = (String) c48442Bl5.A02("bucket_id");
                                if (str132 != null) {
                                    c62112rgA00.A7f("bucket_id", str132);
                                }
                                Long l33 = (Long) c48442Bl5.A02("index");
                                if (l33 != null) {
                                    c62112rgA00.A6X("index", l33);
                                }
                                String strA0031 = AbstractC44809L6o.A00(66);
                                C77173i9 c77173i92 = (C77173i9) c48442Bl5.A02(strA0031);
                                if (c77173i92 != null) {
                                    Iterator it3 = c77173i92.iterator();
                                    C24750yX.A0C(it3);
                                    c62112rgA00.A7u(strA0031, C09O.A03(C09O.A0A(C74963cG.A00, C0K9.A0C(it3))));
                                }
                                Long l34 = (Long) c48442Bl5.A02("sampling_rate");
                                if (l34 != null) {
                                    c62112rgA00.A6X("sampling_rate", l34);
                                }
                                String strA0032 = ECE.A00(704);
                                String str133 = (String) c48442Bl5.A02(strA0032);
                                if (str133 != null) {
                                    c62112rgA00.A7f(strA0032, str133);
                                }
                                String str134 = (String) c48442Bl5.A02("subtype");
                                if (str134 != null) {
                                    c62112rgA00.A7f("subtype", str134);
                                }
                                String strA0033 = AnonymousClass000.A00(32);
                                Long l35 = (Long) c48442Bl5.A02(strA0033);
                                if (l35 != null) {
                                    c62112rgA00.A6X(strA0033, l35);
                                }
                                Long l36 = (Long) c48442Bl5.A02("thread_timestamp");
                                if (l36 != null) {
                                    c62112rgA00.A6X("thread_timestamp", l36);
                                }
                                Long l37 = (Long) c48442Bl5.A02("thread_unread");
                                if (l37 != null) {
                                    c62112rgA00.A6X("thread_unread", l37);
                                }
                                String strA0034 = AbstractC165597oP.A00(756);
                                String str135 = (String) c48442Bl5.A02(strA0034);
                                if (str135 != null) {
                                    c62112rgA00.A7f(strA0034, str135);
                                }
                                String str136 = (String) c48442Bl5.A02(UserFlowLoggerImpl.SOURCE_ANNOTATION);
                                if (str136 != null) {
                                    c62112rgA00.A7f(UserFlowLoggerImpl.SOURCE_ANNOTATION, str136);
                                }
                                String strA0035 = ECE.A00(219);
                                String str137 = (String) c48442Bl5.A02(strA0035);
                                if (str137 != null) {
                                    c62112rgA00.A7f(strA0035, str137);
                                }
                                String str138 = (String) c48442Bl5.A02("destination_url");
                                if (str138 != null) {
                                    c62112rgA00.A7f("destination_url", str138);
                                }
                                Long l38 = (Long) c48442Bl5.A02("discount_id");
                                if (l38 != null) {
                                    c62112rgA00.A6X("discount_id", l38);
                                }
                                Long l39 = (Long) c48442Bl5.A02("ecp_receiver_id");
                                if (l39 != null) {
                                    c62112rgA00.A6X("ecp_receiver_id", l39);
                                }
                                String str139 = (String) c48442Bl5.A02("hub_session_id");
                                if (str139 != null) {
                                    c62112rgA00.A7f("hub_session_id", str139);
                                }
                                String str140 = (String) c48442Bl5.A02("logging_id");
                                if (str140 != null) {
                                    c62112rgA00.A7f("logging_id", str140);
                                }
                                String str141 = (String) c48442Bl5.A02("obj_type");
                                if (str141 != null) {
                                    c62112rgA00.A7f("obj_type", str141);
                                }
                                String str142 = (String) c48442Bl5.A02("service_name");
                                if (str142 != null) {
                                    c62112rgA00.A7f("service_name", str142);
                                }
                                String str143 = (String) c48442Bl5.A02("target_id");
                                if (str143 != null) {
                                    c62112rgA00.A7f("target_id", str143);
                                }
                                String strA0036 = AbstractC93724aA.A00(51);
                                String str144 = (String) c48442Bl5.A02(strA0036);
                                if (str144 != null) {
                                    c62112rgA00.A7f(strA0036, str144);
                                }
                                String strA0037 = AbstractC93724aA.A00(979);
                                String str145 = (String) c48442Bl5.A02(strA0037);
                                if (str145 != null) {
                                    c62112rgA00.A7f(strA0037, str145);
                                }
                                String str146 = (String) c48442Bl5.A02("entity_page_type");
                                if (str146 != null) {
                                    c62112rgA00.A7f("entity_page_type", str146);
                                }
                                String str147 = (String) c48442Bl5.A02("entrypoint");
                                if (str147 != null) {
                                    c62112rgA00.A7f("entrypoint", str147);
                                }
                                String str148 = (String) c48442Bl5.A02("instance_id");
                                if (str148 != null) {
                                    c62112rgA00.A7f("instance_id", str148);
                                }
                                String str149 = (String) c48442Bl5.A02("is_friend");
                                if (str149 != null) {
                                    c62112rgA00.A7f("is_friend", str149);
                                }
                                String str150 = (String) c48442Bl5.A02("ld");
                                if (str150 != null) {
                                    c62112rgA00.A7f("ld", str150);
                                }
                                String str151 = (String) c48442Bl5.A02("link_type");
                                if (str151 != null) {
                                    c62112rgA00.A7f("link_type", str151);
                                }
                                String str152 = (String) c48442Bl5.A02("ref_type");
                                if (str152 != null) {
                                    c62112rgA00.A7f("ref_type", str152);
                                }
                                String str153 = (String) c48442Bl5.A02("results_vertical");
                                if (str153 != null) {
                                    c62112rgA00.A7f("results_vertical", str153);
                                }
                                Long l40 = (Long) c48442Bl5.A02("search_result_object_id");
                                if (l40 != null) {
                                    c62112rgA00.A6X("search_result_object_id", l40);
                                }
                                String str154 = (String) c48442Bl5.A02("sub_surface");
                                if (str154 != null) {
                                    c62112rgA00.A7f("sub_surface", str154);
                                }
                                String str155 = (String) c48442Bl5.A02("surface");
                                if (str155 != null) {
                                    c62112rgA00.A7f("surface", str155);
                                }
                                String str156 = (String) c48442Bl5.A02("tab");
                                if (str156 != null) {
                                    c62112rgA00.A7f("tab", str156);
                                }
                                String strA0038 = AbstractC36434HSp.A00(58);
                                String str157 = (String) c48442Bl5.A02(strA0038);
                                if (str157 != null) {
                                    c62112rgA00.A7f(strA0038, str157);
                                }
                                String strA0039 = AbstractC44809L6o.A00(110);
                                String str158 = (String) c48442Bl5.A02(strA0039);
                                if (str158 != null) {
                                    c62112rgA00.A7f(strA0039, str158);
                                }
                                String strA0040 = AnonymousClass000.A00(68);
                                String str159 = (String) c48442Bl5.A02(strA0040);
                                if (str159 != null) {
                                    c62112rgA00.A7f(strA0040, str159);
                                }
                                Boolean bool11 = (Boolean) c48442Bl5.A02("null_batch_event");
                                if (bool11 != null) {
                                    c62112rgA00.A5N("null_batch_event", bool11);
                                }
                                Long l41 = (Long) c48442Bl5.A02("people_count");
                                if (l41 != null) {
                                    c62112rgA00.A6X("people_count", l41);
                                }
                                Long l42 = (Long) c48442Bl5.A02("recipient_user_id");
                                if (l42 != null) {
                                    c62112rgA00.A6X("recipient_user_id", l42);
                                }
                                Long l43 = (Long) c48442Bl5.A02("scroll");
                                if (l43 != null) {
                                    c62112rgA00.A6X("scroll", l43);
                                }
                                String strA0041 = AbstractC44809L6o.A00(291);
                                String str160 = (String) c48442Bl5.A02(strA0041);
                                if (str160 != null) {
                                    c62112rgA00.A7f(strA0041, str160);
                                }
                                String strA0042 = AbstractC44809L6o.A00(292);
                                Long l44 = (Long) c48442Bl5.A02(strA0042);
                                if (l44 != null) {
                                    c62112rgA00.A6X(strA0042, l44);
                                }
                                String strA0043 = AbstractC44809L6o.A00(38);
                                Object objA029 = c48442Bl5.A02(strA0043);
                                if (objA029 != null) {
                                    c62112rgA00.A6X(strA0043, C70423Kx.A00(objA029));
                                }
                                String str161 = (String) c48442Bl5.A02("__infra__enable_disk_cache");
                                if (str161 != null) {
                                    c62112rgA00.A7f("__infra__enable_disk_cache", str161);
                                }
                                String strA0044 = AbstractC44809L6o.A00(293);
                                String str162 = (String) c48442Bl5.A02(strA0044);
                                if (str162 != null) {
                                    c62112rgA00.A7f(strA0044, str162);
                                }
                                String str163 = (String) c48442Bl5.A02("__infra__ttrc_instance_id");
                                if (str163 != null) {
                                    c62112rgA00.A6X("__infra__ttrc_instance_id", AbstractC18180ln.A0h(str163, 10));
                                }
                                String strA0045 = AbstractC44809L6o.A00(294);
                                Object objA0210 = c48442Bl5.A02(strA0045);
                                if (objA0210 != null) {
                                    c62112rgA00.A6X(strA0045, C70423Kx.A00(objA0210));
                                }
                                Long l45 = (Long) c48442Bl5.A02("__infra__ttrc_timestamp");
                                if (l45 != null) {
                                    c62112rgA00.A6X("__infra__ttrc_timestamp", l45);
                                }
                                String str164 = (String) c48442Bl5.A02("ads_navigation_url");
                                if (str164 != null) {
                                    c62112rgA00.A7f("ads_navigation_url", str164);
                                }
                                String str165 = (String) c48442Bl5.A02("article_chaining_ID");
                                if (str165 != null) {
                                    c62112rgA00.A7f("article_chaining_ID", str165);
                                }
                                Long l46 = (Long) c48442Bl5.A02("article_depth_level");
                                if (l46 != null) {
                                    c62112rgA00.A6X("article_depth_level", l46);
                                }
                                Boolean bool12 = (Boolean) c48442Bl5.A02("article_was_prefetched");
                                if (bool12 != null) {
                                    c62112rgA00.A5N("article_was_prefetched", bool12);
                                }
                                Boolean bool13 = (Boolean) c48442Bl5.A02("article_was_preloaded");
                                if (bool13 != null) {
                                    c62112rgA00.A5N("article_was_preloaded", bool13);
                                }
                                String strA0046 = AbstractC93724aA.A00(132);
                                String str166 = (String) c48442Bl5.A02(strA0046);
                                if (str166 != null) {
                                    c62112rgA00.A7f(strA0046, str166);
                                }
                                String strA0047 = AbstractC93724aA.A00(354);
                                String str167 = (String) c48442Bl5.A02(strA0047);
                                if (str167 != null) {
                                    c62112rgA00.A7f(strA0047, str167);
                                }
                                String str168 = (String) c48442Bl5.A02("has_image");
                                if (str168 != null) {
                                    c62112rgA00.A7f("has_image", str168);
                                }
                                Long l47 = (Long) c48442Bl5.A02("instant_article_id");
                                if (l47 != null) {
                                    c62112rgA00.A6X("instant_article_id", l47);
                                }
                                String str169 = (String) c48442Bl5.A02("instant_articles_session_id");
                                if (str169 != null) {
                                    c62112rgA00.A7f("instant_articles_session_id", str169);
                                }
                                String str170 = (String) c48442Bl5.A02("module");
                                if (str170 != null) {
                                    c62112rgA00.A7f("module", str170);
                                }
                                String str171 = (String) c48442Bl5.A02("name");
                                if (str171 != null) {
                                    c62112rgA00.A7f("name", str171);
                                }
                                Boolean bool14 = (Boolean) c48442Bl5.A02("occurred_before_explicit_user_interaction");
                                if (bool14 != null) {
                                    c62112rgA00.A5N("occurred_before_explicit_user_interaction", bool14);
                                }
                                String str172 = (String) c48442Bl5.A02("open_action");
                                if (str172 != null) {
                                    c62112rgA00.A7f("open_action", str172);
                                }
                                String strA0048 = ECE.A00(20);
                                String str173 = (String) c48442Bl5.A02(strA0048);
                                if (str173 != null) {
                                    c62112rgA00.A7f(strA0048, str173);
                                }
                                String strA0049 = AbstractC22351AkC.A00(87);
                                String str174 = (String) c48442Bl5.A02(strA0049);
                                if (str174 != null) {
                                    c62112rgA00.A7f(strA0049, str174);
                                }
                                String str175 = (String) c48442Bl5.A02("app_state");
                                if (str175 != null) {
                                    c62112rgA00.A7f("app_state", str175);
                                }
                                String str176 = (String) c48442Bl5.A02("app_version");
                                if (str176 != null) {
                                    c62112rgA00.A7f("app_version", str176);
                                }
                                Long l48 = (Long) c48442Bl5.A02("build_num");
                                if (l48 != null) {
                                    c62112rgA00.A6X("build_num", l48);
                                }
                                String str177 = (String) c48442Bl5.A02("device_fingerprint");
                                if (str177 != null) {
                                    c62112rgA00.A7f("device_fingerprint", str177);
                                }
                                String str178 = (String) c48442Bl5.A02("eligibility_hash");
                                if (str178 != null) {
                                    c62112rgA00.A7f("eligibility_hash", str178);
                                }
                                Boolean bool15 = (Boolean) c48442Bl5.A02("is_open_application");
                                if (bool15 != null) {
                                    c62112rgA00.A5N("is_open_application", bool15);
                                }
                                String str179 = (String) c48442Bl5.A02("obj_id");
                                if (str179 != null) {
                                    c62112rgA00.A7f("obj_id", str179);
                                }
                                String str180 = (String) c48442Bl5.A02("product_alias");
                                if (str180 != null) {
                                    c62112rgA00.A7f("product_alias", str180);
                                }
                                String strA0050 = AbstractC44809L6o.A00(69);
                                String str181 = (String) c48442Bl5.A02(strA0050);
                                if (str181 != null) {
                                    c62112rgA00.A7f(strA0050, str181);
                                }
                                String strA0051 = AbstractC76793hO.A00(18);
                                String str182 = (String) c48442Bl5.A02(strA0051);
                                if (str182 != null) {
                                    c62112rgA00.A7f(strA0051, str182);
                                }
                                String str183 = (String) c48442Bl5.A02("subsurface");
                                if (str183 != null) {
                                    c62112rgA00.A7f("subsurface", str183);
                                }
                                String strA0052 = AbstractC44809L6o.A00(58);
                                Long l49 = (Long) c48442Bl5.A02(strA0052);
                                if (l49 != null) {
                                    c62112rgA00.A6X(strA0052, l49);
                                }
                                String str184 = (String) c48442Bl5.A02("module_name");
                                if (str184 != null) {
                                    c62112rgA00.A7f("module_name", str184);
                                }
                                Long l50 = (Long) c48442Bl5.A02("offline_threading_id");
                                if (l50 != null) {
                                    c62112rgA00.A6X("offline_threading_id", l50);
                                }
                                String str185 = (String) c48442Bl5.A02("message_id");
                                if (str185 != null) {
                                    c62112rgA00.A7f("message_id", str185);
                                }
                                String str186 = (String) c48442Bl5.A02("step");
                                if (str186 != null) {
                                    c62112rgA00.A7f("step", str186);
                                }
                                String str187 = (String) c48442Bl5.A02("is_hosted_in_tab");
                                if (str187 != null) {
                                    c62112rgA00.A7f("is_hosted_in_tab", str187);
                                }
                                String str188 = (String) c48442Bl5.A02("product");
                                if (str188 != null) {
                                    c62112rgA00.A7f("product", str188);
                                }
                                String str189 = (String) c48442Bl5.A02("is_bloks");
                                if (str189 != null) {
                                    c62112rgA00.A7f("is_bloks", str189);
                                }
                                String str190 = (String) c48442Bl5.A02("device_locale");
                                if (str190 != null) {
                                    c62112rgA00.A7f("device_locale", str190);
                                }
                                String str191 = (String) c48442Bl5.A02("app_locale");
                                if (str191 != null) {
                                    c62112rgA00.A7f("app_locale", str191);
                                }
                                String str192 = (String) c48442Bl5.A02("hashtag");
                                if (str192 != null) {
                                    c62112rgA00.A7f("hashtag", str192);
                                }
                                Long l51 = (Long) c48442Bl5.A02("logger_version");
                                if (l51 != null) {
                                    c62112rgA00.A6X("logger_version", l51);
                                }
                                Long l52 = (Long) c48442Bl5.A02("fb_group_id");
                                if (l52 != null) {
                                    c62112rgA00.A6X("fb_group_id", l52);
                                }
                                Boolean bool16 = (Boolean) c48442Bl5.A02("is_konmari_migration");
                                if (bool16 != null) {
                                    c62112rgA00.A5N("is_konmari_migration", bool16);
                                }
                                Long l53 = (Long) c48442Bl5.A02("log_context_hash");
                                if (l53 != null) {
                                    c62112rgA00.A6X("log_context_hash", l53);
                                }
                                String str193 = (String) c48442Bl5.A02("use_shadow_click");
                                if (str193 != null) {
                                    c62112rgA00.A7f("use_shadow_click", str193);
                                }
                                String str194 = (String) c48442Bl5.A02("view_model_provider");
                                if (str194 != null) {
                                    c62112rgA00.A7f("view_model_provider", str194);
                                }
                                String str195 = (String) c48442Bl5.A02("notif_tracking");
                                if (str195 != null) {
                                    c62112rgA00.A7f("notif_tracking", str195);
                                }
                                Long l54 = (Long) c48442Bl5.A02("pinned_position");
                                if (l54 != null) {
                                    c62112rgA00.A6X("pinned_position", l54);
                                }
                                Long l55 = (Long) c48442Bl5.A02("row");
                                if (l55 != null) {
                                    c62112rgA00.A6X("row", l55);
                                }
                                String str196 = (String) c48442Bl5.A02("seen_state");
                                if (str196 != null) {
                                    c62112rgA00.A7f("seen_state", str196);
                                }
                                String strA0053 = AbstractC165597oP.A00(41);
                                String str197 = (String) c48442Bl5.A02(strA0053);
                                if (str197 != null) {
                                    c62112rgA00.A7f(strA0053, str197);
                                }
                                String strA0054 = AbstractC165597oP.A00(461);
                                Long l56 = (Long) c48442Bl5.A02(strA0054);
                                if (l56 != null) {
                                    c62112rgA00.A6X(strA0054, l56);
                                }
                                Long l57 = (Long) c48442Bl5.A02("item_id");
                                if (l57 != null) {
                                    c62112rgA00.A6X("item_id", l57);
                                }
                                Long l58 = (Long) c48442Bl5.A02("storefront_id");
                                if (l58 != null) {
                                    c62112rgA00.A6X("storefront_id", l58);
                                }
                                String strA0055 = AbstractC50862Ofx.A00(35);
                                Long l59 = (Long) c48442Bl5.A02(strA0055);
                                if (l59 != null) {
                                    c62112rgA00.A6X(strA0055, l59);
                                }
                                String strA0056 = AbstractC22351AkC.A00(131);
                                Long l60 = (Long) c48442Bl5.A02(strA0056);
                                if (l60 != null) {
                                    c62112rgA00.A6X(strA0056, l60);
                                }
                            } catch (ClassCastException e) {
                                e = e;
                                mapA05 = c48442Bl5.A05();
                                str3 = "cast_exception";
                                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) c70423Kx.A01.A00.get()).ACl(str3, 817895253);
                                interfaceC09250JqACl.A8c("exception", e.toString());
                                StackTraceElement stackTraceElement = e.getStackTrace()[0];
                                interfaceC09250JqACl.A8c(AnonymousClass000.A00(10), stackTraceElement == null ? stackTraceElement.toString() : null);
                                if (str4 != null) {
                                    interfaceC09250JqACl.A8c("navchain", str4);
                                }
                                if (mapA05 != null) {
                                    interfaceC09250JqACl.A8c(Location.EXTRAS, AbstractC12100Xa.A0b("; ", "", "", mapA05.entrySet(), C74993cJ.A00, -1));
                                }
                                interfaceC09250JqACl.report();
                                c62112rgA00.Beo();
                                if (((C1SY) c0m4.get()).A04) {
                                }
                            } catch (NumberFormatException e2) {
                                e = e2;
                                mapA05 = c48442Bl5.A05();
                                str3 = "number_format";
                                InterfaceC09250Jq interfaceC09250JqACl2 = ((C0NX) c70423Kx.A01.A00.get()).ACl(str3, 817895253);
                                interfaceC09250JqACl2.A8c("exception", e.toString());
                                StackTraceElement stackTraceElement2 = e.getStackTrace()[0];
                                interfaceC09250JqACl2.A8c(AnonymousClass000.A00(10), stackTraceElement2 == null ? stackTraceElement2.toString() : null);
                                if (str4 != null) {
                                }
                                if (mapA05 != null) {
                                }
                                interfaceC09250JqACl2.report();
                                c62112rgA00.Beo();
                                if (((C1SY) c0m4.get()).A04) {
                                }
                            }
                            c62112rgA00.Beo();
                        }
                    } else {
                        C2R7 c2r7 = new C2R7("navigation");
                        String str198 = c48442Bl5.A05;
                        if (str198 == null) {
                            str198 = XplatRemoteAsset.UNKNOWN;
                        }
                        c2r7.A0E("pigeon_reserved_keyword_module", str198);
                        c2r7.A0E("source_module", c48442Bl5.A05);
                        c2r7.A0E("source_module_class", c48442Bl5.A04);
                        c2r7.A0E("dest_module", c48442Bl5.A03);
                        c2r7.A0E("dest_module_class", c48442Bl5.A02);
                        c2r7.A0C("seq", i);
                        c2r7.A0G("from_ant", true);
                        if (c48442Bl5.A05() == null) {
                            map5 = null;
                        } else {
                            map5 = new HashMap(c48442Bl5.A05());
                            if (((C1SY) c0m4.get()).A00) {
                                map5.keySet().removeAll(AbstractC69213Eu.A00);
                            }
                        }
                        C2R7.A03(c2r7, map5, false);
                        Object objA0211 = c48442Bl5.A02("hasAdsData");
                        Long l61 = c48442Bl5.A01;
                        if (l61 != null) {
                            c2r7.A01 = l61.longValue();
                        }
                        Object objA0212 = c48442Bl5.A02("is_first_foreground_navigation");
                        Boolean bool17 = Boolean.TRUE;
                        if (objA0211 != bool17) {
                            c0m42.get();
                            if (!C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131089)), 72342088376656097L)) {
                                c0m42.get();
                                if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131089)), 72342088376721634L) && objA0212 == bool17) {
                                    C55992em.A00((C35291fi) c48432Bk.A09.get()).A00.Bgj(c2r7);
                                } else {
                                    C63082tI c63082tIA3w = C55992em.A00((C35291fi) c48432Bk.A09.get()).A00.A3w("navigation");
                                    if (c63082tIA3w.A0F()) {
                                        C2R7.A02(c2r7);
                                        AbstractC56002en.A02(c63082tIA3w.A07(), c2r7.A03);
                                        if (l61 != null) {
                                            c63082tIA3w.A0A(l61.longValue());
                                        }
                                        c63082tIA3w.A09();
                                    }
                                }
                            }
                        }
                    }
                }
                if (((C1SY) c0m4.get()).A04) {
                    Iterator it4 = c48432Bk.A0B.iterator();
                    while (it4.hasNext()) {
                        ((InterfaceC89954Hn) it4.next()).A84(c48442Bl5);
                    }
                    Iterator it5 = c48432Bk.A0C.iterator();
                    while (it5.hasNext()) {
                        ((InterfaceC89954Hn) it5.next()).A84(c48442Bl5);
                    }
                    Set set = c48432Bk.A0D;
                    synchronized (set) {
                        Iterator it6 = set.iterator();
                        while (it6.hasNext()) {
                            ((InterfaceC89954Hn) it6.next()).A84(c48442Bl5);
                        }
                    }
                }
            }
        });
        C48442Bl c48442Bl5 = this.A01;
        this.A02 = c48442Bl5;
        C48442Bl c48442Bl6 = new C48442Bl();
        this.A01 = c48442Bl6;
        c48442Bl6.A05 = c48442Bl5.A03;
        c48442Bl6.A04 = c48442Bl5.A02;
        this.A00++;
        c48442Bl6.A06(c48442Bl5.A02("dest_fragment_hash_value"), "source_fragment_hash_value");
    }
}
