package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import java.util.BitSet;

/* loaded from: classes7.dex */
public final class EEO extends C1H4 {
    public CallerContext A00;
    public GalleryMediaItem A01;
    public Integer A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C53582a8.class, new C53582a8(195771409088126L));
        C24894Bn9 c24894Bn9 = null;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        EEP eep = new EEP(c2h4A00.A00, new EEQ());
        EEQ eeq = eep.A01;
        eeq.A05 = fbUserSessionA0G;
        BitSet bitSet = eep.A02;
        bitSet.set(1);
        eeq.A06 = this.A00;
        bitSet.set(0);
        GalleryMediaItem galleryMediaItem = this.A01;
        eeq.A04 = galleryMediaItem.A06;
        bitSet.set(2);
        eeq.A01 = C2H6.A00(AbstractC480329m.A01(c2h4A00), AbstractC480029j.A05(c2h4A00, C01882._name_removed__res_0x7f190044));
        Integer num = this.A02;
        eeq.A00 = ((AbstractC88894Cm) eep).A02.A05(num != null ? num.intValue() : C01882._name_removed__res_0x7f19001f);
        c2h4A00.A00(eep.A2N());
        long j = galleryMediaItem.A04;
        if (j != 0) {
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC480029j.A05(c2h4A00, 2132344911));
            C2GD c2gd = C2GD.ABSOLUTE;
            Integer num2 = C0RG.A0Y;
            c24894Bn9 = new C24894Bn9(C61682qx.A00(C61682qx.A00(C61692qy.A01(c29xA00, num2, c2gd, 1), num2, 1, AbstractC480029j.A00(c2h4A00)), C0RG.A0j, 1, AbstractC480029j.A00(c2h4A00)), j);
        }
        c2h4A00.A00(c24894Bn9);
        return new C2YA(C2H5.A03(c41681s6, c2h4A00), c03rArrA1b, null);
    }
}
