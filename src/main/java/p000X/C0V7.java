package p000X;

import android.view.ViewParent;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0V7, reason: invalid class name */
/* loaded from: classes.dex */
public final /* synthetic */ class C0V7 extends C0L1 implements Function1 {
    public static final C0V7 A00 = new C0V7();

    public C0V7() {
        super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((ViewParent) obj).getParent();
    }
}
