package p000X;

import android.content.Context;
import android.database.SQLException;
import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.sticker.maker.event.StickerMakerMaybeConvertAndSendEvent;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public final class AOW implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ C137236bs A03;
    public final /* synthetic */ C137236bs A04;
    public final /* synthetic */ StickerMakerMaybeConvertAndSendEvent A05;
    public final /* synthetic */ StickerMakerMaybeConvertAndSendEvent A06;
    public final /* synthetic */ InterfaceC90084Ig A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;

    @NeverInline
    public AOW(FbUserSession fbUserSession, FbUserSession fbUserSession2, ThreadKey threadKey, C137236bs c137236bs, C137236bs c137236bs2, StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent, StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent2, InterfaceC90084Ig interfaceC90084Ig, String str, boolean z) {
        this.A00 = fbUserSession;
        this.A03 = c137236bs;
        this.A05 = stickerMakerMaybeConvertAndSendEvent;
        this.A07 = interfaceC90084Ig;
        this.A08 = str;
        this.A02 = threadKey;
        this.A09 = z;
        this.A01 = fbUserSession2;
        this.A04 = c137236bs2;
        this.A06 = stickerMakerMaybeConvertAndSendEvent2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        A2h.A02(this.A04, this.A06);
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        if (!C18O.A1Y(obj, true)) {
            A2h.A02(this.A03, this.A05);
            return;
        }
        final FbUserSession fbUserSession = this.A00;
        C137236bs c137236bs = this.A03;
        StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent = this.A05;
        InterfaceC90084Ig interfaceC90084Ig = this.A07;
        final String str = this.A08;
        ThreadKey threadKey = this.A02;
        boolean z = this.A09;
        AbstractC272018e.A05(69417);
        final Context context = c137236bs.A00;
        Uri contentUri = stickerMakerMaybeConvertAndSendEvent.A01.getContentUri();
        C24750yX.A0C(contentUri);
        final SettableFuture settableFutureA0f = C18N.A0f();
        C2C8 c2c8 = new C2C8(new C2CA());
        C2DT c2dt = (C2DT) C272118f.A01(32785);
        Executor executorA1F = AbstractC93734aB.A1F(16436);
        C2F8 c2f8A01 = C2F8.A01(contentUri);
        c2f8A01.A04 = c2c8;
        c2dt.A09(c2f8A01.A04(), CallerContext.A0B(AbstractC93724aA.A00(117))).DDv(new AbstractC37843Hyi() { // from class: X.9Gp
            @Override // p000X.C4JS
            public void A04(C4AG c4ag) {
                settableFutureA0f.set(null);
            }

            @Override // p000X.AbstractC37843Hyi
            public void A05(Bitmap bitmap) throws SQLException {
                Sticker stickerA00;
                if (bitmap == null) {
                    settableFutureA0f.set(null);
                    return;
                }
                A4k a4k = NKH.A00;
                FbUserSession fbUserSession2 = fbUserSession;
                String str2 = str;
                Uri uriA02 = a4k.A02(bitmap);
                if (uriA02 != null) {
                    stickerA00 = A4k.A00(uriA02, str2, false);
                    A4k.A01(fbUserSession2, stickerA00);
                } else {
                    stickerA00 = null;
                }
                settableFutureA0f.set(stickerA00);
            }
        }, executorA1F);
        AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
        C1E6.A0E(new AOV(fbUserSession, fbUserSession, threadKey, c137236bs, c137236bs, stickerMakerMaybeConvertAndSendEvent, stickerMakerMaybeConvertAndSendEvent, interfaceC90084Ig, z), settableFutureA0f, AbstractC93734aB.A1F(16440));
    }
}
