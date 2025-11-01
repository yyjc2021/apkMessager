package p000X;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.resources.p103ui.FbFrameLayout;

/* renamed from: X.7Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154917Le extends FbFrameLayout {
    public LithoView A00;

    public C154917Le(Context context) {
        super(context);
        Context context2 = getContext();
        LithoView lithoView = new LithoView(context2, (AttributeSet) null);
        this.A00 = lithoView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        C24750yX.A0C(context2);
        int iA00 = C0CS.A00(context2, 6.0f);
        layoutParams.setMargins(iA00, iA00, iA00, iA00);
        addView(lithoView, layoutParams);
    }
}
