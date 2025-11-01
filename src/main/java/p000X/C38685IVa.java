package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function0;

/* renamed from: X.IVa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38685IVa extends AbstractC63432tz {
    public static final CallerContext A07 = CallerContext.A0B("FDSSubNavigationBarItemComponent");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40952JZh A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function0 A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C38685IVa() {
        super("FDSSubNavigationBarItemComponent");
    }

    public static final EnumC39947IxU A05(C40952JZh c40952JZh) {
        Integer numA00 = c40952JZh.A00();
        if (numA00 != null) {
            switch (numA00.intValue()) {
                case 0:
                    return EnumC39947IxU.A0A;
                case 2:
                    return EnumC39947IxU.A03;
                case 4:
                    return EnumC39947IxU.A08;
                case 5:
                    return EnumC39947IxU.A09;
                case 6:
                    return EnumC39947IxU.A05;
                case 7:
                    return EnumC39947IxU.A06;
                case 8:
                    return EnumC39947IxU.A0B;
                case 9:
                    return EnumC39947IxU.A0C;
                case 10:
                    return EnumC39947IxU.A07;
                case 11:
                    return EnumC39947IxU.A04;
            }
        }
        return EnumC39947IxU.A02;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -2018042908:
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = ((C4b5) obj).A00;
                C38685IVa c38685IVa = (C38685IVa) c4aq;
                C40952JZh c40952JZh = c38685IVa.A03;
                Function0 function0 = c38685IVa.A04;
                C24750yX.A0G(c40952JZh, 2);
                c40952JZh.A00.onClick(view);
                if (function0 != null) {
                    function0.invoke();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -813576304:
                C24750yX.A0G(((C38685IVa) c89744Gn.A00.A01).A03, 2);
                return null;
            case 1456766093:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C4AQ c4aq2 = c89744Gn.A00.A01;
                C18Q.A0W(((C38685IVa) c4aq2).A03, c112665Pu.A01, c112665Pu.A00);
                return false;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        c41681s6.A0I();
        C40952JZh c40952JZh = this.A03;
        boolean z = this.A06;
        boolean z2 = this.A05;
        int i = this.A00;
        int i2 = this.A01;
        FbUserSession fbUserSession = this.A02;
        C18O.A1O(c40952JZh, 1, fbUserSession);
        C41797Jnk c41797Jnk = new C41797Jnk();
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43167KaB(fbUserSession, c41797Jnk, c41681s6, c40952JZh, c03gA0x, i, i2, z2, z), "FDSSubNavigationBarItemComponent", c03gA0x);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38703IVs();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C38703IVs) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, Boolean.valueOf(this.A05), Boolean.valueOf(this.A06), Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
