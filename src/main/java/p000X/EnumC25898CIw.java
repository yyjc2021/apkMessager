package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25898CIw {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25898CIw[] A01;
    public static final EnumC25898CIw A02;
    public static final EnumC25898CIw A03;

    static {
        EnumC25898CIw enumC25898CIw = new EnumC25898CIw("ALL", 0);
        A03 = enumC25898CIw;
        EnumC25898CIw enumC25898CIw2 = new EnumC25898CIw("ADMIN_ONLY", 1);
        A02 = enumC25898CIw2;
        EnumC25898CIw[] enumC25898CIwArr = {enumC25898CIw, enumC25898CIw2};
        A01 = enumC25898CIwArr;
        A00 = AbstractC269016z.A00(enumC25898CIwArr);
    }

    public EnumC25898CIw(String str, int i) {
    }

    public static EnumC25898CIw valueOf(String str) {
        return (EnumC25898CIw) Enum.valueOf(EnumC25898CIw.class, str);
    }

    public static EnumC25898CIw[] values() {
        return (EnumC25898CIw[]) A01.clone();
    }
}
