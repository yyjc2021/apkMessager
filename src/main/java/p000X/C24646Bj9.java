package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bj9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24646Bj9 extends C1H4 {
    public long A00;
    public MigColorScheme A01;
    public List A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29519Dtw.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29520Dtx.A00);
        Object objA00 = C2J4.A00(c479229a, C29681Dwa.A01(c479229a, 39), new Object[0]);
        List list = this.A02;
        C066307b c066307bA1J = AbstractC16250gj.A1J(list);
        ArrayList arrayListA1S = AnonymousClass177.A1S(c066307bA1J);
        Iterator it = c066307bA1J.iterator();
        while (it.hasNext()) {
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, String.valueOf(AbstractC22352AkD.A03(it)));
            c51932RwA00.A03(C2IU.A05);
            c51932RwA00.A01(0.4f);
            AbstractC165607oQ.A1R(c51932RwA00, (int) ((this.A00 * 250) / LocationComponentOptions.STALE_STATE_DELAY_MS));
            arrayListA1S.add(c51932RwA00);
        }
        C51932Rw[] c51932RwArr = (C51932Rw[]) arrayListA1S.toArray(new C51932Rw[0]);
        C2S1.A00(c479229a, new C123295rH((AbstractC51872Rq[]) Arrays.copyOf(c51932RwArr, c51932RwArr.length)));
        C2JI.A00(c479229a, C22472AmC.A09(c1075453gA00, this, c2jgA00, 32), new Object[]{Boolean.valueOf(this.A03), Boolean.valueOf(this.A04)});
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0G, 0, AbstractC480029j.A02(c479229a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        ArrayList arrayListA1S2 = AnonymousClass177.A1S(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            int iA01 = AnonymousClass001.A01(obj);
            boolean zA1W = AbstractC165627oS.A1W(AbstractC165627oS.A08(c2jgA00), i);
            boolean z = this.A05;
            MigColorScheme migColorScheme = this.A01;
            int iBCP = z ? migColorScheme.BCP() : migColorScheme.AbE();
            if (zA1W) {
                iBCP = migColorScheme.BOc();
            }
            Integer num = C0RG.A00;
            C29X c29xA002 = C61682qx.A00(AbstractC165637oT.A0J(AbstractC22361AkM.A0N(AbstractC165637oT.A0Q(null, num, iBCP, 2), c2h4A0V, num, 2132344911, 0), iA01, 0), C0RG.A09, 0, AbstractC480029j.A05(c2h4A0V, 2132344911));
            C41681s6 c41681s62 = c2h4A0V.A00;
            AbstractC22353AkE.A1K(c41681s62, c2h4A0V, AbstractC165637oT.A0R(C61692qy.A01(AbstractC165627oS.A0X(c41681s62, c29xA002, EnumC51922Rv.LOCAL, String.valueOf(i)), C0RG.A05, objA00, 2), C0RG.A0N, 2, true));
            AbstractC22352AkD.A1X(arrayListA1S2);
            i = i2;
        }
        return C2H5.A0W(c41681s6, c2h4A0V, c29xA00);
    }
}
