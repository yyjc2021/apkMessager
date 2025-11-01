package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.LinkedList;

/* renamed from: X.CzL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27650CzL {
    public long A00;
    public InterfaceC162287iU A01;
    public InterfaceC162297iV A02;
    public InterfaceC162297iV A03;
    public E7D A04;
    public UBW A05;
    public InterfaceC22004Ae1 A06;
    public CharSequence A0A;
    public ImmutableList A09 = ImmutableList.m410of();
    public CKD A07 = CKD.DEFAULT;
    public final LinkedList A0B = new LinkedList();
    public MigColorScheme A08 = LightColorScheme.A00();

    public InterfaceC163557ke A00() {
        C57A c57a;
        Preconditions.checkNotNull(this.A04);
        Preconditions.checkNotNull(this.A01);
        UBW ubw = this.A05;
        if (ubw == null) {
            InterfaceC22004Ae1 interfaceC22004Ae1 = this.A06;
            if (interfaceC22004Ae1 != null) {
                MigColorScheme migColorScheme = this.A08;
                String strA00 = AbstractC36434HSp.A00(94);
                C24750yX.A0G(migColorScheme, 1);
                c57a = new C57A(AbstractC50172Iv.A02(migColorScheme, 0.0f), null, interfaceC22004Ae1, null, null, strA00, migColorScheme.hashCode(), false, false);
            }
            return AnonymousClass575.A00(new C1087058r(this), this.A0B);
        }
        c57a = C5Z0.A00(ubw, this.A06, this.A08, this.A0A, null, "android.widget.Button", false, false);
        this.A0B.add(c57a);
        return AnonymousClass575.A00(new C1087058r(this), this.A0B);
    }

    public void A01(E7D e7d) {
        Preconditions.checkNotNull(e7d);
        this.A04 = e7d;
    }

    public void A02(InterfaceC165347no interfaceC165347no) {
        if (interfaceC165347no != null) {
            this.A09 = ImmutableList.m411of((Object) interfaceC165347no);
        }
    }

    public void A03(MigColorScheme migColorScheme) {
        Preconditions.checkNotNull(migColorScheme);
        this.A08 = migColorScheme;
    }

    public void A04(InterfaceC78183kB interfaceC78183kB) {
        Preconditions.checkNotNull(interfaceC78183kB);
        C24750yX.A0G(interfaceC78183kB, 0);
        this.A04 = new C109745Cr(interfaceC78183kB, null);
    }

    public void A05(CharSequence charSequence) {
        this.A03 = AnonymousClass570.A00(charSequence);
    }

    public void A06(CharSequence charSequence) {
        C1083956z c1083956zA00 = AbstractC1083856y.A00(charSequence);
        Preconditions.checkNotNull(c1083956zA00);
        this.A01 = c1083956zA00;
    }
}
