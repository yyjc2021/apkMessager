package p000X;

import android.content.Context;
import android.net.UrlQuerySanitizer;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LLN extends Fragment implements OVB, OV9 {
    public static final String __redex_internal_original_name = "AuthThreeDSFragment";

    /* JADX WARN: Finally extract failed */
    private final void A01(String str, String str2, String str3, Throwable th) throws IOException {
        Map mapA0w;
        HashMap mapA01 = NHS.A01(requireArguments());
        if (str2 != null && str2.length() != 0) {
            mapA01.put("auth_view_name_key", str2);
        }
        if (str3 != null && str3.length() != 0) {
            mapA01.put("auth_target_name_key", str3);
        }
        if (th != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                th.printStackTrace(printWriter);
                String strA03 = C24750yX.A03(stringWriter.getBuffer());
                try {
                    stringWriter.close();
                    printWriter.close();
                } catch (IOException unused) {
                }
                if (mapA01.containsKey("AUTH_LOGGING_EXTRA_KEY")) {
                    Object obj = mapA01.get("AUTH_LOGGING_EXTRA_KEY");
                    C06D.A02(obj);
                    mapA0w = (Map) obj;
                } else {
                    mapA0w = AnonymousClass001.A0w();
                    mapA01.put("AUTH_LOGGING_EXTRA_KEY", mapA0w);
                }
                mapA0w.put("error_message", strA03);
            } catch (Throwable th2) {
                try {
                    stringWriter.close();
                    printWriter.close();
                } catch (IOException unused2) {
                }
                throw th2;
            }
        }
        C95914eP.A09().A04.Beu(str, Collections.unmodifiableMap(mapA01));
    }

    @Override // p000X.OV9
    public boolean Bqr() throws IOException {
        A01("user_click_threeds_exit", null, "cancel_3ds", null);
        OKH okh = new OKH();
        LifecycleOwner lifecycleOwner = this.mParentFragment;
        if (!(lifecycleOwner instanceof OV6)) {
            return false;
        }
        ((OV6) lifecycleOwner).AUg(null, null, okh);
        return false;
    }

    @Override // p000X.OVB
    public boolean C6o(Bundle bundle, int i, boolean z) throws IOException {
        if (i == 1111) {
            Fragment fragmentA0a = getChildFragmentManager().A0a("THREE_DS_WEBVIEW_FRAGMENT_TAG");
            if (fragmentA0a != null) {
                C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
                c0a7A0L.A0L(fragmentA0a);
                c0a7A0L.A07();
            }
            String string = bundle.getString("WEB_VIEW_RESULT_INTERCEPT_URL");
            boolean z2 = bundle.getBoolean("WEB_VIEW_RESULT_ERROR_ENCOUNTERED");
            UrlQuerySanitizer urlQuerySanitizer = (string == null || string.length() == 0) ? null : new UrlQuerySanitizer(string);
            if (z2 || urlQuerySanitizer == null) {
                M7L m7l = new M7L(EnumC46639MIv.DISMISS, C18N.A0t(requireContext(), 2132034535), C18N.A0t(requireContext(), 2132034534), C18N.A0t(requireContext(), 2132034533));
                LifecycleOwner lifecycleOwner = this.mParentFragment;
                if (lifecycleOwner instanceof InterfaceC50543OXt) {
                    ((InterfaceC50543OXt) lifecycleOwner).C6N(m7l);
                }
                A01("client_load_threeds_fail", "complete_redirect_3ds", null, m7l);
                return false;
            }
            if (!C24750yX.areEqual(urlQuerySanitizer.getValue("auth_result"), "Success")) {
                String value = urlQuerySanitizer.getValue("error_title");
                C24750yX.A0C(value);
                String strA0r = AbstractC93744aC.A0r(AbstractC22352AkD.A0y("_").A01(value, " "));
                String value2 = urlQuerySanitizer.getValue("error_message");
                C24750yX.A0C(value2);
                String strA0r2 = AbstractC93744aC.A0r(AbstractC22352AkD.A0y("_").A01(value2, " "));
                String value3 = urlQuerySanitizer.getValue("cta_type");
                String strA0t = C18N.A0t(requireContext(), 2132034533);
                EnumC46639MIv enumC46639MIv = (EnumC46639MIv) EnumHelper.A00(value3, EnumC46639MIv.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                C24750yX.A0C(enumC46639MIv);
                M7L m7l2 = new M7L(enumC46639MIv, strA0r, strA0r2, strA0t);
                LifecycleOwner lifecycleOwner2 = this.mParentFragment;
                if (lifecycleOwner2 instanceof InterfaceC50543OXt) {
                    ((InterfaceC50543OXt) lifecycleOwner2).C6N(m7l2);
                }
                A01("client_load_threeds_fail", "complete_redirect_3ds", null, m7l2);
                return false;
            }
            String value4 = urlQuerySanitizer.getValue("step_up_complete_token");
            A01("client_load_threeds_success", "complete_redirect_3ds", null, null);
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putString("3ds_token_token", value4);
            LifecycleOwner lifecycleOwner3 = this.mParentFragment;
            if (lifecycleOwner3 instanceof InterfaceC50543OXt) {
                ((InterfaceC50543OXt) lifecycleOwner3).C6M(bundle2, null);
                return false;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-659800980);
        C24750yX.A0G(layoutInflater, 0);
        Context contextRequireContext = requireContext();
        C95914eP.A04();
        View viewInflate = layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, C01942._name_removed__res_0x7f1f0146)).inflate(C01932._name_removed__res_0x7f1e0094, viewGroup, false);
        C0DX.A08(1737338465, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws IOException {
        C24750yX.A0G(view, 0);
        A01("client_render_threeds_display", "load_3ds_init_url", null, null);
        N3L n3lA09 = C95914eP.A09();
        Fragment fragmentA00 = n3lA09.A08.A00(requireArguments(), "AUTH_THREE_DS_WEB_VIEW");
        fragmentA00.setTargetFragment(null, 1111);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0S(fragmentA00, "THREE_DS_WEBVIEW_FRAGMENT_TAG", R.id._name_removed__res_0x7f0b1896);
        c0a7A0L.A06();
    }
}
