package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class Ff7 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final Sticker A00(String str) {
        if (str == null) {
            return null;
        }
        Sticker stickerA02 = ((C139266fc) C273418w.A0D(this.A04)).A02(str);
        if (stickerA02 != null && !((C125385vH) C273418w.A0D(this.A03)).A01(stickerA02)) {
            return stickerA02;
        }
        try {
            return (Sticker) ((C143066mV) C273418w.A0D(this.A02)).A01(this.A01, str).get();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }
}
