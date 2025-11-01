package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC50832Ma {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC50832Ma[] A02;
    public static final EnumC50832Ma A03;
    public static final EnumC50832Ma A04;
    public static final EnumC50832Ma A05;
    public final int value;

    static {
        EnumC50832Ma enumC50832Ma = new EnumC50832Ma("ENABLED", 0, 1);
        A05 = enumC50832Ma;
        EnumC50832Ma enumC50832Ma2 = new EnumC50832Ma("DISABLE_REQUESTED", 1, 2);
        A03 = enumC50832Ma2;
        EnumC50832Ma enumC50832Ma3 = new EnumC50832Ma("DISABLING", 2, 3);
        A04 = enumC50832Ma3;
        EnumC50832Ma[] enumC50832MaArr = {enumC50832Ma, enumC50832Ma2, enumC50832Ma3, new EnumC50832Ma("DISABLED", 3, 4)};
        A02 = enumC50832MaArr;
        A01 = AbstractC269016z.A00(enumC50832MaArr);
        A00 = AnonymousClass016.A01(C2Mb.A00);
    }

    public EnumC50832Ma(String str, int i, int i2) {
        this.value = i2;
    }

    @NeverInline
    public static EnumC50832Ma valueOf(String str) {
        return (EnumC50832Ma) Enum.valueOf(EnumC50832Ma.class, str);
    }

    public static EnumC50832Ma[] values() {
        return (EnumC50832Ma[]) A02.clone();
    }
}
