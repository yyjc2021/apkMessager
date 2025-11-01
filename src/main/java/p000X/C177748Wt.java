package p000X;

import android.graphics.drawable.Drawable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;

/* renamed from: X.8Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C177748Wt extends C1H4 {
    public final InterfaceC187048r6 A00;
    public final ImmutableMap A01;
    public final Drawable A02;
    public final C181488gO A03;
    public final InterfaceC22059Aev A04;
    public final InterfaceC22142AgS A05;
    public final InterfaceC21906AcQ A06;
    public final InterfaceC22184AhD A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public C177748Wt(Drawable drawable, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, InterfaceC22059Aev interfaceC22059Aev, InterfaceC22142AgS interfaceC22142AgS, InterfaceC21906AcQ interfaceC21906AcQ, InterfaceC22184AhD interfaceC22184AhD, ImmutableMap immutableMap, boolean z, boolean z2, boolean z3, boolean z4) {
        C24750yX.A0G(interfaceC22184AhD, 4);
        this.A03 = c181488gO;
        this.A00 = interfaceC187048r6;
        this.A01 = immutableMap;
        this.A07 = interfaceC22184AhD;
        this.A05 = interfaceC22142AgS;
        this.A09 = z;
        this.A02 = drawable;
        this.A04 = interfaceC22059Aev;
        this.A08 = z2;
        this.A0A = z3;
        this.A0B = z4;
        this.A06 = interfaceC21906AcQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0066  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        C8XM c8xm = (C8XM) C2J4.A00(c479229a, new C186568qF(this, 36), new Object[]{this.A00});
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186568qF(this, 37));
        ImmutableMap immutableMap = this.A01;
        ImmutableList immutableList = (ImmutableList) C2J4.A00(c479229a, new C186688qS(15, c2jgA00, this), new Object[]{immutableMap, c2jgA00.A00()});
        C2JG c2jgA002 = C2JB.A00(c479229a, C8XN.A00);
        C2JI.A00(c479229a, new C186568qF(c2jgA002, 35), new Object[]{C0Es.A00});
        boolean z2 = this.A08;
        if (z2) {
            z = ((Boolean) c2jgA002.A00()).booleanValue();
        }
        C2JG c2jgA003 = C2JB.A00(c479229a, C8XO.A00);
        C94F c94f = new C94F(c2jgA003, 1);
        C29Y c29y = C29X.A02;
        C94K c94k = null;
        C29X c29x = new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        if (!immutableMap.isEmpty()) {
            String strValueOf = String.valueOf(this.A03.Auf());
            InterfaceC22142AgS interfaceC22142AgS = this.A05;
            InterfaceC22184AhD interfaceC22184AhD = this.A07;
            c94k = new C94K(this.A02, null, C94L.A00, this.A04, c94f, interfaceC22142AgS, c8xm, this.A06, interfaceC22184AhD, immutableList, strValueOf, 5, false, this.A09, this.A0A, z2, z, ((Boolean) c2jgA003.A00()).booleanValue(), this.A0B);
        }
        c2h4.A00(c94k);
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
