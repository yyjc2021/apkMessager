package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

@Deprecated
/* renamed from: X.9Oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196809Oz extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    public C196809Oz() {
        super("M3MigTertiaryButtonAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            throw AnonymousClass001.A0R("onClickListener");
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        C196689On c196689On = new C196689On();
        if (c41681s6.A02 != null) {
            c196689On.A01 = c41681s6.A0O();
        }
        c196689On.mBuilderContextName = C1GB.getBuilderContextName(c41681s6.A0C);
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bitSetA1D.clear();
        c196689On.A00 = fbUserSession;
        bitSetA1D.set(zA0U ? 1 : 0);
        throw AnonymousClass001.A0R("text");
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, null};
    }
}
