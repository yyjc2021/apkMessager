package p000X;

import com.facebook.orca.R$drawable.C01892;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46616MHy {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46616MHy[] A01;
    public static final EnumC46616MHy A02;
    public static final EnumC46616MHy A03;
    public static final EnumC46616MHy A04;
    public final int color;
    public final int iconResId;

    static {
        EnumC46616MHy enumC46616MHy = new EnumC46616MHy("FACEBOOK", 0, C01892.fb_ic_app_facebook_circle_filled_16, -16226561);
        A03 = enumC46616MHy;
        EnumC46616MHy enumC46616MHy2 = new EnumC46616MHy("INSTAGRAM", 1, C01892.biz_ig_logo, 0);
        A04 = enumC46616MHy2;
        EnumC46616MHy enumC46616MHy3 = new EnumC46616MHy("CROSS_FAMILY", 2, -1, 0);
        A02 = enumC46616MHy3;
        EnumC46616MHy[] enumC46616MHyArr = {enumC46616MHy, enumC46616MHy2, enumC46616MHy3};
        A01 = enumC46616MHyArr;
        A00 = AbstractC269016z.A00(enumC46616MHyArr);
    }

    public EnumC46616MHy(String str, int i, int i2, int i3) {
        this.iconResId = i2;
        this.color = i3;
    }

    public static EnumC46616MHy valueOf(String str) {
        return (EnumC46616MHy) Enum.valueOf(EnumC46616MHy.class, str);
    }

    public static EnumC46616MHy[] values() {
        return (EnumC46616MHy[]) A01.clone();
    }
}
