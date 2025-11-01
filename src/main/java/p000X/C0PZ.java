package p000X;

import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0PZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0PZ extends C0RQ implements Function1 {
    public static final C0PZ A00 = new C0PZ();

    public C0PZ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ViewGroup viewGroup;
        View view = (View) obj;
        if (!(view instanceof ViewGroup) || (viewGroup = (ViewGroup) view) == null) {
            return null;
        }
        return new C10280Oz(viewGroup);
    }
}
