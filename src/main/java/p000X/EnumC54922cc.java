package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC54922cc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC54922cc[] A01;
    public static final EnumC54922cc A02;
    public static final EnumC54922cc A03;
    public static final EnumC54922cc A04;
    public static final EnumC54922cc A05;
    public static final EnumC54922cc A06;

    static {
        EnumC54922cc enumC54922cc = new EnumC54922cc("PHOTO", 0);
        A03 = enumC54922cc;
        EnumC54922cc enumC54922cc2 = new EnumC54922cc("MULTI_PHOTO", 1);
        A02 = enumC54922cc2;
        EnumC54922cc enumC54922cc3 = new EnumC54922cc("VIDEO", 2);
        A06 = enumC54922cc3;
        EnumC54922cc enumC54922cc4 = new EnumC54922cc("STICKER", 3);
        A04 = enumC54922cc4;
        EnumC54922cc enumC54922cc5 = new EnumC54922cc("TEXT", 4);
        A05 = enumC54922cc5;
        EnumC54922cc[] enumC54922ccArr = {enumC54922cc, enumC54922cc2, enumC54922cc3, enumC54922cc4, enumC54922cc5, new EnumC54922cc("BIRTHDAY", 5)};
        A01 = enumC54922ccArr;
        A00 = AbstractC269016z.A00(enumC54922ccArr);
    }

    public EnumC54922cc(String str, int i) {
    }

    public static EnumC54922cc valueOf(String str) {
        return (EnumC54922cc) Enum.valueOf(EnumC54922cc.class, str);
    }

    public static EnumC54922cc[] values() {
        return (EnumC54922cc[]) A01.clone();
    }
}
