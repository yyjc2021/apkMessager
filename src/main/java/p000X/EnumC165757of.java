package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC165757of {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC165757of[] A01;
    public static final EnumC165757of A02;
    public static final EnumC165757of A03;

    /* renamed from: id */
    public final int f393id;

    static {
        EnumC165757of enumC165757of = new EnumC165757of("NUDITY_PROTECTION", 0, 1);
        A02 = enumC165757of;
        EnumC165757of enumC165757of2 = new EnumC165757of("SCAM_DETECTION", 1, 2);
        A03 = enumC165757of2;
        EnumC165757of[] enumC165757ofArr = {enumC165757of, enumC165757of2};
        A01 = enumC165757ofArr;
        A00 = AbstractC269016z.A00(enumC165757ofArr);
    }

    public EnumC165757of(String str, int i, int i2) {
        this.f393id = i2;
    }

    public static EnumC165757of valueOf(String str) {
        return (EnumC165757of) Enum.valueOf(EnumC165757of.class, str);
    }

    public static EnumC165757of[] values() {
        return (EnumC165757of[]) A01.clone();
    }
}
