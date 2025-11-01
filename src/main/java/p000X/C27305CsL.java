package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.CsL */
/* loaded from: classes6.dex */
public final class C27305CsL {
    public FbUserSession A00;
    public C273418w A01;
    public C5Qk A02;
    public InterfaceC880948m A03;
    public InterfaceC880948m A04;

    public static final C194929Hh A00(Context context, C9YZ c9yz, Integer num) {
        int i;
        String string;
        int iIntValue;
        int i2;
        int iOrdinal = c9yz.ordinal();
        if (iOrdinal != 8) {
            if (iOrdinal == 10) {
                i2 = 2132019594;
            } else if (iOrdinal == 11) {
                i2 = 2132019598;
            } else if (iOrdinal != 9) {
                string = "";
            } else {
                i2 = 2132019600;
            }
            string = AbstractC08530Ft.A01(context).getString(i2);
        } else {
            if (num == null || (iIntValue = num.intValue()) <= 0) {
                i = 2132019595;
            } else if (iIntValue < 10) {
                string = C18O.A0f(context, num, 2132019597);
            } else {
                i = 2132019596;
            }
            string = context.getString(i);
        }
        C24750yX.A0F(string);
        return new C194929Hh(null, iOrdinal != 8 ? iOrdinal != 10 ? iOrdinal != 11 ? iOrdinal != 9 ? null : EnumC78663l7.A1F : EnumC78663l7.A0P : EnumC78663l7.A0G : EnumC78663l7.A1G, c9yz, null, string, null, null, null, null, 760, -1L);
    }
}
