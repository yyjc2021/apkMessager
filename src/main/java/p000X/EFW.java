package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class EFW {
    public final C273418w A00 = ECG.A0M();

    public final AbstractC30254EFd A00(Context context, View.OnClickListener onClickListener, U9Q u9q, MigColorScheme migColorScheme, Integer num, String str) {
        C24750yX.A0I(context, migColorScheme);
        C18O.A1N(num, 3, onClickListener);
        if (((C4MQ) C273418w.A0D(this.A00)).Ac4(18312202951875755L)) {
            return new FFu(context, onClickListener, u9q, migColorScheme, str, num.intValue() != 0 ? "android.widget.Button" : null);
        }
        return new ENd(context, onClickListener, u9q, migColorScheme, str, num.intValue() != 0 ? "Button" : "Link");
    }

    public final AbstractC30254EFd A01(Context context, View.OnClickListener onClickListener, MigColorScheme migColorScheme, Integer num) {
        return A00(context, onClickListener, C29V.A07, migColorScheme, num, null);
    }
}
