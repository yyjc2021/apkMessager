package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

/* renamed from: X.C6m, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25715C6m extends AbstractC25831CFz implements InterfaceC83863v3, C4AH {
    public static final String __redex_internal_original_name = "PrivacyShortcutsPreferenceFragment";
    public FbUserSession A00;
    public DAN A01;
    public C27357CtL A02;
    public String A03;
    public final C273418w A06 = C273318u.A00(82965);
    public final C273418w A05 = C273518x.A00(16618);
    public final C273418w A04 = C27791Ba.A01(this, 83309);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0i;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        DN0.A00(this, 5);
        if (bundle == null || (strA0i = bundle.getString("privacy_settings_session_id")) == null) {
            strA0i = C18P.A0i();
        }
        this.A03 = strA0i;
        this.A02 = new C27357CtL(null, S2B.A01, C28260DSg.A00(this, 2), null, 2132030874, 0, false, true, true);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "messenger_privacy_shortcut";
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 393213479);
        C1SJ c1sj = (C1SJ) C273418w.A0D(this.A05);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            c1sj.A09(requireContext(), this, fbUserSession);
            C273418w.A0G(this.A06);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                Context contextRequireContext = requireContext();
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                String str2 = this.A03;
                if (str2 != null) {
                    DAN danA00 = C27696D0f.A00(contextRequireContext, viewLifecycleOwner, fbUserSession2, new DQK(this, 1), str2);
                    this.A01 = danA00;
                    Iterator it = danA00.A0P.iterator();
                    while (it.hasNext()) {
                        ((C26932Clv) it.next()).A00.A00.DDt();
                    }
                    LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
                    C0DX.A08(-952192681, iA05);
                    return lithoViewA08;
                }
                str = "privacySettingsSessionId";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(1950962638);
        DAN dan = this.A01;
        if (dan == null) {
            C24750yX.A0O("privacySettingsListItemsCreator");
            throw C0RU.createAndThrow();
        }
        Iterator it = dan.A0P.iterator();
        while (it.hasNext()) {
            ((C26932Clv) it.next()).A00.A00.DHE();
        }
        super.onDestroy();
        C0DX.A08(1973923669, iA02);
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) throws NoSuchMethodException, SecurityException {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        String str = this.A03;
        if (str == null) {
            C24750yX.A0O("privacySettingsSessionId");
            throw C0RU.createAndThrow();
        }
        bundle.putString("privacy_settings_session_id", str);
    }
}
