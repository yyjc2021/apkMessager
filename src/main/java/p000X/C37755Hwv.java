package p000X;

import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hwv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37755Hwv extends C62082rd {
    public static final String __redex_internal_original_name = "BugReporterDescriptionFragment";
    public Set A00;
    public boolean A01;
    public FbUserSession A02;
    public final C273418w A03 = C273518x.A00(67682);
    public final C0K4 A04;
    public final JKJ A05;
    public final Function2 A06;

    public C37755Hwv() {
        C55321RfK c55321RfK = new C55321RfK(this, 9);
        C55321RfK c55321RfK2 = new C55321RfK(this, 10);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C55321RfK(c55321RfK, 11));
        this.A04 = AbstractC22352AkD.A0C(new C55321RfK(c0k4A00, 12), c55321RfK2, new HTR(7, null, c0k4A00), AbstractC93734aB.A1G(C45042LLk.class));
        this.A06 = new HTW(this, 16);
        this.A05 = new JKJ(this);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList<String> stringArrayList;
        int iA02 = C0DX.A02(801296506);
        C0K4 c0k4 = this.A04;
        String str = (String) ((C45042LLk) c0k4.getValue()).A00.getValue();
        if (str == null) {
            str = "";
        }
        String str2 = ((C45042LLk) c0k4.getValue()).A02;
        this.A00 = (bundle == null || (stringArrayList = bundle.getStringArrayList("guided_description_key")) == null) ? AbstractC165607oQ.A1B() : AbstractC12100Xa.A0w(stringArrayList);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        RectF rectF = IRD.A08;
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        JKJ jkj = this.A05;
        Function2 function2 = this.A06;
        AbstractC22361AkM.A0y(3, str2, jkj, function2);
        IRD ird = new IRD();
        ird.A00 = fbUserSession;
        ird.A03 = str;
        ird.A02 = str2;
        ird.A01 = jkj;
        ird.A04 = function2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(ird, c41681s6A0I);
        anonymousClass209A01.A01(false);
        LithoView lithoViewA04 = LithoView.A04(AbstractC36437HSs.A0j(this), anonymousClass209A01.A00());
        C0DX.A08(-1298110694, iA02);
        return lithoViewA04;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        Set set = this.A00;
        if (set == null) {
            C24750yX.A0O("guidedDescription");
            throw C0RU.createAndThrow();
        }
        bundle.putStringArrayList("guided_description_key", AnonymousClass001.A0v(set));
    }
}
