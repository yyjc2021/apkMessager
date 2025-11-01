package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6SD, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SD {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C6SD[] A02;
    public static final C6SD A03;
    public static final C6SD A04;
    public static final C6SD A05;
    public static final C6SD A06;
    public final int serverValue;

    static {
        C6SD c6sd = new C6SD("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0, -1);
        A06 = c6sd;
        C6SD c6sd2 = new C6SD("DEFAULT", 1, 0);
        A04 = c6sd2;
        C6SD c6sd3 = new C6SD("OVERLAY_PREVIEW", 2, 1);
        A05 = c6sd3;
        C6SD c6sd4 = new C6SD("BELOW_PREVIEW", 3, 2);
        A03 = c6sd4;
        C6SD[] c6sdArr = {c6sd, c6sd2, c6sd3, c6sd4};
        A02 = c6sdArr;
        A01 = AbstractC269016z.A00(c6sdArr);
        C6SD[] c6sdArrValues = values();
        int iA00 = C03S.A00(c6sdArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (C6SD c6sd5 : c6sdArrValues) {
            linkedHashMap.put(Integer.valueOf(c6sd5.serverValue), c6sd5);
        }
        A00 = linkedHashMap;
    }

    public C6SD(String str, int i, int i2) {
        this.serverValue = i2;
    }

    public static C6SD valueOf(String str) {
        return (C6SD) Enum.valueOf(C6SD.class, str);
    }

    public static C6SD[] values() {
        return (C6SD[]) A02.clone();
    }
}
