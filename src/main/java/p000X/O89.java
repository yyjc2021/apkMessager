package p000X;

import android.accounts.Account;
import androidx.fragment.app.FragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class O89 implements Runnable {
    public static final String __redex_internal_original_name = "SwitchAccountsFragment$onFragmentCreate$1";
    public final /* synthetic */ F4O A00;

    public O89(F4O f4o) {
        this.A00 = f4o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        F4O f4o = this.A00;
        CallerContext callerContext = F4O.A14;
        ((C19p) C272118f.A01(66011)).A05(f4o);
        C37931kS c37931kSA01 = F4O.A01(f4o);
        FragmentActivity activity = f4o.getActivity();
        String[] strArr = {"android.permission.GET_ACCOUNTS", "android.permission.READ_CONTACTS"};
        if (activity != null) {
            AbstractC44810L6p.A0J(c37931kSA01.A02).A0L(((C186188pa) c37931kSA01.A07.get()).A0C(activity).BRi(strArr) ? EnumC46611MHt.A3l : EnumC46611MHt.A3k, "", "");
        }
        Account[] accountArrA03 = ((LFt) C273418w.A0D(f4o.A0Q)).A03(true);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(accountArrA03);
        int length = accountArrA03.length;
        if (length != 0) {
            int i = 0;
            do {
                arrayListA0y.add(accountArrA03[i].name);
                i++;
            } while (i < length);
        }
        f4o.A0C = arrayListA0y;
        FragmentActivity activity2 = f4o.getActivity();
        if (arrayListA0y.isEmpty() || activity2 == null) {
            return;
        }
        NNZ nnzA0F = ((HTL) C273418w.A0D(f4o.A0i)).A0F(activity2, ((C19p) C272118f.A01(66011)).A05(f4o), f4o.A0q, C0RG.A0j, C0RG.A00, (String) f4o.A0C.get(0), "errorMessage", "switcher_add_account");
        Account[] accountArrA032 = ((LFt) nnzA0F.A03.get()).A03(true);
        if (nnzA0F.A00 == null || accountArrA032 == null || (accountArrA032.length) == 0 || nnzA0F.A0D == null) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Account account : accountArrA032) {
            arrayListA0t.add(NNZ.A02(account, nnzA0F));
            arrayListA0t2.add(account.name);
        }
        C1E6.A0C(nnzA0F.A05, L9u.A00(arrayListA0t2, nnzA0F, 21), C1E6.A01(arrayListA0t));
    }
}
