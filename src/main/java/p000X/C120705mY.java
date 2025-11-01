package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.5mY */
/* loaded from: classes4.dex */
public final class C120705mY implements EAM {
    public final BTS A00;
    public final C120695mX A01;

    public C120705mY(BTS bts, C120695mX c120695mX) {
        this.A01 = c120695mX;
        this.A00 = bts;
    }

    @Override // p000X.EAM
    public boolean Bas(EAM eam) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), C120705mY.class)) {
            return false;
        }
        C120705mY c120705mY = (C120705mY) eam;
        C120695mX c120695mX = this.A01;
        CharSequence charSequence = c120695mX.A01;
        C120695mX c120695mX2 = c120705mY.A01;
        return C24750yX.areEqual(charSequence, c120695mX2.A01) && c120695mX.A00 == c120695mX2.A00 && C24750yX.areEqual(this.A00, c120705mY.A00);
    }

    @Override // p000X.EAM
    public boolean Bau(EAM eam) {
        if (C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), C120705mY.class)) {
            return C24750yX.areEqual(this.A01.A01, ((C120705mY) eam).A01.A01);
        }
        return false;
    }

    @Override // p000X.EAM
    public AnonymousClass271 Cq5(FbUserSession fbUserSession, C120755me c120755me, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c120755me, 1);
        C120695mX c120695mX = this.A01;
        BTS bts = this.A00;
        C24750yX.A0G(c120695mX, 1);
        C41681s6 c41681s6 = c120755me.A00;
        C120785mh c120785mh = new C120785mh(c41681s6, new C120775mg());
        C120775mg c120775mg = c120785mh.A01;
        c120775mg.A00 = fbUserSession;
        BitSet bitSet = c120785mh.A02;
        bitSet.set(1);
        CharSequence charSequence = c120695mX.A01;
        c120775mg.A03 = charSequence;
        bitSet.set(3);
        c120775mg.A01 = c120695mX.A00;
        c120775mg.A04 = z;
        bitSet.set(2);
        c120775mg.A02 = c120755me.A01;
        bitSet.set(0);
        c120775mg.A05 = c120755me.A02;
        c120785mh.A2A(charSequence.toString());
        AbstractC88894Cm.A05(bitSet, c120785mh.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c120785mh.A0D();
        }
        return C120755me.A01(bts, c120775mg, c41681s6, c120755me, charSequence, z);
    }
}
