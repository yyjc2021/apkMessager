package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DSX implements EAM {
    public CYA A00;

    @Override // p000X.EAM
    public boolean Bas(EAM eam) {
        if (!C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), DSX.class)) {
            return false;
        }
        CYA cya = this.A00;
        EnumC34131dQ enumC34131dQ = cya.A00;
        CYA cya2 = ((DSX) eam).A00;
        return enumC34131dQ == cya2.A00 && C24750yX.areEqual(cya.A01, cya2.A01);
    }

    @Override // p000X.EAM
    public boolean Bau(EAM eam) {
        return C24750yX.areEqual(AbstractC93734aB.A0z(eam, 0), DSX.class) && this.A00.A00 == ((DSX) eam).A00.A00;
    }

    @Override // p000X.EAM
    public AnonymousClass271 Cq5(FbUserSession fbUserSession, C120755me c120755me, boolean z) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c120755me);
        CYA cya = this.A00;
        C24750yX.A0G(cya, zA0Q ? 1 : 0);
        C41681s6 c41681s6 = c120755me.A00;
        BuD buD = new BuD();
        BZ6 bz6 = new BZ6(buD, c41681s6, 0, 0);
        bz6.A03 = new String[]{"colorScheme", "contentDescription", "fbUserSession", "icon", "isSelected"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bz6.A02 = bitSetA1D;
        bz6.A01 = buD;
        bz6.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        buD.A00 = fbUserSession;
        bitSetA1D.set(2);
        EnumC34131dQ enumC34131dQ = cya.A00;
        buD.A01 = enumC34131dQ;
        bitSetA1D.set(3);
        CharSequence charSequence = cya.A01;
        bz6.A2L(charSequence);
        MigColorScheme migColorScheme = c120755me.A01;
        BuD buD2 = bz6.A01;
        buD2.A02 = migColorScheme;
        BitSet bitSet = bz6.A02;
        bitSet.set(0);
        buD2.A04 = z;
        bitSet.set(4);
        bz6.A2A(enumC34131dQ.name());
        AbstractC88894Cm.A05(bitSet, bz6.A03, 5);
        bz6.A0D();
        BuD buD3 = bz6.A01;
        C24750yX.A0C(buD3);
        C24750yX.A0C(charSequence);
        return C120755me.A01(null, buD3, c41681s6, c120755me, charSequence, z);
    }
}
