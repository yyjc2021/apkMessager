package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Bta */
/* loaded from: classes6.dex */
public final class C25273Bta extends C4DG {
    public final Float A00;
    public final Integer A01;
    public final List A02;
    public final boolean A03;
    public final C29X A04;
    public final AbstractC189058vW A05;
    public final JHU A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function2 A09;

    public C25273Bta(C29X c29x, AbstractC189058vW abstractC189058vW, JHU jhu, Float f, Integer num, List list, Function0 function0, Function0 function02, Function2 function2, boolean z) {
        C24750yX.A0G(list, 2);
        this.A05 = abstractC189058vW;
        this.A02 = list;
        this.A03 = z;
        this.A04 = c29x;
        this.A01 = num;
        this.A00 = f;
        this.A09 = function2;
        this.A08 = function0;
        this.A07 = function02;
        this.A06 = jhu;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        return new C2G1(this.A04, new DVY(), AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(DVJ.A00, false), new HK8(c49352Fl, this, "IMPLEMENTATION", 33)));
    }
}
