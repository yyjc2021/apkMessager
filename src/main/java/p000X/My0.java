package p000X;

import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueBase;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecPassword;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class My0 {
    public final /* synthetic */ C46204LtE A00;

    public My0(C46204LtE c46204LtE) {
        this.A00 = c46204LtE;
    }

    public void A00() {
        int length;
        C46204LtE c46204LtE = this.A00;
        AccountLoginSegueBase accountLoginSegueBase = ((AbstractC44967LEr) c46204LtE).A02;
        c46204LtE.A1f("action_recovery_confirm_password", ((AccountLoginSegueRecPassword) accountLoginSegueBase).A00, AnonymousClass001.A1P(((AccountLoginSegueRecBaseData) accountLoginSegueBase).A01, 2), false);
        String str = ((AccountLoginSegueRecPassword) ((AbstractC44967LEr) c46204LtE).A02).A00;
        if (str != null && (length = str.length()) > 0 && length < 6) {
            C46787MPt c46787MPt = (C46787MPt) c46204LtE.A03.get();
            AnonymousClass066.A00(c46204LtE.A00);
            C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A04, AbstractC93734aB.A0J(c46787MPt.A01), "password_too_short");
            if (c62112rgA0K.isSampled()) {
                c62112rgA0K.Beo();
            }
        }
        EnumC46611MHt enumC46611MHt = EnumC46611MHt.A2h;
        HashMap mapA0w = AnonymousClass001.A0w();
        NHM.A01(C0RG.A05, AbstractC44967LEr.A02(c46204LtE), mapA0w);
        NPK npkA0J = AbstractC44810L6p.A0J(c46204LtE.A02);
        AnonymousClass066.A00(c46204LtE.A00);
        npkA0J.A0O(enumC46611MHt, mapA0w);
    }
}
