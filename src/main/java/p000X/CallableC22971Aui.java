package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: X.Aui, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class CallableC22971Aui implements Callable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C22985Auw A02;
    public final /* synthetic */ C49632Go A03;
    public final /* synthetic */ C36667HbG A04;
    public final /* synthetic */ HTZ A05;
    public final /* synthetic */ C41973Jsq A06;

    public CallableC22971Aui(C22985Auw c22985Auw, C49632Go c49632Go, C36667HbG c36667HbG, HTZ htz, C41973Jsq c41973Jsq, int i, int i2) {
        this.A02 = c22985Auw;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = c49632Go;
        this.A05 = htz;
        this.A04 = c36667HbG;
        this.A06 = c41973Jsq;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        C03R c03rA0y;
        int iA01;
        C36667HbG c36667HbGA01;
        C22985Auw c22985Auw = this.A02;
        int i = this.A00;
        int i2 = this.A01;
        C49632Go c49632Go = this.A03;
        HTZ htz = this.A05;
        C36667HbG c36667HbG = this.A04;
        C41973Jsq c41973Jsq = this.A06;
        Object obj = c22985Auw.A05;
        synchronized (obj) {
            c03rA0y = c22985Auw.A0A;
        }
        if (c03rA0y == null) {
            List list = c22985Auw.A07;
            ArrayList arrayListA0r = C18O.A0r(list);
            int size = list.size();
            int iMax = 0;
            for (int i3 = 0; i3 < size; i3++) {
                C36667HbG c36667HbG2 = (C36667HbG) c22985Auw.A06.get(i3);
                long j = ((C49502Gb) c22985Auw.A08.get(i3)).A00;
                C41973Jsq c41973Jsq2 = c22985Auw.A04;
                if (c41973Jsq2 == null) {
                    c36667HbGA01 = C36667HbG.A04.A02(c22985Auw.A02, c36667HbG2, (C36652Hb1) list.get(i3), c22985Auw.A03, c22985Auw.A09, c22985Auw.A01, j);
                } else {
                    if (c36667HbG2 == null) {
                        c36667HbG2 = null;
                    }
                    InterfaceC89304El interfaceC89304El = ((C36652Hb1) list.get(i3)).A00;
                    C24750yX.A0K(interfaceC89304El, "null cannot be cast to non-null type com.instagram.common.bloks.component.base.BloksModel");
                    HTZ htz2 = (HTZ) interfaceC89304El;
                    C118825ig c118825ig = c22985Auw.A03;
                    if (c118825ig == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c36667HbGA01 = AbstractC41833JqD.A01(c36667HbG2, c118825ig, htz2, c41973Jsq2, j);
                    C24750yX.A0K(c36667HbGA01, "null cannot be cast to non-null type com.facebook.rendercore.RenderResult<kotlin.Any?, com.instagram.common.bloks.BloksContext>");
                }
                arrayListA0r.add(c36667HbGA01);
                int i4 = c22985Auw.A00;
                C2IB c2ib = c36667HbGA01.A01;
                iMax = Math.max(iMax, i4 == 1 ? c2ib.A00() : c2ib.A01());
            }
            c03rA0y = C18O.A0y(arrayListA0r, iMax);
            synchronized (obj) {
                if (c22985Auw.A0A == null) {
                    c22985Auw.A0A = c03rA0y;
                }
            }
        }
        List list2 = (List) c03rA0y.first;
        int iA04 = AbstractC22356AkH.A04(c03rA0y);
        C36667HbG c36667HbG3 = (C36667HbG) list2.get(i);
        C2IB c2ib2 = c36667HbG3.A01;
        if ((i2 == 1 ? c2ib2.A00() : c2ib2.A01()) == iA04) {
            return c36667HbG3;
        }
        if (i2 == 1) {
            iA01 = c2ib2.A01();
        } else {
            iA01 = iA04;
            iA04 = c2ib2.A00();
        }
        C49502Gb c49502Gb = C49502Gb.$redex_init_class;
        long jA04 = AbstractC49512Gc.A04(iA01, iA01, iA04, iA04);
        if (c41973Jsq == null) {
            C36653Hb2 c36653Hb2 = C36667HbG.A04;
            Context context = c49632Go.A04;
            C36652Hb1 c36652Hb1 = new C36652Hb1(htz, null, null);
            Object obj2 = c49632Go.A05;
            return c36653Hb2.A02(context, c36667HbG3, c36652Hb1, obj2, AbstractC36654Hb3.A00((C118825ig) obj2), c49632Go.A03, jA04);
        }
        if (c36667HbG == null) {
            c36667HbG = null;
        }
        Object obj3 = c49632Go.A05;
        if (obj3 == null) {
            throw AnonymousClass001.A0O();
        }
        C36667HbG c36667HbGA012 = AbstractC41833JqD.A01(c36667HbG, (C118825ig) obj3, htz, c41973Jsq, jA04);
        C24750yX.A0K(c36667HbGA012, "null cannot be cast to non-null type com.facebook.rendercore.RenderResult<kotlin.Any?, com.instagram.common.bloks.BloksContext>");
        return c36667HbGA012;
    }
}
