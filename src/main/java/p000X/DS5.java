package p000X;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MenuItem;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class DS5 implements S2B {
    public final /* synthetic */ MigColorScheme A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ Function2 A03;

    public DS5(MigColorScheme migColorScheme, String str, List list, Function2 function2) {
        this.A03 = function2;
        this.A01 = str;
        this.A00 = migColorScheme;
        this.A02 = list;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        CharSequence charSequence;
        C24750yX.A0G(view, 0);
        Function2 function2 = this.A03;
        String str = this.A01;
        MigColorScheme migColorScheme = this.A00;
        List list = this.A02;
        EOX eoxA01 = AbstractC22359AkK.A0f().A01(view, migColorScheme);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            CTY cty = (CTY) obj;
            boolean z = cty.A02;
            if (z) {
                charSequence = cty.A00;
            } else {
                SpannableString spannableString = new SpannableString(cty.A00);
                spannableString.setSpan(new ForegroundColorSpan(migColorScheme.Ak8()), 0, spannableString.length(), 33);
                charSequence = spannableString;
            }
            MenuItem menuItemAdd = eoxA01.A04.add(0, i, 0, charSequence);
            if (z) {
                menuItemAdd.setOnMenuItemClickListener(new DEf(cty, 4));
            }
            i = i2;
        }
        eoxA01.A01();
        function2.invoke(str, eoxA01);
    }
}
