package p000X;

import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.PjE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52259PjE implements InterfaceC55664RmR {
    public static final ImmutableList A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC52259PjE[] A02;
    public static final EnumC52259PjE A03;
    public static final EnumC52259PjE A04;
    public static final EnumC52259PjE A05;
    public static final EnumC52259PjE A06;
    public static final EnumC52259PjE A07;
    public static final EnumC52259PjE A08;
    public static final EnumC52259PjE A09;
    public static final EnumC52259PjE A0A;
    public static final EnumC52259PjE A0B;

    /* renamed from: id */
    public final int f3128id;
    public final int previewDescResId;
    public final int resId;
    public final String templateName;
    public final int templateNameResId;

    static {
        EnumC52259PjE enumC52259PjE = new EnumC52259PjE("CLASSIC", "classic", 0, 0, R.raw.default_template, 2132025012, 2132025002);
        A03 = enumC52259PjE;
        EnumC52259PjE enumC52259PjE2 = new EnumC52259PjE("ELECTRIC", "electric", 1, 1, R.raw.electric, 2132025013, 2132025003);
        A04 = enumC52259PjE2;
        EnumC52259PjE enumC52259PjE3 = new EnumC52259PjE("FANCY", "fancy", 2, 2, R.raw.fancy, 2132025014, 2132025004);
        A05 = enumC52259PjE3;
        EnumC52259PjE enumC52259PjE4 = new EnumC52259PjE("MOODY", "moody", 3, 3, R.raw.moody, 2132025016, 2132025006);
        A07 = enumC52259PjE4;
        EnumC52259PjE enumC52259PjE5 = new EnumC52259PjE("QUICK_SHIFT", "QuickShift", 4, 4, R.raw.InMotion, 2132025018, 2132025008);
        A09 = enumC52259PjE5;
        EnumC52259PjE enumC52259PjE6 = new EnumC52259PjE("POP_TWIST", "PopTwist", 5, 5, R.raw.DayAndNight, 2132025017, 2132025007);
        A08 = enumC52259PjE6;
        EnumC52259PjE enumC52259PjE7 = new EnumC52259PjE("SLOW_ZOOM", "SlowZoom", 6, 6, R.raw.Moments, 2132025020, 2132025010);
        A0B = enumC52259PjE7;
        EnumC52259PjE enumC52259PjE8 = new EnumC52259PjE("LIGHTSHOW", "Lightshow", 7, 7, R.raw.FlashAndSlide, 2132025015, 2132025005);
        A06 = enumC52259PjE8;
        EnumC52259PjE enumC52259PjE9 = new EnumC52259PjE("RADIANCE", "Radiance", 8, 8, R.raw.HowWeDoIt, 2132025019, 2132025009);
        A0A = enumC52259PjE9;
        EnumC52259PjE[] enumC52259PjEArr = {enumC52259PjE, enumC52259PjE2, enumC52259PjE3, enumC52259PjE4, enumC52259PjE5, enumC52259PjE6, enumC52259PjE7, enumC52259PjE8, enumC52259PjE9, new EnumC52259PjE("SPOTLIGHT", "Spotlight", 9, 9, R.raw.NightOut, 2132025021, 2132025011)};
        A02 = enumC52259PjEArr;
        A01 = AbstractC269016z.A00(enumC52259PjEArr);
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) enumC52259PjE, (Object) enumC52259PjE3, (Object) enumC52259PjE4);
        C24750yX.A0C(immutableListM413of);
        A00 = immutableListM413of;
    }

    public EnumC52259PjE(String str, String str2, int i, int i2, int i3, int i4, int i5) {
        this.templateName = str2;
        this.f3128id = i2;
        this.resId = i3;
        this.templateNameResId = i4;
        this.previewDescResId = i5;
    }

    public static EnumC52259PjE valueOf(String str) {
        return (EnumC52259PjE) Enum.valueOf(EnumC52259PjE.class, str);
    }

    public static EnumC52259PjE[] values() {
        return (EnumC52259PjE[]) A02.clone();
    }

    @Override // p000X.InterfaceC55664RmR
    public String BIJ() {
        return this.templateName;
    }
}
