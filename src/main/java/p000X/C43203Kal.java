package p000X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.Kal, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43203Kal implements Comparator {
    public static final C43203Kal A00 = new C43203Kal();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        View view = (View) obj;
        View view2 = (View) obj2;
        C24750yX.A0I(view, view2);
        return view.getLeft() - view2.getLeft();
    }
}
