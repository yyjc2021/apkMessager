package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3o extends C62082rd {
    public static final String __redex_internal_original_name = "SuggestedCommunitySeeMoreChatFragment";
    public InterfaceC875145m A00;
    public LithoView A01;
    public InterfaceC88804Cb A02;
    public EnumC35341fo A03;
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final FbUserSession A04 = C18P.A0L(this);

    @NeverInline
    public B3o() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1233807831);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        C0DX.A08(-1299457013, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1702605210);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(397665574, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        this.A00 = AbstractC44921yC.A00(view);
        String string = requireArguments().getString("thread_list_surface_type_key", "");
        C24750yX.A0F(string);
        if (!C24750yX.areEqual(string, "inbox")) {
            throw AnonymousClass001.A0L("Unknown thread list type");
        }
        this.A03 = EnumC35341fo.A0A;
        Context contextA02 = AbstractC22354AkF.A02(this, 147673);
        EnumC35341fo enumC35341fo = this.A03;
        if (enumC35341fo == null) {
            throw AnonymousClass001.A0O();
        }
        C26172CVy c26172CVy = new C26172CVy();
        c26172CVy.A00 = contextA02;
        c26172CVy.A08 = enumC35341fo;
        c26172CVy.A04 = C273518x.A00(163937);
        c26172CVy.A05 = C273518x.A00(163938);
        c26172CVy.A06 = C273518x.A00(68618);
        c26172CVy.A07 = C273318u.A01(contextA02, 99830);
        c26172CVy.A03 = AbstractC22354AkF.A0F();
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        c26172CVy.A02 = mutableLiveDataA0A;
        c26172CVy.A01 = mutableLiveDataA0A;
        c26172CVy.A09 = new C34993Gil(c26172CVy, 2);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A04;
        C24750yX.A0G(fbUserSession, 0);
        if (c26172CVy.A08.ordinal() != 0) {
            throw AnonymousClass001.A0L("Unsupported surface type");
        }
        ((MobileConfigUnsafeContext) C273418w.A09(c26172CVy.A04)).AxI(36601732772272019L);
        int iA08 = C18N.A08(C273418w.A09(c26172CVy.A05), 36601732773713815L);
        int iA082 = C18N.A08(C273418w.A09(c26172CVy.A05), 36601732773779352L);
        if (!C18N.A1X(C273418w.A09(c26172CVy.A04), 36320257795768460L)) {
            ((MobileConfigUnsafeContext) C273418w.A08(c26172CVy.A06)).AcD(C1DO.A0A, 36318990783232819L);
        }
        boolean zA1X = C18N.A1X(C273418w.A09(c26172CVy.A04), 36320257796554899L);
        ((EE3) C273418w.A0D(c26172CVy.A07)).A00 = c26172CVy.A09;
        ((EE3) C273418w.A0D(c26172CVy.A07)).A02(fbUserSession, 1 - C0RG.A0N.intValue() != 0 ? 3 : 1, iA08, iA082, true, false, zA1X);
        DGL.A00(getViewLifecycleOwner(), c26172CVy.A01, C29963E3e.A00(this, 1), 50);
    }
}
