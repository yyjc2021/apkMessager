package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.5CW */
/* loaded from: classes4.dex */
public final class C5CW implements InterfaceC163617kk {
    public static final CallerContext A00 = CallerContext.A0B("MigIconUriGlyphTileLayoutCreator");

    @Override // p000X.InterfaceC163617kk
    public /* bridge */ /* synthetic */ C1GB AKl(FbUserSession fbUserSession, C41681s6 c41681s6, E7D e7d, C79793nF c79793nF) {
        C5CX c5cx = (C5CX) e7d;
        C18P.A1I(c41681s6, c5cx);
        C53E c53eA06 = C53C.A06(c41681s6);
        c53eA06.A2P(c5cx.A01);
        int iA00 = C5CC.A00(C0RG.A0N);
        float f = iA00;
        c53eA06.A0p(f);
        c53eA06.A0a(f);
        c53eA06.A2L(c5cx.A02);
        c53eA06.A1B(0);
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A07(c5cx.A00);
        ((HTF) c53gA00).A05 = C53V.A05;
        c53gA00.A01(InterfaceC84623wX.A01);
        ((HTF) c53gA00).A07 = c5cx.A03 ? null : C8AF.A00(iA00);
        c53eA06.A2R(new C53F(c53gA00));
        c53eA06.A2T(A00);
        c53eA06.A0D();
        C53C c53c = c53eA06.A00;
        C24750yX.A0C(c53c);
        return c53c;
    }

    @Override // p000X.InterfaceC163617kk
    public Class BH9() {
        return C5CX.class;
    }
}
