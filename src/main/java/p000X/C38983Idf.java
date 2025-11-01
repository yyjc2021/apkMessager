package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.LithoView;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Idf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38983Idf extends LT0 {
    public static final String __redex_internal_original_name = "QuickPromotionNativeTemplateFragment";
    public FbUserSession A00;

    @Override // p000X.LT0, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(1501473788);
        IRU iru = new IRU(getContext());
        iru.setOnTouchListener(ViewOnTouchListenerC42251K0i.A00);
        iru.A00 = new C42631KFa(this);
        iru.A01 = new KSZ(this);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        QuickPromotionDefinition quickPromotionDefinition = this.A03;
        if (quickPromotionDefinition != null) {
            String str = this.A05;
            if (str != null) {
                InterstitialTrigger interstitialTrigger = this.A01;
                if (interstitialTrigger != null) {
                    C38389IJm c38389IJmA05 = C38678IUt.A05(((LithoView) iru).A0A);
                    c38389IJmA05.A2P(fbUserSession);
                    c38389IJmA05.A2R(quickPromotionDefinition);
                    c38389IJmA05.A2T(str);
                    c38389IJmA05.A2Q(interstitialTrigger);
                    Runnable runnable = iru.A01;
                    if (runnable == null) {
                        throw AnonymousClass001.A0L("Required value was null.");
                    }
                    c38389IJmA05.A2S(runnable);
                    InterfaceC50471OUi interfaceC50471OUi = iru.A00;
                    C38678IUt c38678IUt = c38389IJmA05.A01;
                    c38678IUt.A04 = interfaceC50471OUi;
                    c38678IUt.A07 = false;
                    iru.A10(c38389IJmA05.A2N());
                    C0DX.A08(-993942336, iA02);
                    return iru;
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -877176185;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1035659274;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 997847309;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.LT0, androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-137626269);
        super.onResume();
        C0DX.A08(-1259796183, iA02);
    }
}
