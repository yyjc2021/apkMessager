package p000X;

import android.os.Looper;
import android.view.View;
import androidx.fragment.app.Fragment;

/* renamed from: X.5Rc */
/* loaded from: classes4.dex */
public final class C112925Rc implements InterfaceC875145m {
    public InterfaceC877446q A00;
    public InterfaceC875145m A01;

    public C112925Rc(View view) {
        this.A00 = new C34811Gfi(view);
    }

    private final InterfaceC875145m A00() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw AnonymousClass001.A0P("ContentViewManager can only be used on the UI thread!");
        }
        InterfaceC877446q interfaceC877446q = this.A00;
        if (interfaceC877446q != null) {
            this.A01 = AbstractC44921yC.A00(interfaceC877446q.AVz());
            this.A00 = null;
        }
        InterfaceC875145m interfaceC875145m = this.A01;
        if (interfaceC875145m != null) {
            return interfaceC875145m;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // p000X.InterfaceC875145m
    public boolean Baj() {
        return A00().Baj();
    }

    @Override // p000X.InterfaceC875145m
    public void Che(String str, boolean z) {
        A00().Che(str, z);
    }

    @Override // p000X.InterfaceC875145m
    public void Coh(String str) {
        C24750yX.A0G(str, 0);
        A00().Coh(str);
    }

    @Override // p000X.InterfaceC875145m
    public void Coi(String str, boolean z) {
        C24750yX.A0G(str, 0);
        A00().Coi(str, z);
    }

    @Override // p000X.InterfaceC875145m
    public void CqG(Fragment fragment, String str) {
        A00().CqG(fragment, str);
    }

    @Override // p000X.InterfaceC875145m
    public void CqH(Fragment fragment, Integer num, String str) {
        C24750yX.A0G(num, 2);
        A00().CqH(fragment, num, str);
    }

    @Override // p000X.InterfaceC875145m
    public void D9d(C09Z c09z, String str) {
        A00().D9d(c09z, str);
    }

    @Override // p000X.InterfaceC875145m
    public void DA5(Fragment fragment, String str) {
        C24750yX.A0G(str, 1);
        A00().DA5(fragment, str);
    }

    @Override // p000X.InterfaceC875145m
    public void DA6(Fragment fragment, Integer num, String str) {
        C18P.A1I(str, num);
        A00().DA6(fragment, num, str);
    }

    public C112925Rc(Fragment fragment) {
        this.A00 = new InterfaceC877446q() { // from class: X.5Rd
            public C112935Rd() {
            }

            @Override // p000X.InterfaceC877446q
            public final View AVz() {
                View view = fragment.mView;
                if (view != null) {
                    return view;
                }
                throw AnonymousClass001.A0O();
            }
        };
    }
}
