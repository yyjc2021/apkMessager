package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.EVx */
/* loaded from: classes7.dex */
public final class C30606EVx extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "MontageAudiencePickerFragment";
    public int A00;
    public MenuItem A01;
    public MenuItem A02;
    public ProgressBar A03;
    public Toolbar A04;
    public GLL A05;
    public C27462CvW A06;
    public C30601EVp A07;
    public C93784aG A08;
    public String A09;
    public InputMethodManager A0A;
    public C51S A0B;
    public FZH A0C;
    public final C273418w A0D = AbstractC93734aB.A0W();

    public static final ImmutableList A01(C30606EVx c30606EVx, List list) {
        if (list == null) {
            return C18N.A0c();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C51S c51s = c30606EVx.A0B;
            if (c51s == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Object obj = list.get(i);
            if (obj == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ThreadKey threadKeyA0S = ECG.A0S(c51s, (UserKey) obj);
            if (threadKeyA0S != null) {
                builder.add((Object) threadKeyA0S);
            }
        }
        return C1C4.A01(builder);
    }

    public static final void A02(C30606EVx c30606EVx) {
        MenuItem menuItem;
        C30601EVp c30601EVp = c30606EVx.A07;
        if (c30601EVp == null || (menuItem = c30606EVx.A02) == null) {
            return;
        }
        InputMethodManager inputMethodManager = c30606EVx.A0A;
        if (inputMethodManager == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        SearchView searchView = (SearchView) menuItem.getActionView();
        if (searchView != null) {
            searchView.mOnQueryChangeListener = new C34541GbE(inputMethodManager, c30601EVp, 2);
            searchView.mOnSearchClickListener = new ViewOnClickListenerC34475Ga5();
            final C34544GbH c34544GbH = new C34544GbH(c30601EVp);
            menuItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: X.0UU
                @Override // android.view.MenuItem.OnActionExpandListener
                public boolean onMenuItemActionCollapse(MenuItem menuItem2) {
                    return c34544GbH.CEg();
                }

                @Override // android.view.MenuItem.OnActionExpandListener
                public boolean onMenuItemActionExpand(MenuItem menuItem2) {
                    return true;
                }
            });
            searchView.setQueryHint(c30606EVx.getString(2132027119));
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FragmentActivity activity;
        this.A06 = (C27462CvW) AbstractC272018e.A05(82531);
        this.A0A = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
        this.A0C = (FZH) AbstractC165617oR.A0l(this, 100182);
        this.A0B = (C51S) AbstractC22356AkH.A0l(this, 65901);
        this.A08 = AbstractC22358AkJ.A0l();
        FZH fzh = this.A0C;
        if (fzh != null) {
            if ((!((C34581eE) C273418w.A0D(fzh.A03)).A00() || ((C34640Gcq) fzh.A00.get()).A00() == C0RG.A00) && (activity = getActivity()) != null) {
                activity.finish();
            }
        }
    }

    public final void A1X(UserKey userKey, boolean z) {
        C30601EVp c30601EVp;
        if (this.A07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C51S c51s = this.A0B;
        if (c51s == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
        if (threadKeyA00 == null || (c30601EVp = this.A07) == null) {
            return;
        }
        c30601EVp.A1X(threadKeyA00, z);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        int i;
        C23061AwO c23061AwOA0b;
        GLL gll = this.A05;
        if (gll == null || !gll.A04()) {
            GLL gll2 = this.A05;
            if (gll2 != null) {
                gll2.A02();
            }
            GLL gll3 = this.A05;
            if (gll3 == null) {
                return false;
            }
            View view = gll3.A0A.mView;
            if (view != null) {
                AbstractC1072652a.A01(view);
            }
            if (gll3.A07 != FKO.A02 && gll3.A0A.A00 >= 10) {
                int iA00 = GLL.A00(gll3);
                if (iA00 != 0) {
                    i = iA00 < 10 ? 2132027614 : 2132027613;
                }
                Context context = gll3.A0A.getContext();
                if (context == null) {
                    throw AnonymousClass001.A0O();
                }
                c23061AwOA0b = AbstractC165637oT.A0b(context);
                c23061AwOA0b.A0M(2132027311);
                c23061AwOA0b.A05(i);
                GUS.A02(c23061AwOA0b, gll3, 55, 2132027310);
                c23061AwOA0b.A0B(null, 2132027309);
            }
            gll3.A08.A00.finish();
            return true;
        }
        C93784aG c93784aG = this.A08;
        if (c93784aG == null) {
            C24750yX.A0O("alertDialogBuilderFactory");
            throw C0RU.createAndThrow();
        }
        c23061AwOA0b = AbstractC22355AkG.A0V(this, c93784aG);
        c23061AwOA0b.A0M(2132027319);
        c23061AwOA0b.A05(2132027315);
        c23061AwOA0b.A0K(false);
        GUS.A02(c23061AwOA0b, this, 56, 2132027317);
        c23061AwOA0b.A0B(null, 2132027314);
        c23061AwOA0b.A03();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-2074694416);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0476, viewGroup, false);
        C0DX.A08(1202603332, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1442573529);
        super.onPause();
        GLL gll = this.A05;
        if (gll != null) {
            C475727j c475727j = gll.A03;
            if (c475727j != null) {
                c475727j.A00(false);
            }
            C32924Fex c32924Fex = gll.A0B;
            if (c32924Fex != null) {
                c32924Fex.A04.A01(c32924Fex.A01);
            }
        }
        C0DX.A08(-1998713198, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        boolean z;
        C85303yD c85303yDA03;
        Function function;
        int iA02 = C0DX.A02(-1199090648);
        super.onResume();
        GLL gll = this.A05;
        if (gll != null) {
            FbUserSession fbUserSession = gll.A01;
            gll.A02.A01();
            C32924Fex c32924Fex = gll.A0B;
            if (c32924Fex != null) {
                FKO fko = gll.A07;
                if (fko == FKO.A02) {
                    c32924Fex.A00();
                } else if (fko == FKO.A03) {
                    C2TU c2tu = c32924Fex.A03;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c2tu.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new EEI(2, 13, c2tu, mailboxFutureImplA04), false);
                    mailboxFutureImplA04.addResultCallback(c32924Fex.A02);
                }
            } else {
                C475727j c475727j = gll.A03;
                if (c475727j != null) {
                    c475727j.A00(true);
                }
                C32743Fag c32743Fag = gll.A05;
                FKO fko2 = gll.A07;
                boolean zA0V = C24750yX.A0V(fbUserSession, fko2);
                if (fko2 == FKO.A02) {
                    z = true;
                    C64352vo c64352voA00 = C64352vo.A00(66);
                    c64352voA00.A09("count", 5000);
                    C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                    c84793wtA00.A04 = 0L;
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    AbstractC93734aB.A1N(c84793wtA00, 1567251216773138L);
                    c85303yDA03 = c1obA02.A03(c84793wtA00);
                    function = H7T.A00;
                } else {
                    z = false;
                    C64352vo c64352voA002 = C64352vo.A00(65);
                    c64352voA002.A09("count", 5000);
                    C84793wt c84793wtA002 = C84793wt.A00(c64352voA002);
                    c84793wtA002.A04 = 0L;
                    C1OB c1obA022 = C1O9.A02(fbUserSession);
                    AbstractC93734aB.A1N(c84793wtA002, 1567251216773138L);
                    c85303yDA03 = c1obA022.A03(c84793wtA002);
                    function = H7U.A00;
                }
                C2AH c2ahA0Z = ECJ.A0Z(c32743Fag.A02, function, c85303yDA03);
                C2AH c2ahA0Z2 = ECJ.A0Z(c32743Fag.A03, new EKG(zA0V ? 1 : 0, c32743Fag, z), c2ahA0Z);
                ED5 ed5 = new ED5(gll, 9);
                C1E6.A0E(ed5, c2ahA0Z2, gll.A0H);
                gll.A03 = new C475727j(ed5, c2ahA0Z2);
            }
            C32924Fex c32924Fex2 = gll.A0B;
            if (c32924Fex2 != null) {
                c32924Fex2.A04.A00(c32924Fex2.A01);
            }
        }
        C0DX.A08(-1679962405, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A03 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ccc);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ea1);
        C24750yX.A0K(viewA07, AbstractC44809L6o.A00(61));
        Toolbar toolbar = (Toolbar) viewA07;
        this.A04 = toolbar;
        String str = this.A09;
        this.A09 = str;
        if (toolbar != null) {
            TextView textViewA0D = ECF.A0D(toolbar, R.id._name_removed__res_0x7f0b173c);
            if (textViewA0D == null) {
                throw AnonymousClass001.A0O();
            }
            textViewA0D.setText(str);
        }
        toolbar.A0J(R.menu._name_removed__res_0x7f0f000c);
        K2O k2oA0F = toolbar.A0F();
        MenuItem menuItemFindItem = k2oA0F.findItem(R.id._name_removed__res_0x7f0b006c);
        if (menuItemFindItem == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = menuItemFindItem;
        MenuItem menuItemFindItem2 = k2oA0F.findItem(R.id._name_removed__res_0x7f0b004e);
        this.A01 = menuItemFindItem2;
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(true);
        }
        MenuItem menuItem = this.A01;
        if (menuItem != null) {
            menuItem.setEnabled(false);
        }
        MenuItem menuItem2 = this.A02;
        if (menuItem2 != null) {
            C1BN.A0A();
            C27462CvW c27462CvW = this.A06;
            if (c27462CvW != null) {
                c27462CvW.A00(requireContext(), menuItem2);
            }
        }
        A02(this);
        toolbar.A0K(2132019039);
        toolbar.A0K = new C34542GbF(this, 1);
        toolbar.A0P(ViewOnClickListenerC34510Gai.A00(this, 60));
    }
}
