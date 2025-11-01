package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39835Ivg {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39835Ivg[] A01;
    public static final EnumC39835Ivg A02;
    public static final EnumC39835Ivg A03;
    public static final EnumC39835Ivg A04;
    public static final EnumC39835Ivg A05;
    public static final EnumC39835Ivg A06;
    public static final EnumC39835Ivg A07;
    public static final EnumC39835Ivg A08;

    static {
        EnumC39835Ivg enumC39835Ivg = new EnumC39835Ivg("NONE", 0);
        A02 = enumC39835Ivg;
        EnumC39835Ivg enumC39835Ivg2 = new EnumC39835Ivg("SHOW_EXIT_DIALOG", 1);
        A04 = enumC39835Ivg2;
        EnumC39835Ivg enumC39835Ivg3 = new EnumC39835Ivg("SHOW_EFFECT_LOAD_FAILURE_DIALOG", 2);
        A03 = enumC39835Ivg3;
        EnumC39835Ivg enumC39835Ivg4 = new EnumC39835Ivg("SHOW_UPLOAD_FAILURE_DIALOG", 3);
        A08 = enumC39835Ivg4;
        EnumC39835Ivg enumC39835Ivg5 = new EnumC39835Ivg("SHOW_RESTART_ONBOARDING_DIALOG", 4);
        A07 = enumC39835Ivg5;
        EnumC39835Ivg enumC39835Ivg6 = new EnumC39835Ivg("SHOW_PREVIEW_FAILURE_DIALOG", 5);
        A06 = enumC39835Ivg6;
        EnumC39835Ivg enumC39835Ivg7 = new EnumC39835Ivg("SHOW_PHOTO_VALIDATION_FAILURE_DIALOG", 6);
        A05 = enumC39835Ivg7;
        EnumC39835Ivg[] enumC39835IvgArr = {enumC39835Ivg, enumC39835Ivg2, enumC39835Ivg3, enumC39835Ivg4, enumC39835Ivg5, enumC39835Ivg6, enumC39835Ivg7};
        A01 = enumC39835IvgArr;
        A00 = AbstractC269016z.A00(enumC39835IvgArr);
    }

    public EnumC39835Ivg(String str, int i) {
    }

    public static EnumC39835Ivg valueOf(String str) {
        return (EnumC39835Ivg) Enum.valueOf(EnumC39835Ivg.class, str);
    }

    public static EnumC39835Ivg[] values() {
        return (EnumC39835Ivg[]) A01.clone();
    }
}
