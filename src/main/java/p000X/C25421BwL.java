package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25421BwL extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A08;

    public C25421BwL() {
        super("TopRightCountBadgeOverlay");
    }

    public static C23992BWr A05(C41681s6 c41681s6) {
        C25421BwL c25421BwL = new C25421BwL();
        C23992BWr c23992BWr = new C23992BWr(c25421BwL, c41681s6, 0, 0);
        c23992BWr.A03 = new String[]{"badgeColor", "badgeText", "borderColor", "colorScheme", "content", "fbUserSession", "size", "textColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        c23992BWr.A02 = bitSetA1D;
        c23992BWr.A01 = c25421BwL;
        c23992BWr.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23992BWr;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A07;
        C1GB c1gb = this.A03;
        String str = this.A08;
        U9Q u9q = this.A04;
        U9Q u9q2 = this.A06;
        U9Q u9q3 = this.A05;
        int i = this.A01;
        int i2 = this.A00;
        C18O.A1K(c41681s6, 0, fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, c1gb, str, u9q, u9q2);
        C24750yX.A0G(u9q3, 7);
        BuG buG = new BuG();
        C23991BWq c23991BWq = new C23991BWq(buG, c41681s6, 0, 0);
        c23991BWq.A03 = new String[]{"badgeColor", "badgeText", "borderColor", "colorScheme", "fbUserSession", "textColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c23991BWq.A02 = bitSetA1D;
        c23991BWq.A01 = buG;
        c23991BWq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        buG.A00 = fbUserSession;
        bitSetA1D.set(4);
        buG.A04 = migColorScheme;
        bitSetA1D.set(3);
        buG.A05 = str;
        bitSetA1D.set(1);
        buG.A03 = u9q2;
        bitSetA1D.set(5);
        buG.A01 = u9q;
        bitSetA1D.set(0);
        buG.A02 = u9q3;
        bitSetA1D.set(2);
        c23991BWq.A0h(22.0f);
        c23991BWq.A0a(22.0f);
        AbstractC88894Cm.A05(c23991BWq.A02, c23991BWq.A03, 6);
        c23991BWq.A0D();
        BuG buG2 = c23991BWq.A01;
        C24750yX.A0C(buG2);
        C44301x5 c44301x5 = new C44301x5();
        buG2.measure(c41681s6, View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), c44301x5);
        int i3 = (int) (AbstractC22788Arf.A00 * i);
        int i4 = (i3 - (c44301x5.A00 / 2)) + i2;
        int i5 = (i3 - (c44301x5.A01 / 2)) + i2;
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        anonymousClass273A00.A1J(i);
        anonymousClass273A00.A19(i);
        anonymousClass273A00.A2P(c1gb);
        C2GO c2goA0e = AbstractC165607oQ.A0e(buG2, c41681s6);
        c2goA0e.A0R();
        c2goA0e.A22(AnonymousClass277.TOP, i4);
        c2goA0e.A22(AnonymousClass277.RIGHT, i5);
        return AbstractC22352AkD.A0S(c2goA0e.A2N(), anonymousClass273A00);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A08, this.A05, this.A07, this.A03, Integer.valueOf(this.A00), this.A02, Integer.valueOf(this.A01), this.A06};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25421BwL c25421BwL = (C25421BwL) super.makeShallowCopy();
        c25421BwL.A03 = AbstractC93754aD.A0R(c25421BwL.A03);
        return c25421BwL;
    }
}
