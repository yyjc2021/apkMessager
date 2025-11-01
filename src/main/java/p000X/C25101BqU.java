package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.BqU */
/* loaded from: classes6.dex */
public final class C25101BqU extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final FbUserSession A06;
    public final C29X A07;
    public final ImmutableList A08;
    public final Function1 A09;

    public /* synthetic */ C25101BqU(FbUserSession fbUserSession, C29X c29x, ImmutableList immutableList, Function1 function1, int i, int i2, int i3, int i4) {
        long jA07 = AbstractC22357AkI.A07();
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(28.0d);
        this.A06 = fbUserSession;
        this.A08 = immutableList;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = i3;
        this.A03 = i4;
        this.A04 = jA07;
        this.A05 = jDoubleToRawLongBits;
        this.A07 = c29x;
        this.A09 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = C2J4.A00(c479229a, C29677DwW.A00(this, c479229a, 1), new Object[]{Integer.valueOf(this.A02), AbstractC22352AkD.A0f(this.A04)});
        ImmutableList immutableList = this.A08;
        int i = this.A01;
        C29X c29x = this.A07;
        C22608AoS c22608AoS = new C22608AoS(14, c479229a, this, objA00);
        C24750yX.A0G(immutableList, 1);
        C24349BeM c24349BeM = new C24349BeM();
        c24349BeM.A02 = immutableList;
        c24349BeM.A00 = i;
        c24349BeM.A01 = c29x;
        c24349BeM.A03 = c22608AoS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24349BeM;
    }
}
