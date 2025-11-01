package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;

/* renamed from: X.KVs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43044KVs implements Runnable {
    public static final String __redex_internal_original_name = "AccessibilityUtils$setLabelFor$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ Object A02;

    @NeverInline
    public RunnableC43044KVs(View view, C118825ig c118825ig, Object obj) {
        this.A02 = obj;
        this.A01 = c118825ig;
        this.A00 = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String strA0Z;
        Object obj = this.A02;
        String string = obj instanceof String ? (String) obj : obj.toString();
        C118825ig c118825ig = this.A01;
        HTZ htzA00 = AbstractC36967HgH.A00(HYL.A04(c118825ig), new C36941Hfr(string));
        if (htzA00 == null) {
            str = "AccessibilityUtils";
            strA0Z = AbstractC93744aC.A0v("Component does not exist in the hierarchy for id: %s. Is the component with this ID not yet rendered? If so, this will not work.", Arrays.copyOf(new Object[]{string}, 1));
        } else {
            View viewA05 = htzA00.A05(c118825ig);
            if (viewA05 != null) {
                int id = viewA05.getId();
                if (id == -1) {
                    id = View.generateViewId();
                    viewA05.setId(id);
                }
                this.A00.setLabelFor(id);
                return;
            }
            str = "AccessibilityUtils";
            strA0Z = AbstractC10760Rg.A0Z("No View found for component with id: ", string);
        }
        AbstractC36971HgL.A00(c118825ig, str, strA0Z, null);
    }
}
