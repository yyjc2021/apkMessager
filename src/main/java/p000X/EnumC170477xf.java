package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC170477xf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC170477xf[] A01;
    public static final EnumC170477xf A02;
    public static final EnumC170477xf A03;
    public static final EnumC170477xf A04;
    public static final EnumC170477xf A05;
    public static final EnumC170477xf A06;
    public static final EnumC170477xf A07;
    public static final EnumC170477xf A08;
    public static final EnumC170477xf A09;
    public static final EnumC170477xf A0A;

    static {
        EnumC170477xf enumC170477xf = new EnumC170477xf("THREAD_DETERMINISTIC_ENTRYPOINT", 0);
        A08 = enumC170477xf;
        EnumC170477xf enumC170477xf2 = new EnumC170477xf("INBOX_SUMMARIZE_WITH_META_AI", 1);
        A03 = enumC170477xf2;
        EnumC170477xf enumC170477xf3 = new EnumC170477xf("THREAD_SUMMARIZE_WITH_META_AI", 2);
        A09 = enumC170477xf3;
        EnumC170477xf enumC170477xf4 = new EnumC170477xf("WRITE_WITH_META_AI", 3);
        A0A = enumC170477xf4;
        EnumC170477xf enumC170477xf5 = new EnumC170477xf("MESSAGE_PSI", 4);
        A07 = enumC170477xf5;
        EnumC170477xf enumC170477xf6 = new EnumC170477xf("CONTEXTUAL_META_AI_INVOCATION", 5);
        A02 = enumC170477xf6;
        EnumC170477xf enumC170477xf7 = new EnumC170477xf("MARKETPLACE_META_AI_BUYER_AI_QUESTION_PILL", 6);
        A05 = enumC170477xf7;
        EnumC170477xf enumC170477xf8 = new EnumC170477xf("MARKETPLACE_META_AI_BULK_SMART_REPLY_PILL", 7);
        A04 = enumC170477xf8;
        EnumC170477xf enumC170477xf9 = new EnumC170477xf("MARKETPLACE_META_AI_SAFE_MEETUP_PILL", 8);
        A06 = enumC170477xf9;
        EnumC170477xf[] enumC170477xfArr = {enumC170477xf, enumC170477xf2, enumC170477xf3, enumC170477xf4, enumC170477xf5, enumC170477xf6, enumC170477xf7, enumC170477xf8, enumC170477xf9};
        A01 = enumC170477xfArr;
        A00 = AbstractC269016z.A00(enumC170477xfArr);
    }

    public EnumC170477xf(String str, int i) {
    }

    public static EnumC170477xf valueOf(String str) {
        return (EnumC170477xf) Enum.valueOf(EnumC170477xf.class, str);
    }

    public static EnumC170477xf[] values() {
        return (EnumC170477xf[]) A01.clone();
    }
}
