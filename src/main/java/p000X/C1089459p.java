package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01914;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.59p */
/* loaded from: classes4.dex */
public final class C1089459p implements InterfaceC163577kg, CallerContextable {
    public static final CallerContext A00 = CallerContext.A06(C1089459p.class);
    public static final String __redex_internal_original_name = "AvatarPreviewLayoutCreator";

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C28u c28u;
        C1GB c1gbA2N;
        C1089559q c1089559q = (C1089559q) interfaceC163557ke;
        C24750yX.A0H(c41681s6, 1, c1089559q);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        if (c1089559q.A02) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(c41681s6.A0K(2132019001));
            c2heA05.A2p(c1089559q.A01);
            c2heA05.A2U();
            c2heA05.A2W();
            c28u = C28u.CENTER;
            c2heA05.A1o(c28u);
            c2heA05.A2Q();
            c2heA05.A0T();
            c1gbA2N = c2heA05.A2N();
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA00 = C53T.A00(C53F.A0P);
            c53gA00.A01(InterfaceC84623wX.A05);
            Drawable drawable = c41681s6.A0C.getDrawable(C01914.white_spinner);
            c53gA00.A07(drawable != null ? new Hz7(drawable, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) : null);
            c53eA06.A2R(new C53F(c53gA00));
            c53eA06.A2T(A00);
            c53eA06.A2S(C53Y.A01(c1089559q.A00));
            c28u = C28u.CENTER;
            c53eA06.A1o(c28u);
            c53eA06.A0T();
            c53eA06.A0D();
            c1gbA2N = c53eA06.A00;
        }
        C24750yX.A0F(c1gbA2N);
        anonymousClass273A00.A2P(c1gbA2N);
        anonymousClass273A00.A1o(c28u);
        anonymousClass273A00.A2Q(c28u);
        MigColorScheme migColorScheme = c1089559q.A01;
        anonymousClass273A00.A1Q(new C64X(30.0f, migColorScheme != null ? migColorScheme.Aoq() : 0));
        anonymousClass273A00.A1s(AnonymousClass277.ALL, EnumC45451zD.A06.A00());
        anonymousClass273A00.A19(c41681s6.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190064));
        anonymousClass273A00.A0T();
        return anonymousClass273A00.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C1089559q.class;
    }
}
