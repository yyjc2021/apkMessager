package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class C6O extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "EndToEndChatsFragment";
    public FbUserSession A00;
    public DAN A01;
    public C27357CtL A02;
    public String A03;
    public final C273418w A04 = C273318u.A00(82965);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        String string;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (strA0i = bundle2.getString("session_id")) == null) {
            strA0i = C18P.A0i();
        }
        if (bundle != null && (string = bundle.getString("session_id")) != null) {
            strA0i = string;
        }
        this.A03 = strA0i;
        C27605CyS c27605CyS = new C27605CyS();
        c27605CyS.A01 = 2132030977;
        this.A02 = AbstractC25831CFz.A0A(c27605CyS, this, 169);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(126624141);
        C24750yX.A0G(layoutInflater, 0);
        C273418w.A0G(this.A04);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Context contextRequireContext = requireContext();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            String str2 = this.A03;
            if (str2 != null) {
                DAN danA00 = C27696D0f.A00(contextRequireContext, viewLifecycleOwner, fbUserSession, new DQK(this, 0), str2);
                this.A01 = danA00;
                Iterator it = danA00.A0P.iterator();
                while (it.hasNext()) {
                    ((C26932Clv) it.next()).A00.A00.DDt();
                }
                LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
                C0DX.A08(572573691, iA02);
                return lithoViewA08;
            }
            str = "sessionId";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A03;
        if (str == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        bundle.putString("session_id", str);
    }
}
