package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.friending.immersiveprofile.fragment.ImmersiveProfileBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Gom */
/* loaded from: classes7.dex */
public final class C35253Gom implements InterfaceC30148EAi {

    /* renamed from: $t */
    public final int f1899$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C35253Gom(Context context, View view, GKH gkh, int i) {
        this.f1899$t = i;
        this.A02 = gkh;
        this.A01 = view;
        this.A00 = context;
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BnG() {
        View view;
        switch (this.f1899$t) {
            case 2:
                Context context = (Context) this.A00;
                if (context == null || (view = (View) this.A01) == null || view.getParent() == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                if (immersiveProfileBottomSheetFragment.A1J() != null) {
                    C93834aM c93834aMA0f = ECK.A0f(context);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A02;
                    if (migColorScheme == null) {
                        AbstractC22352AkD.A15();
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22359AkK.A17(context, view, migColorScheme, c93834aMA0f, 2132020903);
                    return;
                }
                return;
            case 3:
                GKH.A00(null, (View) this.A01, (GKH) this.A02, C18N.A0t((Context) this.A00, 2132017752), null);
                return;
            default:
                return;
        }
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BtB() {
        View view;
        switch (this.f1899$t) {
            case 1:
                Context context = (Context) this.A00;
                if (context == null || (view = (View) this.A01) == null || view.getParent() == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                if (immersiveProfileBottomSheetFragment.A1J() != null) {
                    C93834aM c93834aMA0f = ECK.A0f(context);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A02;
                    if (migColorScheme == null) {
                        AbstractC22352AkD.A15();
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22359AkK.A17(immersiveProfileBottomSheetFragment.requireContext(), view, migColorScheme, c93834aMA0f, 2132020895);
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                GKH.A00(null, (View) this.A01, (GKH) this.A02, C18N.A0t((Context) this.A00, 2132019769), null);
                return;
        }
    }

    @Override // p000X.InterfaceC30148EAi
    public /* synthetic */ void BtH() {
        View view;
        switch (this.f1899$t) {
            case 1:
                Context context = (Context) this.A00;
                if (context == null || (view = (View) this.A01) == null || view.getParent() == null) {
                    return;
                }
                ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
                if (immersiveProfileBottomSheetFragment.A1J() != null) {
                    C93834aM c93834aMA0f = ECK.A0f(context);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A02;
                    if (migColorScheme == null) {
                        AbstractC22352AkD.A15();
                        throw C0RU.createAndThrow();
                    }
                    AbstractC22359AkK.A17(immersiveProfileBottomSheetFragment.requireContext(), view, migColorScheme, c93834aMA0f, 2132020896);
                    return;
                }
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                GKH.A00(null, (View) this.A01, (GKH) this.A02, C18N.A0t((Context) this.A00, 2132019768), null);
                return;
        }
    }

    @Override // p000X.InterfaceC30148EAi
    public void C77() {
        Context context;
        View view;
        if (this.f1899$t != 0 || (context = (Context) this.A00) == null || (view = (View) this.A01) == null || view.getParent() == null) {
            return;
        }
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
        if (immersiveProfileBottomSheetFragment.A1J() != null) {
            C93834aM c93834aMA0f = ECK.A0f(context);
            CHG chg = MigBottomSheetDialogFragment.A00;
            MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A02;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            AbstractC22359AkK.A17(context, view, migColorScheme, c93834aMA0f, 2132020904);
        }
    }

    @Override // p000X.InterfaceC30148EAi
    public void CTW() {
        Context context;
        View view;
        if (this.f1899$t != 0 || (context = (Context) this.A00) == null || (view = (View) this.A01) == null || view.getParent() == null) {
            return;
        }
        ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment = (ImmersiveProfileBottomSheetFragment) this.A02;
        if (immersiveProfileBottomSheetFragment.A1J() != null) {
            C93834aM c93834aMA0f = ECK.A0f(context);
            CHG chg = MigBottomSheetDialogFragment.A00;
            MigColorScheme migColorScheme = immersiveProfileBottomSheetFragment.A02;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            AbstractC22359AkK.A17(context, view, migColorScheme, c93834aMA0f, 2132020914);
        }
    }

    public C35253Gom(ImmersiveProfileBottomSheetFragment immersiveProfileBottomSheetFragment, int i) {
        View rootView;
        this.f1899$t = i;
        this.A02 = immersiveProfileBottomSheetFragment;
        View view = immersiveProfileBottomSheetFragment.mView;
        if (view != null) {
            rootView = view.getRootView();
        } else {
            rootView = null;
        }
        this.A01 = rootView;
        this.A00 = immersiveProfileBottomSheetFragment.getContext();
    }
}
