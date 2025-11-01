package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C6M extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MsgrQuicksnapMutedParticipantsFragment";
    public FbUserSession A00;
    public CSi A01;
    public C27357CtL A02;
    public List A03 = C17700kr.A00;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        CSi cSi = new CSi();
        cSi.A00 = fbUserSessionA0L;
        cSi.A01 = AbstractC29061Hl.A02(fbUserSessionA0L, 82735);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = cSi;
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132027516;
        this.A02 = AbstractC25831CFz.A09(c27605CyS, this, 32);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 2116662110);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1286937376, iA05);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22411AlB(this, null, 10), AbstractC22355AkG.A0D(this), 2);
    }
}
