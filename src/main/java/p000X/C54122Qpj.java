package p000X;

import android.media.Image;
import android.media.ImageReader;
import android.os.ConditionVariable;
import android.os.Handler;
import java.nio.ByteBuffer;

/* renamed from: X.Qpj */
/* loaded from: classes10.dex */
public final class C54122Qpj implements ImageReader.OnImageAvailableListener {
    public int A00;
    public int A01;
    public int A02;
    public ImageReader A03;
    public ConditionVariable A04;
    public Handler A05;
    public C207259sZ A06;
    public QHG A07;
    public C174768Du A08;
    public C53777Qau A09;
    public Runnable A0A;
    public Runnable A0B;
    public Runnable A0C;
    public boolean A0D;
    public boolean A0E;
    public C207259sZ[] A0F;
    public volatile boolean A0G;
    public volatile boolean A0H;

    public static void A00(C54122Qpj c54122Qpj) {
        if (c54122Qpj.A03 != null || c54122Qpj.A02 <= 0 || c54122Qpj.A01 <= 0) {
            return;
        }
        C0T6.A01("AddImageReader", -649315303);
        ImageReader imageReaderNewInstance = ImageReader.newInstance(c54122Qpj.A02, c54122Qpj.A01, 1, 1);
        c54122Qpj.A03 = imageReaderNewInstance;
        imageReaderNewInstance.setOnImageAvailableListener(c54122Qpj, null);
        C53777Qau c53777Qau = new C53777Qau(c54122Qpj.A03.getSurface(), true);
        c54122Qpj.A09 = c53777Qau;
        c53777Qau.A0E = true;
        QHG qhg = c54122Qpj.A07;
        C53777Qau c53777Qau2 = c54122Qpj.A09;
        C24750yX.A0G(c53777Qau2, 0);
        qhg.A00 = c53777Qau2;
        C53777Qau c53777Qau3 = qhg.A00;
        qhg.A00 = null;
        if (c53777Qau3 != null) {
            R66 r66 = qhg.A01;
            R6A r6a = r66.A06;
            r6a.A01(r6a.A02, new R6H(r66.A03, c53777Qau3));
        }
        C0T6.A00(1573309466);
    }

    public static void A01(C54122Qpj c54122Qpj) {
        C0T6.A01("RemoveImageReader", 1505685985);
        C53777Qau c53777Qau = c54122Qpj.A09;
        if (c53777Qau != null) {
            QHG qhg = c54122Qpj.A07;
            qhg.A00 = c53777Qau;
            R66 r66 = qhg.A01;
            C53777Qau c53777Qau2 = qhg.A00;
            qhg.A00 = null;
            if (c53777Qau2 != null) {
                r66.A06.A03(c53777Qau2);
            }
            c54122Qpj.A09 = null;
        }
        ImageReader imageReader = c54122Qpj.A03;
        if (imageReader != null) {
            imageReader.close();
            c54122Qpj.A03 = null;
        }
        C0T6.A00(445636234);
    }

    @Override // android.media.ImageReader.OnImageAvailableListener
    public void onImageAvailable(ImageReader imageReader) {
        Image imageAcquireNextImage;
        C21139A9v c21139A9vA00;
        int i;
        if (this.A0G) {
            if (this.A09 != null && this.A0H) {
                this.A09.A0D = false;
            }
            C0T6.A01("OnImageAvailable", 969544692);
            try {
                imageAcquireNextImage = imageReader.acquireNextImage();
                if (imageAcquireNextImage == null) {
                    C207259sZ c207259sZ = this.A06;
                    c207259sZ.A02 = null;
                    c207259sZ.A00 = 0;
                    c207259sZ.A01 = 0;
                    i = -1243039377;
                } else {
                    try {
                        c21139A9vA00 = this.A08.A00();
                        try {
                            QXQ qxq = (QXQ) c21139A9vA00.get();
                            Image.Plane[] planes = imageAcquireNextImage.getPlanes();
                            if (planes == null || planes.length == 0) {
                                C207259sZ c207259sZ2 = this.A06;
                                c207259sZ2.A02 = null;
                                c207259sZ2.A00 = 0;
                                c207259sZ2.A01 = 0;
                                c21139A9vA00.release();
                                imageAcquireNextImage.close();
                                i = -1605340081;
                            } else {
                                Image.Plane plane = planes[0];
                                if (plane == null) {
                                    C207259sZ c207259sZ3 = this.A06;
                                    c207259sZ3.A02 = null;
                                    c207259sZ3.A00 = 0;
                                    c207259sZ3.A01 = 0;
                                    c21139A9vA00.release();
                                    imageAcquireNextImage.close();
                                    i = 1301566386;
                                } else {
                                    C207259sZ c207259sZ4 = this.A06;
                                    ByteBuffer buffer = plane.getBuffer();
                                    int pixelStride = plane.getPixelStride();
                                    int rowStride = plane.getRowStride();
                                    c207259sZ4.A02 = buffer;
                                    c207259sZ4.A00 = pixelStride;
                                    c207259sZ4.A01 = rowStride;
                                    C207259sZ[] c207259sZArr = this.A0F;
                                    c207259sZArr[0] = c207259sZ4;
                                    long timestamp = imageAcquireNextImage.getTimestamp();
                                    int width = imageAcquireNextImage.getWidth();
                                    int height = imageAcquireNextImage.getHeight();
                                    int i2 = this.A00;
                                    QXQ.A00(qxq);
                                    qxq.A0C = c207259sZArr;
                                    qxq.A03 = 1;
                                    qxq.A07 = timestamp;
                                    qxq.A09 = false;
                                    qxq.A04 = width;
                                    qxq.A02 = height;
                                    qxq.A01 = i2;
                                    if (this.A0G) {
                                        P30 p30 = this.A07.A01.A02.A00;
                                        AHN ahn = p30.A0M;
                                        ahn.A00 = c21139A9vA00;
                                        p30.A0J.CjN(ahn, null);
                                        ConditionVariable conditionVariable = p30.A0I;
                                        if (conditionVariable != null) {
                                            conditionVariable.open();
                                        }
                                    }
                                    c207259sZ4.A02 = null;
                                    c207259sZ4.A00 = 0;
                                    c207259sZ4.A01 = 0;
                                    c21139A9vA00.release();
                                    imageAcquireNextImage.close();
                                    i = 332150018;
                                }
                            }
                        } catch (Throwable unused) {
                            C207259sZ c207259sZ5 = this.A06;
                            c207259sZ5.A02 = null;
                            c207259sZ5.A00 = 0;
                            c207259sZ5.A01 = 0;
                            if (c21139A9vA00 != null) {
                                c21139A9vA00.release();
                            }
                            if (imageAcquireNextImage != null) {
                                imageAcquireNextImage.close();
                            }
                            i = -97136543;
                            C0T6.A00(i);
                        }
                    } catch (Throwable unused2) {
                        c21139A9vA00 = null;
                    }
                }
            } catch (Throwable unused3) {
                imageAcquireNextImage = null;
                c21139A9vA00 = null;
            }
            C0T6.A00(i);
        }
    }
}
