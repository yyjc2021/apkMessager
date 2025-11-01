package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import java.util.List;

/* renamed from: X.C6s, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25721C6s extends AbstractC25831CFz implements C4AH {
    public static final String __redex_internal_original_name = "ThreadSettingsFollowingFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public List A02;
    public final C273418w A04 = C273318u.A00(82520);
    public long A03 = -1;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1663527949);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        long j = requireArguments().getLong("thread_key");
        this.A03 = j;
        if (j == -1) {
            this.A02 = C17700kr.A00;
        } else {
            C27848D9r c27848D9r = (C27848D9r) C273418w.A0D(this.A04);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c27848D9r.A03(fbUserSession, null, this.A03);
        }
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA08);
        anonymousClass209A0a.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA08);
        C0DX.A08(1491433840, iA02);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1886445382);
        super.onPause();
        C4AO c4ao = ((C27848D9r) C273418w.A0D(this.A04)).A00;
        if (c4ao != null) {
            c4ao.removeAllResultCallbacks();
        }
        C0DX.A08(598423126, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1793228014);
        super.onResume();
        ((C27848D9r) C273418w.A0D(this.A04)).A04(new DR4(this));
        C0DX.A08(409113862, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
