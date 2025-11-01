package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC126355x0 {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC126355x0[] A02;
    public static final EnumC126355x0 A03;
    public static final EnumC126355x0 A04;
    public static final EnumC126355x0 A05;
    public static final EnumC126355x0 A06;
    public final String value;

    static {
        EnumC126355x0 enumC126355x0 = new EnumC126355x0("MP_CORE_APP_ADMIN", 0, "mp_caa");
        A04 = enumC126355x0;
        EnumC126355x0 enumC126355x02 = new EnumC126355x0("MP_LIMITED_ACCESS_ROLE", 1, "mp_lar");
        A05 = enumC126355x02;
        EnumC126355x0 enumC126355x03 = new EnumC126355x0("PAGE_ADMIN", 2, "page_admin");
        A06 = enumC126355x03;
        EnumC126355x0 enumC126355x04 = new EnumC126355x0("ADDITIONAL_PROFILE", 3, "additional_profile");
        A03 = enumC126355x04;
        EnumC126355x0[] enumC126355x0Arr = {enumC126355x0, enumC126355x02, enumC126355x03, enumC126355x04, new EnumC126355x0("SOAP_OWNER", 4, "soap_owner")};
        A02 = enumC126355x0Arr;
        A01 = AbstractC269016z.A00(enumC126355x0Arr);
        EnumC126355x0[] enumC126355x0ArrValues = values();
        int iA00 = C03S.A00(enumC126355x0ArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC126355x0 enumC126355x05 : enumC126355x0ArrValues) {
            linkedHashMap.put(enumC126355x05.value, enumC126355x05);
        }
        A00 = linkedHashMap;
    }

    public EnumC126355x0(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC126355x0 valueOf(String str) {
        return (EnumC126355x0) Enum.valueOf(EnumC126355x0.class, str);
    }

    public static EnumC126355x0[] values() {
        return (EnumC126355x0[]) A02.clone();
    }
}
