package com.facebook.messaging.wellbeing.selfremediation.threadwarning;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC08260Ek;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AnonymousClass177;
import p000X.C02M;
import p000X.C03R;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2N6;
import p000X.C31895EvM;
import p000X.C32761Fb7;
import p000X.C32762Fb8;
import p000X.C32822Fcp;
import p000X.C32995Fgu;
import p000X.C34373GKj;
import p000X.C34374GKk;
import p000X.C34413GQe;
import p000X.C34447GSv;
import p000X.C35607Gvi;
import p000X.C35608Gvj;
import p000X.C35609Gvk;
import p000X.C35610Gvl;
import p000X.C36188HIk;
import p000X.C41681s6;
import p000X.C6SN;
import p000X.ECF;
import p000X.ECH;
import p000X.EOJ;
import p000X.EnumC32520FNw;
import p000X.FNA;
import p000X.FOX;
import p000X.GGE;
import p000X.GGF;
import p000X.GLQ;
import p000X.GR6;
import p000X.HOA;
import p000X.HOB;
import p000X.ViewOnClickListenerC34488GaM;
import p000X.ViewOnClickListenerC34492GaQ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupThreadWarningCardFragment extends MigBottomSheetDialogFragment {
    public ThreadSummary A01;
    public C32995Fgu A02;
    public HOA A03;
    public HOB A04;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A05 = AbstractC22354AkF.A0C();
    public int A00 = 8;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A05);
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A06);
        C32995Fgu c32995Fgu = this.A02;
        C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
        C31895EvM c31895EvM = new C31895EvM();
        c31895EvM.A00 = fbUserSessionA0C;
        c31895EvM.A02 = migColorSchemeA0o;
        c31895EvM.A01 = c32995Fgu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31895EvM;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        HOA hoa = this.A03;
        if (hoa != null) {
            hoa.onCancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x031e  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) throws IllegalAccessException, IllegalArgumentException {
        Parcelable.Creator creator;
        C32995Fgu c32995Fgu;
        int i;
        Object[] objArr;
        String quantityString;
        ArrayList arrayListA1R;
        int i2;
        int iA02 = C0DX.A02(199051799);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Object obj = ThreadSummary.class.getDeclaredField("CREATOR").get(null);
        if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
            IllegalArgumentException illegalArgumentExceptionA0i = AbstractC22361AkM.A0i(ThreadSummary.class);
            C0DX.A08(1608496599, iA02);
            throw illegalArgumentExceptionA0i;
        }
        ThreadSummary threadSummary = (ThreadSummary) ((Parcelable) AbstractC08260Ek.A01(creator, bundleRequireArguments.getParcelable("thread_summary"), ThreadSummary.class));
        if (threadSummary == null) {
            A0z();
            i2 = -932107359;
        } else {
            this.A01 = threadSummary;
            this.A00 = bundleRequireArguments.getInt("entrypoint");
            Context contextRequireContext = requireContext();
            C32761Fb7 c32761Fb7 = (C32761Fb7) AbstractC272018e.A07(contextRequireContext, 100622);
            ThreadSummary threadSummary2 = this.A01;
            if (threadSummary2 == null) {
                C24750yX.A0O("threadSummary");
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSessionA0C = AbstractC22361AkM.A0C(this, this.A05);
            C0X0 parentFragmentManager = getParentFragmentManager();
            C36188HIk c36188HIk = new C36188HIk(this, 4);
            int i3 = this.A00;
            C24750yX.A0G(fbUserSessionA0C, 2);
            C02M.A05("GroupThreadWarningCardModelFactory.getModel", 1786074647);
            try {
                C03R c03rA00 = C6SN.A00(fbUserSessionA0C, threadSummary2);
                List list = (List) c03rA00.first;
                List list2 = (List) c03rA00.second;
                if (!list.isEmpty() && !((C34373GKj) C273418w.A0D(c32761Fb7.A01)).A02(threadSummary2, list)) {
                    C32822Fcp c32822Fcp = (C32822Fcp) C273418w.A0D(c32761Fb7.A02);
                    int size = list.size();
                    C273418w.A0G(c32822Fcp.A03);
                    C34413GQe c34413GQe = new C34413GQe(contextRequireContext, threadSummary2);
                    FNA fna = i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 6 ? FNA.A0h : FNA.A0N : FNA.A07 : FNA.A0Y : FNA.A0J;
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary2);
                    long j = threadKeyA0b.A04;
                    C273418w.A0G(c32822Fcp.A0B);
                    EnumC32520FNw enumC32520FNwA01 = GR6.A01(threadSummary2);
                    C273418w.A0G(c32822Fcp.A01);
                    C273418w.A0G(c32822Fcp.A0A);
                    GLQ glqA00 = GGE.A00(enumC32520FNwA01, fna, GGF.A00(threadKeyA0b), j);
                    C35607Gvi c35607Gvi = new C35607Gvi(glqA00);
                    C35609Gvk c35609Gvk = new C35609Gvk(glqA00);
                    ViewOnClickListenerC34492GaQ viewOnClickListenerC34492GaQ = new ViewOnClickListenerC34492GaQ(2, glqA00, contextRequireContext, list, fbUserSessionA0C, threadSummary2, c32822Fcp, c36188HIk);
                    boolean z = c34413GQe.A02;
                    Context context = c34413GQe.A00;
                    String strA0v = AbstractC22353AkE.A0v(context, z ? 2132019322 : 2132019314);
                    C2N6.A07(strA0v, "primaryButtonText");
                    ViewOnClickListenerC34488GaM viewOnClickListenerC34488GaM = new ViewOnClickListenerC34488GaM(4, glqA00, parentFragmentManager, c36188HIk, c32822Fcp, fbUserSessionA0C, threadSummary2);
                    String strA0v2 = AbstractC22353AkE.A0v(context, z ? 2132019321 : 2132019312);
                    C2N6.A07(strA0v2, "secondaryButtonText");
                    C0DK c0dkA0H = AbstractC165637oT.A0H(contextRequireContext);
                    c0dkA0H.A03(c34413GQe.A02(list));
                    c0dkA0H.A03(" ");
                    C273418w.A0G(c32822Fcp.A09);
                    c0dkA0H.A05(new EOJ(contextRequireContext, parentFragmentManager, enumC32520FNwA01, fbUserSessionA0C, threadSummary2, new C34447GSv(fbUserSessionA0C, contextRequireContext), c32822Fcp, list, c36188HIk, j), 33);
                    c0dkA0H.A03(c34413GQe.A01(size));
                    c0dkA0H.A01();
                    SpannableString spannableStringA00 = c0dkA0H.A00();
                    C2N6.A07(spannableStringA00, "subtitle");
                    quantityString = c34413GQe.A03(list);
                    ECF.A1Y(quantityString);
                    arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(C18N.A0Z(it).A0n);
                    }
                    c32995Fgu = new C32995Fgu();
                    c32995Fgu.A02 = c35607Gvi;
                    c32995Fgu.A03 = c35609Gvk;
                    c32995Fgu.A00 = viewOnClickListenerC34492GaQ;
                    C2N6.A07(strA0v, "primaryButtonText");
                    c32995Fgu.A05 = strA0v;
                    c32995Fgu.A01 = viewOnClickListenerC34488GaM;
                    C2N6.A07(strA0v2, "secondaryButtonText");
                    c32995Fgu.A06 = strA0v2;
                    C2N6.A07(spannableStringA00, "subtitle");
                    c32995Fgu.A04 = spannableStringA00;
                    ECF.A1Y(quantityString);
                } else if (list2.isEmpty() || ((C34374GKk) C273418w.A0D(c32761Fb7.A03)).A02(threadSummary2, list2)) {
                    c32995Fgu = null;
                    C02M.A00(968722969);
                    this.A02 = c32995Fgu;
                    if (c32995Fgu != null) {
                        A0z();
                        i2 = 662080884;
                    } else {
                        this.A03 = c32995Fgu.A02;
                        this.A04 = c32995Fgu.A03;
                        i2 = 48726529;
                    }
                } else {
                    C32762Fb8 c32762Fb8 = (C32762Fb8) C273418w.A0D(c32761Fb7.A04);
                    int size2 = list2.size();
                    FOX fox = i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 6 ? FOX.A0h : FOX.A0M : FOX.A06 : FOX.A0X : FOX.A0G;
                    C35608Gvj c35608Gvj = new C35608Gvj(fox, fbUserSessionA0C, threadSummary2, c32762Fb8);
                    C35610Gvl c35610Gvl = new C35610Gvl(fox, fbUserSessionA0C, threadSummary2, c32762Fb8);
                    ViewOnClickListenerC34492GaQ viewOnClickListenerC34492GaQ2 = new ViewOnClickListenerC34492GaQ(3, contextRequireContext, fox, c36188HIk, list2, threadSummary2, c32762Fb8, fbUserSessionA0C);
                    String string = contextRequireContext.getString(2132035532);
                    C2N6.A07(string, "primaryButtonText");
                    ViewOnClickListenerC34488GaM viewOnClickListenerC34488GaM2 = new ViewOnClickListenerC34488GaM(5, c36188HIk, parentFragmentManager, fox, c32762Fb8, fbUserSessionA0C, threadSummary2);
                    String string2 = contextRequireContext.getString(2132035524);
                    C2N6.A07(string2, "secondaryButtonText");
                    if (size2 != 1) {
                        if (size2 != 2) {
                            i = 2132031798;
                            if (size2 != 3) {
                                i = 2132031797;
                                objArr = new Object[]{ECH.A0g(list2, 0), ECH.A0g(list2, 1), Integer.valueOf(size2 - 2)};
                            }
                        } else {
                            i = 2132031799;
                        }
                        objArr = new Object[]{ECH.A0g(list2, 0), ECH.A0g(list2, 1)};
                    } else {
                        i = 2132031796;
                        objArr = new Object[]{ECH.A0g(list2, 0)};
                    }
                    String string3 = contextRequireContext.getString(i, objArr);
                    C24750yX.A0E(string3);
                    quantityString = contextRequireContext.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200f9, size2, Integer.valueOf(size2));
                    ECF.A1Y(quantityString);
                    arrayListA1R = AnonymousClass177.A1R(list2);
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(C18N.A0Z(it2).A0n);
                    }
                    c32995Fgu = new C32995Fgu();
                    c32995Fgu.A02 = c35608Gvj;
                    c32995Fgu.A03 = c35610Gvl;
                    c32995Fgu.A00 = viewOnClickListenerC34492GaQ2;
                    C2N6.A07(string, "primaryButtonText");
                    c32995Fgu.A05 = string;
                    c32995Fgu.A01 = viewOnClickListenerC34488GaM2;
                    C2N6.A07(string2, "secondaryButtonText");
                    c32995Fgu.A06 = string2;
                    c32995Fgu.A04 = string3;
                    ECF.A1Y(quantityString);
                }
                c32995Fgu.A07 = quantityString;
                c32995Fgu.A08 = arrayListA1R;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C02M.A00(968722969);
                this.A02 = c32995Fgu;
                if (c32995Fgu != null) {
                }
            } catch (Throwable th) {
                C02M.A00(-1684696466);
                throw th;
            }
        }
        C0DX.A08(i2, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1218326467);
        super.onStart();
        HOB hob = this.A04;
        if (hob != null) {
            hob.CUX();
        }
        C0DX.A08(1487564800, iA02);
    }
}
