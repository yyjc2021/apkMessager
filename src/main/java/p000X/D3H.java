package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class D3H {
    public LithoView A00;
    public MigColorScheme A01;
    public final C273418w A03 = C273518x.A00(65574);
    public final C273418w A02 = C273318u.A00(101105);

    public static final SpannableString A00(View.OnClickListener onClickListener, D3H d3h, int i) {
        String str;
        EFW efw = (EFW) C273418w.A0D(d3h.A02);
        LithoView lithoView = d3h.A00;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            Context contextA0B = AbstractC93734aB.A0B(lithoView);
            MigColorScheme migColorScheme = d3h.A01;
            if (migColorScheme != null) {
                AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA0B, onClickListener, migColorScheme, efw);
                C0M4 c0m4 = d3h.A03.A00;
                C0DK c0dk = new C0DK((Resources) c0m4.get());
                c0dk.A02(i);
                return AbstractC22359AkK.A0D(c0dk, abstractC30254EFdA0h, "%1$s", AbstractC93744aC.A0k((Resources) c0m4.get(), 2132035522));
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
