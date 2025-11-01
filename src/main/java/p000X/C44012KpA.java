package p000X;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KpA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44012KpA extends C0RQ implements Function2 {
    public static final C44012KpA A00 = new C44012KpA();

    public C44012KpA() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        C24750yX.A0G(view, 0);
        view.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }
}
