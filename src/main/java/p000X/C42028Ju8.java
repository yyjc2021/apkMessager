package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbavatar.logging.AvatarScubaLoggerParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Ju8 */
/* loaded from: classes8.dex */
public final class C42028Ju8 {
    public Context A00;
    public AvatarScubaLoggerParams A01;
    public C41600JkG A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public String A06;
    public String A07;
    public boolean A08;

    public static final double A00(C42028Ju8 c42028Ju8) {
        return C273418w.A00(c42028Ju8.A04);
    }

    public static final InterfaceC12540aG A01(C42028Ju8 c42028Ju8) {
        return C273418w.A03(c42028Ju8.A05);
    }

    public static JU8 A02(Context context, C42028Ju8 c42028Ju8, ThreadKey threadKey, String str, String str2) {
        A07(c42028Ju8, "entry_point", "entry_point_button", str, str2);
        JU8 ju8 = new JU8();
        ju8.A04 = str2;
        ju8.A07 = str;
        context.getApplicationContext().getPackageName();
        ju8.A06 = "messenger_thread";
        ju8.A00 = threadKey;
        return ju8;
    }

    public static final HashMap A03(ImmutableMap immutableMap) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = immutableMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            mapA0w.put(entryA13.getKey(), C18O.A0b((Number) entryA13.getValue()));
        }
        return mapA0w;
    }

    public static void A04(C62112rg c62112rg, C42028Ju8 c42028Ju8, String str, String str2) {
        c62112rg.A5N("has_previous_avatar", Boolean.valueOf(c42028Ju8.A08));
        c62112rg.A0E("is_shown_nux");
        c62112rg.A7f("mechanism", str);
        c62112rg.A7f("referrer_mechanism", c42028Ju8.A01.A00);
        c62112rg.A7f("referrer_surface", c42028Ju8.A01.A01);
        c62112rg.A7f("surface", str2);
    }

    public static void A05(C42028Ju8 c42028Ju8, String str, String str2) {
        AvatarScubaLoggerParams avatarScubaLoggerParams = c42028Ju8.A01;
        A07(c42028Ju8, str, str2, avatarScubaLoggerParams.A01, avatarScubaLoggerParams.A00);
    }

    public static final void A06(C42028Ju8 c42028Ju8, String str, String str2) {
        A08(c42028Ju8, str, str2, null, null, null, null);
    }

    public static final void A07(C42028Ju8 c42028Ju8, String str, String str2, String str3, String str4) {
        A08(c42028Ju8, str, str2, str3, str4, null, null);
    }

    public static final void A08(C42028Ju8 c42028Ju8, String str, String str2, String str3, String str4, String str5, String str6) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c42028Ju8.A05), AbstractC76793hO.A00(138));
        if (c62112rgA0A.isSampled()) {
            if (str5 == null) {
                str5 = "native";
            }
            C41600JkG c41600JkG = c42028Ju8.A02;
            String str7 = c41600JkG.A00;
            if (str7 == null) {
                str7 = c41600JkG.A01;
            }
            c62112rgA0A.A7f("avatar_session_id", str7);
            c62112rgA0A.A7f("mechanism", str2);
            c62112rgA0A.A7f("referrer_mechanism", str4);
            c62112rgA0A.A7f("referrer_surface", str3);
            c62112rgA0A.A7f("surface", str);
            c62112rgA0A.A7f("flow_type", "default");
            c62112rgA0A.A7f("editor_type", str5);
            c62112rgA0A.A7f("objid", str6);
            c62112rgA0A.A7f("objtype", null);
            c62112rgA0A.Beo();
        }
    }

    public final void A09() {
        C41600JkG c41600JkG = this.A02;
        String str = c41600JkG.A00;
        if (str == null) {
            c41600JkG.A01 = C18O.A0e();
        } else {
            c41600JkG.A01 = str;
            c41600JkG.A00 = null;
        }
    }

    public final void A0A(String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A05), "avatar_editor_exit");
        if (c62112rgA0A.isSampled()) {
            C41600JkG c41600JkG = this.A02;
            String str3 = c41600JkG.A00;
            if (str3 == null) {
                str3 = c41600JkG.A01;
            }
            c62112rgA0A.A7f("avatar_session_id", str3);
            c62112rgA0A.A0E("has_been_changed");
            A04(c62112rgA0A, this, str2, str);
            c62112rgA0A.A7u("filter_ids_used", AnonymousClass001.A0t());
            ImmutableMap immutableMap = RegularImmutableMap.A03;
            c62112rgA0A.A6Z("categories_number_times_selected", immutableMap);
            c62112rgA0A.A6Z("categories_time_spent", immutableMap);
            c62112rgA0A.A6Z("categories_time_taken_to_fetch_first_page", immutableMap);
            c62112rgA0A.A6Z("choices_number_times_selected", immutableMap);
            c62112rgA0A.A6Z("error_counts", immutableMap);
            c62112rgA0A.A0E("has_used_mirror");
            c62112rgA0A.A7f("last_category_seen", "");
            c62112rgA0A.A6Z("num_choices_fetched_per_category", immutableMap);
            c62112rgA0A.A7f("flow_type", "default");
            c62112rgA0A.A7f("editor_type", "native");
            c62112rgA0A.A6X("home_total_time_spent", Long.valueOf(((J45) C273418w.A0D(this.A03)).A00));
            c62112rgA0A.Beo();
        }
    }

    public final void A0B(String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A05), "avatar_sticker_send");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("template_id", str2);
            c62112rgA0A.A7f("referrer", str3);
            c62112rgA0A.A7f("sticker_id", str);
            c62112rgA0A.Beo();
        }
    }

    public final void A0C(String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A05), C18M.A00(980));
        if (c62112rgA0A.isSampled()) {
            C41600JkG c41600JkG = this.A02;
            String str4 = c41600JkG.A00;
            if (str4 == null) {
                str4 = c41600JkG.A01;
            }
            c62112rgA0A.A7f("avatar_session_id", str4);
            c62112rgA0A.A7f("mechanism", "view");
            c62112rgA0A.A7f("referrer_mechanism", str3);
            c62112rgA0A.A7f("referrer_surface", str2);
            c62112rgA0A.A7f("surface", str);
            c62112rgA0A.A7f("flow_type", "default");
            c62112rgA0A.A7f("editor_type", "native");
            c62112rgA0A.Beo();
        }
    }

    public final void A0D(String str, String str2, String str3, String str4) {
        C24750yX.A0J(str2, str3);
        C37682Huv c37682Huv = new C37682Huv();
        c37682Huv.A07(AbstractC22351AkC.A00(31), str);
        c37682Huv.A07("raw_surface", str2);
        c37682Huv.A07("raw_mechanism", str3);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A05), C18M.A00(1022));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(c37682Huv, "event_data");
            c62112rgA0A.A7f("avatar_session_id", str4);
            c62112rgA0A.A7f("product", "look_viewer");
            c62112rgA0A.A5g("client_timestamp_ms", Double.valueOf(C273418w.A00(this.A04)));
            c62112rgA0A.Beo();
        }
    }

    public final void A0E(boolean z) {
        String strA00 = C18M.A00(977);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A05), "avatar_editor_exit");
        if (c62112rgA0A.isSampled()) {
            C41600JkG c41600JkG = this.A02;
            String str = c41600JkG.A00;
            if (str == null) {
                str = c41600JkG.A01;
            }
            c62112rgA0A.A7f("avatar_session_id", str);
            c62112rgA0A.A5N("has_been_changed", Boolean.valueOf(z));
            A04(c62112rgA0A, this, "cds_exit_callback", strA00);
            c62112rgA0A.A7f("editor_type", "cds");
            c62112rgA0A.Beo();
        }
    }

    public final void A0F(boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A05), C18M.A00(982));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("mechanism", z ? "sticker_long_click" : "sticker_click");
            c62112rgA0A.A7f("referrer_mechanism", XplatRemoteAsset.UNKNOWN);
            c62112rgA0A.A7f("referrer_surface", XplatRemoteAsset.UNKNOWN);
            c62112rgA0A.A7f("surface", "messenger_thread");
            c62112rgA0A.A7f("flow_type", "default");
            c62112rgA0A.Beo();
        }
    }
}
