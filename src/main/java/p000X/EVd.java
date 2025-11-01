package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVd extends C62082rd {
    public static final String __redex_internal_original_name = "BlockPeopleFragmentV2";
    public FKW A00;
    public C34664GdI A01;
    public int A02;
    public LithoView A03;
    public C93774aF A04;
    public final C273418w A07 = C273318u.A00(115497);
    public final C273418w A06 = AbstractC165607oQ.A0M();
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A08 = C27791Ba.A01(this, 49494);

    public static final void A01(EVd eVd, ImmutableList immutableList, ImmutableList immutableList2, int i, boolean z, boolean z2) {
        eVd.A02 = i;
        Context context = eVd.getContext();
        if (context == null) {
            FragmentActivity activity = eVd.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC165617oR.A0l(eVd, 65552));
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        ExB exB = new ExB();
        C31869Eum c31869Eum = new C31869Eum(exB, c41681s6A0L, 0, 0);
        c31869Eum.A03 = new String[]{"addPeopleButtonClickListener", "blockedContactsListItems", "blockedPeopleType", "colorScheme", "fbUserSession", "isLoading", "migIconResolver", "selectedTab", "shouldShowOtherTab", "tabSelectedListener", "tabTitles", "upButtonClickedListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        c31869Eum.A02 = bitSetA1D;
        c31869Eum.A01 = exB;
        c31869Eum.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        exB.A01 = fbUserSessionA08;
        bitSetA1D.set(4);
        exB.A04 = new Gw3(eVd, 18);
        bitSetA1D.set(0);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(eVd.A05);
        ExB exB2 = c31869Eum.A01;
        exB2.A06 = migColorSchemeA0o;
        BitSet bitSet = c31869Eum.A02;
        bitSet.set(3);
        if (immutableList == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        exB2.A08 = immutableList;
        bitSet.set(1);
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(eVd.A06);
        ExB exB3 = c31869Eum.A01;
        exB3.A02 = c45761zkA0D;
        BitSet bitSet2 = c31869Eum.A02;
        bitSet2.set(6);
        FKW fkw = eVd.A00;
        if (fkw == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        exB3.A03 = fkw;
        bitSet2.set(2);
        exB3.A05 = new GwM(eVd, z);
        bitSet2.set(9);
        exB3.A07 = GwU.A00(eVd, 33);
        bitSet2.set(11);
        exB3.A0A = z;
        bitSet2.set(5);
        exB3.A09 = immutableList2;
        bitSet2.set(10);
        exB3.A00 = i;
        bitSet2.set(7);
        exB3.A0B = z2;
        bitSet2.set(8);
        AbstractC88894Cm.A05(bitSet2, c31869Eum.A03, 12);
        c31869Eum.A0D();
        ExB exB4 = c31869Eum.A01;
        C24750yX.A0C(exB4);
        LithoView lithoView = eVd.A03;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        ComponentTree componentTree = lithoView.A00;
        if (componentTree == null) {
            ECI.A1N(exB4, lithoView.A0A, lithoView);
        } else {
            componentTree.A0M(exB4);
        }
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        C34664GdI c34664GdI = this.A01;
        if (c34664GdI == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c34664GdI.A01();
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FKW fkw;
        this.A04 = (C93774aF) AbstractC272018e.A05(49152);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || !bundle2.containsKey("block_people_type") || bundle2.getSerializable("block_people_type") == null) {
            fkw = FKW.A02;
        } else {
            Serializable serializable = bundle2.getSerializable("block_people_type");
            C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.wellbeing.selfremediation.globalblock.commons.BlockPeopleType");
            fkw = (FKW) serializable;
        }
        this.A00 = fkw;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C4MP c4mp = (C4MP) C273418w.A0D(this.A07);
        FKW fkw2 = this.A00;
        if (bundle != null) {
            bundle.getInt("SELECTED_TAB");
        }
        AbstractC272018e.A0F(c4mp);
        try {
            C24750yX.A0J(fbUserSessionA0L, fkw2);
            C34664GdI c34664GdI = new C34664GdI();
            c34664GdI.A0E = new C34139G8q(c34664GdI);
            c34664GdI.A08 = C273518x.A00(16406);
            c34664GdI.A0A = AbstractC165607oQ.A0J();
            c34664GdI.A06 = C273518x.A00(69194);
            c34664GdI.A05 = C273318u.A00(148072);
            c34664GdI.A07 = AbstractC165607oQ.A0N();
            c34664GdI.A09 = C273518x.A00(16469);
            c34664GdI.A00 = fbUserSessionA0L;
            c34664GdI.A02 = AbstractC29061Hl.A02(fbUserSessionA0L, 16670);
            c34664GdI.A0D = this;
            C273418w.A0G(c34664GdI.A05);
            Context contextRequireContext = requireContext();
            CallerContext callerContextA0C = AbstractC93744aC.A0C(c34664GdI);
            C32809FcT c32809FcT = new C32809FcT();
            c32809FcT.A00 = contextRequireContext;
            c32809FcT.A01 = callerContextA0C;
            c32809FcT.A03 = C273318u.A01(contextRequireContext, 82799);
            c32809FcT.A02 = C273318u.A01(contextRequireContext, 65947);
            c32809FcT.A04 = C273518x.A00(67887);
            c32809FcT.A06 = C273318u.A00(101073);
            c32809FcT.A05 = ECF.A0X();
            c32809FcT.A07 = AbstractC165607oQ.A0K();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c34664GdI.A0C = c32809FcT;
            c34664GdI.A0B = fkw2;
            c34664GdI.A0G = new SimpleDateFormat("MMM dd, yyyy", ((C1D3) C273418w.A0D(c34664GdI.A09)).A04());
            c34664GdI.A0H = new SimpleDateFormat("MM/dd/yy", ((C1D3) C273418w.A0D(c34664GdI.A09)).A04());
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            builderA0x.add((Object) ((HT1) C273418w.A0D(c34664GdI.A07)).getString(2132017873));
            c34664GdI.A0F = ECF.A14(builderA0x, ((HT1) C273418w.A0D(c34664GdI.A07)).getString(2132029889));
            c34664GdI.A0I = AnonymousClass001.A0v(AbstractC16250gj.A1H(ImmutableList.m410of(), ImmutableList.m410of(), ImmutableList.m410of()));
            c34664GdI.A04 = AbstractC29061Hl.A02(fbUserSessionA0L, 65744);
            c34664GdI.A03 = C273318u.A01(requireContext(), 66203);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A01 = c34664GdI;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0035  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LithoView lithoView;
        String str;
        int iA02 = C0DX.A02(-1851906948);
        this.A03 = ECI.A0J(this);
        Window window = requireActivity().getWindow();
        if (window == null) {
            lithoView = this.A03;
            if (lithoView == null) {
                C0DX.A08(-1883228633, iA02);
                return lithoView;
            }
            str = "lithoView";
        } else {
            C93774aF c93774aF = this.A04;
            if (c93774aF == null) {
                str = "migSystemBarUiHelper";
            } else {
                c93774aF.A02(window, AbstractC165627oS.A0o(this.A05));
                lithoView = this.A03;
                if (lithoView == null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1195132064);
        super.onPause();
        C34664GdI c34664GdI = this.A01;
        if (c34664GdI == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C4EB c4eb = c34664GdI.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C0DX.A08(114171422, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putInt("SELECTED_TAB", this.A02);
    }
}
