package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* renamed from: X.Pff */
/* loaded from: classes10.dex */
public final class EnumC52197Pff extends Enum {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC52197Pff[] A02;
    public static final EnumC52197Pff A03;

    @Deprecated(message = "Specify FoA App")
    public static final EnumC52197Pff A04;
    public static final EnumC52197Pff A05;
    public static final EnumC52197Pff A06;
    public static final EnumC52197Pff A07;
    public static final EnumC52197Pff A08;
    public final int nodeId;

    static {
        EnumC52197Pff enumC52197Pff = new EnumC52197Pff("WRIST", 0, 25);
        A08 = enumC52197Pff;
        EnumC52197Pff enumC52197Pff2 = new EnumC52197Pff("GLASSES", 1, 50);
        A03 = enumC52197Pff2;
        EnumC52197Pff enumC52197Pff3 = new EnumC52197Pff("MOBILE", 2, 75);
        A04 = enumC52197Pff3;
        EnumC52197Pff enumC52197Pff4 = new EnumC52197Pff("MOBILE_MESSENGER", 3, 100);
        A06 = enumC52197Pff4;
        EnumC52197Pff enumC52197Pff5 = new EnumC52197Pff("MOBILE_WHATSAPP", 4, 101);
        A07 = enumC52197Pff5;
        EnumC52197Pff enumC52197Pff6 = new EnumC52197Pff("MOBILE_INSTAGRAM", 5, 102);
        A05 = enumC52197Pff6;
        EnumC52197Pff[] enumC52197PffArr = {enumC52197Pff, enumC52197Pff2, enumC52197Pff3, enumC52197Pff4, enumC52197Pff5, enumC52197Pff6};
        A02 = enumC52197PffArr;
        A01 = AbstractC269016z.A00(enumC52197PffArr);
        EnumC52197Pff[] enumC52197PffArrValues = values();
        int iA00 = C03S.A00(enumC52197PffArrValues.length);
        if (iA00 < 16) {
            iA00 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00);
        for (EnumC52197Pff enumC52197Pff7 : enumC52197PffArrValues) {
            C18N.A1M(enumC52197Pff7, linkedHashMap, enumC52197Pff7.nodeId);
        }
        A00 = linkedHashMap;
    }

    public EnumC52197Pff(String str, int i, int i2) {
        super(str, i);
        this.nodeId = i2;
    }

    public static EnumC52197Pff valueOf(String str) {
        return (EnumC52197Pff) Enum.valueOf(EnumC52197Pff.class, str);
    }

    public static EnumC52197Pff[] values() {
        return (EnumC52197Pff[]) A02.clone();
    }
}
