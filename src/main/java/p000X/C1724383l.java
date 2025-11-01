package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;

/* renamed from: X.83l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1724383l implements InterfaceC165467o1 {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C4H5 A02;
    public final InterfaceC21901AcL A03;
    public final ThreadKey A04;
    public final MigColorScheme A05;
    public final C7p1 A06;
    public final InterfaceC22133AgJ A07;
    public final boolean A08;
    public final boolean A09;

    public C1724383l(FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, C4H5 c4h5, InterfaceC44631Kzp interfaceC44631Kzp, InterfaceC22133AgJ interfaceC22133AgJ, boolean z, boolean z2) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(c4h5, 7);
        this.A05 = migColorScheme;
        this.A00 = fbUserSession;
        this.A04 = threadKey;
        this.A08 = z;
        this.A07 = interfaceC22133AgJ;
        this.A09 = z2;
        this.A02 = c4h5;
        this.A03 = EnumC149266xR.A08;
        this.A06 = new C7p1(new C1724483m(), interfaceC44631Kzp);
        this.A01 = C273518x.A00(67762);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e5  */
    @Override // p000X.InterfaceC165467o1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        int i2;
        String strA00;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(interfaceC21908AcS, 3);
        C24750yX.A0G(list, 5);
        if (this.A06.BZY(interfaceC21908AcS, i)) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            D4R d4r = (D4R) AbstractC272018e.A05(82911);
            String strA05 = C6EI.A05(interfaceC164647mX);
            if (strA05 == null) {
                strA05 = ConstantsKt.CAMERA_ID_FRONT;
            }
            ThreadKey threadKey = this.A04;
            boolean zA01 = d4r.A01(threadKey, strA05);
            boolean z = interfaceC164647mX instanceof C5W2;
            if (interfaceC164647mX instanceof C113955Wf) {
                C113955Wf c113955Wf = (C113955Wf) interfaceC164647mX;
                if (!AbstractC18130li.A0Q(c113955Wf.A0C) || ((strA00 = C83s.A00(c113955Wf)) != null && strA00.length() != 0)) {
                    boolean z2 = c113955Wf.A06 == null;
                    boolean z3 = (z || z2) && C18N.A1X(C273418w.A09(this.A01), 36321052373107835L);
                    C273418w.A0G(this.A01);
                    FbUserSession fbUserSession = this.A00;
                    boolean zA1X = C18N.A1X(C1CO.A08(), 36321052364784716L);
                    String strA002 = AbstractC204059mQ.A00(interfaceC164647mX);
                    String strA01 = C2J9.A01(interfaceC164647mX);
                    if (z3 || zA1X) {
                        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c44101wk);
                        C26u c26uA01 = C26D.A01(c44101wk, null, 0);
                        c26uA01.A2P(new C196359Ne(fbUserSession, this.A05, new C21746AZh(threadKey, interfaceC21908AcS, strA01, strA05, strA002, 1), new C21844AbJ(fbUserSession, c44101wk, this, threadKey, interfaceC21908AcS, strA05, strA002, strA01, this.A08), zA01, true, zA1X, z3, true));
                        C29Y c29y = C29X.A02;
                        InterfaceC22133AgJ interfaceC22133AgJ = this.A07;
                        boolean z4 = this.A09;
                        if (!interfaceC22133AgJ.BWl(interfaceC164647mX)) {
                            i2 = z4 ? 10 : 60;
                        }
                        AbstractC49322Fi.A00(c26uA01, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(i2)), C0RG.A0A, 0, AbstractC165617oR.A05()));
                        return AbstractC165607oQ.A0X(c26uA0W, c26uA01.A00);
                    }
                }
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A03;
    }
}
