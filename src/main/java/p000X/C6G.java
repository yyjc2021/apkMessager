package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.quicklog.reliability.UserFlowLogger;

/* loaded from: classes6.dex */
public final class C6G extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "EbIrbSettingFragment";
    public FbUserSession A00;
    public C23078Awj A01;
    public final C273418w A02 = C273518x.A00(82212);
    public final C0K4 A03;
    public final C0K4 A04;

    public C6G() {
        Integer num = C0RG.A0C;
        this.A04 = AnonymousClass016.A00(num, C29686Dwf.A01(this, 43));
        this.A03 = AnonymousClass016.A00(num, C29686Dwf.A01(this, 42));
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        String stringExtra = requireActivity().getIntent().getStringExtra("entry_point_key");
        if (stringExtra == null) {
            stringExtra = EnumC25999CMt.A0Y.toString();
        }
        C0M4 c0m4 = this.A02.A00;
        C27129CpL c27129CpL = (C27129CpL) c0m4.get();
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(stringExtra, 1);
        C0M4 c0m42 = c27129CpL.A01.A00;
        UserFlowLogger userFlowLoggerA0b = AbstractC22355AkG.A0b(c0m42);
        long j = c27129CpL.A00;
        AbstractC22359AkK.A1R(userFlowLoggerA0b, stringExtra, j);
        AbstractC22360AkL.A17(c0m42, stringExtra, j);
        C27129CpL c27129CpL2 = (C27129CpL) c0m4.get();
        AbstractC93744aC.A0O(c27129CpL2.A01).flowMarkPoint(c27129CpL2.A00, "IRB_SETTINGS_IMPRESSION");
        C29686Dwf c29686DwfA01 = C29686Dwf.A01(this, 47);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29686Dwf.A01(C29686Dwf.A01(this, 44), 45));
        this.A01 = (C23078Awj) AbstractC22358AkJ.A0w(C29686Dwf.A01(c0k4A00, 46), c29686DwfA01, C29677DwW.A00(c0k4A00, null, 49), AbstractC93734aB.A1G(C23078Awj.class));
        C22494AmY.A02(this, AbstractC22355AkG.A0E(this), 10);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 696776257);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1771776633, iA05);
        return lithoViewA08;
    }
}
