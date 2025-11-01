package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Ewt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31989Ewt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "items")
    public List A02;

    public C31989Ewt() {
        super("MessengerMePreferenceList");
        this.A02 = Collections.emptyList();
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        List list = this.A02;
        AbstractC89334Eq abstractC89334Eq = this.A00;
        AbstractC93754aD.A1K(c41681s6, list);
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        c22957AuUA05.A2P(list);
        c22957AuUA05.A01.A00 = abstractC89334Eq;
        c22957AuUA05.A0D();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        C24750yX.A0C(c22945AuI);
        return c22945AuI;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{0, this.A01, this.A02, this.A00};
    }
}
