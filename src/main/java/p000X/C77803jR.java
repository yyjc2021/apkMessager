package p000X;

import android.R;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.3jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77803jR extends AbstractC63432tz {
    public static final float A0B = EnumC45451zD.A03.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C77743jK A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C77823jT A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4ZQ A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C37311jI A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC35341fo A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C54022as A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C77803jR() {
        super("InboxUnitFolderComponent");
    }

    public static final C4QM A05(FbUserSession fbUserSession, ThreadSummary threadSummary, C54022as c54022as, MigColorScheme migColorScheme, long j) {
        C271918d c271918d = new C271918d(68259);
        if (j < 1) {
            return null;
        }
        c271918d.get();
        if (!C28B.A00()) {
            c271918d.get();
            if (!C28B.A01(fbUserSession)) {
                return null;
            }
        }
        int iBOd = migColorScheme.BOd();
        int iB7L = migColorScheme.B7L();
        c271918d.get();
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621806711800665L);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        c271918d.get();
        boolean zA00 = C28B.A00();
        C4QM c4qm = new C4QM();
        c4qm.A01 = iBOd;
        c4qm.A00 = iB7L;
        c4qm.A02 = j;
        c4qm.A03 = jAxI;
        c4qm.A04 = threadKey;
        c4qm.A05 = c54022as;
        c4qm.A06 = zA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4qm;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        C77743jK c77743jK = this.A02;
        C24750yX.A0G(c77743jK, 1);
        ThreadSummary threadSummary = c77743jK.A02;
        C24750yX.A0C(threadSummary);
        c45111yWA00.A03(ThreadSummary.class, threadSummary);
        C77743jK c77743jK2 = this.A02;
        boolean z = this.A0A;
        C24750yX.A0G(c77743jK2, 1);
        c45111yWA00.A03(C53122Yn.class, AbstractC53102Yl.A00((!c77743jK2.A03() || z) ? C0RG.A01 : C0RG.A0N));
        EnumC35341fo enumC35341fo = this.A06;
        C24750yX.A0G(enumC35341fo, 1);
        c45111yWA00.A03(EnumC35341fo.class, enumC35341fo);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1351902487:
                C77803jR c77803jR = (C77803jR) c89744Gn.A00.A01;
                C77743jK c77743jK = c77803jR.A02;
                C4ZQ c4zq = c77803jR.A04;
                C37311jI c37311jI = c77803jR.A05;
                C18Q.A0W(c77743jK, c4zq, c37311jI);
                TriState triState = c77743jK.A00;
                if (!triState.isSet()) {
                    c4zq.CAL(c77743jK);
                    break;
                } else {
                    boolean zA1W = C18O.A1W(triState, TriState.YES);
                    ThreadKey threadKey = c77743jK.A02.A0i;
                    C24750yX.A0C(threadKey);
                    if (!zA1W) {
                        c37311jI.A02(threadKey);
                        break;
                    } else {
                        c37311jI.A02.remove(threadKey);
                        C37311jI.A01(c37311jI);
                        break;
                    }
                }
            case -1048037474:
                C82753sd.A02(c89744Gn.A00.A00, (C92444Ty) obj);
                break;
            case -952092468:
                C4AQ c4aq = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                ThreadKey threadKey2 = (ThreadKey) objArr[0];
                boolean zA1U = AnonymousClass001.A1U(objArr[1]);
                C37311jI c37311jI2 = ((C77803jR) c4aq).A05;
                C24750yX.A0H(c37311jI2, 1, threadKey2);
                if (!zA1U) {
                    c37311jI2.A02(threadKey2);
                    break;
                } else {
                    c37311jI2.A02.remove(threadKey2);
                    C37311jI.A01(c37311jI2);
                    break;
                }
            case 71235917:
                C77803jR c77803jR2 = (C77803jR) c89744Gn.A00.A01;
                C77743jK c77743jK2 = c77803jR2.A02;
                C4ZQ c4zq2 = c77803jR2.A04;
                C18P.A1I(c77743jK2, c4zq2);
                break;
            case 1803022739:
                C77803jR c77803jR3 = (C77803jR) c89744Gn.A00.A01;
                C77743jK c77743jK3 = c77803jR3.A02;
                C4ZQ c4zq3 = c77803jR3.A04;
                C24750yX.A0G(c77743jK3, 1);
                C24750yX.A0G(c4zq3, 2);
                c4zq3.CAf(c77743jK3);
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA2N;
        EnumC45451zD enumC45451zD;
        FbUserSession fbUserSession = this.A00;
        C77743jK c77743jK = this.A02;
        String str = this.A09;
        MigColorScheme migColorScheme = this.A08;
        EnumC34131dQ enumC34131dQ = this.A01;
        C77823jT c77823jT = this.A03;
        C54022as c54022as = this.A07;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c77743jK, 2);
        C24750yX.A0G(str, 3);
        C24750yX.A0G(migColorScheme, 4);
        C24750yX.A0G(enumC34131dQ, 5);
        C24750yX.A0G(c77823jT, 6);
        C24750yX.A0G(c54022as, 7);
        TriState triState = c77743jK.A00;
        boolean zIsSet = triState.isSet();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        if (zIsSet) {
            boolean zA1W = C18O.A1W(triState, TriState.YES);
            BZV bzvA05 = C25398Bvy.A05(c41681s6);
            bzvA05.A2P(fbUserSession);
            bzvA05.A01.A05 = zA1W;
            bzvA05.A01.A01 = c41681s6.A0G(C77803jR.class, "InboxUnitFolderComponent", new Object[]{c77743jK.A02.A0i, Boolean.valueOf(zA1W)}, -952092468);
            bzvA05.A2Q(migColorScheme);
            bzvA05.A0L();
            c1gbA2N = bzvA05.A2N();
            C24750yX.A0C(c1gbA2N);
        } else {
            c1gbA2N = new C479929i();
        }
        anonymousClass273A01.A2P(c1gbA2N);
        C79763nC c79763nC = new C79763nC(c41681s6, new C79753nB());
        C79753nB c79753nB = c79763nC.A01;
        c79753nB.A00 = fbUserSession;
        BitSet bitSet = c79763nC.A02;
        bitSet.set(1);
        c79753nB.A02 = migColorScheme;
        bitSet.set(0);
        c79753nB.A01 = enumC34131dQ;
        bitSet.set(2);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        c79763nC.A1s(anonymousClass277, enumC45451zD2.A00());
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        float f = A0B;
        c79763nC.A1s(anonymousClass2772, f);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
        c79763nC.A1s(anonymousClass2773, zIsSet ? enumC45451zD2.A00() : 0.0f);
        c79763nC.A0Z(0.0f);
        AbstractC88894Cm.A05(bitSet, c79763nC.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c79763nC.A0D();
        }
        anonymousClass273A01.A2P(c79753nB);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2GK c2gkA05 = C2GI.A05(c41681s6);
        C79783nE c79783nE = new C79783nE(c41681s6, new C79773nD());
        C79773nD c79773nD = c79783nE.A01;
        c79773nD.A00 = fbUserSession;
        BitSet bitSet2 = c79783nE.A02;
        bitSet2.set(1);
        c79773nD.A04 = str;
        bitSet2.set(4);
        c79773nD.A01 = c77743jK;
        bitSet2.set(3);
        c79773nD.A02 = c77823jT;
        bitSet2.set(2);
        c79773nD.A03 = migColorScheme;
        bitSet2.set(0);
        AbstractC88894Cm.A05(bitSet2, c79783nE.A03, 5);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c79783nE.A0D();
        }
        c2gkA05.A2Q(ImmutableList.m411of((Object) c79773nD));
        c2gkA05.A2O(f);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2gkA05.A0D();
        }
        c26uA01.A2P(c2gkA05.A01);
        c26uA01.A1s(AnonymousClass277.TOP, enumC45451zD2.A00());
        c26uA01.A1s(AnonymousClass277.BOTTOM, enumC45451zD2.A00());
        c26uA01.A0Y(1.0f);
        anonymousClass273A01.A2P(c26uA01.A00);
        ThreadSummary threadSummary = c77743jK.A02;
        anonymousClass273A01.A2P(A05(fbUserSession, threadSummary, c54022as, migColorScheme, threadSummary.A0O));
        C1GE c1ge = C1GE.A03;
        anonymousClass273A01.A1a(c41681s6.A06(c1ge, C77803jR.class, "InboxUnitFolderComponent", null, -1351902487));
        anonymousClass273A01.A1g(c41681s6.A06(c1ge, C77803jR.class, "InboxUnitFolderComponent", null, 71235917));
        anonymousClass273A01.A14(R.attr.selectableItemBackground);
        anonymousClass273A01.A2R(C28u.CENTER);
        anonymousClass273A01.A0Y(1.0f);
        anonymousClass273A01.A1l(c41681s6.A06(c1ge, C77803jR.class, "InboxUnitFolderComponent", null, 1803022739));
        if (zIsSet) {
            anonymousClass273A01.A1t(anonymousClass2773, enumC45451zD2.A00());
            enumC45451zD = EnumC45451zD.A06;
        } else {
            anonymousClass2772 = AnonymousClass277.HORIZONTAL;
            enumC45451zD = EnumC45451zD.A03;
        }
        anonymousClass273A01.A1t(anonymousClass2772, enumC45451zD.A00());
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A00, this.A04, this.A03, this.A02, this.A01, this.A05, Boolean.valueOf(this.A0A), this.A06, this.A07, this.A09};
    }
}
