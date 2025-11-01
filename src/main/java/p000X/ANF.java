package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$color.C01872;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANF implements InterfaceC165467o1 {
    public int A00;
    public FbUserSession A01;
    public InterfaceC22037AeZ A02;
    public InterfaceC22037AeZ A03;
    public InterfaceC22037AeZ A04;
    public InterfaceC22290AjA A05;
    public C166907rG A06;
    public InterfaceC22073Af9 A07;

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C2ZY c2zy;
        int iA04 = AbstractC93754aD.A04(c44101wk, c1gb, 0);
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 3);
        C9IO c9io = (C9IO) interfaceC164647mXA0f.B09(AnonymousClass696.A00);
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mXA0f;
        C2ZY c2zy2 = abstractC187088rA.A04;
        String str = abstractC187088rA.A0A;
        if (str != null && (c2zy2 == (c2zy = C2ZY.A03) || c2zy2 == C2ZY.A04)) {
            int iHashCode = str.hashCode();
            if (c2zy2 == c2zy) {
                Integer numValueOf = Integer.valueOf(iHashCode);
                FbUserSession fbUserSession = this.A01;
                String string = c2zy2.toString();
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(string, iA04);
                C02M.A05("FBNTextS2STracingHelper.maybeEndFailedUnifiedLogger", 632503850);
                try {
                    FBFOAMessagingSendToSentLogger fBFOAMessagingSendToSentLoggerA00 = C142186kx.A00(fbUserSession, numValueOf);
                    if (fBFOAMessagingSendToSentLoggerA00 != null) {
                        fBFOAMessagingSendToSentLoggerA00.onEndFlowFail(string);
                    }
                    C02M.A00(-1718728889);
                } catch (Throwable th) {
                    C02M.A00(1483672688);
                    throw th;
                }
            } else {
                AbstractC142176kw.A01(this.A01, Integer.valueOf(iHashCode));
            }
        }
        String str2 = c9io != null ? c9io.A00 : null;
        if (!this.A06.BZY(interfaceC21908AcS, i)) {
            return c1gb;
        }
        C9PP c9pp = new C9PP();
        C9JO c9jo = new C9JO(c9pp, c44101wk, 0, 0);
        c9jo.A03 = new String[]{"disableDefaultOverlay", "errorMessage", "fbUserSession", "leftMargin", "noRetryColor", "renderableMessage", "renderedMessage", "retryColor", "retryableFailureMessageRes", "rightMargin", "sendState", "topMargin"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        c9jo.A02 = bitSetA1D;
        c9jo.A01 = c9pp;
        c9jo.A00 = c44101wk;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC22290AjA interfaceC22290AjA = this.A05;
        Context contextA00 = C41681s6.A00(c44101wk);
        int iBHC = interfaceC22290AjA.BHC(contextA00);
        C9PP c9pp2 = c9jo.A01;
        c9pp2.A02 = iBHC;
        c9pp2.A09 = c2zy2;
        c9jo.A02.set(10);
        boolean z = false;
        if (c2zy2 == C2ZY.A04 && this.A07 != null) {
            C4A5 c4a5A0o = AbstractC93734aB.A0o(this.A01, 0);
            if ((interfaceC164647mXA0f instanceof C5WZ) && C18N.A1X(c4a5A0o, 72340525009409428L)) {
                z = true;
            }
        }
        C9PP c9pp3 = c9jo.A01;
        c9pp3.A0D = z;
        BitSet bitSet = c9jo.A02;
        bitSet.set(0);
        FbUserSession fbUserSession2 = this.A01;
        c9pp3.A07 = fbUserSession2;
        bitSet.set(2);
        c9pp3.A0C = str2;
        bitSet.set(1);
        int iB2F = interfaceC22290AjA.B2F(contextA00);
        C9PP c9pp4 = c9jo.A01;
        c9pp4.A01 = iB2F;
        BitSet bitSet2 = c9jo.A02;
        bitSet2.set(4);
        c9pp4.A0A = interfaceC21908AcS;
        bitSet2.set(5);
        c9pp4.A08 = c1gb.makeShallowCopy();
        BitSet bitSet3 = c9jo.A02;
        bitSet3.set(6);
        C9PP c9pp5 = c9jo.A01;
        c9pp5.A07 = fbUserSession2;
        bitSet3.set(2);
        c9pp5.A04 = this.A00;
        bitSet3.set(8);
        c9pp5.A03 = ((AbstractC88894Cm) c9jo).A02.A03(C01872._name_removed__res_0x7f180377);
        c9jo.A02.set(7);
        c9jo.A01.A0B = this.A07;
        InterfaceC22037AeZ interfaceC22037AeZ = this.A02;
        Resources resourcesA0F = C18N.A0F(contextA00);
        c9jo.A01.A00 = interfaceC22037AeZ.Cs9(resourcesA0F);
        c9jo.A02.set(3);
        c9jo.A01.A05 = this.A03.Cs9(resourcesA0F);
        c9jo.A02.set(9);
        c9jo.A01.A06 = this.A04.Cs9(resourcesA0F);
        BitSet bitSet4 = c9jo.A02;
        bitSet4.set(11);
        AbstractC88894Cm.A05(bitSet4, c9jo.A03, 12);
        c9jo.A0D();
        C9PP c9pp6 = c9jo.A01;
        C24750yX.A0F(c9pp6);
        return c9pp6;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return EnumC149266xR.A0O;
    }
}
