package p000X;

import android.graphics.Matrix;
import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kp9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44011Kp9 extends C0RQ implements Function2 {
    public static final C44011Kp9 A00 = new C44011Kp9();

    public C44011Kp9() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ((Matrix) obj2).set(((View) obj).getMatrix());
        return C0Es.A00;
    }
}
