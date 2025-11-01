package com.facebook.messaging.montage.composer.magicmod.service;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC11090Sv;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22360AkL;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.BTR;
import p000X.C03G;
import p000X.C09670Ly;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C104034tl;
import p000X.C104054tn;
import p000X.C18N;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C22378Ake;
import p000X.C22712AqD;
import p000X.C23970BVj;
import p000X.C23971BVk;
import p000X.C24750yX;
import p000X.C25650C0f;
import p000X.C25651C0g;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27490Cvz;
import p000X.C27784D4a;
import p000X.C29007Dkx;
import p000X.C2D2;
import p000X.C41869Jqp;
import p000X.C42811uK;
import p000X.C44926LCt;
import p000X.C51313OqE;
import p000X.C51316OqH;
import p000X.C53928Qj7;
import p000X.CPG;
import p000X.DIU;
import p000X.EnumC44931LCz;
import p000X.InterfaceC09350Kg;
import p000X.N22;
import p000X.Px6;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MagicModUploadImageService {
    public final C27490Cvz A03;
    public final C273418w A01 = C273518x.A00(49403);
    public final C273418w A02 = C273518x.A00(83182);
    public final C273418w A00 = C273318u.A00(82889);

    public MagicModUploadImageService() {
        C25650C0f c25650C0f = C25650C0f.A00;
        C24750yX.A0G(c25650C0f, 0);
        C27490Cvz c27490Cvz = new C27490Cvz();
        c27490Cvz.A00 = c25650C0f;
        c27490Cvz.A01 = new ConcurrentHashMap();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c27490Cvz;
    }

    public static final Object A00(Bitmap bitmap, FbUserSession fbUserSession, MagicModUploadImageService magicModUploadImageService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        String str2;
        if (bitmap.isRecycled()) {
            str2 = "null_bitmap_to_be_upload";
        } else {
            N22 n22 = (N22) AbstractC29061Hl.A06(fbUserSession, 114893);
            AbstractC22360AkL.A1B(magicModUploadImageService.A02, fbUserSession);
            Long lA0l = AbstractC22352AkD.A0l(C18N.A0B(C1CO.A08(), 36604120773499997L));
            int i = BitmapExtKt.A00;
            int width = bitmap.getWidth() * bitmap.getHeight();
            long j = width;
            long jLongValue = lA0l.longValue();
            if (j >= jLongValue) {
                double dSqrt = Math.sqrt(jLongValue / width);
                int iA00 = C09670Ly.A00(bitmap.getWidth() * dSqrt);
                int iA002 = C09670Ly.A00(bitmap.getHeight() * dSqrt);
                AbstractC11090Sv.A00(bitmap);
                bitmap = Bitmap.createScaledBitmap(bitmap, iA00, iA002, true);
                C24750yX.A0F(bitmap);
            }
            Uri uriA00 = C41869Jqp.A00(Bitmap.CompressFormat.JPEG, bitmap, n22);
            if (uriA00 != null) {
                return A01(uriA00, fbUserSession, magicModUploadImageService, str, interfaceC09350Kg);
            }
            str2 = "failed_to_write_bitmap_to_temp_file";
        }
        C23970BVj c23970BVj = new C23970BVj();
        c23970BVj.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23970BVj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0029  */
    /* JADX WARN: Type inference failed for: r10v5, types: [X.473] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.BVk, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Uri uri, FbUserSession fbUserSession, MagicModUploadImageService magicModUploadImageService, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        Object objA0u;
        String message;
        String str2;
        FbUserSession fbUserSession2;
        C23970BVj c23970BVj;
        if (C29007Dkx.A03(26, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(magicModUploadImageService, interfaceC09350Kg, 26);
            }
        }
        Object objA0F = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
            fbUserSession2 = fbUserSession;
            str2 = str;
        }
        if (i2 == 0) {
            C0AX.A01(objA0F);
            String path = uri.getPath();
            if (path == null) {
                message = "empty_file_path";
            } else {
                String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(path));
                if (mimeTypeFromExtension == null || !C24750yX.A0W("image", 1, mimeTypeFromExtension)) {
                    message = "unsupported_mime_type";
                } else {
                    C104054tn c104054tn = ((C104034tl) C273418w.A0D(magicModUploadImageService.A01)).A00;
                    C24750yX.A0C(c104054tn);
                    C29007Dkx.A00(fbUserSession, str, c29007Dkx, 1);
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c29007Dkx);
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    DIU diu = new DIU(c104054tn, c03gA0x, c42811uKA0w, 1);
                    C44926LCt c44926LCt = new C44926LCt(AnonymousClass001.A0G(path), mimeTypeFromExtension);
                    C51313OqE c51313OqE = new C51313OqE(EnumC44931LCz.A19);
                    c51313OqE.A04(Px6.A00());
                    c03gA0x.element = c104054tn.DBu(new C51316OqH(c51313OqE), c44926LCt, diu);
                    objA0F = c42811uKA0w.A0F();
                    fbUserSession = fbUserSession;
                    str = str;
                    if (objA0F == c0ay) {
                        return c0ay;
                    }
                }
            }
            C23970BVj c23970BVj2 = new C23970BVj();
            c23970BVj2.A00 = message;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23970BVj2;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        ?? r12 = c29007Dkx.A02;
        ?? r10 = (AnonymousClass473) c29007Dkx.A01;
        C0AX.A01(objA0F);
        fbUserSession = r10;
        str = r12;
        objA0u = (C53928Qj7) objA0F;
        fbUserSession2 = fbUserSession;
        str2 = str;
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            message = thA00.getMessage();
            if (message == null) {
                message = "exception_in_uploading";
            }
            C23970BVj c23970BVj22 = new C23970BVj();
            c23970BVj22.A00 = message;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c23970BVj22;
        }
        if (objA0u instanceof C0AK) {
            objA0u = null;
        }
        C53928Qj7 c53928Qj7 = (C53928Qj7) objA0u;
        String str3 = c53928Qj7 != null ? c53928Qj7.A05 : null;
        if (str3 != null) {
            C27784D4a c27784D4a = (C27784D4a) AbstractC29061Hl.A06(fbUserSession2, 82877);
            C24750yX.A0G(str2, 0);
            c27784D4a.A00.put(str2, str3);
            ?? c23971BVk = new C23971BVk();
            c23971BVk.A00 = str3;
            c23970BVj = c23971BVk;
        } else {
            C23970BVj c23970BVj3 = new C23970BVj();
            c23970BVj3.A00 = "null_image_file_handle_after_upload";
            c23970BVj = c23970BVj3;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23970BVj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x00a3, code lost:
    
        if (r1 == r3) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(FbUserSession fbUserSession, C2D2 c2d2, BTR btr, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        MagicModUploadImageService magicModUploadImageService;
        C2D2 c2d2A07;
        C23971BVk c23971BVk;
        Object obj;
        Object obj2;
        FbUserSession fbUserSession2 = fbUserSession;
        BTR btr2 = btr;
        if (C22712AqD.A02(20, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 20);
            }
        }
        Object obj3 = c22712AqD.A04;
        Object obj4 = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(obj3);
            String strA0c = AnonymousClass001.A0c(btr2.A01, ((C27784D4a) AbstractC29061Hl.A06(fbUserSession, 82877)).A01);
            if (strA0c != null) {
                C23971BVk c23971BVk2 = new C23971BVk();
                c23971BVk2.A00 = strA0c;
                c23971BVk = c23971BVk2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23971BVk;
            }
            if (c2d2 == null || !c2d2.A0A()) {
                BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A00);
                Uri uri = (Uri) btr2.A00;
                C22712AqD.A00(this, fbUserSession, btr2, c22712AqD, 1);
                Object objA08 = bitmapUtil.A08(uri, c22712AqD);
                if (objA08 != obj4) {
                    magicModUploadImageService = this;
                    obj = objA08;
                }
                return obj4;
            }
            c2d2A07 = c2d2.A07();
            magicModUploadImageService = this;
            if (c2d2A07 != null || !c2d2A07.A0A()) {
                C23970BVj c23970BVj = new C23970BVj();
                c23970BVj.A00 = "null_bitmap_to_be_upload";
                c23971BVk = c23970BVj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23971BVk;
            }
            Bitmap bitmap = (Bitmap) c2d2A07.A09();
            C24750yX.A0F(bitmap);
            C27490Cvz c27490Cvz = magicModUploadImageService.A03;
            String str = btr2.A01;
            MagicModUploadImageService$getUploadedImageFileHandle$result$1 magicModUploadImageService$getUploadedImageFileHandle$result$1 = new MagicModUploadImageService$getUploadedImageFileHandle$result$1(bitmap, fbUserSession2, btr2, magicModUploadImageService, null);
            c22712AqD.A01 = c2d2A07;
            c22712AqD.A02 = null;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 2;
            Object objA00 = c27490Cvz.A00(str, c22712AqD, magicModUploadImageService$getUploadedImageFileHandle$result$1);
            obj2 = objA00;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c2d2A07 = (C2D2) c22712AqD.A01;
                C0AX.A01(obj3);
                obj2 = obj3;
                CPG cpg = (CPG) obj2;
                c2d2A07.close();
                if (cpg instanceof C25651C0g) {
                    return ((C25651C0g) cpg).A00;
                }
                throw C18N.A16();
            }
            btr2 = (BTR) c22712AqD.A03;
            fbUserSession2 = (FbUserSession) c22712AqD.A02;
            magicModUploadImageService = (MagicModUploadImageService) c22712AqD.A01;
            C0AX.A01(obj3);
            obj = obj3;
        }
        c2d2A07 = (C2D2) obj;
        if (c2d2A07 != null) {
        }
        C23970BVj c23970BVj2 = new C23970BVj();
        c23970BVj2.A00 = "null_bitmap_to_be_upload";
        c23971BVk = c23970BVj2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23971BVk;
    }

    public final void A03(FbUserSession fbUserSession, BTR btr) {
        C24750yX.A0G(fbUserSession, 0);
        if (((C27784D4a) C1C7.A02(null, fbUserSession, 82877)).A01.containsKey(btr.A01) || ((Bitmap) btr.A00).isRecycled()) {
            return;
        }
        AbstractC42681u7.A02(null, null, new C22378Ake(fbUserSession, btr, this, (InterfaceC09350Kg) null, 24), AbstractC93754aD.A10(), 3);
    }
}
