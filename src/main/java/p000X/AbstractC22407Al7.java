package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Al7 */
/* loaded from: classes6.dex */
public abstract class AbstractC22407Al7 {
    public static final void A00(Context context, InterfaceC875145m interfaceC875145m, EnumC25891CIl enumC25891CIl, ThreadKey threadKey, Long l, Long l2, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Bundle bundleA0A;
        C24750yX.A0G(interfaceC875145m, 0);
        C24750yX.A0H(context, 1, str);
        if (interfaceC875145m.Baj()) {
            if (enumC25891CIl.ordinal() != 0) {
                bundleA0A = AbstractC22359AkK.A0A(threadKey);
                bundleA0A.putString("channel_editing_version", str);
                bundleA0A.putBoolean("should_open_thread", z);
                bundleA0A.putBoolean("should_close_on_success", z2);
                bundleA0A.putBoolean("show_name_and_description_fields", true);
                bundleA0A.putBoolean("show_thread_image_field", z3);
                bundleA0A.putString("group_id", str2);
                if (str3 == null) {
                    str3 = "";
                }
                bundleA0A.putString("parent_surface", str3);
                if (str4 == null) {
                    str4 = "";
                }
                bundleA0A.putString("surface", str4);
                bundleA0A.putString(AbstractC76793hO.A00(7), str5 != null ? str5 : "");
                bundleA0A.putString(Property.SYMBOL_Z_ORDER_SOURCE, str7);
                if (l != null) {
                    AbstractC22353AkE.A19(bundleA0A, l, "community_id");
                }
                if (str6 != null) {
                    bundleA0A.putString("zero_chat_community_name", str6);
                }
                if (l2 != null) {
                    AbstractC22353AkE.A19(bundleA0A, l2, "channel_category_id");
                }
                bundleA0A.putString("thread_type", "COMMUNITY_CHAT");
                bundleA0A.putBoolean("should_show_request_to_join_toggle", z5);
                bundleA0A.putBoolean("should_show_delete_option", z4);
                bundleA0A.putBoolean("is_request_to_join_selected", z6);
            } else {
                bundleA0A = AbstractC22359AkK.A0A(threadKey);
                bundleA0A.putString("channel_editing_version", str);
                bundleA0A.putBoolean("should_open_thread", z);
                bundleA0A.putBoolean("should_close_on_success", z2);
                bundleA0A.putBoolean("show_name_and_description_fields", true);
                bundleA0A.putBoolean("show_thread_image_field", z3);
                if (str3 == null) {
                    str3 = "";
                }
                bundleA0A.putString("parent_surface", str3);
                if (str4 == null) {
                    str4 = "";
                }
                bundleA0A.putString("surface", str4);
                bundleA0A.putString("thread_type", "PUBLIC_CHAT");
                bundleA0A.putBoolean("should_show_delete_option", z4);
            }
            C23337B4h c23337B4h = new C23337B4h();
            c23337B4h.setArguments(bundleA0A);
            interfaceC875145m.DA5(c23337B4h, C23337B4h.__redex_internal_original_name);
        }
    }

    public static final void A01(Context context, InterfaceC875145m interfaceC875145m, EnumC25891CIl enumC25891CIl, ThreadKey threadKey, Long l, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        A00(context, interfaceC875145m, enumC25891CIl, threadKey, l, null, str, str2, str3, str4, str5, str6, null, false, true, z, false, z2, false);
    }

    public static final void A02(Context context, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, Long l, String str, String str2) {
        A00(context, interfaceC875145m, EnumC25891CIl.A02, threadKey, l, null, "EDIT", null, str, str2, null, null, null, false, true, true, false, false, false);
    }

    public static final void A03(Context context, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, Long l, String str, String str2) {
        A00(context, interfaceC875145m, EnumC25891CIl.A03, threadKey, l, null, "EDIT", null, str, str2, null, null, null, false, true, true, false, false, false);
    }
}
