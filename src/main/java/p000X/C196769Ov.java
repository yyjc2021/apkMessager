package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;

@Deprecated
/* renamed from: X.9Ov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196769Ov extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC45481zG A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53612aB A03;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public C196769Ov() {
        super("LegacyMigProfileImage");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A04;
        EnumC45481zG enumC45481zG = this.A01;
        EnumC53342Zk enumC53342Zk = this.A02;
        C53612aB c53612aB = this.A03;
        C24750yX.A0I(c41681s6, fbUserSession);
        C24750yX.A0G(enumC45481zG, 4);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 69553);
        if (!C0DB.A00(immutableList)) {
            throw C18N.A0k();
        }
        C195299Jc c195299JcA05 = C179298bo.A05(c41681s6, C01942._name_removed__res_0x7f1f021a);
        c195299JcA05.A2P(fbUserSession);
        c195299JcA05.A01.A01 = ((AbstractC88894Cm) c195299JcA05).A02.A05(enumC45481zG.resId);
        if (c53612aB != null) {
            c195299JcA05.A01.A04 = c53612aB;
        }
        if (immutableList != null) {
            C27628Cyu c27628Cyu = (C27628Cyu) c29931LmA0L.get();
            c195299JcA05.A2Q(enumC53342Zk != null ? c27628Cyu.A01(enumC53342Zk, immutableList) : c27628Cyu.A02(immutableList));
        }
        C179298bo c179298boA2N = c195299JcA05.A2N();
        C24750yX.A0C(c179298boA2N);
        return c179298boA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A00, this.A01, null, this.A04};
    }
}
