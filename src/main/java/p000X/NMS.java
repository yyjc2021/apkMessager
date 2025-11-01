package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class NMS {
    public static final void A00(EnumC99524kr enumC99524kr, EnumC46598MHg enumC46598MHg, C99434ki c99434ki, BTK btk, Integer num, Integer num2, Integer num3, String str, String str2, String str3, List list) {
        C24750yX.A0I(c99434ki, str);
        AbstractC93744aC.A1L(enumC46598MHg, 9, num3);
        if (enumC46598MHg == EnumC46598MHg.A08 && num3 == C0RG.A0C) {
            return;
        }
        C99544kt c99544kt = new C99544kt(C0RG.A0u, C0RG.A0N, C0RG.A00, C0RG.A0C, str);
        A03(enumC99524kr, c99544kt, list, str2);
        c99544kt.A01(TraceFieldType.Error, str3);
        c99544kt.A01("fail_reason", num != null ? AbstractC47044MbO.A00(num) : null);
        c99544kt.A01("fail_description", num2 != null ? AbstractC47043MbN.A00(num2) : null);
        c99544kt.A01(Property.SYMBOL_Z_ORDER_SOURCE, enumC46598MHg.value);
        c99544kt.A01("request_type", AbstractC47049MbT.A00(num3));
        if (btk != null) {
            Integer num4 = (Integer) btk.A02;
            c99544kt.A01("bottomsheet_variant", num4 != null ? N4b.A00(num4) : null);
        }
        AbstractC44810L6p.A1D(c99544kt, c99434ki);
    }

    public static final void A01(EnumC99524kr enumC99524kr, EnumC46598MHg enumC46598MHg, C99434ki c99434ki, BTK btk, Integer num, String str, String str2, List list) {
        C24750yX.A0I(c99434ki, str);
        C24750yX.A0G(num, 6);
        if (enumC46598MHg == EnumC46598MHg.A08 && num == C0RG.A0C) {
            return;
        }
        Integer num2 = C0RG.A00;
        C99544kt c99544kt = new C99544kt(C0RG.A0u, C0RG.A0N, num2, num2, str);
        A03(enumC99524kr, c99544kt, list, str2);
        c99544kt.A01(Property.SYMBOL_Z_ORDER_SOURCE, enumC46598MHg.value);
        c99544kt.A01("request_type", AbstractC47049MbT.A00(num));
        if (btk != null) {
            Integer num3 = (Integer) btk.A02;
            c99544kt.A01("bottomsheet_variant", num3 != null ? N4b.A00(num3) : null);
        }
        AbstractC44810L6p.A1D(c99544kt, c99434ki);
    }

    public static final void A02(EnumC99524kr enumC99524kr, EnumC46598MHg enumC46598MHg, C99434ki c99434ki, BTK btk, Integer num, String str, String str2, List list, boolean z) {
        C24750yX.A0I(c99434ki, str);
        AbstractC22360AkL.A1P(enumC46598MHg, num);
        if (enumC46598MHg == EnumC46598MHg.A08 && num == C0RG.A0C) {
            return;
        }
        C99544kt c99544kt = new C99544kt(C0RG.A0u, C0RG.A0N, C0RG.A00, C0RG.A01, str);
        A03(enumC99524kr, c99544kt, list, str2);
        c99544kt.A01("should_show_toast", String.valueOf(z));
        c99544kt.A01(Property.SYMBOL_Z_ORDER_SOURCE, enumC46598MHg.value);
        c99544kt.A01("request_type", AbstractC47049MbT.A00(num));
        if (btk != null) {
            Integer num2 = (Integer) btk.A02;
            c99544kt.A01("bottomsheet_variant", num2 != null ? N4b.A00(num2) : null);
        }
        AbstractC44810L6p.A1D(c99544kt, c99434ki);
    }

    public static void A03(EnumC99524kr enumC99524kr, C99544kt c99544kt, Object obj, String str) {
        c99544kt.A01("save_type", enumC99524kr.value);
        c99544kt.A01("ent_id", str);
        c99544kt.A01("fields_to_save", obj.toString());
    }
}
