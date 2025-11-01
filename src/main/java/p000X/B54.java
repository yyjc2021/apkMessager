package p000X;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B54 extends C62082rd implements C4AH {
    public static final EnumC25946CKs A0D = EnumC25946CKs.A02;
    public static final String __redex_internal_original_name = "OmnipickerPublicGroupChatCreationScreenFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public C34820Gfu A02;
    public LithoView A03;
    public D55 A04;
    public Long A06;
    public boolean A08;
    public final C273418w A0A = AbstractC22354AkF.A0V(this);
    public final C273418w A0B = C273518x.A00(147938);
    public EnumC25946CKs A05 = A0D;
    public String A07 = "";
    public final Set A0C = AbstractC165607oQ.A1B();
    public final Observer A09 = new DGJ(this, 27);

    public static final C24837BmE A01(B54 b54) {
        int i;
        FbUserSession fbUserSession = b54.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b54.A0A);
        EnumC25946CKs enumC25946CKs = b54.A05;
        String str = b54.A07;
        int iOrdinal = enumC25946CKs.ordinal();
        if (iOrdinal == 1) {
            i = b54.requireArguments().getInt("private_group_name_max_length", Integer.MAX_VALUE);
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            i = 75;
        }
        int iOrdinal2 = b54.A05.ordinal();
        boolean z = true;
        if (iOrdinal2 == 1) {
            z = false;
            if (A02(b54).size() >= b54.requireArguments().getInt("private_group_min_picked_users", 0)) {
                z = true;
            }
        } else {
            if (iOrdinal2 != 0) {
                throw C18N.A16();
            }
            String strA0r = AbstractC93744aC.A0r(b54.A07);
            if (strA0r.length() == 0 || AbstractC18130li.A0Q(strA0r)) {
                z = false;
            }
        }
        boolean z2 = A02(b54).size() >= b54.requireArguments().getInt("private_group_min_picked_users", 0);
        List listA02 = A02(b54);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(b54, 98);
        C22433AlX c22433AlXA0v = AbstractC22352AkD.A0v(b54, 47);
        C22433AlX c22433AlXA0v2 = AbstractC22352AkD.A0v(b54, 48);
        C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(b54, 99);
        C22433AlX c22433AlXA0v3 = AbstractC22352AkD.A0v(b54, 49);
        C18O.A1M(migColorSchemeA0o, 2, str);
        C24837BmE c24837BmE = new C24837BmE();
        c24837BmE.A01 = fbUserSession;
        c24837BmE.A03 = migColorSchemeA0o;
        c24837BmE.A02 = enumC25946CKs;
        c24837BmE.A04 = str;
        c24837BmE.A00 = i;
        c24837BmE.A0B = z;
        c24837BmE.A0C = z2;
        c24837BmE.A05 = listA02;
        c24837BmE.A06 = c22615AoZA0w;
        c24837BmE.A0A = c22433AlXA0v;
        c24837BmE.A08 = c22433AlXA0v2;
        c24837BmE.A07 = c22615AoZA0w2;
        c24837BmE.A09 = c22433AlXA0v3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24837BmE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A02(B54 b54) {
        ?? A0t;
        Bundle bundleRequireArguments = b54.requireArguments();
        if (Build.VERSION.SDK_INT >= 33) {
            Object[] parcelableArray = bundleRequireArguments.getParcelableArray("initial_picked_users", User.class);
            A0t = parcelableArray != null ? AbstractC061004r.A0D(parcelableArray) : C17700kr.A00;
        } else {
            Parcelable[] parcelableArray2 = bundleRequireArguments.getParcelableArray("initial_picked_users");
            if (parcelableArray2 != null) {
                List listA0D = AbstractC061004r.A0D(parcelableArray2);
                A0t = AnonymousClass001.A0t();
                for (Object obj : listA0D) {
                    if (obj instanceof User) {
                        A0t.add(obj);
                    }
                }
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : A0t) {
            AbstractC22358AkJ.A1W(((User) obj2).A17, obj2, arrayListA0t, b54.A0C);
        }
        return arrayListA0t;
    }

    public static final void A03(B54 b54) {
        C34820Gfu c34820Gfu = b54.A02;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        b54.A02 = null;
        b54.A06 = null;
        b54.A08 = false;
    }

    public static final void A04(B54 b54) {
        C34820Gfu c34820GfuA01 = b54.A02;
        if (c34820GfuA01 == null) {
            c34820GfuA01 = ((GDQ) AbstractC165617oR.A0l(b54, 82473)).A01(b54.requireContext(), 2132029523);
            b54.A02 = c34820GfuA01;
        }
        c34820GfuA01.ABM();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        AbstractC272018e.A05(147690);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A04 = new D55(fbUserSession, requireContext());
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        InterfaceC875145m interfaceC875145m = this.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return true;
            }
            InterfaceC875145m interfaceC875145m2 = this.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return true;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1718671226);
        D55 d55 = this.A04;
        if (d55 == null) {
            C24750yX.A0O("communityCreationRepo");
            throw C0RU.createAndThrow();
        }
        d55.A03.observe(getViewLifecycleOwner(), this.A09);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A03 = lithoViewA0Q;
        AbstractC22364AkP.A11(ComponentTree.A01(A01(this), lithoViewA0Q.A0A), lithoViewA0Q, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
        LithoView lithoView = this.A03;
        C0DX.A08(-203930220, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(988645334);
        super.onDestroy();
        D55 d55 = this.A04;
        if (d55 == null) {
            C24750yX.A0O("communityCreationRepo");
            throw C0RU.createAndThrow();
        }
        if (d55.A00 != null) {
            C4GJ c4gjA0Z = AbstractC22356AkH.A0Z(d55.A08);
            InterfaceC76223ei interfaceC76223ei = d55.A00;
            C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
            AbstractC45281yp.A01(interfaceC76223ei, c4gjA0Z);
        }
        C34820Gfu c34820Gfu = this.A02;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        this.A02 = null;
        C0DX.A08(-1421620809, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1228134538);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(-61221605, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("selected_audience_type", this.A05.strVal);
        bundle.putString("name_input_raw_val", this.A07);
        bundle.putStringArray("removed_user_ids", (String[]) this.A0C.toArray(new String[0]));
        bundle.putString("pending_community_creation_task_id", AbstractC93754aD.A0s(this.A06));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String string2;
        Long lA0g;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = new C112925Rc(view);
        if (bundle == null || (string = bundle.getString("selected_audience_type")) == null) {
            string = requireArguments().getString("initial_audience_type");
        }
        EnumC25946CKs enumC25946CKsA00 = AbstractC26480CeF.A00(string);
        if (enumC25946CKsA00 == null) {
            enumC25946CKsA00 = A0D;
        }
        this.A05 = enumC25946CKsA00;
        if ((bundle == null || (string2 = bundle.getString("name_input_raw_val")) == null) && (string2 = requireArguments().getString("initial_group_name")) == null) {
            string2 = "";
        }
        this.A07 = string2;
        if (bundle != null) {
            String[] stringArray = bundle.getStringArray("removed_user_ids");
            if (stringArray != null) {
                Set set = this.A0C;
                set.clear();
                AbstractC11850Vz.A06(set, stringArray);
            }
            String string3 = bundle.getString("pending_community_creation_task_id");
            if (string3 != null && (lA0g = AbstractC18180ln.A0g(string3)) != null) {
                this.A08 = true;
                A04(this);
                this.A06 = lA0g;
                D55 d55 = this.A04;
                if (d55 != null) {
                    long jLongValue = lA0g.longValue();
                    d55.A01(jLongValue);
                    D55 d552 = this.A04;
                    if (d552 != null) {
                        d552.A02(jLongValue);
                    }
                }
                C24750yX.A0O("communityCreationRepo");
                throw C0RU.createAndThrow();
            }
        }
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            lithoView.A11(A01(this));
        }
    }
}
