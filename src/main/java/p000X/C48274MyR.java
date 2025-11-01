package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;

/* renamed from: X.MyR */
/* loaded from: classes9.dex */
public final class C48274MyR {
    public CustomLinearLayout A00;

    public static void A00(View view, C48274MyR c48274MyR) {
        c48274MyR.A01(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.LayoutInflater] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, android.view.ViewGroup, com.facebook.widget.CustomLinearLayout] */
    public void A01(View... viewArr) {
        ?? r5;
        int length = viewArr.length;
        ?? r6 = this.A00;
        if (length == 1) {
            r5 = viewArr[0];
        } else {
            r5 = (ViewGroup) ECH.A06(r6).inflate(C01932._name_removed__res_0x7f1e0232, r6, false);
            for (View view : viewArr) {
                r5.addView(view, new LinearLayout.LayoutParams(0, -2, 1.0f));
            }
        }
        r6.addView(r5);
    }
}
