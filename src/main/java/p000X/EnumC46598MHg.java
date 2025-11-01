package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46598MHg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46598MHg[] A01;
    public static final EnumC46598MHg A02;
    public static final EnumC46598MHg A03;
    public static final EnumC46598MHg A04;
    public static final EnumC46598MHg A05;
    public static final EnumC46598MHg A06;
    public static final EnumC46598MHg A07;
    public static final EnumC46598MHg A08;
    public static final EnumC46598MHg A09;
    public final String value;

    static {
        EnumC46598MHg enumC46598MHg = new EnumC46598MHg("BrowserSettings", 0, "browser_settings");
        A03 = enumC46598MHg;
        EnumC46598MHg enumC46598MHg2 = new EnumC46598MHg("WalletSupplement", 1, "wallet_supplement");
        A09 = enumC46598MHg2;
        EnumC46598MHg enumC46598MHg3 = new EnumC46598MHg("SavePrompt", 2, "save_prompt");
        A05 = enumC46598MHg3;
        EnumC46598MHg enumC46598MHg4 = new EnumC46598MHg("Silent", 3, "silent");
        A06 = enumC46598MHg4;
        EnumC46598MHg enumC46598MHg5 = new EnumC46598MHg("UsagePrompt", 4, "usage_prompt");
        A08 = enumC46598MHg5;
        EnumC46598MHg enumC46598MHg6 = new EnumC46598MHg("AdsBilling", 5, "ads_billing");
        A02 = enumC46598MHg6;
        EnumC46598MHg enumC46598MHg7 = new EnumC46598MHg("UpsertPrompt", 6, "upsert_prompt");
        A07 = enumC46598MHg7;
        EnumC46598MHg enumC46598MHg8 = new EnumC46598MHg("CvvVerificationPrompt", 7, "cvv_verification_prompt");
        A04 = enumC46598MHg8;
        EnumC46598MHg[] enumC46598MHgArr = {enumC46598MHg, enumC46598MHg2, enumC46598MHg3, enumC46598MHg4, enumC46598MHg5, enumC46598MHg6, enumC46598MHg7, enumC46598MHg8};
        A01 = enumC46598MHgArr;
        A00 = AbstractC269016z.A00(enumC46598MHgArr);
    }

    public EnumC46598MHg(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC46598MHg valueOf(String str) {
        return (EnumC46598MHg) Enum.valueOf(EnumC46598MHg.class, str);
    }

    public static EnumC46598MHg[] values() {
        return (EnumC46598MHg[]) A01.clone();
    }
}
