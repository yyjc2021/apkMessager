package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;

/* renamed from: X.N4g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48418N4g {
    public static String A00(C28471Ev c28471Ev, C1DO c1do, InterfaceC88924Cq interfaceC88924Cq) {
        return String.valueOf(interfaceC88924Cq.AcC(c28471Ev, c1do));
    }

    public static final Map A01(C99424kh c99424kh) {
        C24750yX.A0G(c99424kh, 0);
        C03R[] c03rArr = new C03R[35];
        InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
        C1DO c1do = C1DO.A0A;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
        C03R c03rA17 = C18N.A17("enable_fix_contact_data_fetch", String.valueOf(mobileConfigUnsafeContext.AcD(c1do, 36311727997259452L)));
        C03R c03rA172 = C18N.A17("use_logger_v2", String.valueOf(mobileConfigUnsafeContext.AcD(c1do, 36311727999487700L)));
        String strBGU = mobileConfigUnsafeContext.BGU(c1do, 36874677949039000L);
        C24750yX.A0F(strBGU);
        C03R c03rA173 = C18N.A17("payment_autofill_regex_versions_used", strBGU);
        C03R c03rA174 = C18N.A17("enable_autofill_perf_qpl_logging", A00(AbstractC99644l3.A05, c1do, interfaceC90164Io));
        C03R c03rA175 = C18N.A17("enable_autofill_perf_js_ping_logging", String.valueOf(mobileConfigUnsafeContext.AcD(c1do, 36311727999028943L)));
        C03R c03rA176 = C18N.A17("autofill_visible_fields_only", A00(AbstractC99644l3.A00, c1do, interfaceC90164Io));
        C03R c03rA177 = C18N.A17("enable_nux_personalization_contact_and_payment", A00(AbstractC99644l3.A0C, c1do, interfaceC90164Io));
        C03R c03rA178 = C18N.A17("payment_disclosure_updated_style_enabled", String.valueOf(mobileConfigUnsafeContext.AcD(c1do, 36311728003223292L)));
        C03R c03rA179 = C18N.A17("enable_contact_autofill_android_framework", String.valueOf(mobileConfigUnsafeContext.AcD(c1do, 36311728003550976L)));
        C03R c03rA1710 = C18N.A17("vault_phase_1_enabled", A00(AbstractC47622MlR.A01, c1do, interfaceC90164Io));
        C03R c03rA1711 = C18N.A17("contact_dropdowns_autofilling_fix_enabled", String.valueOf(mobileConfigUnsafeContext.AcD(c1do, 36311728004861707L)));
        C03R c03rA1712 = C18N.A17("is_in_eu_country", A00(AbstractC99644l3.A0L, c1do, interfaceC90164Io));
        C03R c03rA1713 = C18N.A17("is_in_gdpr_country", A00(AbstractC99644l3.A0M, c1do, interfaceC90164Io));
        C03R c03rA1714 = C18N.A17("is_afs_user", A00(AbstractC99644l3.A0I, c1do, interfaceC90164Io));
        String strBGU2 = mobileConfigUnsafeContext.BGU(c1do, 36874677958803879L);
        C24750yX.A0F(strBGU2);
        boolean zA1X = C18O.A1X(new C03R[]{c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, c03rA1710, c03rA1711, c03rA1712, c03rA1713, c03rA1714, C18N.A17("system_autofill_suppression_variant", strBGU2), C18N.A17("enable_contact_wallet_supplement_partial_pux", A00(AbstractC99644l3.A0B, c1do, interfaceC90164Io)), C18N.A17("enable_contact_wallet_supplement_nux", A00(AbstractC99644l3.A0A, c1do, interfaceC90164Io)), C18N.A17("suppress_focused_prompts", A00(AbstractC99644l3.A0P, c1do, interfaceC90164Io)), C18N.A17("suppress_email_only_prompt_show_softkeyboard", A00(AbstractC99644l3.A0O, c1do, interfaceC90164Io)), C18N.A17("enable_on_touch_to_async", A00(AbstractC99644l3.A0E, c1do, interfaceC90164Io)), C18N.A17("enable_proactive_prompts_scroll", A00(AbstractC99644l3.A0H, c1do, interfaceC90164Io)), C18N.A17("proactive_prompts_helium_scroll_delay_ms", String.valueOf(mobileConfigUnsafeContext.AxI(36593202983666975L))), C18N.A17("enable_billing_autofill", A00(AbstractC99644l3.A06, c1do, interfaceC90164Io)), C18N.A17("enable_billing_logging_updates", A00(AbstractC99644l3.A07, c1do, interfaceC90164Io)), C18N.A17("enable_billing_save", A00(AbstractC99644l3.A09, c1do, interfaceC90164Io)), C18N.A17("enable_billing_overwrite", A00(AbstractC99644l3.A08, c1do, interfaceC90164Io)), C18N.A17("avoid_autofill_honeypot", A00(AbstractC99644l3.A01, c1do, interfaceC90164Io))}, c03rArr);
        C03R c03rA1715 = C18N.A17("check_in_layout_viewport", A00(AbstractC99644l3.A02, c1do, interfaceC90164Io));
        C03R c03rA1716 = C18N.A17("check_visibility", A00(AbstractC99644l3.A04, c1do, interfaceC90164Io));
        C03R c03rA1717 = C18N.A17("check_opacity", A00(AbstractC99644l3.A03, c1do, interfaceC90164Io));
        C03R c03rA1718 = C18N.A17("is_hidden_contact_sk_fix_enabled", A00(AbstractC99644l3.A0J, c1do, interfaceC90164Io));
        C03R c03rA1719 = C18N.A17("is_hidden_payment_sk_fix_enabled", A00(AbstractC99644l3.A0K, c1do, interfaceC90164Io));
        C03R c03rA1720 = C18N.A17("is_nux_personalization_separate_decisioning_enabled", A00(AbstractC99644l3.A0D, c1do, interfaceC90164Io));
        C03R c03rA1721 = C18N.A17("use_wallet_data_for_contact_autofill_enabled", A00(AbstractC99644l3.A0R, c1do, interfaceC90164Io));
        String strBGU3 = mobileConfigUnsafeContext.BGU(c1do, 36874677963194793L);
        C24750yX.A0F(strBGU3);
        System.arraycopy(new C03R[]{c03rA1715, c03rA1716, c03rA1717, c03rA1718, c03rA1719, c03rA1720, c03rA1721, C18N.A17("surface_unbound_cards_options", strBGU3)}, zA1X ? 1 : 0, c03rArr, 27, 8);
        return C05A.A0D(c03rArr);
    }
}
