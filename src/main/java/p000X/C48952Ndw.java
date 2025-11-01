package p000X;

import android.content.Context;
import android.view.ViewManager;
import java.lang.ref.WeakReference;

/* renamed from: X.Ndw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48952Ndw implements InterfaceC50441OSu {
    public final /* synthetic */ LJS A00;
    public final /* synthetic */ MW5 A01;

    public C48952Ndw(LJS ljs, MW5 mw5) {
        this.A01 = mw5;
        this.A00 = ljs;
    }

    @Override // p000X.InterfaceC50441OSu
    public void C18() {
        ViewManager viewManager;
        MW5 mw5 = this.A01;
        Context context = mw5.A03;
        LJS ljs = this.A00;
        WeakReference weakReference = AbstractC48478N6v.A00;
        ljs.setVisibility(8);
        try {
            viewManager = (ViewManager) context.getSystemService("window");
        } catch (IllegalArgumentException unused) {
        }
        if (viewManager == null) {
            throw AnonymousClass001.A0P("Window manager required but not found.");
        }
        viewManager.removeView(ljs);
        WeakReference weakReference2 = AbstractC48478N6v.A00;
        if (weakReference2.get() == ljs) {
            weakReference2.clear();
        }
        InterfaceC50441OSu interfaceC50441OSu = mw5.A06;
        if (interfaceC50441OSu != null) {
            interfaceC50441OSu.C18();
        }
    }
}
