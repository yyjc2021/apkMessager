package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;

@Deprecated
/* renamed from: X.Jyc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42157Jyc implements TransformationMethod {
    public final Locale A00;

    @NeverInline
    public C42157Jyc(Resources resources) {
        this.A00 = resources.getConfiguration().locale;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.A00);
        }
        return null;
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z, int i, Rect rect) {
    }
}
