package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.litho.ComponentHost;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.rendercore.RenderTreeNode;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.1s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C41671s5 {
    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static final LifecycleOwner A00(Context context, C41671s5 c41671s5) {
        if (context instanceof LifecycleOwner) {
            return (LifecycleOwner) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        C24750yX.A0C(baseContext);
        return A00(baseContext, c41671s5);
    }

    public static final ArrayList A01(C42131sw c42131sw) {
        C50372Jt c50372Jt;
        ArrayList arrayList = new ArrayList();
        AnonymousClass033 anonymousClass033 = c42131sw.A05;
        int iA01 = anonymousClass033.A01();
        for (int i = 0; i < iA01; i++) {
            C2IB c2ib = c42131sw.A02;
            Object obj = null;
            if (c2ib != null) {
                RenderTreeNode[] renderTreeNodeArr = c2ib.A05;
                if (i < renderTreeNodeArr.length && (c50372Jt = (C50372Jt) anonymousClass033.A06(renderTreeNodeArr[i].A07.A0M())) != null) {
                    obj = c50372Jt.A04;
                }
            }
            if (obj instanceof InterfaceC75713dV) {
                ((InterfaceC75713dV) obj).Bmw(arrayList);
            }
        }
        return arrayList;
    }

    public static final void A02(C41671s5 c41671s5, ComponentHost componentHost) {
        int childCount = componentHost.getChildCount();
        if (childCount != 0) {
            View[] viewArr = new View[childCount];
            for (int i = 0; i < childCount; i++) {
                viewArr[i] = componentHost.getChildAt(i);
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View view = viewArr[i2];
                if (view == null) {
                    throw C18N.A0j();
                }
                if (C24750yX.areEqual(view.getParent(), componentHost)) {
                    if (view.isLayoutRequested()) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(view.getHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                        view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    }
                    if (view instanceof ComponentHost) {
                        A02(c41671s5, (ComponentHost) view);
                    }
                }
            }
        }
    }
}
