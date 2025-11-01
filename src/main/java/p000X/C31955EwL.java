package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.stickers.model.Sticker;
import java.util.Arrays;

/* renamed from: X.EwL, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31955EwL extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("StickerPreviewComponentSpec");
    public static final C53F A03;
    public FbUserSession A00;
    public C35448GsS A01;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        c53gA0E.A01(InterfaceC84623wX.A05);
        c53gA0E.A02(C01892.external_share_image_placeholder);
        A03 = new C53F(c53gA0E);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C143076mW c143076mW = (C143076mW) AbstractC272018e.A05(49501);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        Sticker sticker = this.A01.A00;
        C24750yX.A0B(sticker);
        C53E c53eA06 = C53C.A06(c2h4A00.A00);
        c53eA06.A2R(A03);
        c53eA06.A0p(80.0f);
        c53eA06.A0a(80.0f);
        C2CD[] c2cdArrA05 = C174048Ar.A00.A05(sticker) ? c143076mW.A05(fbUserSession, sticker) : c143076mW.A07(fbUserSession, sticker, new C82W(null, null, null, 255, 0, false, false, true, false, true));
        C24750yX.A0F(c2cdArrA05);
        int length = c2cdArrA05.length;
        InterfaceC162197iL[] interfaceC162197iLArr = new InterfaceC162197iL[length];
        for (int i = 0; i < length; i++) {
            interfaceC162197iLArr[i] = C53Y.A01(c2cdArrA05[i]);
        }
        InterfaceC162197iL[] interfaceC162197iLArr2 = (InterfaceC162197iL[]) Arrays.copyOf(interfaceC162197iLArr, length);
        C24750yX.A0G(interfaceC162197iLArr2, 0);
        c53eA06.A2S(new AnonymousClass541(interfaceC162197iLArr2));
        c53eA06.A2T(A02);
        AbstractC165627oS.A1E(c53eA06, c2h4A00);
        return C2H5.A0T(c41681s6, c2h4A00);
    }
}
