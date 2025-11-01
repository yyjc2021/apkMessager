package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BhL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24534BhL extends C1H4 {
    public BSW A00;
    public MigColorScheme A01;
    public Function1 A02;
    public Function2 A03;
    public C0WF A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        List<AbstractC26048CPr> list = (List) AbstractC51082Nu.A00(c479229a, this.A04);
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            for (AbstractC26048CPr abstractC26048CPr : list) {
                if (abstractC26048CPr instanceof C5P) {
                    C5P c5p = (C5P) abstractC26048CPr;
                    if (c5p.A03 && c5p.A04) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
        }
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        AnonymousClass655.A02(anonymousClass655A0Y, list, E1B.A00, new E47(2, this, c479229a, z));
        return new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
