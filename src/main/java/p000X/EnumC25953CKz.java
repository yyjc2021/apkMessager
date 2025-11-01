package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25953CKz {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC25953CKz[] A02;
    public static final EnumC25953CKz A03;
    public static final EnumC25953CKz A04;
    public final String status;

    static {
        EnumC25953CKz enumC25953CKz = new EnumC25953CKz("SUCCESS", 0, "SUCCESS");
        A04 = enumC25953CKz;
        EnumC25953CKz enumC25953CKz2 = new EnumC25953CKz("FAILED", 1, "FAILED");
        A03 = enumC25953CKz2;
        EnumC25953CKz[] enumC25953CKzArr = {enumC25953CKz, enumC25953CKz2};
        A02 = enumC25953CKzArr;
        A01 = AbstractC269016z.A00(enumC25953CKzArr);
        EnumC25953CKz[] enumC25953CKzArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(enumC25953CKzArrValues.length));
        for (EnumC25953CKz enumC25953CKz3 : enumC25953CKzArrValues) {
            linkedHashMapA0s.put(enumC25953CKz3.name(), enumC25953CKz3);
        }
        A00 = linkedHashMapA0s;
    }

    public EnumC25953CKz(String str, int i, String str2) {
        this.status = str2;
    }

    public static EnumC25953CKz valueOf(String str) {
        return (EnumC25953CKz) Enum.valueOf(EnumC25953CKz.class, str);
    }

    public static EnumC25953CKz[] values() {
        return (EnumC25953CKz[]) A02.clone();
    }
}
