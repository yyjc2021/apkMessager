package p000X;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64882wl implements InterfaceC11400Ue {

    /* renamed from: $t */
    public final int f283$t;
    public final Object A00;

    @NeverInline
    public C64882wl(Object obj, int i) {
        this.f283$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    @Override // p000X.InterfaceC11400Ue
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0A1 BpV(View view, C0A1 c0a1) {
        boolean z;
        if (this.f283$t != 0) {
            AbstractC48312Ay abstractC48312Ay = (AbstractC48312Ay) this.A00;
            C0PO c0poA00 = AbstractC41561rs.A00(c0a1, !abstractC48312Ay.A1P(), !abstractC48312Ay.A1O());
            view.setPadding(c0poA00.A01, c0poA00.A03, c0poA00.A02, c0poA00.A00);
            return !abstractC48312Ay.A1Q() ? C0A1.A01 : c0a1;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.A00;
        if (C0FU.A00(coordinatorLayout.A02, c0a1)) {
            return c0a1;
        }
        coordinatorLayout.A02 = c0a1;
        if (c0a1 != null) {
            z = c0a1.A00.A0B().A03 > 0;
        }
        coordinatorLayout.A03 = z;
        coordinatorLayout.setWillNotDraw(!z && coordinatorLayout.getBackground() == null);
        C08290Eo c08290Eo = c0a1.A00;
        if (!c08290Eo.A0A()) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt.getFitsSystemWindows() && C18N.A0H(childAt).A0A != null && c08290Eo.A0A()) {
                    break;
                }
            }
        }
        coordinatorLayout.requestLayout();
        return c0a1;
    }
}
