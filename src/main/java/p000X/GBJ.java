package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GBJ {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C0K4 A07;

    public GBJ(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = fbUserSession;
        this.A06 = C273318u.A01(context, 99844);
        this.A05 = C273318u.A01(context, 67082);
        this.A02 = AbstractC22354AkF.A0U(context);
        this.A04 = C273318u.A01(context, 68401);
        this.A01 = C273318u.A01(context, 99843);
        this.A07 = AnonymousClass016.A01(new C22371AkX(40, context, this));
        this.A03 = C273318u.A01(context, 99841);
    }

    public final void A00(Context context) {
        Context context2;
        int i;
        EnumC183418kA enumC183418kAA00 = ((C183408k9) this.A07.getValue()).A00();
        if (enumC183418kAA00 != null) {
            C33961Fyu c33961Fyu = (C33961Fyu) C273418w.A0D(this.A06);
            int iOrdinal = enumC183418kAA00.ordinal();
            if (iOrdinal == 0) {
                context2 = c33961Fyu.A00;
                i = 2132021205;
            } else if (iOrdinal == 1) {
                context2 = c33961Fyu.A00;
                i = 2132029014;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                context2 = c33961Fyu.A00;
                i = 2132024980;
            }
            String strA0t = C18N.A0t(context2, i);
            String strA0t2 = C18N.A0t(context2, 2132022857);
            BTR btr = new BTR(C0RG.A01, C18N.A0t(context2, 2132022856), 19);
            BTR btr2 = new BTR(C0RG.A00, C18N.A0t(context2, 2132035522), 19);
            C32976FgU c32976FgU = new C32976FgU();
            c32976FgU.A02 = strA0t;
            c32976FgU.A00 = btr2;
            c32976FgU.A01 = btr;
            c32976FgU.A03 = strA0t2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w.A0G(this.A04);
            C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, this.A02);
            c23061AwOA0U.A0P(c32976FgU.A03);
            c23061AwOA0U.A0J(c32976FgU.A02);
            BTR btr3 = c32976FgU.A01;
            c23061AwOA0U.A0G(new GTZ(9, enumC183418kAA00, this, c32976FgU), btr3 != null ? btr3.A01 : null);
            BTR btr4 = c32976FgU.A00;
            c23061AwOA0U.A0E(new GTZ(10, enumC183418kAA00, this, c32976FgU), btr4 != null ? btr4.A01 : null);
            c23061AwOA0U.A0F(new GUR(this, c32976FgU, 22), null);
            c23061AwOA0U.A0K(false);
            AbstractC22355AkG.A17(c23061AwOA0U);
            GRK grk = (GRK) C273418w.A0D(this.A03);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), "mwb_ef_fwd_limit_banner_shown");
            int iA00 = GRK.A00(enumC183418kAA00);
            if (c62112rgA0A.isSampled()) {
                GRK.A02(c62112rgA0A, grk);
                C62112rg.A07(c62112rgA0A, "violation_type", iA00);
                c62112rgA0A.Beo();
            }
        }
    }
}
