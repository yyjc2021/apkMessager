package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.59b */
/* loaded from: classes4.dex */
public final class C1088059b implements InterfaceC163577kg {
    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C1GB c1gb;
        C1088159c c1088159c = (C1088159c) interfaceC163557ke;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c41681s6);
        C24750yX.A0G(c1088159c, 2);
        C58H c58hA05 = C58G.A05(c41681s6);
        c58hA05.A2P(c1088159c.A00);
        C58G c58gA2N = c58hA05.A2N();
        C8X8 c8x8 = (C8X8) C1C7.A05(fbUserSession, 83057);
        C32661FUd c32661FUd = (C32661FUd) C1C7.A05(fbUserSession, 83058);
        if (c8x8.A03) {
            C25371BvX c25371BvX = new C25371BvX();
            C154467Jj c154467Jj = new C154467Jj(c25371BvX, c41681s6, 0, 0);
            c154467Jj.A03 = new String[]{"childComponent", "merlinExtraDataGenerator", "merlinImpressionManager", "merlinTrackable"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            c154467Jj.A02 = bitSetA1D;
            c154467Jj.A01 = c25371BvX;
            c154467Jj.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25371BvX.A00 = c58gA2N.makeShallowCopy();
            BitSet bitSet = c154467Jj.A02;
            bitSet.set(0);
            C158717cR c158717cR = new C158717cR();
            c158717cR.A00 = c1088159c;
            C25371BvX c25371BvX2 = c154467Jj.A01;
            c25371BvX2.A01 = c158717cR;
            bitSet.set(3);
            c25371BvX2.A03 = c8x8;
            bitSet.set(zA0Q ? 1 : 0);
            c154467Jj.A01.A02 = (C6Xc) C273418w.A0D(c32661FUd.A01);
            BitSet bitSet2 = c154467Jj.A02;
            bitSet2.set(2);
            AbstractC88894Cm.A02(bitSet2, c154467Jj.A03);
            c154467Jj.A0D();
            c1gb = c154467Jj.A01;
        } else {
            C158717cR c158717cR2 = new C158717cR();
            c158717cR2.A00 = c1088159c;
            C6Xc c6Xc = (C6Xc) C273418w.A0D(c32661FUd.A00);
            C24750yX.A0G(c6Xc, 5);
            C25339Bv1 c25339Bv1 = new C25339Bv1();
            C154477Jk c154477Jk = new C154477Jk(c25339Bv1, c41681s6, 0, 0);
            c154477Jk.A03 = new String[]{"childComponent", "fbUserSession", "merlinExtraDataGenerator", "merlinImpressionManager", "merlinTrackable"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
            c154477Jk.A02 = bitSetA1D2;
            c154477Jk.A01 = c25339Bv1;
            c154477Jk.A00 = c41681s6;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25339Bv1.A00 = fbUserSession;
            bitSetA1D2.set(zA0Q ? 1 : 0);
            c25339Bv1.A01 = c58gA2N.makeShallowCopy();
            BitSet bitSet3 = c154477Jk.A02;
            bitSet3.set(0);
            C25339Bv1 c25339Bv12 = c154477Jk.A01;
            c25339Bv12.A02 = c158717cR2;
            bitSet3.set(4);
            c25339Bv12.A03 = c6Xc;
            bitSet3.set(3);
            c25339Bv12.A04 = c8x8;
            bitSet3.set(2);
            AbstractC88894Cm.A05(bitSet3, c154477Jk.A03, 5);
            c154477Jk.A0D();
            c1gb = c154477Jk.A01;
        }
        C24750yX.A0C(c1gb);
        return c1gb;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1088159c.class;
    }
}
