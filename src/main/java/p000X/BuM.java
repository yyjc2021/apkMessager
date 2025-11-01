package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BuM extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public BuM() {
        super("QuicksilverCloseToSButtonComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        MZ2 mz2;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -432198881 && (mz2 = (MZ2) C28231Dh.A01(c89744Gn.A00.A00.A0C, 132800)) != null) {
            mz2.A00("TOS Close Manually");
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C89744Gn c89744GnA0E = c41681s6.A0E(BuM.class, "QuicksilverCloseToSButtonComponent", -432198881);
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A08, "quicksilver_tos_close_button");
        String string = c41681s6.A0C.getString(2132034653);
        if (string != null) {
            c29xA0T = C61692qy.A01(c29xA0T, C0RG.A0N, string, 0);
        }
        C25029BpK c25029BpK = new C25029BpK();
        c25029BpK.A01 = C01892.ic_close_button;
        c25029BpK.A04 = c89744GnA0E;
        c25029BpK.A02 = C01872._name_removed__res_0x7f180003;
        c25029BpK.A00 = 48;
        c25029BpK.A03 = 24;
        c25029BpK.A05 = c29xA0T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25029BpK;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
