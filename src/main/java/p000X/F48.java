package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F48 extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MessengerMediaDownloadControlFragment";
    public FbUserSession A00;
    public C34430GRj A01;
    public C27357CtL A02;
    public final C273418w A03 = C273318u.A00(147914);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        C27605CyS c27605CyS;
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
        C273418w.A0G(this.A03);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A01 = new C34430GRj(fragmentActivityRequireActivity, fbUserSession);
        String string = requireArguments().getString("media_download_title_extra");
        if (string != null) {
            c27605CyS = new C27605CyS();
            c27605CyS.A04 = string;
        } else {
            c27605CyS = new C27605CyS();
        }
        this.A02 = c27605CyS.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        Context context;
        C28051Cd c28051Cd;
        C34430GRj c34430GRj;
        String str;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || (context = getContext()) == null) {
            return;
        }
        C41681s6 c41681s6A07 = AbstractC25831CFz.A07(context, this);
        C27357CtL c27357CtL = this.A02;
        if (c27357CtL == null) {
            str = "titleBarParams";
        } else {
            int i = requireArguments().getInt("media_download_title_res_extra");
            if (i == 2132030676) {
                c28051Cd = C57782iL.A0f;
                c34430GRj = this.A01;
                if (c34430GRj != null) {
                    str = "controller";
                } else {
                    String strA05 = c34430GRj.A05(c28051Cd);
                    C31994Ewy c31994Ewy = new C31994Ewy();
                    C31836EuB c31836EuB = new C31836EuB(c31994Ewy, c41681s6A07, 0, 0);
                    str = "fbUserSession";
                    c31836EuB.A03 = new String[]{"colorScheme", "fbUserSession", "listener", "selectedUri"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                    c31836EuB.A02 = bitSetA1D;
                    c31836EuB.A01 = c31994Ewy;
                    c31836EuB.A00 = c41681s6A07;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        c31994Ewy.A00 = fbUserSession;
                        bitSetA1D.set(1);
                        MigColorScheme migColorSchemeA1a = A1a();
                        C31994Ewy c31994Ewy2 = c31836EuB.A01;
                        c31994Ewy2.A02 = migColorSchemeA1a;
                        BitSet bitSet = c31836EuB.A02;
                        bitSet.set(0);
                        c31994Ewy2.A03 = strA05;
                        bitSet.set(3);
                        c31994Ewy2.A01 = new G0p(this, c28051Cd);
                        bitSet.set(2);
                        AbstractC88894Cm.A05(bitSet, c31836EuB.A03, 4);
                        c31836EuB.A0D();
                        C31994Ewy c31994Ewy3 = c31836EuB.A01;
                        C24750yX.A0C(c31994Ewy3);
                        lithoView.A10(A1Z(c31994Ewy3, c41681s6A07, c27357CtL));
                        return;
                    }
                }
            } else {
                if (i == 2132030677) {
                    c28051Cd = C57782iL.A0h;
                } else if (i == 2132030674) {
                    c28051Cd = C57782iL.A01;
                } else if (i == 2132030675) {
                    c28051Cd = C57782iL.A07;
                }
                c34430GRj = this.A01;
                if (c34430GRj != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1133829117);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1508335167, iA05);
        return lithoViewA08;
    }
}
