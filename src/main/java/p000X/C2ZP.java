package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ZP */
/* loaded from: classes2.dex */
public final class C2ZP extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C4AX A02;
    public C29B A03;
    public MigColorScheme A04;

    @NeverInline
    public static final void A05(InterfaceC881248q interfaceC881248q, C4AX c4ax, C29B c29b) {
        if (c4ax == null) {
            throw AnonymousClass001.A0O();
        }
        C53682aI c53682aI = (C53682aI) c29b.A05.A02("THREAD_ITEM_CTA", null);
        if (c53682aI != null) {
            c4ax.Bsg(AbstractC480329m.A00(interfaceC881248q), c53682aI, c29b);
        }
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        EnumC34131dQ enumC34131dQ;
        C29X c29x;
        C24750yX.A0G(c479229a, 0);
        C29B c29b = this.A03;
        C53682aI c53682aI = (C53682aI) c29b.A05.A02("THREAD_ITEM_CTA", null);
        if (c53682aI == null) {
            return null;
        }
        if (!c53682aI.A08) {
            MigColorScheme migColorScheme = this.A04;
            C29X c29x2 = this.A01;
            EnumC79023lq enumC79023lq = c53682aI.A01;
            if (enumC79023lq == null) {
                return null;
            }
            EnumC34141dR enumC34141dR = enumC79023lq.m4MIGButtonIconName;
            C2JK c2jk = enumC79023lq.iconSize;
            String str = c53682aI.A05;
            if (str == null) {
                str = c53682aI.A06;
            }
            return new C79043ls(enumC34141dR, c2jk, c29b.A00.isSet() ? null : new C49332Fj(new C22667ApT(29, c479229a, this, c29b)), null, c29x2, null, null, EnumC45781zm.A0J, EnumC79033lr.A02, null, migColorScheme, str, true);
        }
        FbUserSession fbUserSession = this.A00;
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        MigColorScheme migColorScheme2 = this.A04;
        C29X c29x3 = this.A01;
        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 37)) {
            EnumC79023lq enumC79023lq2 = c53682aI.A01;
            C24750yX.A0F(enumC79023lq2);
            enumC34131dQ = enumC79023lq2.m4IconGlyph;
        } else {
            enumC34131dQ = EnumC34131dQ.A5X;
        }
        String str2 = c53682aI.A06;
        Drawable drawableA0A = c479229a.A06.A0E.A0A(c45761zk.A04(enumC34131dQ));
        boolean z = c53682aI.A07;
        int i = c53682aI.A00;
        String str3 = c53682aI.A05;
        if (str3 != null) {
            C61692qy c61692qy = new C61692qy(C0RG.A0N, str3, 0);
            if (c29x3 == C29X.A02) {
                c29x3 = null;
            }
            c29x = new C29X(c29x3, c61692qy);
        } else {
            c29x = c29x3;
        }
        boolean zIsSet = c29b.A00.isSet();
        C22428AlS c22428AlS = new C22428AlS(3, fbUserSession, c29b, c479229a, this);
        Integer num = C0RG.A1G;
        if (zIsSet) {
            c22428AlS = null;
        }
        C29X c29x4 = new C29X(c29x != C29X.A02 ? c29x : null, new C61692qy(num, c22428AlS, 2));
        C18O.A1O(fbUserSession, 1, migColorScheme2);
        C24795BlY c24795BlY = new C24795BlY();
        c24795BlY.A03 = fbUserSession;
        c24795BlY.A07 = str2;
        c24795BlY.A01 = drawableA0A;
        c24795BlY.A09 = true;
        c24795BlY.A08 = z;
        c24795BlY.A05 = migColorScheme2;
        c24795BlY.A00 = i;
        c24795BlY.A06 = null;
        c24795BlY.A02 = null;
        c24795BlY.A04 = c29x4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24795BlY;
    }
}
