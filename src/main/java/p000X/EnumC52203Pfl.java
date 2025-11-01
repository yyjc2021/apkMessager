package p000X;

import android.util.SparseArray;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pfl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52203Pfl {
    public static final SparseArray A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC52203Pfl[] A02;
    public static final EnumC52203Pfl A03;
    public static final EnumC52203Pfl A04;
    public static final EnumC52203Pfl A05;
    public static final EnumC52203Pfl A06;
    public static final EnumC52203Pfl A07;
    public static final EnumC52203Pfl A08;
    public static final EnumC52203Pfl A09;
    public static final EnumC52203Pfl A0A;
    public static final EnumC52203Pfl A0B;
    public static final EnumC52203Pfl A0C;
    public final int value;

    static {
        EnumC52203Pfl enumC52203Pfl = new EnumC52203Pfl("MANIFEST_FETCH_END", 0, 1);
        A05 = enumC52203Pfl;
        EnumC52203Pfl enumC52203Pfl2 = new EnumC52203Pfl("PREFETCH_CACHE_EVICT", 1, 4);
        A07 = enumC52203Pfl2;
        EnumC52203Pfl enumC52203Pfl3 = new EnumC52203Pfl("QUALITY_CHANGED", 2, 5);
        A09 = enumC52203Pfl3;
        EnumC52203Pfl enumC52203Pfl4 = new EnumC52203Pfl("SPAN_CHANGED", 3, 6);
        A0B = enumC52203Pfl4;
        EnumC52203Pfl enumC52203Pfl5 = new EnumC52203Pfl("QUALITY_SUMMARY", 4, 7);
        A0A = enumC52203Pfl5;
        EnumC52203Pfl enumC52203Pfl6 = new EnumC52203Pfl("CACHE_ERROR", 5, 8);
        A03 = enumC52203Pfl6;
        EnumC52203Pfl enumC52203Pfl7 = new EnumC52203Pfl("PREFETCH_START", 6, 10);
        A08 = enumC52203Pfl7;
        EnumC52203Pfl enumC52203Pfl8 = new EnumC52203Pfl("DATABASE_FULL", 7, 12);
        A04 = enumC52203Pfl8;
        EnumC52203Pfl enumC52203Pfl9 = new EnumC52203Pfl("MANIFEST_PARSE_ERROR", 8, 13);
        A06 = enumC52203Pfl9;
        EnumC52203Pfl enumC52203Pfl10 = new EnumC52203Pfl("SUGGEST_UNBIND", 9, 14);
        A0C = enumC52203Pfl10;
        EnumC52203Pfl[] enumC52203PflArr = {enumC52203Pfl, enumC52203Pfl2, enumC52203Pfl3, enumC52203Pfl4, enumC52203Pfl5, enumC52203Pfl6, enumC52203Pfl7, enumC52203Pfl8, enumC52203Pfl9, enumC52203Pfl10, new EnumC52203Pfl("CACHED", 10, 16)};
        A02 = enumC52203PflArr;
        C268916y<EnumC52203Pfl> c268916yA00 = AbstractC269016z.A00(enumC52203PflArr);
        A01 = c268916yA00;
        A00 = AbstractC36435HSq.A0f();
        for (EnumC52203Pfl enumC52203Pfl11 : c268916yA00) {
            A00.put(enumC52203Pfl11.value, enumC52203Pfl11);
        }
    }

    public EnumC52203Pfl(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC52203Pfl valueOf(String str) {
        return (EnumC52203Pfl) Enum.valueOf(EnumC52203Pfl.class, str);
    }

    public static EnumC52203Pfl[] values() {
        return (EnumC52203Pfl[]) A02.clone();
    }
}
