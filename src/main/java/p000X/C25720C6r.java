package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* renamed from: X.C6r, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25720C6r extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "AiBotEmbodimentPipSettingFragment";
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public boolean A03;
    public final C273418w A04 = AbstractC22354AkF.A0H();
    public final C273418w A05 = C273518x.A00(82938);
    public long A00 = -1;

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A01 = C18P.A0L(this);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(419965378);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A00 = requireArguments().getLong("thread_ID");
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(lithoViewA08), lithoViewA08, false);
        C0DX.A08(12018277, iA02);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1435788427);
        super.onResume();
        C45401z8 c45401z8A0Q = AbstractC22357AkI.A0Q(this.A04);
        if (this.A01 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A03 = c45401z8A0Q.A0R(String.valueOf(this.A00));
        A1d();
        C0DX.A08(604289494, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putLong("thread_ID", this.A00);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
    }
}
