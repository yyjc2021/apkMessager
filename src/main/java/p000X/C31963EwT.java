package p000X;

import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.EwT */
/* loaded from: classes7.dex */
public final class C31963EwT extends C1H4 {
    public final C27501CwE A00;
    public final FbUserSession A01;
    public final EJK A02;
    public final IFC A03;
    public final InterfaceC36408HRi A04;

    public C31963EwT(FbUserSession fbUserSession, EJK ejk, IFC ifc, C27501CwE c27501CwE, InterfaceC36408HRi interfaceC36408HRi) {
        this.A01 = fbUserSession;
        this.A04 = interfaceC36408HRi;
        this.A02 = ejk;
        this.A00 = c27501CwE;
        this.A03 = ifc;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        ImmutableList immutableListA03;
        Object next;
        MontageMusicSticker montageMusicSticker;
        C24750yX.A0G(c479229a, 0);
        InterfaceC36408HRi interfaceC36408HRi = this.A04;
        MontageCard montageCard = ((EIG) interfaceC36408HRi).A01;
        if (montageCard != null && (immutableListA03 = montageCard.A03()) != null) {
            Iterator<E> it = immutableListA03.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((MontageFeedbackOverlay) next).A08 != null) {
                    break;
                }
            }
            MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) next;
            if (montageFeedbackOverlay != null && (montageMusicSticker = montageFeedbackOverlay.A08) != null) {
                C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 101161);
                C58462jc c58462jcAcP = this.A02.AcP();
                if (c58462jcAcP != null) {
                    EKY eky = (EKY) C273418w.A0D(c273418wA01);
                    FbUserSession fbUserSession = this.A01;
                    EIM eimAyG = interfaceC36408HRi.AyG();
                    if (eimAyG == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int i = eimAyG.A02;
                    EIM eimAyG2 = interfaceC36408HRi.AyG();
                    if (eimAyG2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    EKZ ekzA03 = eky.A03(fbUserSession, c58462jcAcP, new IFC(i, eimAyG2.A01, 0), this.A03, 0);
                    C29Y c29y = C29X.A02;
                    Integer num = C0RG.A00;
                    C29X c29xA01 = C61692qy.A01(C61692qy.A01(null, num, new C480229l(0), 2), C0RG.A0Y, C2GD.ABSOLUTE, 1);
                    RectF rectF = ekzA03.A01;
                    long j = ((int) rectF.left) | 9221401712017801216L;
                    Integer num2 = C0RG.A0N;
                    C29X c29xA012 = C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61672qw.A00(C61682qx.A00(C61682qx.A00(c29xA01, num2, 1, ((int) rectF.top) | 9221401712017801216L), C0RG.A0u, 1, j), C0RG.A01, (float) ekzA03.A00, 2), num, 0, ((int) rectF.width()) | 9221401712017801216L), C0RG.A0C, 0, 9221401712017801216L | ((int) rectF.height())), C0RG.A1G, new C22660ApM(16, montageMusicSticker, this), 2), num2, AbstractC480029j.A08(c479229a, 2132028936), 0);
                    C41681s6 c41681s6 = c479229a.A06;
                    return C2H5.A0E(c41681s6, C1GB.A00(c41681s6), c29xA012);
                }
            }
        }
        return C2H5.A00(c479229a.A06);
    }
}
