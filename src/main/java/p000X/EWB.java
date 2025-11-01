package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWB extends C62082rd implements InterfaceC89624Gb {
    public static final String __redex_internal_original_name = "MessageSearchFragment";
    public Fragment A00;
    public Fragment A01;
    public C62082rd A02;
    public C6VF A03;
    public HM8 A04;
    public G5q A05;
    public GC0 A06;
    public GE7 A08;
    public final GLF A0H = new GLF(this);
    public final C273418w A0B = C273318u.A02(this, 98803);
    public final C273418w A0F = ECG.A0H();
    public final C273418w A0A = C273318u.A00(713);
    public final C273418w A0G = C273318u.A00(164116);
    public final C273418w A0C = C273318u.A00(98638);
    public final C273418w A0D = C273518x.A00(68631);
    public final C273418w A0E = C273518x.A00(67808);
    public Integer A07 = C0RG.A00;
    public final FbUserSession A09 = C18P.A0L(this);

    public static int A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            default:
                return 0;
        }
    }

    /* JADX WARN: Finally extract failed */
    public static final GE7 A02(EWB ewb) {
        GE7 ge7 = ewb.A08;
        if (ge7 != null) {
            return ge7;
        }
        C4MP c4mp = (C4MP) C273418w.A0D(ewb.A0A);
        Context contextRequireContext = ewb.requireContext();
        GLF glf = ewb.A0H;
        C273418w.A0G(ewb.A0G);
        Context contextRequireContext2 = ewb.requireContext();
        FbUserSession fbUserSession = ewb.A09;
        C30417EMf c30417EMf = new C30417EMf(fbUserSession, contextRequireContext2);
        AbstractC272018e.A0F(c4mp);
        try {
            GE7 ge72 = new GE7();
            ge72.A0G = new F3J();
            ge72.A0F = new F3I();
            ge72.A09 = C29T.A03;
            ge72.A07 = C271818c.A00(66086);
            ge72.A06 = C271818c.A00(65825);
            ge72.A00 = contextRequireContext;
            ge72.A02 = fbUserSession;
            ge72.A04 = ECF.A0U(contextRequireContext, 68519);
            ge72.A0C = glf;
            ge72.A0B = c30417EMf;
            ge72.A03 = C271918d.A00(69401);
            glf.getClass();
            ge72.A0I = GwU.A00(glf, 26);
            ge72.A01 = ViewOnClickListenerC34509Gah.A00(ge72, 3);
            AbstractC22355AkG.A12(148021);
            C24750yX.A0G(fbUserSession, 3);
            FZs fZs = new FZs();
            fZs.A00 = contextRequireContext;
            ECG.A19(99160);
            fZs.A02 = new C34703Gdv(fbUserSession, contextRequireContext);
            fZs.A03 = glf;
            fZs.A01 = C273518x.A00(65825);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ge72.A0D = fZs;
            ge72.A0A = (C6VF) C1C7.A04(fbUserSession, 67823);
            ge72.A08 = ECF.A0J(fbUserSession, 49244);
            ge72.A05 = C271818c.A00(67808);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            ewb.A08 = ge72;
            return ge72;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    public static final void A03(EWB ewb, Integer num) {
        if (ECH.A0R(ewb.A0F).A0C(ewb.A09)) {
            C6VF c6vf = ewb.A03;
            if (c6vf != null) {
                c6vf.A02();
            }
        } else {
            C6VF c6vf2 = ewb.A03;
            if (c6vf2 != null) {
                c6vf2.A08(num);
            }
        }
        G5q g5q = ewb.A05;
        if (g5q != null) {
            g5q.A07 = null;
            g5q.A05 = null;
            g5q.A01 = null;
            g5q.A0B = false;
        }
        ewb.A07 = C0RG.A00;
        if (g5q != null) {
            g5q.A08 = false;
        }
        Object obj = ewb.A04;
        if (obj != null) {
            ((FbFragmentActivity) obj).finish();
        }
        GC0 gc0 = ewb.A06;
        if (gc0 != null) {
            gc0.A01();
        }
    }

    public static final void A04(EWB ewb, Integer num) {
        String strA0q;
        LithoView lithoViewA0J;
        GE7 ge7A02;
        C41681s6 c41681s6;
        boolean z;
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            G5q g5q = ewb.A05;
            if (g5q == null) {
                C18960nH.A0E(__redex_internal_original_name, "Unable to set up action bar for thread list when mData is null");
                return;
            }
            strA0q = AbstractC22356AkH.A0q(ewb, g5q.A07, 2132032676);
            C24750yX.A0C(strA0q);
            lithoViewA0J = AbstractC22357AkI.A0J(ewb, R.id._name_removed__res_0x7f0b0e2d);
            ge7A02 = A02(ewb);
            c41681s6 = lithoViewA0J.A0A;
            G5q g5q2 = ewb.A05;
            if (g5q2 == null) {
                throw AnonymousClass001.A0O();
            }
            z = g5q2.A08;
        } else {
            if (iIntValue != 2) {
                return;
            }
            G5q g5q3 = ewb.A05;
            ThreadSummary threadSummary = g5q3 != null ? g5q3.A01 : null;
            FhC fhC = (FhC) C273418w.A0D(ewb.A0B);
            FbUserSession fbUserSession = ewb.A09;
            if (threadSummary == null) {
                throw AnonymousClass001.A0O();
            }
            strA0q = fhC.A03(fbUserSession, threadSummary);
            lithoViewA0J = AbstractC22357AkI.A0J(ewb, R.id._name_removed__res_0x7f0b0e2d);
            ge7A02 = A02(ewb);
            c41681s6 = lithoViewA0J.A0A;
            G5q g5q4 = ewb.A05;
            z = false;
            if (g5q4 != null && g5q4.A08) {
                z = true;
            }
        }
        Ex7 ex7 = new Ex7();
        EuY euY = new EuY(ex7, c41681s6, 0, 0);
        euY.A03 = new String[]{"canExit", "colorScheme", "fbUserSession", "title", "upListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        euY.A02 = bitSetA1D;
        euY.A01 = ex7;
        euY.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ex7.A01 = ge7A02.A02;
        bitSetA1D.set(2);
        MigColorScheme migColorSchemeA0V = ECH.A0V(ge7A02.A00);
        Ex7 ex72 = euY.A01;
        ex72.A02 = migColorSchemeA0V;
        BitSet bitSet = euY.A02;
        bitSet.set(1);
        ex72.A04 = strA0q;
        bitSet.set(3);
        ex72.A03 = ge7A02.A0I;
        bitSet.set(4);
        ex72.A05 = z;
        bitSet.set(0);
        ex72.A00 = ge7A02.A01;
        AbstractC88894Cm.A04(bitSet, euY.A03);
        euY.A0D();
        lithoViewA0J.A10(euY.A01);
    }

    public static final boolean A05(EWB ewb, Integer num) {
        G5q g5q;
        return A06(num, C0RG.A0N) && (g5q = ewb.A05) != null && C24750yX.areEqual(g5q.A05, "integrated_message_search_server");
    }

    public static final boolean A06(Integer num, Integer num2) {
        C24750yX.A0G(num2, 0);
        return A01(num) >= A01(num2);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C0X0 c0x0 = this.mFragmentManager;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        Fragment fragmentA0a = c0x0.A0a(C30455EOd.__redex_internal_original_name);
        if (fragmentA0a == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = ((C30455EOd) fragmentA0a).A00;
        this.A03 = (C6VF) AbstractC29061Hl.A06(this.A09, 67823);
    }

    @Override // p000X.InterfaceC89624Gb
    public void Cpe() {
        dismiss();
    }

    @Override // p000X.InterfaceC89624Gb
    public void dismiss() {
        this.A0H.A03();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof InterfaceC36304HNf) {
            G5q g5q = this.A05;
            Integer num = C24750yX.areEqual(g5q != null ? g5q.A05 : null, "thread_settings") ? C0RG.A01 : C0RG.A00;
            ((InterfaceC36304HNf) fragment).BTU(this.A09, (C30236EEi) C273418w.A0D(this.A0C), this.A0H, A02(this), num);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1503242553);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0415, viewGroup, false);
        C0DX.A08(-32595535, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        C24750yX.A0G(menuItem, 0);
        return menuItem.getItemId() == 16908332 && this.A0H.A03();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        G5q g5q = this.A05;
        if (g5q != null) {
            Integer num = this.A07;
            C24750yX.A0G(num, 0);
            g5q.A03 = num;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x0128  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        String str;
        ThreadSummary threadSummary;
        String str2;
        Long l;
        boolean z;
        G5q g5q;
        String str3;
        G5q g5q2;
        G5q g5q3;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        G5q g5q4 = this.A05;
        if (g5q4 == null || g5q4.A07 == null) {
            C18960nH.A0G(__redex_internal_original_name, "MessageSearchFragment requires a search query!");
            Object obj = this.A04;
            if (obj != null) {
                ((FbFragmentActivity) obj).finish();
                return;
            }
            return;
        }
        Integer num = g5q4.A03;
        Integer num2 = C0RG.A00;
        if (num != num2) {
            if (num != null) {
            }
            view2 = this.mView;
            if (view2 != null) {
                C18P.A11(view2, AbstractC22361AkM.A0V(this));
            }
            GwR.A00(this, ECI.A0a(), 12);
        }
        num = g5q4.A09 ? C0RG.A0N : g5q4.A0A ? C0RG.A0C : C0RG.A01;
        C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
        this.A01 = c0x0A0C.A0a("message_search_thread_list_fragment");
        this.A00 = c0x0A0C.A0a("message_search_thread_message_list_fragment");
        this.A02 = (C62082rd) c0x0A0C.A0a("message_search_context_thread_view_fragment");
        C0A7 c0a7A0F = ECF.A0F(c0x0A0C);
        Fragment fragment = this.A01;
        if (fragment != null) {
            c0a7A0F.A0L(fragment);
        }
        Fragment fragment2 = this.A00;
        if (fragment2 != null) {
            c0a7A0F.A0L(fragment2);
        }
        C62082rd c62082rd = this.A02;
        if (c62082rd != null) {
            c0a7A0F.A0L(c62082rd);
        }
        c0a7A0F.A06();
        G5q g5q5 = this.A05;
        if (g5q5 == null || g5q5.A07 == null) {
            num = num2;
        } else {
            if (A06(num, C0RG.A0N) && !A05(this, num) && ((g5q3 = this.A05) == null || g5q3.A01 == null || g5q3.A06 == null)) {
                num = C0RG.A0C;
            }
            if (A06(num, C0RG.A0C) && ((g5q2 = this.A05) == null || g5q2.A01 == null)) {
                num = C0RG.A01;
            }
        }
        Integer num3 = C0RG.A01;
        ImmutableList immutableList = null;
        if (A06(num, num3) && !A05(this, num)) {
            GLF glf = this.A0H;
            G5q g5q6 = this.A05;
            if (g5q6 == null || g5q6.A07 == null) {
                throw AnonymousClass001.A0O();
            }
            EWB ewb = glf.A00;
            if (ewb.isAdded()) {
                G5q g5q7 = ewb.A05;
                if (g5q7 != null && (str3 = g5q7.A07) != null) {
                    Fragment ewf = ewb.A01;
                    if (ewf == null) {
                        ewf = new EWF();
                        ewb.A01 = ewf;
                    }
                    if (ewf instanceof EWF) {
                        ((EWF) ewf).A08 = str3;
                    }
                }
                if (ewb.A07 != num3) {
                    ewb.A07 = num3;
                    A04(ewb, num3);
                    Fragment fragment3 = ewb.A01;
                    C0A7 c0a7A0L = AbstractC22358AkJ.A0L(ewb);
                    if (fragment3 != null) {
                        c0a7A0L.A0S(fragment3, "message_search_thread_list_fragment", R.id._name_removed__res_0x7f0b0e2c);
                        c0a7A0L.A0X("message_search_thread_list_fragment");
                        c0a7A0L.A06();
                    }
                }
            }
        }
        if (A06(num, C0RG.A0C) && !A05(this, num) && (g5q = this.A05) != null) {
            this.A0H.A02(g5q.A01, g5q.A07, g5q.A00);
        }
        if (A06(num, C0RG.A0N)) {
            GLF glf2 = this.A0H;
            G5q g5q8 = this.A05;
            if (g5q8 != null) {
                str = g5q8.A07;
                threadSummary = g5q8.A01;
                str2 = g5q8.A06;
                l = g5q8.A04;
                immutableList = g5q8.A02;
                z = true;
                if (!g5q8.A0B) {
                }
                glf2.A01(threadSummary, immutableList, l, str, str2, z);
            } else {
                str = null;
                threadSummary = null;
                str2 = null;
                l = null;
            }
            z = false;
            glf2.A01(threadSummary, immutableList, l, str, str2, z);
        }
        view2 = this.mView;
        if (view2 != null) {
        }
        GwR.A00(this, ECI.A0a(), 12);
    }
}
