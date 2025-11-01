package p000X;

import android.widget.ImageView;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.JWa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40874JWa {
    public ImageView A00;
    public C45801zo A01;
    public FbTextView A02;

    private final void A00(int i) {
        this.A00.setImageDrawable(this.A01.A01(i, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(String str) {
        FbTextView fbTextView;
        int i;
        if (JFZ.A00(str) != null) {
            EnumC39804IvB enumC39804IvBA00 = JFZ.A00(str);
            if (enumC39804IvBA00 != null) {
                int iOrdinal = enumC39804IvBA00.ordinal();
                if (iOrdinal != 2) {
                    if (iOrdinal == 0) {
                        A00(C01903.fb_ic_hd_24);
                        fbTextView = this.A02;
                        i = 2132035232;
                    } else if (iOrdinal == 1) {
                        A00(C01903.fb_ic_sd_24);
                        fbTextView = this.A02;
                        i = 2132035234;
                    } else if (iOrdinal == 3) {
                        A00(C01892.data_saver);
                        fbTextView = this.A02;
                        i = 2132035230;
                    }
                }
            }
            A00(C01903.fb_ic_camcorder_24);
            this.A02.setText(str);
            return;
        }
        A00(C01892.auto);
        fbTextView = this.A02;
        i = 2132035223;
        fbTextView.setText(i);
    }
}
