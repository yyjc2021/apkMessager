package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Peh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52177Peh {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52177Peh[] A01;
    public static final EnumC52177Peh A02;
    public static final EnumC52177Peh A03;
    public static final EnumC52177Peh A04;
    public static final EnumC52177Peh A05;
    public static final EnumC52177Peh A06;
    public static final EnumC52177Peh A07;
    public static final EnumC52177Peh A08;

    static {
        EnumC52177Peh enumC52177Peh = new EnumC52177Peh("PHOTO", 0);
        A05 = enumC52177Peh;
        EnumC52177Peh enumC52177Peh2 = new EnumC52177Peh("VIDEO", 1);
        A08 = enumC52177Peh2;
        EnumC52177Peh enumC52177Peh3 = new EnumC52177Peh("MULTI_PHOTO", 2);
        A04 = enumC52177Peh3;
        EnumC52177Peh enumC52177Peh4 = new EnumC52177Peh("LINK", 3);
        A03 = enumC52177Peh4;
        EnumC52177Peh enumC52177Peh5 = new EnumC52177Peh("TEXT", 4);
        A07 = enumC52177Peh5;
        EnumC52177Peh enumC52177Peh6 = new EnumC52177Peh("SATP", 5);
        A06 = enumC52177Peh6;
        EnumC52177Peh enumC52177Peh7 = new EnumC52177Peh("INVALID", 6);
        A02 = enumC52177Peh7;
        EnumC52177Peh[] enumC52177PehArr = {enumC52177Peh, enumC52177Peh2, enumC52177Peh3, enumC52177Peh4, enumC52177Peh5, enumC52177Peh6, enumC52177Peh7};
        A01 = enumC52177PehArr;
        A00 = AbstractC269016z.A00(enumC52177PehArr);
    }

    public EnumC52177Peh(String str, int i) {
    }

    public static EnumC52177Peh valueOf(String str) {
        return (EnumC52177Peh) Enum.valueOf(EnumC52177Peh.class, str);
    }

    public static EnumC52177Peh[] values() {
        return (EnumC52177Peh[]) A01.clone();
    }
}
