package p000X;

import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: X.Hjg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37162Hjg extends SingleLineTransformationMethod {
    public Locale A00;

    @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        CharSequence transformation = super.getTransformation(charSequence, view);
        if (transformation != null) {
            return transformation.toString().toUpperCase(this.A00);
        }
        return null;
    }
}
