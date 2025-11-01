package p000X;

import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* loaded from: classes9.dex */
public final class LD7 extends AbstractC36523HXa {
    public InterfaceC875145m A00;
    public final Fragment A01;
    public final C0X0 A02;
    public final MZB A03;

    public LD7(Fragment fragment, FbUserSession fbUserSession, MigColorScheme migColorScheme, MZB mzb, C1071251k c1071251k) {
        super(fragment.requireContext(), fbUserSession, migColorScheme, c1071251k);
        this.A01 = fragment;
        this.A03 = mzb;
        C0X0 c0x0 = fragment.mFragmentManager;
        this.A02 = c0x0 == null ? fragment.getParentFragmentManager() : c0x0;
    }

    @Override // p000X.AbstractC36523HXa
    public SparseArray A00() {
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0255, A02());
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0256, AnonymousClass001.A0K());
        sparseArrayA0f.put(R.id._name_removed__res_0x7f0b0250, this.A03);
        return sparseArrayA0f;
    }

    public final InterfaceC875145m A02() {
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m != null) {
            return interfaceC875145m;
        }
        InterfaceC875145m interfaceC875145mA00 = null;
        try {
            View view = this.A01.mView;
            if (view != null) {
                interfaceC875145mA00 = AbstractC44921yC.A00(view);
            }
        } catch (IllegalStateException unused) {
        }
        this.A00 = interfaceC875145mA00;
        return interfaceC875145mA00;
    }
}
