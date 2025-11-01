package p000X;

import android.view.View;

/* renamed from: X.DjL */
/* loaded from: classes6.dex */
public final /* synthetic */ class C28945DjL implements InterfaceC09210Jk, UBW {
    public final /* synthetic */ C27560CxZ A00;

    public C28945DjL(C27560CxZ c27560CxZ) {
        this.A00 = c27560CxZ;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof UBW) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return new C0L1(1, this.A00, C27560CxZ.class, "launchAvatarPreferences", "launchAvatarPreferences(Landroid/view/View;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        C24750yX.A0G(view, 0);
        C27560CxZ.A00(view, this.A00);
    }
}
