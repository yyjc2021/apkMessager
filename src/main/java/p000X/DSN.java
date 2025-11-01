package p000X;

import android.view.View;

/* loaded from: classes6.dex */
public final class DSN implements E8S {
    public final /* synthetic */ C6Y8 A00;

    public DSN(C6Y8 c6y8) {
        this.A00 = c6y8;
    }

    @Override // p000X.E8S
    public final void C19(View view) {
        C6Y8 c6y8 = this.A00;
        E8G e8g = c6y8.A00;
        if (e8g != null) {
            e8g.onDismiss();
        }
        c6y8.A01.A00();
    }
}
