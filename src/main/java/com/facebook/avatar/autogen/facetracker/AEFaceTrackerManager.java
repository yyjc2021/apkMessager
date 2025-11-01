package com.facebook.avatar.autogen.facetracker;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageFormat;
import android.net.Uri;
import com.facebook.jni.HybridData;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;
import p000X.AbstractC42831uN;
import p000X.AbstractC93734aB;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C49176Nib;
import p000X.C4D0;
import p000X.C52720PsD;
import p000X.EnumC46597MHf;
import p000X.InterfaceC55626Rlo;
import p000X.MaZ;
import p000X.Q7U;

/* loaded from: classes9.dex */
public final class AEFaceTrackerManager implements InterfaceC55626Rlo {
    public static final MaZ Companion = new MaZ();
    public static C49176Nib delegate;
    public static AEFaceTrackerManager faceTrackerManager;
    public Context context;
    public C4D0 coroutineScope;
    public FaceTrackerModelsProvider faceTrackerModelsProvider;
    public boolean isFrameProcessorReady;
    public HybridData mHybridData;
    public Map paths;

    public static final /* synthetic */ void access$createFaceTracker(AEFaceTrackerManager aEFaceTrackerManager) {
        try {
            C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
            C20050pB.loadLibrary("torch-code-gen", 16);
            C20050pB.loadLibrary("autogen_frameprocessor");
            Map map = aEFaceTrackerManager.paths;
            if (map != null) {
                aEFaceTrackerManager.mHybridData = aEFaceTrackerManager.initHybrid(map);
                aEFaceTrackerManager.isFrameProcessorReady = true;
            }
        } catch (UnsatisfiedLinkError e) {
            C18960nH.A0H("AEFaceTrackerManager", "Failed to load autogen_frameprocessor", e);
            C49176Nib c49176Nib = delegate;
            if (c49176Nib != null) {
                Integer num = C0RG.A0C;
                C24750yX.A0G(num, 0);
                c49176Nib.A03.A03(num);
            }
            faceTrackerManager = null;
        }
    }

    private final native boolean checkImageValid(byte[] bArr, byte[] bArr2, int i, int i2);

    private final native HybridData initHybrid(Map map);

    private final native AEFaceTrackerResult processImageBuffer(byte[] bArr, int i, int i2, float f, int i3, int i4, int i5, int i6, int i7, int i8);

    public final boolean checkImage(String str) throws IOException {
        C24750yX.A0G(str, 0);
        if (this.isFrameProcessorReady) {
            Uri uriA0F = AbstractC93734aB.A0F(str);
            ContentResolver contentResolver = this.context.getContentResolver();
            C24750yX.A0C(contentResolver);
            try {
                InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uriA0F);
                if (inputStreamOpenInputStream != null) {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStreamOpenInputStream);
                    bufferedInputStream.mark(Integer.MAX_VALUE);
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(bufferedInputStream, null, options);
                    bufferedInputStream.reset();
                    options.inJustDecodeBounds = false;
                    int i = options.outHeight;
                    int i2 = options.outWidth;
                    int i3 = 1;
                    if (i > 640 || i2 > 640) {
                        int i4 = i / 2;
                        int i5 = i2 / 2;
                        while (i4 / i3 >= 640 && i5 / i3 >= 640) {
                            i3 *= 2;
                        }
                    }
                    options.inSampleSize = i3;
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(bufferedInputStream, null, options);
                    if (bitmapDecodeStream != null) {
                        bitmapDecodeStream.copyPixelsToBuffer(ByteBuffer.allocateDirect(bitmapDecodeStream.getByteCount()));
                        int width = bitmapDecodeStream.getWidth();
                        int height = bitmapDecodeStream.getHeight();
                        int i6 = width * height;
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i6);
                        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i6 / 2);
                        byteBufferAllocateDirect.rewind();
                        byteBufferAllocateDirect2.rewind();
                        byte[] bArrArray = byteBufferAllocateDirect.array();
                        C24750yX.A0C(bArrArray);
                        byte[] bArrArray2 = byteBufferAllocateDirect2.array();
                        C24750yX.A0C(bArrArray2);
                        return checkImageValid(bArrArray, bArrArray2, width, height);
                    }
                }
            } catch (Exception e) {
                C18960nH.A0H("AEFaceTrackerManager", "Error loading image for face detection", e);
                return false;
            }
        }
        return false;
    }

    public final void destroy() {
        AbstractC42831uN.A04(null, this.coroutineScope);
        faceTrackerManager = null;
        delegate = null;
    }

    @Override // p000X.InterfaceC55626Rlo
    public void onPreviewFrame(C52720PsD c52720PsD) {
        C49176Nib c49176Nib;
        if (this.isFrameProcessorReady) {
            byte[] bArr = Q7U.A00(c52720PsD).A0A;
            int i = c52720PsD.A01;
            Integer numValueOf = Integer.valueOf(i);
            if (bArr == null || numValueOf == null) {
                C49176Nib c49176Nib2 = delegate;
                if (c49176Nib2 != null) {
                    Integer num = C0RG.A0j;
                    C24750yX.A0G(num, 0);
                    c49176Nib2.A03.A03(num);
                }
                this.isFrameProcessorReady = false;
                return;
            }
            int bitsPerPixel = ImageFormat.getBitsPerPixel(i) / 8;
            int i2 = c52720PsD.A03;
            int i3 = c52720PsD.A00;
            AEFaceTrackerResult aEFaceTrackerResultProcessImageBuffer = processImageBuffer(bArr, i2, i3, 1.0f, 0, 0, i2, i3, bitsPerPixel, (360 - c52720PsD.A02) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
            if (aEFaceTrackerResultProcessImageBuffer == null || (c49176Nib = delegate) == null || c49176Nib.A08) {
                return;
            }
            EnumC46597MHf enumC46597MHf = (aEFaceTrackerResultProcessImageBuffer.isAutogenReady && aEFaceTrackerResultProcessImageBuffer.isFace && aEFaceTrackerResultProcessImageBuffer.data.length != 0) ? EnumC46597MHf.A02 : aEFaceTrackerResultProcessImageBuffer.isFace ? Math.abs(aEFaceTrackerResultProcessImageBuffer.pitch) > Math.abs(aEFaceTrackerResultProcessImageBuffer.yaw) ? EnumC46597MHf.A08 : aEFaceTrackerResultProcessImageBuffer.isEyesClosed ? EnumC46597MHf.A05 : EnumC46597MHf.A06 : EnumC46597MHf.A07;
            if (c49176Nib.A02 != enumC46597MHf) {
                c49176Nib.A06.D60(enumC46597MHf);
            }
            c49176Nib.A02 = enumC46597MHf;
        }
    }
}
