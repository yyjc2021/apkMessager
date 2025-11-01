package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.maps.GenericMapsFragment;
import com.google.android.gms.location.LocationServices;
import com.google.common.base.Preconditions;

/* loaded from: classes8.dex */
public final class JXP {
    public FbFragmentActivity A00;
    public C49N A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public J4E A07;
    public C40135J1z A08;
    public GenericMapsFragment A09;
    public Integer A0A;
    public boolean A0B;
    public String A0C;
    public String A0D;

    public static void A00(JXP jxp, Integer num) {
        String strA00;
        C40135J1z c40135J1z = jxp.A08;
        String str = jxp.A0D;
        String str2 = jxp.A0C;
        switch (num.intValue()) {
            case 1:
                strA00 = "DIALOG_CANCEL";
                break;
            case 2:
                strA00 = "DIALOG_NOT_NEEDED";
                break;
            case 3:
                strA00 = "DIALOG_NOT_POSSIBLE";
                break;
            case 4:
                strA00 = AbstractC93724aA.A00(870);
                break;
            default:
                strA00 = "DIALOG_SUCCESS";
                break;
        }
        c40135J1z.A00.A00("gms_ls_upsell_result", new C43289KcJ(c40135J1z, str, str2, strA00));
        GenericMapsFragment genericMapsFragment = jxp.A09;
        String str3 = genericMapsFragment.A04;
        if (str3.equals("mechanism_get_direction_button")) {
            GenericMapsFragment.A01(genericMapsFragment);
            return;
        }
        if (!str3.equals("mechanism_my_location_button")) {
            C18960nH.A02(GenericMapsFragment.class, "Unrecognized mechanism");
            return;
        }
        if (num == C0RG.A00 || num == C0RG.A0C) {
            if (genericMapsFragment.A01.A04() == C0RG.A0N) {
                genericMapsFragment.A03.A1Q(new C42521KAt(genericMapsFragment, 1));
                return;
            }
            C42658KGc c42658KGc = new C42658KGc(genericMapsFragment, 0);
            FragmentActivity activity = genericMapsFragment.getActivity();
            if (activity != null) {
                C41886Jr7 c41886Jr7 = new C41886Jr7(activity, null);
                String[] strArr = GenericMapsFragment.A0G;
                MJh mJh = MJh.A0j;
                C24750yX.A0G(strArr, 0);
                String str4 = mJh.callerName;
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA04 = C273418w.A04(c41886Jr7.A03);
                C41886Jr7.A00(fbUserSessionA04, c41886Jr7, "os_prompt_impression", "precise", str4, "generic_maps_fragment", AnonymousClass001.A0w());
                C24750yX.A0G(fbUserSessionA04, 0);
                c41886Jr7.A00.AHf(new C42660KGe(fbUserSessionA04, c41886Jr7, c42658KGc, str4, "generic_maps_fragment"), strArr);
            }
        }
    }

    public void A01(JDF jdf, String str) {
        if (this.A0B || this.A0A != null) {
            return;
        }
        Preconditions.checkNotNull(this.A00);
        Preconditions.checkNotNull(this.A09);
        this.A0D = "surface_generic_map_fragment";
        this.A0C = str;
        C40135J1z c40135J1z = this.A08;
        c40135J1z.A00.A00("gms_ls_upsell_requested", new C43287KcH(c40135J1z, str));
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A06);
        C5LB c5lbA0b = AbstractC36439HSu.A0b(this.A04);
        EnumC39717Itm enumC39717Itm = EnumC39717Itm.A01;
        J4E j4e = this.A07;
        MWO mwo = j4e.A02;
        C33511cA c33511cA = LocationServices.A00;
        C42707KIb c42707KIb = new C42707KIb();
        M8F m8fA00 = mwo.A00(null, c33511cA, c42707KIb, c42707KIb);
        c42707KIb.A00 = m8fA00;
        m8fA00.A07();
        c5lbA0b.A04(new C45184LWe(fbUserSessionA0F, this, 2), C2AA.A00(new O4T(4, fbUserSessionA0F, jdf, j4e), c42707KIb.A01, C1E5.A01), enumC39717Itm);
    }
}
