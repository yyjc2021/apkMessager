package p000X;

import java.util.HashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2qG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC61312qG {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC61312qG[] A02;
    public static final EnumC61312qG A03;
    public static final EnumC61312qG A04;
    public static final EnumC61312qG A05;
    public static final EnumC61312qG A06;
    public static final EnumC61312qG A07;
    public final int value;

    static {
        EnumC61312qG enumC61312qG = new EnumC61312qG("NONE", 0, 0);
        A04 = enumC61312qG;
        EnumC61312qG enumC61312qG2 = new EnumC61312qG("PREFETCH", 1, 1);
        A05 = enumC61312qG2;
        EnumC61312qG enumC61312qG3 = new EnumC61312qG("FETCH", 2, 2);
        A03 = enumC61312qG3;
        EnumC61312qG enumC61312qG4 = new EnumC61312qG("REFRESH", 3, 3);
        A06 = enumC61312qG4;
        EnumC61312qG enumC61312qG5 = new EnumC61312qG("WARMUP", 4, 4);
        A07 = enumC61312qG5;
        EnumC61312qG[] enumC61312qGArr = {enumC61312qG, enumC61312qG2, enumC61312qG3, enumC61312qG4, enumC61312qG5};
        A02 = enumC61312qGArr;
        A01 = AbstractC269016z.A00(enumC61312qGArr);
        A00 = new HashMap();
        for (EnumC61312qG enumC61312qG6 : values()) {
            A00.put(Integer.valueOf(enumC61312qG6.value), enumC61312qG6);
        }
    }

    public EnumC61312qG(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC61312qG valueOf(String str) {
        return (EnumC61312qG) Enum.valueOf(EnumC61312qG.class, str);
    }

    public static EnumC61312qG[] values() {
        return (EnumC61312qG[]) A02.clone();
    }
}
