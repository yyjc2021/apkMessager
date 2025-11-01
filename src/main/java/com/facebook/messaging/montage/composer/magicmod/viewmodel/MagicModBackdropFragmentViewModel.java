package com.facebook.messaging.montage.composer.magicmod.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.montage.composer.cutouts.stylepicker.stylegenerator.CutoutStyleGenerationManager;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BQ2;
import p000X.BSP;
import p000X.BSY;
import p000X.BTL;
import p000X.BTP;
import p000X.BTR;
import p000X.BTS;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C146646su;
import p000X.C18N;
import p000X.C22378Ake;
import p000X.C22379Akf;
import p000X.C22438Alc;
import p000X.C23958BSv;
import p000X.C24750yX;
import p000X.C26934Clx;
import p000X.C273418w;
import p000X.C27364CtT;
import p000X.C27784D4a;
import p000X.C27790D4i;
import p000X.C28990Dkg;
import p000X.C28999Dkp;
import p000X.C29051DmD;
import p000X.C29674DwT;
import p000X.C2D2;
import p000X.C41869Jqp;
import p000X.CYK;
import p000X.EnumC25901CIz;
import p000X.EnumC25921CJt;
import p000X.EnumC25943CKp;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC90164Io;
import p000X.KDA;
import p000X.N22;

/* loaded from: classes6.dex */
public final class MagicModBackdropFragmentViewModel extends AndroidViewModel {
    public Application A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public CutoutStyleGenerationManager A0F;
    public KDA A0G;
    public CYK A0H;
    public Integer A0I;
    public List A0J;
    public Function0 A0K;
    public C0WC A0L;
    public C0WF A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public static InterfaceC90164Io A00(MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel) {
        return C146646su.A00((C146646su) magicModBackdropFragmentViewModel.A04.A00.get());
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Context context, Bitmap bitmap, MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C28999Dkp c28999Dkp;
        boolean zA1X;
        Object objA00;
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = magicModBackdropFragmentViewModel;
        Bitmap bitmap2 = bitmap;
        if (C28999Dkp.A00(3, interfaceC09350Kg)) {
            c28999Dkp = (C28999Dkp) interfaceC09350Kg;
            int i = c28999Dkp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28999Dkp.A00 = i - Integer.MIN_VALUE;
            } else {
                c28999Dkp = new C28999Dkp(magicModBackdropFragmentViewModel2, interfaceC09350Kg, 3);
            }
        }
        Object objA03 = c28999Dkp.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c28999Dkp.A00;
        if (i2 == 0) {
            C0AX.A01(objA03);
            zA1X = C18N.A1X(A00(magicModBackdropFragmentViewModel2), 36324170510194015L);
            CutoutStickerODMLService cutoutStickerODMLService = (CutoutStickerODMLService) C273418w.A0D(magicModBackdropFragmentViewModel2.A05);
            c28999Dkp.A01 = magicModBackdropFragmentViewModel2;
            c28999Dkp.A02 = context;
            c28999Dkp.A03 = bitmap;
            c28999Dkp.A05 = zA1X;
            c28999Dkp.A00 = 1;
            objA03 = cutoutStickerODMLService.A03(bitmap, str, c28999Dkp);
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA03);
                return C0Es.A00;
            }
            zA1X = c28999Dkp.A05;
            bitmap2 = (Bitmap) c28999Dkp.A03;
            magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) c28999Dkp.A01;
            C0AX.A01(objA03);
        }
        List list = (List) objA03;
        if (list != null) {
            if (!C18N.A1X(A00(magicModBackdropFragmentViewModel2), 36324170511439207L)) {
                bitmap2 = null;
            }
            EnumC25901CIz enumC25901CIz = EnumC25901CIz.A02;
            EnumC25921CJt enumC25921CJt = zA1X ? EnumC25921CJt.A03 : null;
            c28999Dkp.A01 = null;
            c28999Dkp.A02 = null;
            c28999Dkp.A03 = null;
            c28999Dkp.A00 = 2;
            objA00 = A02(bitmap2, enumC25921CJt, enumC25901CIz, magicModBackdropFragmentViewModel2, list, c28999Dkp, false, false, !zA1X);
        } else {
            AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
            C22438Alc c22438Alc = new C22438Alc(magicModBackdropFragmentViewModel2, null, 18, zA1X);
            c28999Dkp.A01 = null;
            c28999Dkp.A02 = null;
            c28999Dkp.A03 = null;
            c28999Dkp.A00 = 3;
            objA00 = AbstractC42681u7.A00(c28999Dkp, abstractC63382trA00, c22438Alc);
        }
        if (objA00 == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Bitmap bitmap, EnumC25921CJt enumC25921CJt, EnumC25901CIz enumC25901CIz, MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel, List list, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2, boolean z3) {
        C28990Dkg c28990Dkg;
        C2D2 c2d2;
        C2D2 c2d2A04;
        AbstractC63382tr abstractC63382trA00;
        Function2 magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1;
        int i;
        Bitmap bitmapA0D = bitmap;
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = magicModBackdropFragmentViewModel;
        EnumC25901CIz enumC25901CIz2 = enumC25901CIz;
        EnumC25921CJt enumC25921CJt2 = enumC25921CJt;
        boolean z4 = z;
        boolean z5 = z2;
        boolean z6 = z3;
        if (interfaceC09350Kg instanceof C28990Dkg) {
            c28990Dkg = (C28990Dkg) interfaceC09350Kg;
            int i2 = c28990Dkg.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28990Dkg.label = i2 - Integer.MIN_VALUE;
            } else {
                c28990Dkg = new C28990Dkg(magicModBackdropFragmentViewModel2, interfaceC09350Kg);
            }
        }
        Object objA00 = c28990Dkg.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c28990Dkg.label;
        if (i3 == 0) {
            C0AX.A01(objA00);
            if ((bitmap != null || ((c2d2 = (C2D2) ((C27784D4a) C273418w.A0D(magicModBackdropFragmentViewModel2.A0B)).A05.getValue()) != null && (bitmapA0D = AbstractC22353AkE.A0D(c2d2)) != null)) && !bitmapA0D.isRecycled()) {
                c28990Dkg.L$0 = magicModBackdropFragmentViewModel2;
                c28990Dkg.L$1 = enumC25901CIz2;
                c28990Dkg.L$2 = enumC25921CJt2;
                c28990Dkg.L$3 = bitmapA0D;
                c28990Dkg.Z$0 = z4;
                c28990Dkg.Z$1 = z5;
                c28990Dkg.Z$2 = z6;
                c28990Dkg.label = 1;
                objA00 = BitmapExtKt.A00(bitmapA0D, list, c28990Dkg);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                BSP bsp = (BSP) objA00;
                Bitmap bitmap2 = (Bitmap) bsp.A04;
                int i4 = BitmapExtKt.A00;
                C24750yX.A0G(bitmap2, 0);
                NativeBlurFilter.iterativeBoxBlur(bitmap2, 2, 5);
                c2d2A04 = ((BitmapUtil) C273418w.A0D(magicModBackdropFragmentViewModel2.A03)).A04(bitmapA0D, bitmap2, PorterDuff.Mode.DST_OUT);
                C2D2 c2d2A07 = c2d2A04.A07();
                CutoutStyleGenerationManager cutoutStyleGenerationManager = magicModBackdropFragmentViewModel2.A0F;
                cutoutStyleGenerationManager.A01(c2d2A07, (N22) C273418w.A0D(magicModBackdropFragmentViewModel2.A0E), bsp, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2));
                if (C18N.A1X(A00(magicModBackdropFragmentViewModel2), 36324170511308134L)) {
                }
                if (magicModBackdropFragmentViewModel2.A0P) {
                }
            }
        } else if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    z6 = c28990Dkg.Z$2;
                    z5 = c28990Dkg.Z$1;
                    z4 = c28990Dkg.Z$0;
                    c2d2A04 = (C2D2) c28990Dkg.L$3;
                    enumC25921CJt2 = (EnumC25921CJt) c28990Dkg.L$2;
                    enumC25901CIz2 = (EnumC25901CIz) c28990Dkg.L$1;
                    magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) c28990Dkg.L$0;
                    C0AX.A01(objA00);
                    Bitmap bitmap3 = (Bitmap) objA00;
                    int i5 = BitmapExtKt.A00;
                    C24750yX.A0G(bitmap3, 0);
                    NativeBlurFilter.iterativeBoxBlur(bitmap3, 2, 5);
                    BSY.A00(magicModBackdropFragmentViewModel2);
                    abstractC63382trA00 = AbstractC43031uk.A05(false);
                    magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1 = new MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2(bitmap3, c2d2A04, enumC25921CJt2, enumC25901CIz2, magicModBackdropFragmentViewModel2, null, z4, z5, z6);
                    c28990Dkg.L$0 = null;
                    c28990Dkg.L$1 = null;
                    c28990Dkg.L$2 = null;
                    c28990Dkg.L$3 = null;
                    i = 4;
                    c28990Dkg.label = i;
                    if (AbstractC42681u7.A00(c28990Dkg, abstractC63382trA00, magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1) == c0ay) {
                        return c0ay;
                    }
                } else if (i3 != 4) {
                    throw AnonymousClass001.A0N();
                }
            }
            C0AX.A01(objA00);
        } else {
            z6 = c28990Dkg.Z$2;
            z5 = c28990Dkg.Z$1;
            z4 = c28990Dkg.Z$0;
            bitmapA0D = (Bitmap) c28990Dkg.L$3;
            enumC25921CJt2 = (EnumC25921CJt) c28990Dkg.L$2;
            enumC25901CIz2 = (EnumC25901CIz) c28990Dkg.L$1;
            magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) c28990Dkg.L$0;
            C0AX.A01(objA00);
            BSP bsp2 = (BSP) objA00;
            Bitmap bitmap22 = (Bitmap) bsp2.A04;
            int i42 = BitmapExtKt.A00;
            C24750yX.A0G(bitmap22, 0);
            NativeBlurFilter.iterativeBoxBlur(bitmap22, 2, 5);
            c2d2A04 = ((BitmapUtil) C273418w.A0D(magicModBackdropFragmentViewModel2.A03)).A04(bitmapA0D, bitmap22, PorterDuff.Mode.DST_OUT);
            C2D2 c2d2A072 = c2d2A04.A07();
            CutoutStyleGenerationManager cutoutStyleGenerationManager2 = magicModBackdropFragmentViewModel2.A0F;
            cutoutStyleGenerationManager2.A01(c2d2A072, (N22) C273418w.A0D(magicModBackdropFragmentViewModel2.A0E), bsp2, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2));
            if (C18N.A1X(A00(magicModBackdropFragmentViewModel2), 36324170511308134L)) {
                cutoutStyleGenerationManager2.A02((N22) C273418w.A0D(magicModBackdropFragmentViewModel2.A0E), bsp2, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel2));
            }
            if (magicModBackdropFragmentViewModel2.A0P) {
                c28990Dkg.L$0 = magicModBackdropFragmentViewModel2;
                c28990Dkg.L$1 = enumC25901CIz2;
                c28990Dkg.L$2 = enumC25921CJt2;
                c28990Dkg.L$3 = c2d2A04;
                c28990Dkg.Z$0 = z4;
                c28990Dkg.Z$1 = z5;
                c28990Dkg.Z$2 = z6;
                c28990Dkg.label = 3;
                objA00 = BitmapExtKt.A02(bitmap22, c28990Dkg, 5);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                Bitmap bitmap32 = (Bitmap) objA00;
                int i52 = BitmapExtKt.A00;
                C24750yX.A0G(bitmap32, 0);
                NativeBlurFilter.iterativeBoxBlur(bitmap32, 2, 5);
                BSY.A00(magicModBackdropFragmentViewModel2);
                abstractC63382trA00 = AbstractC43031uk.A05(false);
                magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1 = new MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$2(bitmap32, c2d2A04, enumC25921CJt2, enumC25901CIz2, magicModBackdropFragmentViewModel2, null, z4, z5, z6);
                c28990Dkg.L$0 = null;
                c28990Dkg.L$1 = null;
                c28990Dkg.L$2 = null;
                c28990Dkg.L$3 = null;
                i = 4;
                c28990Dkg.label = i;
                if (AbstractC42681u7.A00(c28990Dkg, abstractC63382trA00, magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1) == c0ay) {
                }
            } else {
                abstractC63382trA00 = AbstractC43031uk.A00();
                magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1 = new MagicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1(c2d2A04, enumC25921CJt2, enumC25901CIz2, magicModBackdropFragmentViewModel2, null, z4, z5, z6);
                c28990Dkg.L$0 = null;
                c28990Dkg.L$1 = null;
                c28990Dkg.L$2 = null;
                c28990Dkg.L$3 = null;
                i = 2;
                c28990Dkg.label = i;
                if (AbstractC42681u7.A00(c28990Dkg, abstractC63382trA00, magicModBackdropFragmentViewModel$loadSegmentsFromMaskBitmap$2$1) == c0ay) {
                }
            }
        }
        return C0Es.A00;
    }

    public static final void A03(MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel) {
        C273418w.A0C(((C26934Clx) C273418w.A0D(magicModBackdropFragmentViewModel.A08)).A00).markerStart(457256751);
        magicModBackdropFragmentViewModel.A07(new C29674DwT(magicModBackdropFragmentViewModel, 40));
    }

    public static final void A04(MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel, String str, boolean z) {
        Object value;
        C0WC c0wc = magicModBackdropFragmentViewModel.A0L;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C22379Akf.A01(null, null, null, null, (C22379Akf) value, null, null, null, str, 255, true, z)));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(Context context, Integer num, String str) {
        Object value;
        C22379Akf c22379Akf;
        Integer num2;
        boolean z;
        C0WC c0wc = this.A0L;
        Integer num3 = ((C22379Akf) c0wc.getValue()).A06;
        do {
            value = c0wc.getValue();
            c22379Akf = (C22379Akf) value;
            num2 = C0RG.A0C;
            if (!this.A0J.isEmpty()) {
                z = this.A0N ? false : true;
            }
        } while (!c0wc.AH4(value, C22379Akf.A01(null, null, new BTL(num, str, z), null, c22379Akf, null, num2, num3, null, 1980, false, false)));
        BQ2 bq2A00 = C27784D4a.A00(this.A0B);
        BTR btr = bq2A00 != null ? bq2A00.A01 : null;
        Object value2 = ((C27364CtT) C273418w.A0D(this.A07)).A09.getValue();
        if (btr == null || value2 == null) {
            return;
        }
        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29051DmD(context, value2, btr, this, str, null, 3), ViewModelKt.getViewModelScope(this), 2);
    }

    public final void A06(BTP btp) {
        C27790D4i c27790D4i = (C27790D4i) C273418w.A0D(this.A0C);
        C0VW.A00(null, EnumC25943CKp.A02, (C0VW) c27790D4i.A04);
        AbstractC22352AkD.A1W(c27790D4i.A00, null, btp);
        C27790D4i c27790D4i2 = (C27790D4i) C273418w.A0D(this.A0C);
        C0WC c0wc = this.A0L;
        Object obj = ((C22379Akf) c0wc.getValue()).A04.A02;
        Set set = ((C22379Akf) c0wc.getValue()).A05.A03;
        BTS bts = ((C22379Akf) c0wc.getValue()).A05.A00;
        C24750yX.A0G(set, 1);
        c27790D4i2.A01.D60(obj);
        AbstractC22352AkD.A1W(c27790D4i2.A03, null, set);
        c27790D4i2.A02.D60(bts);
    }

    public final void A07(Function0 function0) {
        Object value;
        C22379Akf c22379Akf;
        boolean z;
        Set set;
        BTS bts;
        EnumC25901CIz enumC25901CIz;
        EnumC25921CJt enumC25921CJt;
        boolean z2;
        boolean z3;
        boolean z4;
        C2D2 c2d2;
        Object value2;
        C22379Akf c22379Akf2;
        C0WC c0wc = this.A0L;
        do {
            value = c0wc.getValue();
            c22379Akf = (C22379Akf) value;
            BSY bsy = c22379Akf.A05;
            z = bsy.A06;
            set = bsy.A03;
            bts = bsy.A00;
            enumC25901CIz = bsy.A02;
            enumC25921CJt = bsy.A01;
            z2 = bsy.A05;
            z3 = bsy.A04;
            z4 = bsy.A08;
            C24750yX.A0G(set, 2);
        } while (!c0wc.AH4(value, C22379Akf.A01(null, null, null, null, c22379Akf, new BSY(bts, enumC25921CJt, enumC25901CIz, set, z, true, z2, z3, z4), null, null, null, 2031, false, false)));
        BTS bts2 = ((C22379Akf) c0wc.getValue()).A05.A00;
        if (bts2 == null || (c2d2 = (C2D2) bts2.A00) == null) {
            return;
        }
        BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(this.A03);
        Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        C24750yX.A0G(bitmapA0C, 0);
        C2D2 c2d2A03 = BitmapUtil.A02(bitmapUtil).A03(bitmapA0C.getWidth(), bitmapA0C.getHeight());
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        canvasA0D.drawRect(0.0f, 0.0f, canvasA0D.getWidth(), canvasA0D.getHeight(), paint);
        Paint paint2 = new Paint();
        paint2.setXfermode(new PorterDuffXfermode(mode));
        canvasA0D.drawBitmap(bitmapA0C, 0.0f, 0.0f, paint2);
        String strA0s = AbstractC93744aC.A0s(c2d2A03.A09());
        Uri uriA00 = C41869Jqp.A00(Bitmap.CompressFormat.JPEG, AbstractC22357AkI.A0C(c2d2), (N22) C273418w.A0D(this.A0E));
        if (uriA00 != null) {
            if (this.A0O) {
                AbstractC42681u7.A02(null, null, C22378Ake.A0I(function0, this, null, 26), ViewModelKt.getViewModelScope(this), 3);
                return;
            }
            AbstractC22352AkD.A1W(((C27364CtT) C273418w.A0D(this.A07)).A06, null, new BTR(strA0s, uriA00, 11));
            do {
                value2 = c0wc.getValue();
                c22379Akf2 = (C22379Akf) value2;
            } while (!c0wc.AH4(value2, C22379Akf.A01(null, null, null, C23958BSv.A00(new BTR(AbstractC93744aC.A0s(uriA00), uriA00, 11), c22379Akf2.A04, null, null, 126, false), c22379Akf2, null, C0RG.A01, null, null, 2014, false, false)));
            ((MagicModUploadImageService) C273418w.A0D(this.A0D)).A03(this.A01, new BTR(strA0s, AbstractC22357AkI.A0C(c2d2A03)));
        }
    }
}
