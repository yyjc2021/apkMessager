package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pei, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52178Pei {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52178Pei[] A01;
    public static final EnumC52178Pei A02;
    public static final EnumC52178Pei A03;
    public static final EnumC52178Pei A04;
    public static final EnumC52178Pei A05;
    public static final EnumC52178Pei A06;
    public static final EnumC52178Pei A07;
    public static final EnumC52178Pei A08;

    static {
        EnumC52178Pei enumC52178Pei = new EnumC52178Pei("DEFAULT", 0);
        A02 = enumC52178Pei;
        EnumC52178Pei enumC52178Pei2 = new EnumC52178Pei("SIMPLE", 1);
        A06 = enumC52178Pei2;
        EnumC52178Pei enumC52178Pei3 = new EnumC52178Pei("TAGGING", 2);
        A07 = enumC52178Pei3;
        EnumC52178Pei enumC52178Pei4 = new EnumC52178Pei("MUSIC", 3);
        A03 = enumC52178Pei4;
        EnumC52178Pei enumC52178Pei5 = new EnumC52178Pei("MVA_TEXT_TRANSCRIPTIONS", 4);
        A05 = enumC52178Pei5;
        EnumC52178Pei enumC52178Pei6 = new EnumC52178Pei("MVA_AUDIO_DESCRIPTIONS", 5);
        A04 = enumC52178Pei6;
        EnumC52178Pei enumC52178Pei7 = new EnumC52178Pei("TEXT", 6);
        A08 = enumC52178Pei7;
        EnumC52178Pei[] enumC52178PeiArr = {enumC52178Pei, enumC52178Pei2, enumC52178Pei3, enumC52178Pei4, enumC52178Pei5, enumC52178Pei6, enumC52178Pei7};
        A01 = enumC52178PeiArr;
        A00 = AbstractC269016z.A00(enumC52178PeiArr);
    }

    public EnumC52178Pei(String str, int i) {
    }

    public static EnumC52178Pei valueOf(String str) {
        return (EnumC52178Pei) Enum.valueOf(EnumC52178Pei.class, str);
    }

    public static EnumC52178Pei[] values() {
        return (EnumC52178Pei[]) A01.clone();
    }
}
