package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes6.dex */
public final class C6W extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "ProModeBusinessToolsSettingsFragment";
    public FbUserSession A00;
    public AnonymousClass251 A01;
    public Boolean A02;
    public final C26970CmY A03 = new C26970CmY(this);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1905149319);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-784432174, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(966598912);
        super.onDestroy();
        AnonymousClass251 anonymousClass251 = this.A01;
        if (anonymousClass251 == null) {
            C24750yX.A0O("proModeStateManager");
            throw C0RU.createAndThrow();
        }
        C26970CmY c26970CmY = this.A03;
        C24750yX.A0G(c26970CmY, 0);
        List list = anonymousClass251.A05;
        list.remove(c26970CmY);
        if (list.isEmpty()) {
            AbstractC45281yp.A01(anonymousClass251.A04, AbstractC22356AkH.A0Z(anonymousClass251.A02));
        }
        C0DX.A08(-637825561, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C27750D2l c27750D2l = (C27750D2l) AbstractC272018e.A05(82281);
        String str = "fbUserSession";
        if (this.A00 != null) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27750D2l.A00), C18M.A00(1674));
            if (c62112rgA0A.isSampled()) {
                C62112rg.A06(c62112rgA0A, "promode_enablement_flow");
                AbstractC22363AkO.A1B(new C23271B0d(), c62112rgA0A, "settings");
            }
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                AnonymousClass251 anonymousClass251 = (AnonymousClass251) C1C7.A05(fbUserSession, 67908);
                this.A01 = anonymousClass251;
                str = "proModeStateManager";
                if (anonymousClass251 != null) {
                    C26970CmY c26970CmY = this.A03;
                    C24750yX.A0G(c26970CmY, 0);
                    List list = anonymousClass251.A05;
                    list.add(c26970CmY);
                    if (list.size() == 1) {
                        AbstractC45281yp.A00(anonymousClass251.A04, AbstractC22356AkH.A0Z(anonymousClass251.A02));
                    }
                    AnonymousClass251 anonymousClass2512 = this.A01;
                    if (anonymousClass2512 != null) {
                        anonymousClass2512.A02(C22404Al4.A0B(this, 7));
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
