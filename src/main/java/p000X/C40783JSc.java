package p000X;

import android.content.Context;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.JSc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40783JSc {
    public Context A00;
    public C40640JMi A01;
    public BetterTextView A02;
    public BetterTextView A03;

    public static void A00(C40783JSc c40783JSc) {
        BetterTextView betterTextView = c40783JSc.A02;
        if (betterTextView != null) {
            betterTextView.setSelected(true);
            AbstractC36439HSu.A0z(c40783JSc.A00, betterTextView, C01872._name_removed__res_0x7f18000c);
            betterTextView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
        BetterTextView betterTextView2 = c40783JSc.A03;
        if (betterTextView2 != null) {
            betterTextView2.setSelected(false);
            AbstractC36439HSu.A0z(c40783JSc.A00, betterTextView2, C01872._name_removed__res_0x7f180003);
            betterTextView2.setShadowLayer(2.0f, 2.0f, 2.0f, C01872._name_removed__res_0x7f180052);
        }
    }
}
