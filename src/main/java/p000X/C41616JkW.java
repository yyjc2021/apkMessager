package p000X;

import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* renamed from: X.JkW */
/* loaded from: classes8.dex */
public final class C41616JkW {
    public View A00;
    public Map A01;
    public Map A02;
    public static final Property A07 = new C37203HkL(5);
    public static final Property A04 = new C37203HkL(2);
    public static final Property A03 = new C37203HkL(1);
    public static final Property A06 = new C37203HkL(4);
    public static final Property A05 = new C37203HkL(3);

    public static final void A00(View view, C41616JkW c41616JkW, boolean z) {
        (z ? c41616JkW.A02 : c41616JkW.A01).put(view, AbstractC36435HSq.A0Z(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                A00(AbstractC36436HSr.A0L(i, viewGroup), c41616JkW, z);
            }
        }
    }
}
