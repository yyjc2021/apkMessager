package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DSY implements EAM {
    public CYB A00;

    @Override // p000X.EAM
    public boolean Bas(EAM eam) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), DSY.class)) {
            return false;
        }
        CYB cyb = this.A00;
        String str = cyb.A01;
        CYB cyb2 = ((DSY) eam).A00;
        return C24750yX.areEqual(str, cyb2.A01) && C24750yX.areEqual(cyb.A00, cyb2.A00);
    }

    @Override // p000X.EAM
    public boolean Bau(EAM eam) {
        return C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), DSY.class) && C24750yX.areEqual(this.A00.A01, ((DSY) eam).A00.A01);
    }

    @Override // p000X.EAM
    public AnonymousClass271 Cq5(FbUserSession fbUserSession, C120755me c120755me, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c120755me);
        CYB cyb = this.A00;
        C24750yX.A0G(cyb, zA0Q ? 1 : 0);
        C41681s6 c41681s6 = c120755me.A00;
        C25378Bve c25378Bve = new C25378Bve();
        BZ7 bz7 = new BZ7(c25378Bve, c41681s6, 0, 0);
        bz7.A03 = new String[]{"contentDescription", "imageUri"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bz7.A02 = bitSetA1D;
        bz7.A01 = c25378Bve;
        bz7.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25378Bve.A01 = cyb.A01;
        bitSetA1D.set(zA0Q ? 1 : 0);
        CharSequence charSequence = cyb.A00;
        bz7.A2A(charSequence.toString());
        bz7.A2L(charSequence);
        AbstractC88894Cm.A05(bz7.A02, bz7.A03, 2);
        bz7.A0D();
        C25378Bve c25378Bve2 = bz7.A01;
        C24750yX.A0C(c25378Bve2);
        return C120755me.A01(null, c25378Bve2, c41681s6, c120755me, charSequence, z);
    }
}
