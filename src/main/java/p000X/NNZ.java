package p000X;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.credentials.OpenIDLoginCredentials;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.openidconnect.model.OpenIDCredential;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class NNZ {
    public static final String[] A0J = {"android.permission.GET_ACCOUNTS", "android.permission.READ_CONTACTS"};
    public Activity A00;
    public Context A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public OZR A09;
    public AbstractC46984MZf A0A;
    public C51q A0B;
    public Integer A0C;
    public Integer A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public HashMap A0I;

    public static int A00(NNZ nnz) {
        return C18N.A05(C18N.A0Q(nnz.A06), C18N.A0S(AbstractC37941kT.A0N, AbstractC44812L6r.A12(nnz.A08)));
    }

    public static Bundle A01(NNZ nnz, List list) {
        String str = nnz.A0H;
        Integer num = nnz.A0D;
        String str2 = (String) C18N.A0p(list);
        OpenIDCredential openIDCredential = new OpenIDCredential();
        openIDCredential.A01 = str;
        openIDCredential.A00 = num;
        openIDCredential.A02 = str2;
        MGw mGw = MGw.A01;
        OpenIDLoginCredentials openIDLoginCredentials = new OpenIDLoginCredentials();
        openIDLoginCredentials.A02 = str;
        openIDLoginCredentials.A01 = openIDCredential;
        openIDLoginCredentials.A00 = mGw;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("openIDCredentials", openIDLoginCredentials);
        bundleA07.putStringArrayList("openid_tokens", AnonymousClass001.A0v(list));
        bundleA07.putString("open_id_flow", NHP.A02(nnz.A0C));
        return bundleA07;
    }

    public static ListenableFuture A02(Account account, NNZ nnz) {
        String string = Integer.toString(account.hashCode());
        Preconditions.checkNotNull(nnz.A0D);
        String strA0k = AbstractC10760Rg.A0k(string, "_", "GOOGLE");
        HashMap map = nnz.A0I;
        ListenableFuture listenableFuture = (ListenableFuture) map.get(strA0k);
        if (listenableFuture != null && !listenableFuture.isDone()) {
            return listenableFuture;
        }
        InterfaceC50852OfO interfaceC50852OfODCo = ((C4GA) nnz.A05.get()).DCo(strA0k, new L7R(account, nnz, 16));
        map.put(strA0k, interfaceC50852OfODCo);
        return interfaceC50852OfODCo;
    }

    public void A03() {
        NPK npkA0J;
        EnumC46611MHt enumC46611MHt;
        String str = this.A0H;
        if (str != null) {
            if (!str.endsWith("@gmail.com")) {
                npkA0J = AbstractC44810L6p.A0J(this.A04);
                enumC46611MHt = EnumC46611MHt.A1x;
            } else if (C18N.A1W(C18N.A0Q(this.A06), C18N.A0S(AbstractC37941kT.A0O, AbstractC44812L6r.A12(this.A08)))) {
                npkA0J = AbstractC44810L6p.A0J(this.A04);
                enumC46611MHt = EnumC46611MHt.A1v;
            } else {
                if (A00(this) < 3) {
                    return;
                }
                npkA0J = AbstractC44810L6p.A0J(this.A04);
                enumC46611MHt = EnumC46611MHt.A1w;
            }
            npkA0J.A0E(enumC46611MHt, this.A0G);
        }
    }

    public void A04() {
        Activity activity = this.A00;
        if (activity != null) {
            C51q c51qA0S = AbstractC44815L6u.A0S(this);
            String[] strArr = A0J;
            boolean zBRi = c51qA0S.BRi(strArr);
            C41804Jnv c41804Jnv = new C41804Jnv(activity);
            AbstractC46984MZf abstractC46984MZf = this.A0A;
            c41804Jnv.A03(abstractC46984MZf.A02());
            c41804Jnv.A0A(abstractC46984MZf.A03(activity, this.A0H, AbstractC44815L6u.A0S(this).BRi(strArr)));
            c41804Jnv.A05(new NQY(this, 1, zBRi), abstractC46984MZf.A01());
            c41804Jnv.A04(new NQY(this, 0, zBRi), abstractC46984MZf.A00());
            c41804Jnv.A0C(false);
            activity.runOnUiThread(new OBK(c41804Jnv, this));
            AbstractC44810L6p.A0J(this.A04).A0E(abstractC46984MZf instanceof LtK ? EnumC46611MHt.A1Z : EnumC46611MHt.A1u, this.A0G);
        }
    }

    public boolean A05() {
        return !C18N.A0Q(this.A06).Ac7(C18N.A0S(AbstractC37941kT.A0O, AbstractC44812L6r.A12(this.A08)), false) && A00(this) < 3;
    }

    public boolean A06(FbUserSession fbUserSession, boolean z, boolean z2) {
        Account account;
        ListenableFuture listenableFutureA02;
        C4LW c35958H8w;
        Preconditions.checkNotNull(this.A0H);
        if (!r1.endsWith("@gmail.com")) {
            Account[] accountArrA03 = ((LFt) this.A03.get()).A03(true);
            if (this.A00 != null) {
                if (accountArrA03 == null || (accountArrA03.length) == 0) {
                    AbstractC44810L6p.A0J(this.A04).A0E(EnumC46611MHt.A1f, this.A0G);
                    return false;
                }
                C0M4 c0m4 = this.A04;
                NPK npkA0J = AbstractC44810L6p.A0J(c0m4);
                EnumC46611MHt enumC46611MHt = EnumC46611MHt.A1c;
                String str = this.A0G;
                npkA0J.A0E(enumC46611MHt, str);
                if (this.A0D == null) {
                    AbstractC44810L6p.A0J(c0m4).A0E(EnumC46611MHt.A0E, str);
                } else {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Account account2 : accountArrA03) {
                        arrayListA0t.add(A02(account2, this));
                        arrayListA0t2.add(account2.name);
                    }
                    listenableFutureA02 = C1E6.A01(arrayListA0t);
                    c35958H8w = new LGU(6, arrayListA0t2, fbUserSession, this);
                }
            }
            return false;
        }
        if (this.A00 != null) {
            String str2 = this.A0H;
            if (!z2) {
                Account[] accountArrA032 = ((LFt) this.A03.get()).A03(true);
                int length = accountArrA032.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        account = null;
                        break;
                    }
                    account = accountArrA032[i];
                    String str3 = account.name;
                    Preconditions.checkNotNull(str3);
                    if (str3.equalsIgnoreCase(str2)) {
                        break;
                    }
                    i++;
                }
            } else {
                account = new Account(str2, "com.google");
            }
            C0M4 c0m42 = this.A04;
            NPK npk = (NPK) c0m42.get();
            if (account == null) {
                npk.A0E(EnumC46611MHt.A23, this.A0G);
            } else {
                EnumC46611MHt enumC46611MHt2 = EnumC46611MHt.A20;
                String str4 = this.A0G;
                npk.A0E(enumC46611MHt2, str4);
                if (this.A0D == null) {
                    AbstractC44810L6p.A0J(c0m42).A0E(EnumC46611MHt.A0F, str4);
                    return false;
                }
                listenableFutureA02 = A02(account, this);
                c35958H8w = new C35958H8w(0, fbUserSession, this, z);
            }
        }
        return false;
        C1E6.A0C(this.A05, c35958H8w, listenableFutureA02);
        return true;
    }
}
