package p000X;

import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes6.dex */
public final class B4B extends C62082rd {
    public static final String __redex_internal_original_name = "MemoryViewerTemplatesFragment";
    public FbUserSession A00;
    public LithoView A01;
    public MemoryViewModel A02;
    public EnumC198219Yb A03;

    private final void A01() {
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            lithoView.setRenderEffect(RenderEffect.createBlurEffect(100.0f, 100.0f, Shader.TileMode.MIRROR));
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Throwable thA0O;
        int i;
        Parcelable.Creator creator;
        int iA02 = C0DX.A02(1189545878);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0400, viewGroup, false);
        this.A01 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dc6);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            EnumC198219Yb enumC198219YbA00 = AbstractC209829yd.A00(bundle2.getInt("arg_template_mode"));
            if (enumC198219YbA00 == null) {
                enumC198219YbA00 = EnumC198219Yb.A04;
            }
            this.A03 = enumC198219YbA00;
            Bundle bundle3 = this.mArguments;
            if (bundle3 != null) {
                Object objA0r = AbstractC22355AkG.A0r(MemoryViewModel.class);
                if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                    thA0O = AbstractC22361AkM.A0i(MemoryViewModel.class);
                    i = 776264752;
                } else {
                    MemoryViewModel memoryViewModel = (MemoryViewModel) AbstractC22358AkJ.A0I(bundle3, creator, MemoryViewModel.class, "arg_memory_view_model");
                    if (memoryViewModel != null) {
                        this.A02 = memoryViewModel;
                    }
                    thA0O = AnonymousClass001.A0O();
                    i = 1918273426;
                }
            } else {
                thA0O = AnonymousClass001.A0O();
                i = 1918273426;
            }
            C0DX.A08(i, iA02);
            throw thA0O;
        }
        C0DX.A08(-863749754, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1723354292);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(1693746816, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context contextA0B = AbstractC93734aB.A0B(view);
        EnumC198219Yb enumC198219Yb = this.A03;
        MemoryViewModel memoryViewModel = this.A02;
        if (enumC198219Yb == null || memoryViewModel == null) {
            return;
        }
        LithoView lithoView = this.A01;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C24911BnQ c24911BnQ = new C24911BnQ(fbUserSession, enumC198219Yb, memoryViewModel.A0B);
        if (lithoView != null) {
            AbstractC22364AkP.A11(ComponentTree.A01(c24911BnQ, AbstractC22352AkD.A0L(contextA0B)), lithoView, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
            lithoView.A11(c24911BnQ);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            A01();
        }
    }
}
