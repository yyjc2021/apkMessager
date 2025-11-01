package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

/* renamed from: X.94n */
/* loaded from: classes5.dex */
public final class C1922894n extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC84623wX A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6T5 A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8ZL A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C181488gO A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C82W A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C1922894n() {
        super("HotLikeStickerDraweeWrapperComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C9QW c9qw = (C9QW) C1GB.A01(c41681s6).A00();
        FbUserSession fbUserSession = this.A04;
        Drawable drawable = this.A03;
        CharSequence charSequence = this.A0A;
        C82W c82w = this.A09;
        int i = this.A02;
        InterfaceC84623wX interfaceC84623wX = this.A05;
        C8ZL c8zl = this.A07;
        C181488gO c181488gO = this.A08;
        C6T5 c6t5 = this.A06;
        boolean z = this.A0B;
        int i2 = c9qw.A01;
        int i3 = c9qw.A00;
        InterfaceC21881Ac0 interfaceC21881Ac0 = c9qw.A02;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC21881Ac0, 13);
        C1923294r c1923294r = new C1923294r(c41681s6, new C1923194q());
        C1923194q c1923194q = c1923294r.A01;
        c1923194q.A02 = fbUserSession;
        BitSet bitSet = c1923294r.A02;
        bitSet.set(0);
        c1923194q.A01 = drawable;
        c1923194q.A09 = charSequence;
        c1923194q.A08 = c82w;
        c1923194q.A00 = i;
        c1923194q.A03 = interfaceC84623wX;
        c1923194q.A06 = c8zl;
        c1923194q.A07 = c181488gO;
        c1923194q.A04 = c6t5;
        c1923194q.A05 = interfaceC21881Ac0;
        c1923194q.A0A = z;
        c1923294r.A1J(i2);
        c1923294r.A19(i3);
        AbstractC88894Cm.A01(bitSet, c1923294r.A03);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c1923294r.A0D();
        }
        return c1923194q;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QW();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C9QW c9qw = (C9QW) abstractC64162vT;
        int i = this.A01;
        int i2 = this.A00;
        C24750yX.A0G(c41681s6, 0);
        if (i == 0) {
            i = 1;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (i2 == 0) {
            i2 = 1;
        }
        Integer numValueOf2 = Integer.valueOf(i2);
        C94s c94s = new C94s(c41681s6);
        c9qw.A01 = numValueOf.intValue();
        c9qw.A00 = numValueOf2.intValue();
        c9qw.A02 = c94s;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A0A, this.A04, this.A07, this.A06, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Boolean.valueOf(this.A0B), this.A08, this.A09, this.A05, Integer.valueOf(this.A02)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
