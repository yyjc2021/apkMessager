package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.ExR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32005ExR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public C32005ExR() {
        super("ExpandedTextComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C32097Eyv c32097Eyv = (C32097Eyv) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        ImmutableList immutableList = this.A02;
        String str = this.A03;
        boolean z = c32097Eyv.A01;
        ImmutableList immutableList2 = c32097Eyv.A00;
        EFW efwA0p = AbstractC165627oS.A0p();
        Context context = c41681s6.A0C;
        AbstractC30254EFd abstractC30254EFdA01 = efwA0p.A01(context, new ViewOnClickListenerC27923DEw(fbUserSession, c41681s6, str, 2, z), migColorScheme, C0RG.A00);
        C0DK c0dk = new C0DK(context.getResources());
        c0dk.A03("\u2026 ");
        c0dk.A05(abstractC30254EFdA01, 33);
        Resources resources = context.getResources();
        c0dk.A03(resources.getString(2132020838));
        c0dk.A01();
        C0DK c0dk2 = new C0DK(context.getResources());
        c0dk2.A03(AbstractC29281Ij.A01("\n", immutableList));
        if (immutableList.equals(immutableList2)) {
            if (z) {
                c0dk2.A05(abstractC30254EFdA01, 33);
                c0dk2.A03(AbstractC10760Rg.A0Z(" ", resources.getString(2132020837)));
                c0dk2.A01();
            }
        } else if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC165627oS.A0W(immutableList, 1), "updateState:ExpandedTextComponent.updateSubheadingsAndResetExpanded");
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1P(c2heA05, c0dk2.A00());
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        c2heA05.A2H(true);
        c2heA05.A2v(true);
        EnumC45451zD enumC45451zD = EnumC45451zD.A07;
        c2heA05.A2e(AbstractC165607oQ.A02(enumC45451zD));
        AbstractC93744aC.A1E(c2heA05, enumC45451zD);
        c2heA05.A2g(z ? Integer.MAX_VALUE : 6);
        c2heA05.A01.A0Q = c0dk.A00();
        return c2heA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32097Eyv();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32097Eyv) abstractC64162vT).A01 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A03, this.A02, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
