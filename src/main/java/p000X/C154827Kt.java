package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.7Kt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154827Kt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1083556v A01;

    public C154827Kt() {
        super("MigIconAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1083556v c1083556v = this.A01;
        C24750yX.A0H(c41681s6, 0, c1083556v);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(c45761zkA0O.A0B(c1083556v.A01, c1083556v.A02, c1083556v.A04.CsG(c1083556v.A03)));
        c49312FhA05.A2L(c1083556v.A05);
        c49312FhA05.A1B(c1083556v.A00);
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
