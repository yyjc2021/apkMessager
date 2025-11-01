package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class LL8 extends AbstractC883449r implements C0LR {
    public static final String __redex_internal_original_name = "BlueServiceFragment";
    public N1H A00;
    public Bundle A01;
    public FbUserSession A02;
    public CallerContext A03;
    public NOz A04;
    public OWE A05;
    public String A06;
    public boolean A07;
    public boolean A08;

    public static LL8 A01(C0X0 c0x0, String str) {
        LL8 ll8 = (LL8) c0x0.A0a(str);
        if (ll8 != null) {
            return ll8;
        }
        LL8 ll82 = new LL8();
        AbstractC44812L6r.A1N(ll82, c0x0, str);
        return ll82;
    }

    public void A1Q(Bundle bundle, FbUserSession fbUserSession, CallerContext callerContext, String str, boolean z) {
        if (this.A07) {
            NOz nOz = this.A04;
            C06D.A02(bundle);
            nOz.A06(bundle, fbUserSession, callerContext, str, z);
        } else {
            this.A06 = str;
            this.A08 = z;
            this.A01 = bundle;
            this.A03 = callerContext;
            this.A02 = fbUserSession;
        }
    }

    public void A1R(Bundle bundle, FbUserSession fbUserSession, String str) {
        A1Q(bundle, fbUserSession, null, str, false);
    }

    public void A1S(OWE owe) {
        if (this.A07) {
            this.A04.A07(owe);
        } else {
            this.A05 = owe;
        }
    }

    public boolean A1T() {
        EnumC46567MFu enumC46567MFu;
        return (!this.A07 || (enumC46567MFu = this.A04.A0B) == EnumC46567MFu.INIT || enumC46567MFu == EnumC46567MFu.COMPLETED) ? false : true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(726671251);
        super.onActivityCreated(bundle);
        NOz nOz = this.A04;
        nOz.A0J = true;
        nOz.A0A = new C45214LZy(this, 2);
        nOz.A08 = new NCF(this);
        if (bundle != null && this.A06 == null) {
            nOz.A0B = (EnumC46567MFu) bundle.getSerializable("operationState");
            nOz.A0H = bundle.getString("type");
            nOz.A0O = AnonymousClass001.A1N(bundle.getInt("useExceptionResult"));
            nOz.A02 = (Bundle) bundle.getParcelable("param");
            nOz.A06 = (CallerContext) bundle.getParcelable("callerContext");
            Parcelable parcelable = bundle.getParcelable("viewerContextForFbUserSession");
            Preconditions.checkNotNull(parcelable);
            ViewerContext viewerContext = (ViewerContext) parcelable;
            C19p c19p = (C19p) C272118f.A01(66011);
            String str = viewerContext.mUserId;
            Preconditions.checkNotNull(str);
            C24750yX.A0G(str, 0);
            FbUserSession fbUserSessionA06 = (FbUserSession) ((AnonymousClass473) c19p.A02.A00(str));
            if (fbUserSessionA06 == null) {
                fbUserSessionA06 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
            }
            nOz.A04 = fbUserSessionA06;
            nOz.A0G = bundle.getString("operationId");
            if (Looper.myLooper() != null) {
                nOz.A03 = new Handler();
            }
            EnumC46567MFu enumC46567MFu = nOz.A0B;
            if (enumC46567MFu != EnumC46567MFu.INIT && (enumC46567MFu == EnumC46567MFu.READY_TO_QUEUE || enumC46567MFu == EnumC46567MFu.OPERATION_QUEUED)) {
                OWE owe = nOz.A0C;
                if (owe != null) {
                    owe.ABM();
                }
                NOz.A01(nOz);
            }
        }
        this.A04.A07(this.A05);
        this.A05 = null;
        this.A07 = true;
        String str2 = this.A06;
        if (str2 != null) {
            NOz nOz2 = this.A04;
            boolean z = this.A08;
            Bundle bundle2 = this.A01;
            C06D.A02(bundle2);
            CallerContext callerContext = this.A03;
            FbUserSession fbUserSession = this.A02;
            C06D.A02(fbUserSession);
            nOz2.A06(bundle2, fbUserSession, callerContext, str2, z);
            this.A06 = null;
            this.A08 = false;
            this.A01 = null;
            this.A03 = null;
            this.A02 = null;
        }
        C0DX.A08(-229593358, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.A04 = (NOz) AbstractC272018e.A07(context, 132404);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-871677533);
        super.onDestroy();
        NOz nOz = this.A04;
        nOz.A0L = true;
        NOz.A04(nOz);
        nOz.A0D = null;
        nOz.A08 = null;
        nOz.A0A = null;
        OWE owe = nOz.A0C;
        if (owe != null) {
            owe.DDQ();
        }
        this.A00 = null;
        C0DX.A08(446654863, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        NOz nOz = this.A04;
        bundle.putSerializable("operationState", nOz.A0B);
        bundle.putString("type", nOz.A0H);
        bundle.putInt("useExceptionResult", nOz.A0O ? 1 : 0);
        bundle.putParcelable("param", nOz.A02);
        bundle.putParcelable("callerContext", nOz.A06);
        bundle.putParcelable("viewerContextForFbUserSession", C1CL.A02(nOz.A04));
        bundle.putString("operationId", nOz.A0G);
    }
}
