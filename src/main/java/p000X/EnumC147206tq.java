package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6tq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC147206tq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC147206tq[] A01;
    public static final EnumC147206tq A02;
    public static final EnumC147206tq A03;
    public static final EnumC147206tq A04;
    public static final EnumC147206tq A05;

    static {
        EnumC147206tq enumC147206tq = new EnumC147206tq("GENERATED_STICKERS_EMPLOYEE_DISCLOSURE", 0);
        A03 = enumC147206tq;
        EnumC147206tq enumC147206tq2 = new EnumC147206tq("GENERATED_STICKERS_PUBLIC_TEST_DISCLOSURE", 1);
        A05 = enumC147206tq2;
        EnumC147206tq enumC147206tq3 = new EnumC147206tq("GENERATED_STICKERS_E2EE_PUBLIC_TEST_DISCLOSURE", 2);
        A02 = enumC147206tq3;
        EnumC147206tq enumC147206tq4 = new EnumC147206tq("GENERATED_STICKERS_META_AI_DISCLOSURE", 3);
        A04 = enumC147206tq4;
        EnumC147206tq[] enumC147206tqArr = {enumC147206tq, enumC147206tq2, enumC147206tq3, enumC147206tq4};
        A01 = enumC147206tqArr;
        A00 = AbstractC269016z.A00(enumC147206tqArr);
    }

    public EnumC147206tq(String str, int i) {
    }

    public static EnumC147206tq valueOf(String str) {
        return (EnumC147206tq) Enum.valueOf(EnumC147206tq.class, str);
    }

    public static EnumC147206tq[] values() {
        return (EnumC147206tq[]) A01.clone();
    }
}
