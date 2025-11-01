package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2eE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC55652eE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC55652eE[] A01;
    public final String text = "quick_promotion";

    static {
        EnumC55652eE[] enumC55652eEArr = {new EnumC55652eE()};
        A01 = enumC55652eEArr;
        A00 = AbstractC269016z.A00(enumC55652eEArr);
    }

    public static EnumC55652eE valueOf(String str) {
        return (EnumC55652eE) Enum.valueOf(EnumC55652eE.class, str);
    }

    public static EnumC55652eE[] values() {
        return (EnumC55652eE[]) A01.clone();
    }
}
