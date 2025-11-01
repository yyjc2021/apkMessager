package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CLQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CLQ[] A01;
    public static final CLQ A02;
    public static final CLQ A03;
    public static final CLQ A04;
    public static final CLQ A05;
    public static final CLQ A06;
    public static final CLQ A07;
    public static final CLQ A08;
    public static final CLQ A09;
    public static final CLQ A0A;
    public static final CLQ A0B;
    public static final CLQ A0C;
    public static final CLQ A0D;
    public static final CLQ A0E;
    public static final CLQ A0F;
    public final String serverValue;

    static {
        CLQ clq = new CLQ("INBOX_TOP_LEVEL", 0, "biim_top_level_megaphone");
        A09 = clq;
        CLQ clq2 = new CLQ("INBOX_BANNER", 1, "biim_upsell_native_ad_creation");
        A06 = clq2;
        CLQ clq3 = new CLQ("INBOX_INTERSTITIAL", 2, "business_inbox_in_messenger_setting");
        A07 = clq3;
        CLQ clq4 = new CLQ("INBOX_NULL_STATE", 3, "biim_null_state");
        A08 = clq4;
        CLQ clq5 = new CLQ("ME_SETTINGS", 4, "business_inbox_in_messenger_setting");
        A0C = clq5;
        CLQ clq6 = new CLQ("IN_THREAD_CTM_OUTCOME_UPSELL", 5, "biim_in_thread_ctm_outcome_upsell");
        A0A = clq6;
        CLQ clq7 = new CLQ("IN_THREAD_SMCTA_UPSELL", 6, "biim_in_thread_smcta_upsell");
        A0B = clq7;
        CLQ clq8 = new CLQ("BIIM_CHATBOT_ENTITY_CTM_UPSELL", 7, "biim_chatbot_entity_ctm_upsell");
        A04 = clq8;
        CLQ clq9 = new CLQ("BIIM_CHATBOT_ENTITY_AD_OPTION", 8, "biim_chatbot_entity_ad_option");
        A02 = clq9;
        CLQ clq10 = new CLQ("BIIM_CHATBOT_ENTITY_CTM_UPSELL_WITH_SELECTED_POST", 9, "biim_chatbot_entity_ctm_upsell_with_selected_post");
        A05 = clq10;
        CLQ clq11 = new CLQ("BIIM_CHATBOT_ENTITY_AD_STATUS_UPDATE", 10, "biim_chatbot_entity_ad_status_update");
        A03 = clq11;
        CLQ clq12 = new CLQ("PRO_MODE_BIZ_TOOLS_ENABLEMENT_FLOW", 11, "pro_mode_biz_tools_enablement_flow");
        A0D = clq12;
        CLQ clq13 = new CLQ("PRO_MODE_MENU_TAB", 12, "pro_mode_messenger_menu_tab");
        A0E = clq13;
        CLQ clq14 = new CLQ("PRO_MODE_OMNIPICKER", 13, "pro_mode_omnipicker");
        A0F = clq14;
        CLQ[] clqArr = {clq, clq2, clq3, clq4, clq5, clq6, clq7, clq8, clq9, clq10, clq11, clq12, clq13, clq14, new CLQ("PRO_MODE_INBOX_QP", 14, "pro_mode_inbox_qp")};
        A01 = clqArr;
        A00 = AbstractC269016z.A00(clqArr);
    }

    public CLQ(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static CLQ valueOf(String str) {
        return (CLQ) Enum.valueOf(CLQ.class, str);
    }

    public static CLQ[] values() {
        return (CLQ[]) A01.clone();
    }
}
