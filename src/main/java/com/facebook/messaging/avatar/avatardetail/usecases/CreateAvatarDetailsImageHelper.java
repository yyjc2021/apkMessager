package com.facebook.messaging.avatar.avatardetail.usecases;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC26201CYi;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M4;
import p000X.C0PP;
import p000X.C0V;
import p000X.C0W;
import p000X.C18960nH;
import p000X.C22613AoX;
import p000X.C22684Apk;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28069DKo;
import p000X.C2CD;
import p000X.C2D2;
import p000X.C2F8;
import p000X.C46437M1a;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC84623wX;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CreateAvatarDetailsImageHelper {
    public final CallerContext A03 = CallerContext.A0B("ImageUtil");
    public final C273418w A00 = C273318u.A00(82889);
    public final C273418w A02 = C273518x.A00(131897);
    public final C273418w A01 = C273518x.A00(67301);

    public static final Object A00(Uri uri, CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper, InterfaceC09350Kg interfaceC09350Kg) {
        C0PP c0ppA15 = AbstractC22357AkI.A15(interfaceC09350Kg);
        C2CD c2cdA04 = C2F8.A01(uri).A04();
        BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(createAvatarDetailsImageHelper.A00);
        C24750yX.A0F(c2cdA04);
        CallerContext callerContext = createAvatarDetailsImageHelper.A03;
        C24750yX.A0B(callerContext);
        bitmapUtil.A09(callerContext, c2cdA04, new C28069DKo(c0ppA15));
        return c0ppA15.A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(Uri uri, Uri uri2, FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        CreateAvatarDetailsImageHelper createAvatarDetailsImageHelper;
        C0W c0w;
        C0V c0v;
        Iterator itA0z;
        Throwable thA02;
        StringBuilder sbA0k;
        String str;
        FbUserSession fbUserSession2 = fbUserSession;
        if (C22613AoX.A03(40, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 40);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C22684Apk c22684Apk = new C22684Apk(fbUserSession2, this, uri, uri2, (InterfaceC09350Kg) null, 15, 42);
            C22613AoX.A01(this, fbUserSession2, c22613AoXA00, 1);
            objA00 = AbstractC42831uN.A00(c22613AoXA00, c22684Apk);
            if (objA00 == c0ay) {
                return c0ay;
            }
            createAvatarDetailsImageHelper = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            fbUserSession2 = (FbUserSession) c22613AoXA00.A02;
            createAvatarDetailsImageHelper = (CreateAvatarDetailsImageHelper) c22613AoXA00.A01;
            C0AX.A01(objA00);
        }
        List list = (List) objA00;
        AbstractC26201CYi abstractC26201CYi = (AbstractC26201CYi) list.get(0);
        AbstractC26201CYi abstractC26201CYi2 = (AbstractC26201CYi) list.get(1);
        C2D2 c2d2 = (C2D2) abstractC26201CYi.A00();
        C2D2 c2d22 = (C2D2) abstractC26201CYi2.A00();
        if (c2d2 == null) {
            thA02 = abstractC26201CYi.A02();
            if (thA02 == null) {
                thA02 = new Throwable();
            }
            sbA0k = AnonymousClass001.A0k();
            str = "Error downloading avatar pose ";
        } else {
            if (c2d22 != null) {
                float height = (AbstractC22353AkE.A0D(c2d22).getHeight() * 0.9f) / AbstractC22353AkE.A0D(c2d2).getHeight();
                C0M4 c0m4 = createAvatarDetailsImageHelper.A00.A00;
                BitmapUtil bitmapUtil = (BitmapUtil) c0m4.get();
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
                C24750yX.A0G(bitmapA0C, 0);
                C2D2 c2d2A06 = BitmapUtil.A02(bitmapUtil).A06(bitmapA0C, (int) (AbstractC22353AkE.A0D(c2d2).getWidth() * height), (int) (AbstractC22353AkE.A0D(c2d2).getHeight() * height), false);
                int width = (AbstractC22353AkE.A0D(c2d22).getWidth() - AbstractC22353AkE.A0D(c2d2A06).getWidth()) / 2;
                C2D2 c2d2A03 = BitmapUtil.A02((BitmapUtil) c0m4.get()).A03(AbstractC22353AkE.A0D(c2d22).getWidth(), AbstractC22353AkE.A0D(c2d22).getHeight());
                Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
                canvasA0D.drawBitmap(AbstractC22353AkE.A0D(c2d22), 0.0f, 0.0f, (Paint) null);
                canvasA0D.drawBitmap(AbstractC22353AkE.A0D(c2d2A06), width, 0.0f, (Paint) null);
                BitmapUtil bitmapUtil2 = (BitmapUtil) c0m4.get();
                C0M4 c0m42 = createAvatarDetailsImageHelper.A01.A00;
                int iA03 = AbstractC22360AkL.A03(c0m42);
                int iA04 = AbstractC22360AkL.A04(c0m42);
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                C24750yX.A0D(interfaceC84623wX);
                Bitmap bitmapA0C2 = AbstractC22357AkI.A0C(c2d2A03);
                int width2 = bitmapA0C2.getWidth();
                int height2 = bitmapA0C2.getHeight();
                C2D2 c2d2A032 = BitmapUtil.A02(bitmapUtil2).A03(iA03, iA04);
                Canvas canvasA0D2 = AbstractC22360AkL.A0D(c2d2A032);
                Matrix matrix = new Matrix();
                interfaceC84623wX.BKr(matrix, new Rect(0, 0, iA03, iA04), 0.0f, 0.0f, width2, height2);
                Paint paint = new Paint();
                paint.setFilterBitmap(true);
                canvasA0D2.drawBitmap(bitmapA0C2, matrix, paint);
                c2d2A03.close();
                try {
                    try {
                        File fileA01 = ((C46437M1a) C273418w.A0D(createAvatarDetailsImageHelper.A02)).A01(fbUserSession2, 1391773354);
                        c0m4.get();
                        BitmapUtil.A05.A02(Bitmap.CompressFormat.JPEG, c2d2A032, fileA01);
                        Uri uriFromFile = Uri.fromFile(fileA01);
                        c0v = new C0V();
                        c0v.A00 = uriFromFile;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        itA0z = AbstractC22356AkH.A0z(new C2D2[]{c2d2, c2d22, c2d2A06, c2d2A03});
                    } catch (Exception e) {
                        C18960nH.A0E("CreateAvatarDetailsImageHelper", AnonymousClass001.A0Z(e, "Error saving pose-environment combination ", AnonymousClass001.A0k()));
                        C0W c0w2 = new C0W(e);
                        Iterator itA0z2 = AbstractC22356AkH.A0z(new C2D2[]{c2d2, c2d22, c2d2A06, c2d2A03});
                        while (true) {
                            c0w = c0w2;
                            if (itA0z2.hasNext()) {
                                C2D2.A04((C2D2) itA0z2.next());
                            }
                        }
                    }
                    while (true) {
                        c0w = c0v;
                        if (itA0z.hasNext()) {
                            C2D2.A04((C2D2) itA0z.next());
                        }
                        return c0w;
                    }
                } catch (Throwable th) {
                    Iterator itA0z3 = AbstractC22356AkH.A0z(new C2D2[]{c2d2, c2d22, c2d2A06, c2d2A03});
                    while (itA0z3.hasNext()) {
                        C2D2.A04((C2D2) itA0z3.next());
                    }
                    throw th;
                }
            }
            thA02 = abstractC26201CYi.A02();
            if (thA02 == null) {
                thA02 = new Throwable();
            }
            sbA0k = AnonymousClass001.A0k();
            str = "Error downloading avatar environment ";
        }
        C18960nH.A0E("CreateAvatarDetailsImageHelper", AnonymousClass001.A0Z(thA02, str, sbA0k));
        return new C0W(thA02);
    }
}
