package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.ILc */
/* loaded from: classes8.dex */
public final class C38431ILc extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        IRE ire = new IRE(SY2.A6a, EnumC40079Izt.SIZE_24, EnumC40081Izv.OUTLINE, EnumC41571rt.A1U, null);
        C03R[] c03rArrA1b = AbstractC93754aD.A1b(C2Y9.A00(C53582a8.class), new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(null, new C29978E3t(17, c479229a, this));
        C41681s6 c41681s6 = c479229a.A06;
        return AbstractC22352AkD.A0V(C2H5.A0Y(c41681s6, AbstractC22360AkL.A0O(ire, c41681s6), c29xA0P), null, c03rArrA1b);
    }
}
