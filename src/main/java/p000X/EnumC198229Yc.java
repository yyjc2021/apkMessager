package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC198229Yc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC198229Yc[] A01;
    public static final EnumC198229Yc A02;
    public static final EnumC198229Yc A03;
    public static final EnumC198229Yc A04;
    public static final EnumC198229Yc A05;
    public static final EnumC198229Yc A06;
    public static final EnumC198229Yc A07;
    public static final EnumC198229Yc A08;
    public static final EnumC198229Yc A09;
    public static final EnumC198229Yc A0A;
    public final AbstractC89774Gq fileDescriptor;
    public final String fileName;
    public final float earpieceVolume = 0.25f;
    public final float speakerVolume = 0.6f;
    public final float headsetVolume = 0.25f;

    static {
        EnumC198229Yc enumC198229Yc = new EnumC198229Yc(AbstractC205159oI.A01, "VOICEMAIL_PROMPT_DEFAULT", "Voicemail_Prompt_Default", 0);
        A03 = enumC198229Yc;
        EnumC198229Yc enumC198229Yc2 = new EnumC198229Yc(AbstractC205159oI.A02, "VOICEMAIL_PROMPT_EN", "Voicemail_Prompt_EN", 1);
        A04 = enumC198229Yc2;
        EnumC198229Yc enumC198229Yc3 = new EnumC198229Yc(AbstractC205159oI.A03, "VOICEMAIL_PROMPT_ES", "Voicemail_Prompt_ES", 2);
        A05 = enumC198229Yc3;
        EnumC198229Yc enumC198229Yc4 = new EnumC198229Yc(AbstractC205159oI.A04, "VOICEMAIL_PROMPT_FR", "Voicemail_Prompt_FR", 3);
        A06 = enumC198229Yc4;
        EnumC198229Yc enumC198229Yc5 = new EnumC198229Yc(AbstractC205159oI.A00, "VOICEMAIL_PROMPT_DE", "Voicemail_Prompt_DE", 4);
        A02 = enumC198229Yc5;
        EnumC198229Yc enumC198229Yc6 = new EnumC198229Yc(AbstractC205159oI.A05, "VOICEMAIL_PROMPT_HI", "Voicemail_Prompt_HI", 5);
        A07 = enumC198229Yc6;
        EnumC198229Yc enumC198229Yc7 = new EnumC198229Yc(AbstractC205159oI.A06, "VOICEMAIL_PROMPT_IT", "Voicemail_Prompt_IT", 6);
        A08 = enumC198229Yc7;
        EnumC198229Yc enumC198229Yc8 = new EnumC198229Yc(AbstractC205159oI.A07, "VOICEMAIL_PROMPT_PT", "Voicemail_Prompt_PT", 7);
        A09 = enumC198229Yc8;
        EnumC198229Yc enumC198229Yc9 = new EnumC198229Yc(AbstractC205159oI.A08, "VOICEMAIL_PROMPT_VI", "Voicemail_Prompt_VI", 8);
        A0A = enumC198229Yc9;
        EnumC198229Yc[] enumC198229YcArr = {enumC198229Yc, enumC198229Yc2, enumC198229Yc3, enumC198229Yc4, enumC198229Yc5, enumC198229Yc6, enumC198229Yc7, enumC198229Yc8, enumC198229Yc9};
        A01 = enumC198229YcArr;
        A00 = AbstractC269016z.A00(enumC198229YcArr);
    }

    public EnumC198229Yc(AbstractC89774Gq abstractC89774Gq, String str, String str2, int i) {
        this.fileDescriptor = abstractC89774Gq;
        this.fileName = str2;
    }

    public static EnumC198229Yc valueOf(String str) {
        return (EnumC198229Yc) Enum.valueOf(EnumC198229Yc.class, str);
    }

    public static EnumC198229Yc[] values() {
        return (EnumC198229Yc[]) A01.clone();
    }
}
