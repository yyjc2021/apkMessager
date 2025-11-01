package p000X;

import android.view.View;
import androidx.core.view.ViewKt$allViews$1;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;

/* renamed from: X.5GW, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C5GW {
    @NeverInline
    public static final C5GX A00(View view) {
        C5GX c5gx = (C5GX) view.getTag(R.id._name_removed__res_0x7f0b11db);
        if (c5gx != null) {
            return c5gx;
        }
        C5GX c5gx2 = new C5GX();
        view.setTag(R.id._name_removed__res_0x7f0b11db, c5gx2);
        return c5gx2;
    }

    public static final void A01(View view) {
        C24750yX.A0G(view, 0);
        C0PY c0pyA0E = C0KN.A0E(new ViewKt$allViews$1(view, null));
        while (c0pyA0E.hasNext()) {
            ArrayList arrayList = A00((View) c0pyA0E.next()).A00;
            C24750yX.A0G(arrayList, 0);
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                ((C48875NcW) ((OR9) arrayList.get(size))).A00.A02();
            }
        }
    }
}
