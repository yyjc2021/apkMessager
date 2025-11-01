package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.Cva, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27466Cva {
    public final /* synthetic */ C25716C6n A00;

    public C27466Cva(C25716C6n c25716C6n) {
        this.A00 = c25716C6n;
    }

    public void A00(String str, String str2) {
        Integer num;
        EnumC131656Hr enumC131656Hr;
        C25716C6n c25716C6n = this.A00;
        c25716C6n.A0K = false;
        c25716C6n.A0J = true;
        c25716C6n.A1d();
        if (c25716C6n.getContext() != null) {
            String string = c25716C6n.requireArguments().getString("entrypoint");
            Integer[] numArrA1b = AbstractC22354AkF.A1b();
            int length = numArrA1b.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    num = C0RG.A0C;
                    break;
                }
                num = numArrA1b[i];
                if (C24750yX.areEqual(AbstractC26481CeG.A00(num), string)) {
                    break;
                } else {
                    i++;
                }
            }
            FbUserSession fbUserSession = c25716C6n.A05;
            if (fbUserSession != null) {
                C26979Cmh c26979Cmh = (C26979Cmh) C1C7.A05(fbUserSession, 82514);
                FbUserSession fbUserSession2 = c25716C6n.A05;
                if (fbUserSession2 != null) {
                    String str3 = ((FbUserSessionImpl) fbUserSession2).A00;
                    C24750yX.A0G(num, 1);
                    int iIntValue = num.intValue();
                    if (iIntValue == 0) {
                        enumC131656Hr = EnumC131656Hr.A0P;
                    } else if (iIntValue == 1) {
                        enumC131656Hr = EnumC131656Hr.A0f;
                    } else {
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        enumC131656Hr = null;
                    }
                    C2KL c2kl = C2KL.SINGLE_CLICK;
                    C2KN c2kn = C2KN.A0Y;
                    C2KO c2ko = C2KO.A0i;
                    C2KS c2ks = C2KS.A06;
                    Long lA0g = AbstractC18180ln.A0g(str3);
                    EnumC81693qi enumC81693qi = EnumC81693qi.A0h;
                    C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c26979Cmh.A00), C18M.A00(1762)), 122);
                    if (C0JZ.A00(c56332fO)) {
                        c56332fO.A08(c2kl, "event_type");
                        B26 b26 = new B26();
                        AbstractC76803hP.A0R(c2kn, c2ko, enumC131656Hr, b26);
                        c56332fO.A09(b26, "surface");
                        B28 b28 = new B28();
                        b28.A01(c2ks, "type");
                        C18O.A10(new B29(), b28, lA0g);
                        AbstractC22355AkG.A19(enumC81693qi, new B27(), b28);
                        c56332fO.A09(b28, "target");
                        c56332fO.A0C("previous_username", str2);
                        c56332fO.A0C("current_username", str);
                        c56332fO.Beo();
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        C27020CnW c27020CnW = c25716C6n.A08;
        if (c27020CnW == null) {
            c25716C6n.A1b();
        } else {
            c25716C6n.A00 = 0;
            c27020CnW.A00.finish();
        }
    }
}
