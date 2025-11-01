package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hws, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37752Hws extends C62082rd {
    public static final String __redex_internal_original_name = "BugReporterProblemTagsFragment";
    public Set A00;
    public FbUserSession A01;
    public final C273418w A02 = C273318u.A00(147457);
    public final Function1 A03 = new C43769Kkr(this, 22);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        String str;
        ArrayList<String> stringArrayList;
        int iA02 = C0DX.A02(-1740901471);
        C0M4 c0m4 = this.A02.A00;
        c0m4.get();
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        C24750yX.A0C(resourcesA05);
        String strA0k = AbstractC93744aC.A0k(resourcesA05, 2132025994);
        c0m4.get();
        Resources resourcesA052 = AbstractC93744aC.A05(this);
        C24750yX.A0C(resourcesA052);
        String[] stringArray = resourcesA052.getStringArray(R.array._name_removed__res_0x7f030030);
        C24750yX.A0C(stringArray);
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(AbstractC061004r.A0D(stringArray));
        this.A00 = (bundle == null || (stringArrayList = bundle.getStringArrayList("tagged_problems_key")) == null) ? AbstractC165607oQ.A1B() : AbstractC12100Xa.A0w(stringArrayList);
        if (this.A01 == null) {
            str = "fbUserSession";
        } else {
            if (C18N.A1X(C1CO.A03(), 72340211481711109L)) {
                arrayListA0g.add(ECF.A06(arrayListA0g), "AI Tab");
            }
            C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
            long j = IPJ.A05;
            List listA0m = AbstractC12100Xa.A0m(arrayListA0g);
            Set set = this.A00;
            if (set != null) {
                Set setA0x = AbstractC12100Xa.A0x(set);
                Function1 function1 = this.A03;
                AbstractC22360AkL.A1O(setA0x, function1);
                IPJ ipj = new IPJ();
                ipj.A00 = strA0k;
                ipj.A01 = listA0m;
                ipj.A02 = setA0x;
                ipj.A03 = function1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(ipj, c41681s6A0I);
                anonymousClass209A01.A01(false);
                LithoView lithoViewA04 = LithoView.A04(AbstractC36437HSs.A0j(this), anonymousClass209A01.A00());
                C0DX.A08(1678953178, iA02);
                return lithoViewA04;
            }
            str = "taggedProblemsSet";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        Set set = this.A00;
        if (set != null) {
            bundle.putStringArrayList("tagged_problems_key", AnonymousClass001.A0v(set));
        } else {
            C24750yX.A0O("taggedProblemsSet");
            throw C0RU.createAndThrow();
        }
    }
}
