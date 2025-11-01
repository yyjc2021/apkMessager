package p000X;

/* renamed from: X.N3e, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48405N3e {
    public static LOL A01(String str) {
        LOL lol = new LOL();
        lol.A01(EnumC56833SXv.A01, "credential_type");
        lol.A07("target_name", str);
        return lol;
    }

    public void A02(String str) {
        if (!(this instanceof C46346Lxc)) {
            ((C46345Lxb) this).A00.A02(str);
        } else {
            C46346Lxc.A00(A01("fbpay_checkout_add_card"), (C46346Lxc) this, str);
        }
    }

    public void A03(String str) {
        if (!(this instanceof C46346Lxc)) {
            ((C46345Lxb) this).A00.A03(str);
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(((C46346Lxc) this).A00, "user_add_credential_exit");
        if (c62112rgA0A.isSampled()) {
            N6V.A00((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, str));
            AbstractC47526Mjo.A00(A01("card_scanner"), c62112rgA0A);
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }

    public void A04(String str) {
        if (!(this instanceof C46346Lxc)) {
            ((C46345Lxb) this).A00.A04(str);
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(((C46346Lxc) this).A00, "client_add_credential_fail");
        if (c62112rgA0A.isSampled()) {
            N6V.A00((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, str));
            AbstractC47526Mjo.A00(A01("card_scanner"), c62112rgA0A);
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }

    public void A05(String str) {
        if (!(this instanceof C46346Lxc)) {
            ((C46345Lxb) this).A00.A05(str);
        } else {
            C46346Lxc.A00(A01("card_scanner"), (C46346Lxc) this, str);
        }
    }

    public void A06(String str, String str2) {
        if (!(this instanceof C46346Lxc)) {
            ((C46345Lxb) this).A00.A06(str, str2);
            return;
        }
        C46346Lxc c46346Lxc = (C46346Lxc) this;
        C62112rg c62112rgA0A = C18O.A0A(c46346Lxc.A00, "user_click_fbpaybranding_atomic");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, c46346Lxc.A01);
            AbstractC44813L6s.A0x((EnumC56835SXy) AbstractC44814L6t.A0h(EnumC56835SXy.class, EnumC56835SXy.A0N, str2), c62112rgA0A);
            LOS los = new LOS();
            los.A07("target_name", "fbpay_branding_bubble_learn_more");
            los.A07("target_url", str);
            AbstractC44810L6p.A1A(los, c62112rgA0A);
            c62112rgA0A.Beo();
        }
    }
}
