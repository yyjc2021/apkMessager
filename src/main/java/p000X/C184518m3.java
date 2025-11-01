package p000X;

import android.view.animation.Interpolator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.8m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184518m3 extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC89594Fw A01;
    public final C8YD A02;
    public final InterfaceC187048r6 A03;
    public final Message A04;
    public final boolean A05;
    public final boolean A06;

    public C184518m3(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, Message message, C8YD c8yd, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(message, 2);
        C24750yX.A0G(c8yd, 3);
        C24750yX.A0G(interfaceC187048r6, 4);
        this.A00 = fbUserSession;
        this.A04 = message;
        this.A02 = c8yd;
        this.A03 = interfaceC187048r6;
        this.A06 = z;
        C272118f.A01(67706);
        this.A05 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317165418393677L);
        Interpolator interpolator = AbstractC179628cP.A00;
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        this.A01 = new C2S0(interpolator, MapboxConstants.ANIMATION_DURATION);
    }

    public static final CharSequence A05(InterfaceC881248q interfaceC881248q, C184518m3 c184518m3) {
        C79963nX c79963nX = (C79963nX) C28231Dh.A01(AbstractC480329m.A00(interfaceC881248q), 68320);
        int iOrdinal = c184518m3.A02.ordinal();
        if (iOrdinal == 0) {
            return c79963nX.A02();
        }
        if (iOrdinal != 1 && iOrdinal != 3) {
            if (iOrdinal != 2) {
                return "";
            }
            if (!c184518m3.A05) {
                return AbstractC480029j.A08(interfaceC881248q, 2132025761);
            }
        }
        return c79963nX.A03(c184518m3.A04.A04);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.2Rw, X.49U] */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C24750yX.A0G(c479229a, 0);
        if (this.A06) {
            c123295rH = new C123295rH(new AbstractC51872Rq[0]);
        } else {
            ?? A0R = AbstractC165647oU.A0R();
            A0R.A02 = this.A01;
            c123295rH = A0R;
        }
        C2S1.A00(c479229a, c123295rH);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, new C186638qM(this, 15));
        C8YD c8yd = this.A02;
        C2JI.A00(c479229a, new C186738qX(5, c1075453gA00, this, c479229a), new Object[]{c8yd});
        C2HE c2heA05 = C2H9.A05(c479229a.A06, 0);
        c2heA05.A2C("send_state_text");
        c2heA05.A1n(EnumC51922Rv.GLOBAL);
        c2heA05.A1s(AnonymousClass277.TOP, 2.0f);
        c2heA05.A2p(this.A03.B0P());
        c2heA05.A2q(A05(c479229a, this));
        c2heA05.A2n(C29V.A0B);
        c2heA05.A2o(C29T.A02);
        c2heA05.A1s(AnonymousClass277.END, 20.0f);
        StringBuilder sb = new StringBuilder();
        sb.append("delivery_status_");
        sb.append(c8yd);
        c2heA05.A2A(sb.toString());
        return c2heA05.A2N();
    }
}
