package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6N extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "EncryptedBackupsAutoSyncFragment";
    public FbUserSession A00;
    public CXh A01;
    public C93784aG A02;
    public final C0K4 A03;
    public final C0K4 A04;

    public C6N() {
        Integer num = C0RG.A0C;
        this.A04 = C29690Dwj.A00(num, this, 42);
        this.A03 = C29690Dwj.A00(num, this, 41);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            str = "fbUserSession";
        } else {
            this.A01 = (CXh) C1C7.A05(fbUserSessionA0L, 82304);
            this.A02 = AbstractC22358AkJ.A0l();
            CXh cXh = this.A01;
            if (cXh != null) {
                AbstractC42681u7.A02(null, null, new C22494AmY(cXh, null, 3), AbstractC22358AkJ.A11(this), 3);
                return;
            }
            str = "viewData";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1452481424);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(183975943, iA05);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        CXh cXh = this.A01;
        if (cXh != null) {
            DGL.A00(this, cXh.A02, E3Y.A00(this, 44), 79);
            CXh cXh2 = this.A01;
            if (cXh2 != null) {
                DGL.A00(this, cXh2.A01, E3Y.A00(this, 45), 79);
                return;
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }
}
