package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.messages.ReactionMetaData;
import java.util.BitSet;

/* renamed from: X.8lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184008lC extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C184028lE A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C183978l9 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C184008lC() {
        super("ReactionsAnimationComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1932591986) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s6.A0I();
            }
            C184078lJ c184078lJ = ((C184068lI) anonymousClass260A0I.A00()).A02;
            C24750yX.A0G(c184078lJ, 1);
            c184078lJ.A01(c41681s6, null, false);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != 1803022739) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s62 = c1gf.A00;
        C184008lC c184008lC = (C184008lC) c4aq;
        AnonymousClass260 anonymousClass260A0I2 = c41681s62.A05;
        if (anonymousClass260A0I2 == null) {
            anonymousClass260A0I2 = c41681s62.A0I();
        }
        C184068lI c184068lI = (C184068lI) anonymousClass260A0I2.A00();
        C181488gO c181488gO = c184008lC.A03;
        C184078lJ c184078lJ2 = c184068lI.A02;
        C24750yX.A0G(c181488gO, 1);
        C24750yX.A0G(c184078lJ2, 2);
        c184078lJ2.A01(c41681s62, c181488gO, true);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        ReactionMetaData reactionMetaData;
        C26u c26uA01;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C184068lI c184068lI = (C184068lI) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A00;
        C181488gO c181488gO = this.A03;
        C183978l9 c183978l9 = this.A02;
        boolean z = this.A04;
        C184078lJ c184078lJ = c184068lI.A02;
        C184088lK c184088lK = c184068lI.A01;
        ReactionMetaData reactionMetaData2 = c184068lI.A00;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c181488gO, 2);
        C24750yX.A0G(c183978l9, 3);
        C24750yX.A0G(c184078lJ, 5);
        C24750yX.A0G(c184088lK, 6);
        synchronized (c184088lK) {
            c184088lK.A00 = c41681s6;
        }
        c184078lJ.A00(c41681s6, c181488gO);
        C8Z7 c8z7 = c181488gO.A06;
        synchronized (c8z7) {
            reactionMetaData = c8z7.A01;
            c8z7.A01 = null;
        }
        if (reactionMetaData == null) {
            if (reactionMetaData2 == null) {
                c26uA01 = C26D.A01(c41681s6, null, 0);
            }
            C1GE c1ge = C1GE.A03;
            c26uA01.A1l(c41681s6.A06(c1ge, C184008lC.class, "ReactionsAnimationComponent", null, 1803022739));
            c26uA01.A1f(c41681s6.A06(c1ge, C184008lC.class, "ReactionsAnimationComponent", null, -1932591986));
            C1GB c1gbA2N = c26uA01.A2N();
            C24750yX.A0C(c1gbA2N);
            return c1gbA2N;
        }
        if (c41681s6.A02 != null) {
            AbstractC165617oR.A1M(c41681s6, new Object[]{reactionMetaData}, Integer.MIN_VALUE);
        }
        reactionMetaData2 = reactionMetaData;
        C38327IHc c38327IHcA05 = C38684IUz.A05(c41681s6);
        C38684IUz c38684IUz = c38327IHcA05.A01;
        c38684IUz.A01 = fbUserSession;
        BitSet bitSet = c38327IHcA05.A02;
        bitSet.set(2);
        c38684IUz.A03 = c183978l9;
        bitSet.set(1);
        c38684IUz.A00 = c184088lK;
        bitSet.set(0);
        c38684IUz.A04 = z;
        bitSet.set(3);
        c38684IUz.A02 = reactionMetaData2;
        bitSet.set(4);
        c26uA01 = c38327IHcA05;
        C1GE c1ge2 = C1GE.A03;
        c26uA01.A1l(c41681s6.A06(c1ge2, C184008lC.class, "ReactionsAnimationComponent", null, 1803022739));
        c26uA01.A1f(c41681s6.A06(c1ge2, C184008lC.class, "ReactionsAnimationComponent", null, -1932591986));
        C1GB c1gbA2N2 = c26uA01.A2N();
        C24750yX.A0C(c1gbA2N2);
        return c1gbA2N2;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C184068lI();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C184068lI c184068lI = (C184068lI) abstractC64162vT;
        C181488gO c181488gO = this.A03;
        C184028lE c184028lE = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c181488gO, 4);
        C184078lJ c184078lJ = new C184078lJ();
        c184078lJ.A01(c41681s6, c181488gO, false);
        C184088lK c184088lK = new C184088lK(c41681s6, c184028lE);
        c184068lI.A02 = c184078lJ;
        c184068lI.A01 = c184088lK;
        c184068lI.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A02, this.A00, Boolean.valueOf(this.A04), this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
