package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9NI */
/* loaded from: classes5.dex */
public final class C9NI extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C4H5 A02;
    public C71W A03;
    public String A04;

    public static final List A05(String str) {
        List listA0s = AbstractC12100Xa.A0s(EnumC113145Sj.A03, new C21670AVq(1));
        ArrayList<EnumC113145Sj> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0s) {
            if (((EnumC113145Sj) obj).isAllowedOnStickerTray) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        for (EnumC113145Sj enumC113145Sj : arrayListA0t) {
            C113905Vz c113905Vz = new C113905Vz();
            c113905Vz.A03(enumC113145Sj.name());
            c113905Vz.A02 = str;
            AM6 am6 = AM6.A00;
            C200949g7 c200949g7 = new C200949g7();
            c200949g7.A00 = enumC113145Sj;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c113905Vz.A01(am6, new C9IU(c200949g7));
            c113905Vz.A0G = true;
            C5W2 c5w2 = new C5W2(c113905Vz);
            Capabilities capabilities = Capabilities.A02;
            C6ER c6er = C6ER.A05;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            arrayListA1R.add(AbstractC165637oT.A0q(capabilities, c6er, c5w2));
        }
        return arrayListA1R;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) C2J4.A00(c479229a, new C22462Am2(this, 22), new Object[0]);
        C168337u4 c168337u4 = (C168337u4) C188018sx.A01(c479229a, this, AnonymousClass001.A1Z(this.A00), 1);
        C41681s6 c41681s6 = c479229a.A06;
        C44101wk c44101wk = new C44101wk(c41681s6);
        long jA06 = AbstractC165617oR.A06();
        C23198Ayq c23198AyqA00 = Ca6.A00(c479229a, null, new C2H6(jA06), new C2H6(jA06), null);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        C120905mt c120905mt = new C120905mt();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str = AbstractC165607oQ.A0w(obj).A08;
            C6BA c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            C29Y c29y = C29X.A02;
            C29X c29xA0T = AbstractC165637oT.A0T(null, C0RG.A0C, false);
            long jA0C = AbstractC165627oS.A0C();
            C29X c29xA0K = AbstractC165637oT.A0K(c29xA0T, AbstractC165607oQ.A0s(C0RG.A1O, 0, jA0C), 0, AbstractC165627oS.A0F());
            c120905mt.A02(AbstractC165607oQ.A0Z(AbstractC169227va.A00(c44101wk, c6ba, (InterfaceC21908AcS) list.get(i), c168337u4, list, i), c41681s6, AbstractC165627oS.A0V(c41681s6), c29xA0K), str);
            i = i2;
        }
        return new C120995n2(c4fk, c23198AyqA00, null, null, null, null, null, AnonymousClass657.A07(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), c120905mt, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
