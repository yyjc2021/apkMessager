package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.expression.effect.flm.bottomsheet.FlmConsentBottomSheetFragment;
import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.Jmy */
/* loaded from: classes8.dex */
public final class C41753Jmy {
    public final C0K4 A00 = AnonymousClass016.A01(new C55321RfK(this, 47));
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;

    public C41753Jmy() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        FbUserSession fbUserSessionA0B = AbstractC22362AkN.A0B(contextA0D);
        this.A02 = fbUserSessionA0B;
        this.A03 = AbstractC29061Hl.A02(fbUserSessionA0B, 115241);
    }

    public static final C40295J8q A00(C41753Jmy c41753Jmy) {
        return (C40295J8q) C273418w.A0D(c41753Jmy.A03);
    }

    public final FlmConsentBottomSheetFragment A01(Context context, InterfaceC44420KwO interfaceC44420KwO, EnumC39896Iwf enumC39896Iwf, boolean z) {
        FragmentActivity fragmentActivity;
        C0X0 c0x0BH4;
        C24750yX.A0G(context, 0);
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || (c0x0BH4 = fragmentActivity.BH4()) == null || c0x0BH4.A1S() || c0x0BH4.A0a("FlmConsentBottomSheet") != null) {
            return null;
        }
        FlmConsentBottomSheetFragment flmConsentBottomSheetFragment = new FlmConsentBottomSheetFragment();
        flmConsentBottomSheetFragment.setArguments(AbstractC071909t.A00(AbstractC22356AkH.A1b("arg_force_dark_mode", Boolean.valueOf(z), C18N.A17("arg_flm_source", enumC39896Iwf))));
        A00(this).A0A = new C43769Kkr(interfaceC44420KwO, 39);
        A00(this).A09 = new C55321RfK(interfaceC44420KwO, 48);
        flmConsentBottomSheetFragment.A0x(c0x0BH4, "FlmConsentBottomSheet");
        return flmConsentBottomSheetFragment;
    }

    public final boolean A02() {
        return ((LiveData) this.A00.getValue()).getValue() == TriState.NO;
    }

    public final boolean A03(EffectItem effectItem) {
        return effectItem != null && effectItem.A10 && C18N.A1X(C1CO.A08(), 36318187620415023L) && A00(this).A0B;
    }
}
