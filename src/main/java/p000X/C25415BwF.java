package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwF */
/* loaded from: classes6.dex */
public final class C25415BwF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25415BwF() {
        super("ProfileCardUnitComponent");
    }

    public static C24065BZm A05(C41681s6 c41681s6) {
        C25415BwF c25415BwF = new C25415BwF();
        C24065BZm c24065BZm = new C24065BZm(c25415BwF, c41681s6, 0, 0);
        c24065BZm.A03 = new String[]{"bodyComponent", "colorScheme", "fbUserSession", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24065BZm.A02 = bitSetA1D;
        c24065BZm.A01 = c25415BwF;
        c24065BZm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24065BZm;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25374Bva c25374Bva;
        String str = this.A04;
        C1GB c1gb = this.A01;
        MigColorScheme migColorScheme = this.A03;
        boolean z = this.A05;
        C89744Gn c89744Gn = this.A02;
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        c26uA0X.A0y(z ? 15.0f : 0.0f);
        if (str != null) {
            C24011BXk c24011BXkA05 = C25374Bva.A05(c41681s6);
            C25374Bva c25374Bva2 = c24011BXkA05.A01;
            c25374Bva2.A01 = str;
            BitSet bitSet = c24011BXkA05.A02;
            bitSet.set(1);
            c25374Bva2.A00 = migColorScheme;
            bitSet.set(0);
            c24011BXkA05.A1a(c89744Gn);
            AbstractC88894Cm.A00(c24011BXkA05.A02, c24011BXkA05.A03);
            c24011BXkA05.A0D();
            c25374Bva = c24011BXkA05.A01;
        } else {
            c25374Bva = null;
        }
        c26uA0X.A2P(c25374Bva);
        return AbstractC165607oQ.A0X(c26uA0X, c1gb);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A03, this.A00, this.A02, Boolean.valueOf(this.A05), this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25415BwF c25415BwF = (C25415BwF) super.makeShallowCopy();
        c25415BwF.A01 = AbstractC93754aD.A0R(c25415BwF.A01);
        return c25415BwF;
    }
}
