package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.3lu */
/* loaded from: classes3.dex */
public final class C79063lu extends AbstractC88894Cm {
    public C41681s6 A00;
    public C79053lt A01;
    public final BitSet A02;
    public final String[] A03;

    public C79063lu(C41681s6 c41681s6, C79053lt c79053lt) {
        super(c79053lt, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "contentDescription", "fbUserSession", "iconName", "iconSize"};
        BitSet bitSet = new BitSet(5);
        this.A02 = bitSet;
        this.A01 = c79053lt;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A1g(C89744Gn c89744Gn) {
        super.A1g(c89744Gn);
        this.A01.A04 = c89744Gn;
    }

    public C79053lt A2O() {
        AbstractC88894Cm.A05(this.A02, this.A03, 5);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public final void A2P() {
        A2T(C2JK.SIZE_36);
    }

    public final void A2Q() {
        A2T(C2JK.SIZE_32);
    }

    public void A2R(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(2);
    }

    public void A2S(EnumC34141dR enumC34141dR) {
        this.A01.A01 = enumC34141dR;
        this.A02.set(3);
    }

    public void A2T(C2JK c2jk) {
        this.A01.A02 = c2jk;
        this.A02.set(4);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2U */
    public void A1a(C89744Gn c89744Gn) {
        super.A1a(c89744Gn);
        this.A01.A03 = c89744Gn;
    }

    public void A2V(U9Q u9q) {
        this.A01.A06 = u9q;
    }

    public void A2W(U9Q u9q) {
        this.A01.A07 = u9q;
    }

    public void A2X(EnumC79033lr enumC79033lr) {
        this.A01.A0A = enumC79033lr;
    }

    public void A2Y(MigColorScheme migColorScheme) {
        this.A01.A0C = migColorScheme;
        this.A02.set(0);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2Z */
    public void A2L(CharSequence charSequence) {
        super.A2L(charSequence);
        this.A01.A0D = charSequence;
        this.A02.set(1);
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2a */
    public void A2M(boolean z) {
        super.A2M(z);
        this.A01.A0E = z;
    }
}
