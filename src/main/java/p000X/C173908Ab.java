package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.8Ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C173908Ab implements InterfaceC22152Agc {
    public final AnonymousClass709 A00 = AnonymousClass709.A0i;
    public final ThreadKey A01;
    public final InterfaceC22290AjA A02;

    @NeverInline
    public C173908Ab(ThreadKey threadKey, InterfaceC22290AjA interfaceC22290AjA) {
        this.A02 = interfaceC22290AjA;
        this.A01 = threadKey;
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        CharSequence charSequenceAMf;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C131196Ff c131196Ff = (C131196Ff) ((C131016Ek) interfaceC21908AcS).A00;
        C130956Dz c130956Dz = (C130956Dz) c131196Ff.B09(C130946Dy.A00);
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C8AZ c8az = new C8AZ(c44101wk, new C8AY());
        c8az.A15(0);
        if (c130956Dz == null || (charSequenceAMf = c130956Dz.A00) == null) {
            charSequenceAMf = c6ba.AMf(c131196Ff.A00);
            C24750yX.A0C(charSequenceAMf);
        }
        C8AY c8ay = c8az.A01;
        c8ay.A02 = charSequenceAMf;
        BitSet bitSet = c8az.A02;
        bitSet.set(0);
        c8ay.A00 = this.A02.BHM(context);
        bitSet.set(1);
        AbstractC88894Cm.A05(bitSet, c8az.A03, 2);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c8az.A0D();
        }
        return c8ay;
    }
}
