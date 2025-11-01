package p000X;

/* renamed from: X.MbG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47036MbG {
    public static final void A00(NG9 ng9, C99544kt c99544kt, BTP btp, String str) {
        C24750yX.A0G(btp, 2);
        C48213Mw2 c48213Mw2 = ng9.A07;
        Integer num = (Integer) btp.A00;
        c99544kt.A01("selected_field_tag", NQJ.A02(c48213Mw2, num));
        c99544kt.A01("selected_field_type", str == null ? NQJ.A01(c48213Mw2, ng9.A0D, num) : str);
        if (str == null) {
            str = NQJ.A01(ng9.A07, ng9.A0D, num);
        }
        c99544kt.A01("has_accepted_autofill", String.valueOf(C24750yX.areEqual(str, EnumC99524kr.A03.value) ? ng9.A07.A08.A05 : C24750yX.areEqual(str, EnumC99524kr.A02.value) ? ng9.A07.A08.A06 : C24750yX.areEqual(str, EnumC99524kr.A06.value) ? ng9.A07.A0A.A0B : false));
    }
}
