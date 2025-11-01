package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.5C6 */
/* loaded from: classes4.dex */
public final class C5C6 implements InterfaceC163587kh {
    public static final CallerContext A00 = CallerContext.A0B("IconUriGlyphAccessoryLayoutCreator");

    @Override // p000X.InterfaceC163587kh
    public /* bridge */ /* synthetic */ C1GB AKi(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC162277iT interfaceC162277iT) {
        C5C7 c5c7 = (C5C7) interfaceC162277iT;
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(c5c7.A01);
        int iA00 = C5CC.A00(C0RG.A0N);
        float f = iA00;
        c53eA06.A0p(f);
        c53eA06.A0a(f);
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A07(c5c7.A00);
        ((HTF) c53gA00).A05 = C53V.A05;
        c53gA00.A01(InterfaceC84623wX.A01);
        ((HTF) c53gA00).A07 = C8AF.A00(iA00);
        c53eA06.A2R(new C53F(c53gA00));
        c53eA06.A2T(A00);
        c53eA06.A0D();
        return c53eA06.A00;
    }

    @Override // p000X.InterfaceC163587kh
    public Class BH9() {
        return C5C7.class;
    }
}
