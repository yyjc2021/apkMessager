package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.facebook.common.dextricks.Constants;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: X.Hfx */
/* loaded from: classes8.dex */
public final class C36947Hfx extends AbstractC40277J7w {
    public final C0A1 A00;
    public final boolean A01;
    public final boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C36947Hfx(View view, C0A1 c0a1) {
        int color;
        boolean z;
        this.A00 = c0a1;
        boolean zA1N = AnonymousClass001.A1N(view.getSystemUiVisibility() & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        this.A02 = zA1N;
        C125895wF c125895wF = BottomSheetBehavior.A02(view).A0K;
        ColorStateList backgroundTintList = c125895wF != null ? c125895wF.A00.A0B : view.getBackgroundTintList();
        if (backgroundTintList != null) {
            color = backgroundTintList.getDefaultColor();
        } else {
            if (!(view.getBackground() instanceof ColorDrawable)) {
                this.A01 = zA1N;
                return;
            }
            color = ((ColorDrawable) view.getBackground()).getColor();
        }
        if (color != 0) {
            z = AbstractC43351vP.A00(color) > 0.5d;
        }
        this.A01 = z;
    }

    public static void A00(View view, C36947Hfx c36947Hfx) {
        int top = view.getTop();
        C08290Eo c08290Eo = c36947Hfx.A00.A00;
        if (top < c08290Eo.A0B().A03) {
            boolean z = c36947Hfx.A01;
            int systemUiVisibility = view.getSystemUiVisibility();
            int i = systemUiVisibility & (-8193);
            if (z) {
                i = systemUiVisibility | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            }
            view.setSystemUiVisibility(i);
            AbstractC36438HSt.A1C(view, view.getPaddingLeft(), AbstractC36435HSq.A0N(view, c08290Eo.A0B().A03));
            return;
        }
        if (view.getTop() != 0) {
            boolean z2 = c36947Hfx.A02;
            int systemUiVisibility2 = view.getSystemUiVisibility();
            int i2 = systemUiVisibility2 & (-8193);
            if (z2) {
                i2 = systemUiVisibility2 | Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
            }
            view.setSystemUiVisibility(i2);
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }
}
