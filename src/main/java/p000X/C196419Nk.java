package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9Nk */
/* loaded from: classes5.dex */
public final class C196419Nk extends C1H4 {
    public final long A00;
    public final FbUserSession A01;
    public final InterfaceC22058Aeu A02;
    public final InterfaceC22221Ahy A03;
    public final InterfaceC22208Ahj A04;
    public final InterfaceC22184AhD A05;
    public final ImmutableList A06;
    public final String A07;
    public final boolean A08;

    public C196419Nk(FbUserSession fbUserSession, InterfaceC22058Aeu interfaceC22058Aeu, InterfaceC22221Ahy interfaceC22221Ahy, InterfaceC22208Ahj interfaceC22208Ahj, InterfaceC22184AhD interfaceC22184AhD, ImmutableList immutableList, String str, long j, boolean z) {
        C18O.A1M(fbUserSession, 1, str);
        AbstractC93764aE.A14(interfaceC22221Ahy, interfaceC22208Ahj, interfaceC22184AhD);
        AbstractC165637oT.A1O(interfaceC22058Aeu, immutableList);
        this.A01 = fbUserSession;
        this.A08 = z;
        this.A07 = str;
        this.A03 = interfaceC22221Ahy;
        this.A04 = interfaceC22208Ahj;
        this.A05 = interfaceC22184AhD;
        this.A02 = interfaceC22058Aeu;
        this.A06 = immutableList;
        this.A00 = j;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        ImmutableList immutableList = this.A06;
        if (immutableList.isEmpty()) {
            return null;
        }
        InterfaceC22208Ahj interfaceC22208Ahj = this.A04;
        boolean z = this.A08;
        Drawable drawable = (Drawable) C188018sx.A01(c479229a, this, new Object[]{interfaceC22208Ahj, Boolean.valueOf(z)}, 11);
        Object objA00 = C2J4.A00(c479229a, new C22462Am2(this, 27), new Object[]{immutableList});
        Long lValueOf = Long.valueOf(this.A00);
        String str = (String) C188018sx.A01(c479229a, this, new Object[]{lValueOf}, 10);
        String str2 = (String) C188018sx.A01(c479229a, this, new Object[]{immutableList, lValueOf}, 9);
        int iB8p = interfaceC22208Ahj.B8p(C41681s6.A00(c479229a.A06), this.A01, C0RG.A00, z);
        C29Y c29y = C29X.A02;
        return new C170747y7(drawable, C61692qy.A01(null, C0RG.A1G, C187118rD.A00(this, 6), 2), null, str, str2, new C187348rc(49, c479229a, objA00, this), iB8p);
    }
}
