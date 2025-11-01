package p000X;

import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46613MHv {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46613MHv[] A01;
    public static final EnumC46613MHv A02;
    public static final EnumC46613MHv A03;
    public final int backgroundResId;
    public final int textColorResId;

    static {
        EnumC46613MHv enumC46613MHv = new EnumC46613MHv("PRIMARY", 0, C01903.qp_footer_button_background, C01872._name_removed__res_0x7f1801b0);
        A02 = enumC46613MHv;
        EnumC46613MHv enumC46613MHv2 = new EnumC46613MHv("SPECIAL", 1, C01903.qp_footer_button_bg_special, C01872._name_removed__res_0x7f180003);
        A03 = enumC46613MHv2;
        EnumC46613MHv[] enumC46613MHvArr = {enumC46613MHv, enumC46613MHv2, new EnumC46613MHv("PROMO", 2, C01903.qp_footer_button_bg_promo, C01872._name_removed__res_0x7f180003)};
        A01 = enumC46613MHvArr;
        A00 = AbstractC269016z.A00(enumC46613MHvArr);
    }

    public EnumC46613MHv(String str, int i, int i2, int i3) {
        this.backgroundResId = i2;
        this.textColorResId = i3;
    }

    public static EnumC46613MHv valueOf(String str) {
        return (EnumC46613MHv) Enum.valueOf(EnumC46613MHv.class, str);
    }

    public static EnumC46613MHv[] values() {
        return (EnumC46613MHv[]) A01.clone();
    }
}
