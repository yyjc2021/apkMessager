package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.stickers.model.Sticker;

/* loaded from: classes7.dex */
public final class HFK implements Runnable {
    public static final String __redex_internal_original_name = "MsysAdvancedCryptoStickerForwardHelper$sendStickerMessage$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC113135Si A01;
    public final /* synthetic */ Message A02;
    public final /* synthetic */ C34672GdQ A03;
    public final /* synthetic */ Long A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public HFK(FbUserSession fbUserSession, InterfaceC113135Si interfaceC113135Si, Message message, C34672GdQ c34672GdQ, Long l, String str, String str2) {
        this.A02 = message;
        this.A03 = c34672GdQ;
        this.A00 = fbUserSession;
        this.A05 = str;
        this.A04 = l;
        this.A06 = str2;
        this.A01 = interfaceC113135Si;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Uri uriA08;
        Message message = this.A02;
        String str = message.A1w;
        if (message.A0V == null || str == null) {
            return;
        }
        C34672GdQ c34672GdQ = this.A03;
        FbUserSession fbUserSession = this.A00;
        CallerContext callerContext = C34672GdQ.A06;
        Sticker stickerA00 = ((Ff7) AbstractC165617oR.A0m(c34672GdQ.A00, fbUserSession, 100900)).A00(str);
        if (stickerA00 != null) {
            C2CD c2cd = ((C143076mW) C273418w.A0D(c34672GdQ.A04)).A08(stickerA00)[0];
            Uri uriA04 = ((C139276fd) C273418w.A0D(c34672GdQ.A03)).A04(stickerA00);
            C139276fd c139276fd = (C139276fd) C273418w.A0D(c34672GdQ.A03);
            if (uriA04 != null) {
                uriA08 = c139276fd.A04(stickerA00);
            } else {
                Uri uriA0A = c139276fd.A0A(stickerA00);
                C139276fd c139276fd2 = (C139276fd) C273418w.A0D(c34672GdQ.A03);
                if (uriA0A != null) {
                    uriA08 = c139276fd2.A0A(stickerA00);
                } else if (c139276fd2.A08(stickerA00) == null) {
                    return;
                } else {
                    uriA08 = ((C139276fd) C273418w.A0D(c34672GdQ.A03)).A08(stickerA00);
                }
            }
            if (uriA08 == null || C24750yX.A03(uriA08).length() == 0) {
                return;
            }
            C4AG c4agA09 = ((C2DT) C273418w.A0D(c34672GdQ.A01)).A09(c2cd, C34672GdQ.A06);
            String str2 = this.A05;
            c4agA09.DDv(new C34812Gfm(uriA08, fbUserSession, this.A01, message, c34672GdQ, stickerA00, stickerA00, this.A04, str2, this.A06), HGS.A00);
        }
    }
}
