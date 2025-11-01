package com.facebook.avatar.autogen.presenter;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.facebook.avatar.autogen.flow.AESelfieCaptureConfig;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC11090Sv;
import p000X.AbstractC22353AkE;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C49176Nib;
import p000X.InterfaceC09350Kg;
import p000X.N3K;

@DebugMetadata(m488c = "com.facebook.avatar.autogen.presenter.AECapturePresenter$saveImage$1", m489f = "AECapturePresenter.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class AECapturePresenter$saveImage$1 extends C0NU implements Function2 {
    public final /* synthetic */ Rect $cropRect;
    public final /* synthetic */ byte[] $data;
    public final /* synthetic */ int $frameHeight;
    public final /* synthetic */ int $frameWidth;
    public final /* synthetic */ int $rotation;
    public int label;
    public final /* synthetic */ C49176Nib this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AECapturePresenter$saveImage$1(Rect rect, C49176Nib c49176Nib, InterfaceC09350Kg interfaceC09350Kg, byte[] bArr, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.this$0 = c49176Nib;
        this.$data = bArr;
        this.$frameWidth = i;
        this.$frameHeight = i2;
        this.$cropRect = rect;
        this.$rotation = i3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new AECapturePresenter$saveImage$1(this.$cropRect, this.this$0, interfaceC09350Kg, this.$data, this.$frameWidth, this.$frameHeight, this.$rotation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AECapturePresenter$saveImage$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws IOException {
        N3K n3k;
        Integer num;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        AESelfieCaptureConfig aESelfieCaptureConfig = this.this$0.A01;
        if (aESelfieCaptureConfig != null) {
            String str = aESelfieCaptureConfig.A05;
            YuvImage yuvImage = new YuvImage(this.$data, 17, this.$frameWidth, this.$frameHeight, null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            float fMin = 400.0f / Math.min(this.$frameWidth, this.$frameHeight);
            try {
                yuvImage.compressToJpeg(this.$cropRect, 100, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                Matrix matrix = new Matrix();
                if (C18O.A1Y(this.this$0.A01.A04, true)) {
                    matrix.preScale(1.0f, -1.0f);
                }
                matrix.postRotate(this.$rotation);
                matrix.postScale(fMin, fMin);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                int iWidth = this.$cropRect.width();
                int iHeight = this.$cropRect.height();
                AbstractC11090Sv.A00(bitmapDecodeByteArray);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, iWidth, iHeight, matrix, true);
                C24750yX.A0C(bitmapCreateBitmap);
                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(AnonymousClass001.A0G(str));
                C49176Nib c49176Nib = this.this$0;
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStreamA0b);
                    c49176Nib.A03.A01();
                    fileOutputStreamA0b.close();
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0H("AECapturePresenter", "Failed to save image to file", e);
                n3k = this.this$0.A03;
                num = C0RG.A00;
                n3k.A03(num);
                return C0Es.A00;
            } catch (IllegalArgumentException e2) {
                C18960nH.A0H("AECapturePresenter", "Failed to create image from frame", e2);
                n3k = this.this$0.A03;
                num = C0RG.A01;
                n3k.A03(num);
                return C0Es.A00;
            }
        }
        return C0Es.A00;
    }
}
