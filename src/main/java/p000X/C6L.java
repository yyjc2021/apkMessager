package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C6L extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "EncryptedBackupsSdkDebugFragment";
    public FbUserSession A00;
    public C26880Cl4 A01;
    public C26168CVq A02;
    public C19p A03;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        C19p c19pA0L = AbstractC165627oS.A0L();
        this.A03 = c19pA0L;
        if (c19pA0L == null) {
            str = "fbUserSessionManager";
        } else {
            this.A00 = c19pA0L.A05(this);
            AbstractC272018e.A05(147780);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C26168CVq c26168CVq = new C26168CVq();
                c26168CVq.A00 = fbUserSession;
                Integer num = C0RG.A00;
                C43121ut c43121utA00 = AbstractC43111us.A00(num, 0);
                c26168CVq.A06 = c43121utA00;
                C43121ut c43121utA002 = AbstractC43111us.A00(num, 0);
                c26168CVq.A05 = c43121utA002;
                c26168CVq.A08 = AbstractC07450Ay.A03(c43121utA00);
                c26168CVq.A07 = AbstractC07450Ay.A03(c43121utA002);
                c26168CVq.A04 = String.valueOf(Math.random() * ((int) Math.pow(10.0d, 7.0d)));
                c26168CVq.A01 = AbstractC22363AkO.A0G(fbUserSession);
                c26168CVq.A02 = AbstractC22354AkF.A0M();
                c26168CVq.A03 = AbstractC29061Hl.A02(fbUserSession, 163995);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A02 = c26168CVq;
                this.A01 = new C26880Cl4(this);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 272317544);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1737720159, iA05);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C26168CVq c26168CVq = this.A02;
        if (c26168CVq != null) {
            AbstractC22362AkN.A1C(this, new C22494AmY(this, null, 1), c26168CVq.A08);
            C26168CVq c26168CVq2 = this.A02;
            if (c26168CVq2 != null) {
                AbstractC22362AkN.A1C(this, new C22458Aly(this, null, 38), c26168CVq2.A07);
                return;
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }
}
