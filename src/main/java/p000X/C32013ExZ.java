package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.Collections;
import java.util.List;

/* renamed from: X.ExZ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32013ExZ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33855Fwy A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A03;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "actionButton")
    public List A04;
    public static final MigColorScheme A06 = LightColorScheme.A00();
    public static final C273418w A05 = C273518x.A00(66946);

    public C32013ExZ() {
        super("M3OmnipickerHeader");
        this.A04 = Collections.emptyList();
        this.A02 = A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        String str = this.A03;
        C33855Fwy c33855Fwy = this.A01;
        List list = this.A04;
        MigColorScheme migColorScheme = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, str, c33855Fwy);
        C24750yX.A0G(migColorScheme, 5);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2E(true);
        c93934aXA0X.A2X(str);
        int iAWt = migColorScheme.AWt();
        C93914aV c93914aV = c93934aXA0X.A01;
        c93914aV.A01 = iAWt;
        c93934aXA0X.A2R(migColorScheme.B7P());
        c93934aXA0X.A2a(false);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2V(GwU.A00(c33855Fwy, 23));
        if (list == null || list.isEmpty()) {
            C0M4 c0m4 = A05.A00;
            if (((C56522fu) c0m4.get()).A00() || ((C56522fu) c0m4.get()).A01()) {
                Context contextA00 = C41681s6.A00(c41681s6);
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C56522fu c56522fu = (C56522fu) C272118f.A01(66946);
                EnumC34131dQ enumC34131dQ = (c56522fu.A00() || !c56522fu.A01()) ? EnumC34131dQ.A6X : EnumC34131dQ.A64;
                C56522fu c56522fu2 = (C56522fu) C272118f.A01(66946);
                if (!c56522fu2.A00()) {
                    int i = c56522fu2.A01() ? 2132031255 : 2132031263;
                    String strA0t = C18N.A0t(contextA00, i);
                    int i2 = AbstractC93944aY.A00;
                    C141436jZ c141436jZ = new C141436jZ(strA0t);
                    c141436jZ.A06 = migColorScheme;
                    c141436jZ.A00 = c45761zkA0O.A04(enumC34131dQ);
                    c141436jZ.A04 = new DS3(contextA00, fbUserSession, 33);
                    c93934aXA0X.A2W(new C114015Wm(c141436jZ));
                    c93914aV.A01 = migColorScheme.B7P();
                }
            }
        } else {
            c93934aXA0X.A2Y(list);
        }
        return c93934aXA0X.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, this.A00, this.A01, this.A03};
    }
}
