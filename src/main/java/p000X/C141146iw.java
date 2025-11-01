package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* renamed from: X.6iw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C141146iw extends C111655Li {
    public static final InterfaceC84623wX A0F = InterfaceC84623wX.A05;
    public C475727j A00;
    public C64U A01;
    public C53G A02;
    public C0M4 A03;
    public C125385vH A04;
    public C143066mV A05;
    public C143076mW A06;
    public Long A07;
    public String A08;
    public Executor A09;
    public C0M4 A0A;
    public final InterfaceC22026AeO A0B;
    public final C8AQ A0C;
    public final Context A0D;
    public final C0M4 A0E;

    public C141146iw(Context context, InterfaceC22026AeO interfaceC22026AeO) {
        super(null);
        this.A0D = context;
        this.A0B = interfaceC22026AeO;
        this.A03 = new C271818c(16424);
        this.A0A = new C271918d(435);
        this.A09 = (Executor) C272118f.A01(16398);
        this.A05 = (C143066mV) C272118f.A01(98494);
        this.A06 = (C143076mW) AbstractC272018e.A05(49501);
        this.A04 = (C125385vH) C28231Dh.A01(context, 69183);
        this.A0C = (C8AQ) AbstractC272018e.A05(66280);
        this.A0E = C273518x.A00(131091);
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(InterfaceC84623wX.A05);
        this.A02 = c53gA00;
        C64U c64u = new C64U(context.getResources(), (C7n7) C1075053c.A01().AK9(null), null, this.A02, C5LL.A02, null);
        this.A01 = c64u;
        A03((Drawable) c64u.A05);
    }

    public static void A00(FbUserSession fbUserSession, C141146iw c141146iw, C82W c82w, C2CD[] c2cdArr) {
        C2CD c2cdA00;
        C53G c53g;
        if (c2cdArr != null) {
            Sticker stickerA02 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A02(c82w.A06);
            if (stickerA02 != null) {
                c2cdA00 = C143076mW.A00(stickerA02, c141146iw.A06);
                if (c2cdA00 != null) {
                    C2F8 c2f8A02 = C2F8.A02(c2cdArr[0]);
                    Uri uri = c2cdA00.A05;
                    if (uri == null) {
                        C0CO.A02(uri);
                        throw C0RU.createAndThrow();
                    }
                    c2f8A02.A02 = uri;
                    c2cdA00 = c2f8A02.A04();
                }
            } else {
                c2cdA00 = null;
            }
            InterfaceC162197iL interfaceC162197iLA00 = C53Y.A00(c2cdArr);
            if (c2cdA00 != null) {
                interfaceC162197iLA00 = C5LL.A03(C53Y.A01(c2cdA00), interfaceC162197iLA00);
            }
            C64U c64u = c141146iw.A01;
            if (c64u == null || (c53g = c141146iw.A02) == null) {
                return;
            }
            c64u.A03 = c82w.A02;
            c64u.A00(interfaceC162197iLA00);
            c53g.A0J = c82w.A09;
            c53g.A0G = c82w.A0A ? C54K.A00(((HTL) c141146iw.A0A.get()).A1N(c82w.A00)) : null;
            c64u.A01 = c53g;
            C64W.A00(c64u);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(String str, boolean z, int i) {
        C53G c53g;
        int iA00 = AbstractC174038Aq.A00(str);
        Context context = this.A0D;
        Drawable drawable = context.getDrawable(iA00);
        if (!z || !(drawable instanceof BitmapDrawable)) {
            if (drawable != null) {
            }
            c53g = this.A02;
            if (c53g == null) {
                InterfaceC84623wX interfaceC84623wX = A0F;
                c53g.A08(drawable, interfaceC84623wX);
                c53g.A05(drawable);
                c53g.A0D = interfaceC84623wX;
                C64U c64u = this.A01;
                if (c64u != null) {
                    c64u.A01 = c53g;
                    return;
                }
                return;
            }
            return;
        }
        Resources resources = context.getResources();
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        if (bitmap == null) {
            Preconditions.checkNotNull(bitmap);
            throw C0RU.createAndThrow();
        }
        drawable = new HZi(resources, bitmap);
        drawable.setAlpha(i);
        c53g = this.A02;
        if (c53g == null) {
        }
    }

    public void A04() {
        C53G c53g;
        C64U c64u = this.A01;
        if (c64u == null || (c53g = this.A02) == null) {
            return;
        }
        c64u.A01 = c53g;
        C64W.A00(c64u);
    }

    public void A05(FbUserSession fbUserSession, C82W c82w) {
        ListenableFuture listenableFutureA01;
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A0E.get())).Ac4(36322379508501338L);
        ((C1CI) this.A03.get()).A01();
        String str = c82w.A06;
        this.A08 = str;
        if (zAc4) {
            if (str != null) {
                try {
                    this.A07 = C18O.A0c(str);
                    A01(str, c82w.A0A, c82w.A00);
                    this.A0C.A00(fbUserSession, new C21401ALh(fbUserSession, this, c82w), this.A07.longValue());
                    return;
                } catch (NumberFormatException e) {
                    C18960nH.A0K(AbstractC165597oP.A00(385), "Cannot load sticker with invalid ID %s", e, str);
                    return;
                }
            }
            return;
        }
        A01(str, c82w.A0A, c82w.A00);
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(false);
        }
        if (str == null) {
            listenableFutureA01 = C1E6.A06();
        } else {
            Sticker stickerA02 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A02(str);
            listenableFutureA01 = (stickerA02 == null || this.A04.A01(stickerA02)) ? this.A05.A01(fbUserSession, str) : new C1FJ(stickerA02);
        }
        C188778v3 c188778v3 = new C188778v3(new C190818yd(9, fbUserSession, c82w, this), 0);
        C1E6.A0E(c188778v3, listenableFutureA01, this.A09);
        this.A00 = new C475727j(c188778v3, listenableFutureA01);
    }

    @Override // p000X.C111655Li, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C64U c64u = this.A01;
        if (c64u != null) {
            C24750yX.A0G(canvas, 1);
            ((Drawable) c64u.A05).draw(canvas);
        }
        super.draw(canvas);
    }
}
