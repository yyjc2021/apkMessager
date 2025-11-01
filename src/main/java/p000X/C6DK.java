package p000X;

import org.json.JSONObject;

/* renamed from: X.6DK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6DK {
    public static final EnumC125845w6 A00(C188558ug c188558ug) {
        JSONObject jSONObject = c188558ug.A00;
        if (!jSONObject.isNull("target_type")) {
            int iOptInt = jSONObject.optInt("target_type");
            if (Integer.valueOf(iOptInt) != null) {
                for (EnumC125845w6 enumC125845w6 : EnumC125845w6.values()) {
                    if (C24750yX.A01(enumC125845w6.mValue, iOptInt) == 0) {
                        return enumC125845w6;
                    }
                }
            }
        }
        return null;
    }

    public static final C2ZY A01(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                return C2ZY.A07;
            }
            if (iIntValue == 2) {
                return C2ZY.A08;
            }
            if (iIntValue == 4) {
                return C2ZY.A03;
            }
            if (iIntValue == 5) {
                return C2ZY.A04;
            }
        }
        return C2ZY.A05;
    }

    public static final boolean A02(InterfaceC165077nI interfaceC165077nI, int i) {
        return interfaceC165077nI.BCz(i) != 0;
    }
}
