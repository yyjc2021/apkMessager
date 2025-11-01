package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56749SUj {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56749SUj[] A01;
    public static final EnumC56749SUj A02;
    public static final EnumC56749SUj A03;
    public final float size;
    public final float strokeWidth;

    static {
        EnumC56749SUj enumC56749SUj = new EnumC56749SUj("SIZE_24", 24.0f, 2.0f, 0);
        A03 = enumC56749SUj;
        EnumC56749SUj enumC56749SUj2 = new EnumC56749SUj("SIZE_16", 16.0f, 1.5f, 1);
        A02 = enumC56749SUj2;
        EnumC56749SUj[] enumC56749SUjArr = {enumC56749SUj, enumC56749SUj2};
        A01 = enumC56749SUjArr;
        A00 = AbstractC269016z.A00(enumC56749SUjArr);
    }

    public EnumC56749SUj(String str, float f, float f2, int i) {
        this.size = f;
        this.strokeWidth = f2;
    }

    public static EnumC56749SUj valueOf(String str) {
        return (EnumC56749SUj) Enum.valueOf(EnumC56749SUj.class, str);
    }

    public static EnumC56749SUj[] values() {
        return (EnumC56749SUj[]) A01.clone();
    }
}
