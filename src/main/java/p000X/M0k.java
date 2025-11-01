package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;

/* loaded from: classes9.dex */
public final class M0k extends AbstractC21295AGb {

    /* renamed from: $t */
    public final int f2778$t;
    public final Object A00;
    public final Object A01;

    public M0k(Object obj, Object obj2, int i) {
        this.f2778$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        switch (this.f2778$t) {
            case 0:
                NNZ nnz = (NNZ) this.A00;
                NPK npkA0J = AbstractC44810L6p.A0J(nnz.A04);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                npkA0J.A0E(nnz.A0A instanceof LtK ? EnumC46611MHt.A1h : EnumC46611MHt.A25, nnz.A0G);
                if (!nnz.A06(fbUserSession, false, false)) {
                    OZR.A00(nnz);
                    break;
                }
                break;
            case 1:
                MsgrQuicksnapComposerFragment.A06((View) this.A00, (MsgrQuicksnapComposerFragment) this.A01);
                break;
            default:
                View view = ((Fragment) this.A01).mView;
                if (view != null) {
                    AbstractC44921yC.A00(view).CqG(new C2C0(), C18M.A00(308));
                    break;
                }
                break;
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        if (this.f2778$t == 0) {
            NNZ nnz = (NNZ) this.A00;
            AbstractC44810L6p.A0J(nnz.A04).A0E(nnz.A0A instanceof LtK ? EnumC46611MHt.A1g : EnumC46611MHt.A24, nnz.A0G);
            AbstractC22359AkK.A1Q(C18P.A0V(nnz.A06), C18N.A0S(AbstractC37941kT.A0O, C30851Pw.A00((C30851Pw) nnz.A08.get()).A01));
            OZR.A00(nnz);
        }
    }
}
