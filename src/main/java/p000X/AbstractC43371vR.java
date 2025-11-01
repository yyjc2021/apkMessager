package p000X;

import android.view.View;
import android.view.Window;

/* renamed from: X.1vR */
/* loaded from: classes2.dex */
public abstract class AbstractC43371vR {
    public static final void A00(Window window, int i) {
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        decorView.setOnSystemUiVisibilityChangeListener(null);
        decorView.setSystemUiVisibility(i);
        if (C0BY.A00()) {
            AbstractC43381vS.A00(window, i);
        }
        decorView.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: X.1vT
            public final /* synthetic */ int A00;
            public final /* synthetic */ Window A01;

            public ViewOnSystemUiVisibilityChangeListenerC43391vT(Window window2, int i2) {
                i = i2;
                window = window2;
            }

            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                int i3 = i;
                if (i2 != i3) {
                    AbstractC43371vR.A00(window, i3);
                }
            }
        });
    }
}
