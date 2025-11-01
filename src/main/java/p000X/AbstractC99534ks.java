package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.4ks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC99534ks {
    public static final void A00(EnumC99524kr enumC99524kr, C99434ki c99434ki, Integer num, Integer num2, String str, String str2) {
        C24750yX.A0I(c99434ki, str);
        Integer num3 = C0RG.A0C;
        Integer num4 = C0RG.A1G;
        C99544kt c99544kt = new C99544kt(num4, num4, C0RG.A00, num3, str);
        c99544kt.A01("fetch_type", C24750yX.A04(enumC99524kr.name()));
        c99544kt.A01(TraceFieldType.Error, str2);
        c99544kt.A01("fail_reason", num != null ? AbstractC47044MbO.A00(num) : null);
        c99544kt.A01(AbstractC44809L6o.A00(414), num2 != null ? AbstractC47043MbN.A00(num2) : null);
        c99434ki.A00(c99544kt.A00());
    }

    public static final void A01(EnumC99524kr enumC99524kr, C99434ki c99434ki, String str) {
        C24750yX.A0G(c99434ki, 0);
        C24750yX.A0G(str, 1);
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A1G;
        C99544kt c99544kt = new C99544kt(num2, num2, num, num, str);
        String lowerCase = enumC99524kr.name().toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        c99544kt.A01("fetch_type", lowerCase);
        c99434ki.A00(c99544kt.A00());
    }

    public static final void A02(C99434ki c99434ki, String str, Map map) {
        C24750yX.A0G(c99434ki, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(map, 2);
        Integer num = C0RG.A01;
        Integer num2 = C0RG.A1G;
        C99544kt c99544kt = new C99544kt(num2, num2, C0RG.A00, num, str);
        String lowerCase = "Contact".toLowerCase(Locale.ROOT);
        C24750yX.A0C(lowerCase);
        c99544kt.A01("fetch_type", lowerCase);
        c99544kt.A01("fetched_fields", new JSONObject(map).toString());
        c99434ki.A00(c99544kt.A00());
    }
}
