package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import java.util.Iterator;

/* renamed from: X.2u1 */
/* loaded from: classes2.dex */
public final class C2u1 implements C4BO {

    /* renamed from: $t */
    public final int f227$t;
    public final Object A00;

    public C2u1(Object obj, int i) {
        this.f227$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4BO
    public String BKa() {
        return this.f227$t != 0 ? "CallStatusBarFragmentController" : "VideoChatLinkSharedStateImpl";
    }

    @Override // p000X.C4BO
    public void CFc(AbstractC186988qx abstractC186988qx) {
        int i;
        int i2;
        if (this.f227$t != 0) {
            C24750yX.A0G(abstractC186988qx, 0);
            InterfaceC881448s interfaceC881448s = State.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            State state = (State) abstractC186988qx.A06(interfaceC881448s);
            C40521pm c40521pm = (C40521pm) this.A00;
            int i3 = c40521pm.A00;
            if ((i3 == 4 || i3 == 0) && (i = state.callState) != 4 && i != 0) {
                c40521pm.A05.A0C(c40521pm.A04);
            }
            int i4 = c40521pm.A00;
            if (i4 != 4 && i4 != 0 && ((i2 = state.callState) == 4 || i2 == 0)) {
                C40521pm.A00(c40521pm);
            }
            c40521pm.A00 = state.callState;
            return;
        }
        C24750yX.A0G(abstractC186988qx, 0);
        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        CallModel callModel = (CallModel) abstractC186988qx.A05(interfaceC881448s2);
        if (callModel == null) {
            C40611px c40611px = (C40611px) this.A00;
            c40611px.A07 = false;
            c40611px.A06 = false;
            return;
        }
        boolean zA0G = C8R2.A0G(callModel);
        C40611px c40611px2 = (C40611px) this.A00;
        if (zA0G != c40611px2.A07) {
            c40611px2.A07 = zA0G;
            boolean zBV1 = ((C49W) c40611px2.A0E.get()).BV1();
            int i5 = c40611px2.A00;
            int i6 = callModel.inCallState;
            boolean z = i5 != i6;
            if (zBV1 != c40611px2.A06 || z) {
                c40611px2.A06 = zBV1;
                c40611px2.A00 = i6;
                Iterator it = c40611px2.A0N.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                C40611px.A02(c40611px2);
            }
            String strA09 = c40611px2.A09();
            AbstractC186988qx abstractC186988qxA01 = ((C40561pr) c40611px2.A0G.get()).A01();
            InterfaceC881448s interfaceC881448s3 = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s3);
            boolean zA0G2 = C8R2.A0G((CallModel) abstractC186988qxA01.A05(interfaceC881448s3));
            if (c40611px2.A09 || !zA0G2 || strA09 == null || strA09.length() == 0 || !c40611px2.A0I()) {
                return;
            }
            C8JM.A06((C8JM) c40611px2.A0C.get(), "connected_to_media");
            c40611px2.A09 = true;
        }
    }
}
