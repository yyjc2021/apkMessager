package com.facebook.stickers.p111ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC174038Aq;
import p000X.AbstractC272018e;
import p000X.AbstractC36478HUu;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass547;
import p000X.C0CO;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C125385vH;
import p000X.C139266fc;
import p000X.C143066mV;
import p000X.C143076mW;
import p000X.C188778v3;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C190848yh;
import p000X.C1C7;
import p000X.C1CI;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1FJ;
import p000X.C21402ALi;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C2CD;
import p000X.C2F8;
import p000X.C475727j;
import p000X.C4A5;
import p000X.C53F;
import p000X.C53G;
import p000X.C53Y;
import p000X.C54K;
import p000X.C5LL;
import p000X.C5M2;
import p000X.C82W;
import p000X.C85V;
import p000X.C8AQ;
import p000X.EnumC143496nE;
import p000X.HTL;
import p000X.HZi;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC44586Kz6;
import p000X.InterfaceC84623wX;

/* loaded from: classes5.dex */
public class StickerDraweeView extends ImageView {
    public C475727j A00;
    public C53G A01;
    public C0M4 A02;
    public C125385vH A03;
    public C143066mV A04;
    public C85V A05;
    public C143076mW A06;
    public C8AQ A07;
    public Executor A08;
    public Drawable A09;
    public C0M4 A0A;

    public StickerDraweeView(Context context) {
        super(context);
        this.A01 = AbstractC165607oQ.A0E();
        A00();
    }

    private void A00() {
        this.A05 = (C85V) C272118f.A01(98495);
        this.A02 = C271818c.A00(16424);
        this.A03 = (C125385vH) C28231Dh.A01(getContext(), 69183);
        this.A0A = C271918d.A00(435);
        this.A07 = (C8AQ) AbstractC272018e.A05(66280);
        this.A08 = (Executor) C272118f.A01(16398);
        this.A04 = (C143066mV) C272118f.A01(98494);
        this.A06 = (C143076mW) AbstractC272018e.A05(49501);
    }

    private void A01(String str, int i, boolean z) {
        Bitmap bitmap;
        int iA00 = AbstractC174038Aq.A00(str);
        Context context = getContext();
        Drawable drawable = context.getDrawable(iA00);
        if (drawable != null) {
            if (z && (drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null) {
                drawable = new HZi(context.getResources(), bitmap);
            }
            drawable.setAlpha(i);
        }
        C53G c53gA0E = this.A01;
        if (c53gA0E == null) {
            c53gA0E = AbstractC165607oQ.A0E();
        }
        this.A01 = c53gA0E;
        this.A09 = drawable;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
        c53gA0E.A08(drawable, interfaceC84623wX);
        c53gA0E.A05(drawable);
        c53gA0E.A0D = interfaceC84623wX;
    }

    public void A02() {
        Drawable drawable = this.A09;
        AbstractC1286864n.A05(this, new C53F(this.A01), drawable != null ? new C5M2(drawable) : C5LL.A02, CallerContext.A0B("StickerDrawable"));
    }

    public void A03(Drawable drawable) {
        C53G c53g = this.A01;
        c53g.A07(drawable);
        c53g.A05(drawable);
        this.A09 = drawable;
        AbstractC1286864n.A05(this, new C53F(this.A01), new C5M2(drawable), CallerContext.A0B("StickerDrawable"));
    }

    public void A04(FbUserSession fbUserSession, C82W c82w) throws Resources.NotFoundException, NumberFormatException {
        ListenableFuture listenableFutureA01;
        float fAxI;
        String str = c82w.A05;
        if (str != null) {
            setContentDescription(str);
        }
        if (c82w.A0D) {
            String str2 = c82w.A06;
            String str3 = c82w.A08;
            EnumC143496nE enumC143496nE = str3 != null ? (EnumC143496nE) EnumHelper.A00(str3, EnumC143496nE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
            C4A5 c4a5A03 = C1CO.A03();
            if (getVisibility() == 0) {
                C85V c85v = this.A05;
                if (c85v == null) {
                    Preconditions.checkNotNull(c85v);
                    throw C0RU.createAndThrow();
                }
                int iA00 = C85V.A00(enumC143496nE, str2);
                Resources resources = getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(iA00);
                if (enumC143496nE == EnumC143496nE.AVATAR) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A03;
                    if (mobileConfigUnsafeContext.Ac4(72341714715483678L)) {
                        fAxI = (int) mobileConfigUnsafeContext.AxI(72623189692319011L);
                        dimensionPixelSize = (int) TypedValue.applyDimension(1, fAxI, resources.getDisplayMetrics());
                    }
                    AbstractC36478HUu.A00(this, dimensionPixelSize, dimensionPixelSize);
                } else {
                    if (iA00 == 2132344869) {
                        fAxI = 120.0f;
                        dimensionPixelSize = (int) TypedValue.applyDimension(1, fAxI, resources.getDisplayMetrics());
                    }
                    AbstractC36478HUu.A00(this, dimensionPixelSize, dimensionPixelSize);
                }
            }
        }
        boolean zA1X = C18N.A1X(C1CO.A08(), 36322379508501338L);
        ((C1CI) this.A02.get()).A01();
        if (zA1X) {
            String str4 = c82w.A06;
            if (str4 != null) {
                try {
                    long j = Long.parseLong(str4);
                    if (c82w.A02 != null) {
                        A01(str4, c82w.A00, c82w.A0A);
                    }
                    this.A07.A00(fbUserSession, new C21402ALi(fbUserSession, c82w, this), j);
                    return;
                } catch (NumberFormatException e) {
                    C18960nH.A0K("StickerDrawable", AbstractC93724aA.A00(614), e, str4);
                    return;
                }
            }
            return;
        }
        String str5 = c82w.A06;
        if (str5 != null && c82w.A02 != null) {
            A01(str5, c82w.A00, c82w.A0A);
        }
        C475727j c475727j = this.A00;
        if (c475727j != null) {
            c475727j.A00(false);
        }
        if (str5 == null) {
            listenableFutureA01 = C1E6.A06();
        } else {
            Sticker stickerA02 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A02(str5);
            listenableFutureA01 = (stickerA02 == null || this.A03.A01(stickerA02)) ? this.A04.A01(fbUserSession, str5) : new C1FJ(stickerA02);
        }
        C188778v3 c188778v3 = new C188778v3(new C190848yh(4, this, fbUserSession, c82w), 0);
        C1E6.A0E(c188778v3, listenableFutureA01, this.A08);
        this.A00 = new C475727j(c188778v3, listenableFutureA01);
    }

    public void A05(FbUserSession fbUserSession, C82W c82w, C2CD[] c2cdArr) {
        String str;
        C2CD c2cdA00;
        if (c2cdArr == null || (str = c82w.A06) == null) {
            return;
        }
        Sticker stickerA02 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A02(str);
        if (stickerA02 != null) {
            c2cdA00 = C143076mW.A00(stickerA02, this.A06);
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
        C53G c53g = this.A01;
        C53F c53f = c53g != null ? new C53F(c53g) : C53F.A0P;
        if (c82w.A0A) {
            C53G c53g2 = new C53G(c53f);
            c53g2.A0G = C54K.A00(((HTL) this.A0A.get()).A1N(c82w.A00));
            new C53F(c53g2);
        }
        CallerContext callerContext = c82w.A02;
        InterfaceC44586Kz6 interfaceC44586Kz6 = c82w.A03;
        AbstractC1286864n.A03(this, interfaceC44586Kz6 != null ? new AnonymousClass547(interfaceC44586Kz6) : null, c53f, interfaceC162197iLA00, callerContext);
    }

    public StickerDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = AbstractC165607oQ.A0E();
        A00();
    }
}
