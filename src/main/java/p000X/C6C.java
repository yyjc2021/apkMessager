package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6C extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MessengerSupportInboxListFragment";
    public FbUserSession A00;
    public final C52082Sn A01 = new C52082Sn();

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18O.A0C().A05(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(372669795);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-1369990344, iA02);
        return lithoViewA1Y;
    }
}
