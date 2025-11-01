package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import kotlin.jvm.functions.Function2;

/* renamed from: X.C6i, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25711C6i extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "PrivacyCheckupFragment";
    public String A00;
    public String A01;
    public final C0K4 A06;
    public final Function2 A07;
    public final FbUserSession A02 = ((C19p) C271818c.A00(66011).get()).A05(this);
    public final C273418w A03 = C273318u.A00(82447);
    public final C273418w A05 = C273318u.A00(68005);
    public final C273418w A04 = AbstractC93734aB.A0d();

    public C25711C6i() {
        C22590Ao9 c22590Ao9 = new C22590Ao9(this, 26);
        C0K4 c0k4A00 = C22590Ao9.A00(C0RG.A0C, new C22590Ao9(this, 23), 24);
        this.A06 = AbstractC22352AkD.A0C(new C22590Ao9(c0k4A00, 25), c22590Ao9, new C22490AmU(29, c0k4A00, (Object) null), AbstractC93734aB.A1G(PrivacyCheckupSummaryViewModel.class));
        this.A07 = C22595AoE.A00(this, 18);
    }

    public static final void A01(C25711C6i c25711C6i, String str) {
        Context context = c25711C6i.getContext();
        if (context == null) {
            C18960nH.A0E(AbstractC56223RyW.A00(41), "Failed to launch bloks due to null context");
            return;
        }
        Object objA07 = AbstractC272018e.A07(context, 66274);
        HXU.A00(context);
        GPN.A02(context, AbstractC44889LAi.A00(context, c25711C6i.A02), "APP_SETTINGS", str, C05A.A07(C18N.A17("identity_id", objA07), C18N.A17("option", "logins"), C18N.A17("platform", ConstantsKt.CAMERA_ID_FRONT)));
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        C22589Ao8.A09(this, AbstractC22355AkG.A0E(this), 39);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        String string;
        super.A1S(bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (strA0i = bundle2.getString("session_id")) == null) {
            strA0i = C18P.A0i();
        }
        if (bundle != null && (string = bundle.getString("session_id")) != null) {
            strA0i = string;
        }
        this.A00 = strA0i;
        Bundle bundle3 = this.mArguments;
        this.A01 = bundle3 != null ? bundle3.getString(UserFlowLoggerImpl.SOURCE_ANNOTATION) : null;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -2040401157);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        A1d();
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1856877627, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A00;
        if (str == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        bundle.putString("session_id", str);
        bundle.putString(UserFlowLoggerImpl.SOURCE_ANNOTATION, this.A01);
    }
}
