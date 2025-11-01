package p000X;

import android.graphics.Color;

/* renamed from: X.Bmo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24873Bmo extends C1H4 {
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C62O c62oA0T = AbstractC22353AkE.A0T();
        c62oA0T.setShape(0);
        c62oA0T.setCornerRadius(20.0f);
        c62oA0T.setColor(Color.argb(80, 255, 255, 255));
        C2JG c2jgA00 = C2JB.A00(c479229a, C29572Dup.A00);
        C2JI.A00(c479229a, C29675DwU.A00(c2jgA00, 17), AbstractC22352AkD.A1a());
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        AnonymousClass271 anonymousClass271A0q = C2H5.A0q(c2h4A0V.A00, AbstractC165637oT.A0O(AbstractC165637oT.A0J(C61692qy.A01(null, num, c62oA0T, 2), 80.0d, 0), num, 200.0d, 0));
        C39014Iem c39014Iem = new C39014Iem();
        c39014Iem.A03(200);
        C40832JUj c40832JUj = c39014Iem.A00;
        c40832JUj.A07 = 80;
        c39014Iem.A04(1000L);
        c40832JUj.A03 = 0.0f;
        c39014Iem.A02(0.5f);
        C40832JUj c40832JUjA00 = c39014Iem.A00();
        C24750yX.A0C(c40832JUjA00);
        return AbstractC22355AkG.A0K(new C25271BtR(anonymousClass271A0q, null, c40832JUjA00, C29990E4f.A00), c41681s6, c2h4A0V);
    }
}
