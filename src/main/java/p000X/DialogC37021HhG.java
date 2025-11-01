package p000X;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.common.dextricks.StringTreeSet;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HhG */
/* loaded from: classes8.dex */
public final class DialogC37021HhG extends Dialog {
    public static final int A02 = Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, 28, 43, 51);
    public int A00;
    public Function1 A01;

    public static int A00(Dialog dialog, float f) {
        Context context = dialog.getContext();
        C24750yX.A0C(context);
        return (int) AbstractC41124JcZ.A00(context, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.HhG, android.app.Dialog] */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        ProgressBar progressBar;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.clearFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
            ECG.A1A(window.getDecorView(), A00(this, 104.0f), A00(this, 104.0f));
        }
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        Function1 function1 = this.A01;
        if (function1 != null) {
            Context context = getContext();
            C24750yX.A0C(context);
            ?? r5 = (View) function1.invoke(context);
            progressBar = r5;
            if (r5 == 0) {
                ProgressBar progressBar2 = new ProgressBar(getContext());
                progressBar2.setIndeterminateTintList(ColorStateList.valueOf(-1));
                progressBar = progressBar2;
            }
        }
        GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
        gradientDrawableA0c.setColor(this.A00);
        Context context2 = getContext();
        C24750yX.A0C(context2);
        gradientDrawableA0c.setCornerRadius(AbstractC41124JcZ.A00(context2, 24.0f));
        constraintLayout.setBackground(gradientDrawableA0c);
        int iA00 = A00(this, 24.0f);
        C125605vf c125605vf = new C125605vf(iA00, iA00);
        c125605vf.A0u = 0;
        c125605vf.A0F = 0;
        c125605vf.A0X = 0;
        c125605vf.A0q = 0;
        constraintLayout.addView(progressBar, c125605vf);
        setContentView(constraintLayout, new ViewGroup.LayoutParams(A00(this, 104.0f), A00(this, 104.0f)));
        setCancelable(false);
    }
}
