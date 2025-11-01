package p000X;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.facebook.orca.R;

/* renamed from: X.0B9, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0B9 {
    public static void A00(final View view, final InterfaceC11400Ue interfaceC11400Ue) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id._name_removed__res_0x7f0b1646, interfaceC11400Ue);
        }
        view.setOnApplyWindowInsetsListener(interfaceC11400Ue == null ? (View.OnApplyWindowInsetsListener) view.getTag(R.id._name_removed__res_0x7f0b164b) : new View.OnApplyWindowInsetsListener() { // from class: X.0N8
            public C0A1 A00 = null;

            /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
            @Override // android.view.View.OnApplyWindowInsetsListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                C0A1 c0a1BpV;
                C0A1 c0a1A01 = C0A1.A01(view2, windowInsets);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    View view3 = view;
                    View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view3.getTag(R.id._name_removed__res_0x7f0b164b);
                    if (onApplyWindowInsetsListener != null) {
                        onApplyWindowInsetsListener.onApplyWindowInsets(view3, windowInsets);
                    }
                    if (c0a1A01.equals(this.A00)) {
                        c0a1BpV = interfaceC11400Ue.BpV(view2, c0a1A01);
                    } else {
                        this.A00 = c0a1A01;
                        c0a1BpV = interfaceC11400Ue.BpV(view2, c0a1A01);
                        if (i < 30) {
                            view2.requestApplyInsets();
                        }
                    }
                }
                return c0a1BpV.A02();
            }
        });
    }
}
