package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;

/* renamed from: X.Caf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26270Caf {
    public static final CharSequence A00(Context context, C0X0 c0x0, String str, boolean z) throws Resources.NotFoundException {
        int i;
        Object[] objArr;
        Resources resourcesA0F = C18N.A0F(context);
        if (z) {
            i = 2132025975;
            objArr = new Object[]{"Meta AI"};
        } else {
            if (str == null) {
                str = "";
            }
            i = 2132025838;
            objArr = new Object[]{str, "Meta AI"};
        }
        String string = resourcesA0F.getString(i, objArr);
        C24750yX.A0F(string);
        C272118f.A01(67762);
        if (C34781ei.A01().A00() == C0RG.A01) {
            if (!((C1YA) C272118f.A01(67656)).A00()) {
                int iA08 = AbstractC18130li.A08(string, "Meta AI", 0, false);
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(AbstractC22352AkD.A0h(context, new ViewOnClickListenerC34508Gag(context, c0x0, 3), AbstractC93754aD.A0Y(context), AbstractC165627oS.A0p()), iA08, iA08 + 7, 33);
                return spannableString;
            }
        }
        return string;
    }
}
