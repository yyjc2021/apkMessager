package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.7qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166817qs extends C0RQ implements Function0 {
    public final /* synthetic */ boolean $isForceSeenHeadToSeparateLine = true;
    public final /* synthetic */ boolean $isSendStateRedesignEnabled = true;
    public final /* synthetic */ boolean $shouldForceDisable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C166817qs(boolean z) {
        super(0);
        this.$shouldForceDisable = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        final boolean z = this.$isForceSeenHeadToSeparateLine;
        final boolean z2 = this.$isSendStateRedesignEnabled;
        final boolean z3 = this.$shouldForceDisable;
        final C165847oo c165847oo = C165847oo.A00;
        C24750yX.A0G(c165847oo, 0);
        return new InterfaceC165467o1(c165847oo, z, z2, z3) { // from class: X.7xT
            public final InterfaceC21901AcL A00 = EnumC149266xR.A0x;
            public final C7p1 A01;
            public final boolean A02;
            public final boolean A03;

            {
                this.A01 = new C7p1(new C166807qr(z3), c165847oo);
                this.A02 = z;
                this.A03 = z2;
            }

            @Override // p000X.InterfaceC165467o1
            public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
                C24750yX.A0G(c44101wk, 0);
                C24750yX.A0G(c1gb, 2);
                C24750yX.A0G(interfaceC21908AcS, 3);
                if (!this.A01.BZY(interfaceC21908AcS, i)) {
                    return c1gb;
                }
                Context context = c44101wk.A0C;
                C24750yX.A0C(context);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                C170387xV c170387xV = new C170387xV(c44101wk, new C170377xU());
                C170377xU c170377xU = c170387xV.A01;
                c170377xU.A00 = fbUserSessionA06;
                BitSet bitSet = c170387xV.A02;
                bitSet.set(0);
                c170377xU.A01 = c1gb.makeShallowCopy();
                bitSet.set(2);
                c170377xU.A02 = ((C131016Ek) interfaceC21908AcS).A00;
                bitSet.set(1);
                c170377xU.A03 = this.A02;
                c170387xV.A2H(true);
                c170377xU.A04 = this.A03;
                c170387xV.A29("seen_head_decorator_key");
                AbstractC88894Cm.A05(bitSet, c170387xV.A03, 3);
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c170387xV.A0D();
                }
                return c170377xU;
            }

            @Override // p000X.InterfaceC163077jr
            public /* bridge */ /* synthetic */ Object AoT() {
                return this.A00;
            }
        };
    }
}
