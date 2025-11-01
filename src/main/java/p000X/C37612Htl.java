package p000X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.Htl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37612Htl extends AbstractC42320K2z {
    @Override // p000X.InterfaceC44413KwH
    public float AqN(View view, ViewGroup viewGroup) {
        int layoutDirection = viewGroup.getLayoutDirection();
        float translationX = view.getTranslationX();
        float fA04 = AbstractC36435HSq.A04(viewGroup);
        return layoutDirection == 1 ? translationX - fA04 : translationX + fA04;
    }
}
