package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function0;

/* renamed from: X.CaF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26244CaF {
    public static final void A00(Context context, MigColorScheme migColorScheme, Integer num, String str, Function0 function0) {
        int iIntValue;
        Resources resources;
        int i;
        Resources resources2;
        int i2;
        String strA0r;
        AbstractC22361AkM.A0y(2, migColorScheme, str, function0);
        C271918d c271918dA00 = C271918d.A00(68401);
        if (!str.equals(C0RG.A00.intValue() != 0 ? "GENAI_REMINDER" : "GENAI_SUBSCRIPTION")) {
            if (!str.equals(C0RG.A01.intValue() != 0 ? "GENAI_REMINDER" : "GENAI_SUBSCRIPTION")) {
                return;
            }
            if (num == null) {
                resources2 = context.getResources();
                i2 = 2132018203;
                strA0r = resources2.getString(i2);
            } else {
                iIntValue = num.intValue();
                resources = context.getResources();
                i = R.plurals._name_removed__res_0x7f12000b;
                strA0r = AbstractC22360AkL.A0r(resources, iIntValue, i);
            }
        } else if (num == null) {
            resources2 = context.getResources();
            i2 = 2132018211;
            strA0r = resources2.getString(i2);
        } else {
            iIntValue = num.intValue();
            resources = context.getResources();
            i = R.plurals._name_removed__res_0x7f12000c;
            strA0r = AbstractC22360AkL.A0r(resources, iIntValue, i);
        }
        c271918dA00.get();
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        c23061AwO.A0P(strA0r);
        c23061AwO.A0B(DialogInterfaceOnClickListenerC27869DBj.A00, 2132018212);
        DDF.A04(c23061AwO, function0, 0, 2132018214);
        c23061AwO.A03();
    }
}
