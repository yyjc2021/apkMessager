package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.stickers.keyboardopenparams.StickerLSKeyboardOpenParams;
import com.facebook.messaging.stickers.keyboardopenparams.StickerPackOpenParams;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.store.StickerStoreActivity;
import redex.C$StoreFenceHelper;

/* renamed from: X.OEo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50154OEo implements Runnable {
    public static final String __redex_internal_original_name = "ViewStickerPackHandlerImpl$viewStickerPack$1$onLoadSucceeded$1";
    public final /* synthetic */ C7US A00;
    public final /* synthetic */ C6U9 A01;
    public final /* synthetic */ AbstractC46714MMu A02;
    public final /* synthetic */ boolean A03;

    public RunnableC50154OEo(C7US c7us, C6U9 c6u9, AbstractC46714MMu abstractC46714MMu, boolean z) {
        this.A01 = c6u9;
        this.A00 = c7us;
        this.A02 = abstractC46714MMu;
        this.A03 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6U9 c6u9 = this.A01;
        C34820Gfu c34820Gfu = c6u9.A00;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        AbstractC46714MMu abstractC46714MMu = this.A02;
        if (abstractC46714MMu instanceof M1S) {
            FbUserSession fbUserSession = c6u9.A02;
            C24750yX.A0G(fbUserSession, 0);
            AbstractC272018e.A05(148119);
            if (!C18N.A1X(C1CO.A03(), 72339103374573637L)) {
                C125865w9 c125865w9 = (C125865w9) c6u9.A0D.get();
                GD1 gd1 = new GD1(c6u9.A01.getResources());
                gd1.A00(2132033469);
                C24750yX.A0F(c125865w9.A02(new GRP(gd1)));
                return;
            }
            boolean z = this.A03;
            C273418w.A0G(c6u9.A04);
            D1B.A00(fbUserSession, null, null, null, false);
            InterfaceC12750aj interfaceC12750aj = c6u9.A0C;
            C42028Ju8 c42028Ju8 = (C42028Ju8) interfaceC12750aj.get();
            if (z) {
                c42028Ju8.A0F(true);
                interfaceC12750aj.get();
            } else {
                c42028Ju8.A0F(false);
            }
            AbstractC272018e.A05(131907);
            C157297Zl.A00(fbUserSession, c6u9.A0A);
            return;
        }
        if (abstractC46714MMu instanceof M1U) {
            M1U m1u = (M1U) abstractC46714MMu;
            StickerPack stickerPack = m1u.A00;
            if (stickerPack.A0H) {
                C6U9.A00(c6u9);
            } else {
                int iOrdinal = m1u.A01.ordinal();
                if (iOrdinal == 0) {
                    String str = stickerPack.A0B;
                    C27797D4s c27797D4s = new C27797D4s();
                    Integer num = C0RG.A0Y;
                    C2N6.A07(num, "openTab");
                    c27797D4s.A02(new StickerLSKeyboardOpenParams(num));
                    C2N6.A07(str, "stickerPackId");
                    StickerPackOpenParams stickerPackOpenParams = new StickerPackOpenParams();
                    C2N6.A07(str, "stickerPackId");
                    stickerPackOpenParams.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c27797D4s.A02(stickerPackOpenParams);
                    c6u9.A0A.BjS(c27797D4s.A01(), AbstractC76793hO.A00(43));
                } else if (iOrdinal == 1 || iOrdinal == 2) {
                    C273418w.A0G(c6u9.A07);
                    Context context = c6u9.A0B.getContext();
                    Intent intentA0E = C18N.A0E(context, StickerStoreActivity.class);
                    intentA0E.putExtra("stickerPack", stickerPack);
                    intentA0E.putExtra("startDownload", false);
                    intentA0E.putExtra(AbstractC93724aA.A00(204), EnumC147146tj.A06);
                    AbstractC22359AkK.A16(context, intentA0E);
                }
            }
        }
        if (abstractC46714MMu instanceof M1T) {
            C6U9.A00(c6u9);
        }
    }
}
