package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IwE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39869IwE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39869IwE[] A01;
    public static final EnumC39869IwE A02;
    public static final EnumC39869IwE A03;
    public final EnumC39860Iw5 alignment;

    static {
        EnumC39869IwE enumC39869IwE = new EnumC39869IwE(EnumC39860Iw5.A02, "CENTER", 0);
        A02 = enumC39869IwE;
        EnumC39869IwE enumC39869IwE2 = new EnumC39869IwE(EnumC39860Iw5.A03, "TOP", 1);
        A03 = enumC39869IwE2;
        EnumC39869IwE[] enumC39869IwEArr = {enumC39869IwE, enumC39869IwE2};
        A01 = enumC39869IwEArr;
        A00 = AbstractC269016z.A00(enumC39869IwEArr);
    }

    public EnumC39869IwE(EnumC39860Iw5 enumC39860Iw5, String str, int i) {
        this.alignment = enumC39860Iw5;
    }

    public static EnumC39869IwE valueOf(String str) {
        return (EnumC39869IwE) Enum.valueOf(EnumC39869IwE.class, str);
    }

    public static EnumC39869IwE[] values() {
        return (EnumC39869IwE[]) A01.clone();
    }
}
