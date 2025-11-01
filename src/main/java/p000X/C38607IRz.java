package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.IRz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38607IRz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C124755u4 A01;

    public C38607IRz() {
        super("ReportConfirmationNTComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C124755u4 c124755u4 = this.A01;
        if (c124755u4 == null) {
            return null;
        }
        return C38393IJq.A06(c41681s6, c124755u4);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
