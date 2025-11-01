package p000X;

import android.media.Image;
import android.media.ImageReader;
import android.media.ImageWriter;
import android.os.Handler;

/* renamed from: X.Qob, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54093Qob {
    public int A00;
    public int A01;
    public long A02;
    public ImageWriter A03;
    public Handler A04;
    public InterfaceC56103Rvt A05;
    public QKK A06;
    public C53777Qau A07;
    public C53909QiR A08;
    public boolean A09;
    public volatile ImageReader A0A;
    public volatile EnumC52162Pdq A0B;
    public volatile Boolean A0C;
    public volatile boolean A0D;
    public volatile boolean A0E;
    public volatile boolean A0F;

    public static final /* synthetic */ void A08(C54093Qob c54093Qob) {
        ImageReader imageReader = c54093Qob.A0A;
        if (imageReader != null) {
            imageReader.close();
        }
        c54093Qob.A0A = null;
        c54093Qob.A0C = null;
        c54093Qob.A0F = false;
        c54093Qob.A0E = false;
        c54093Qob.A0B = null;
    }

    public static final /* synthetic */ void A09(C54093Qob c54093Qob) {
        ImageWriter imageWriter = c54093Qob.A03;
        if (imageWriter != null) {
            imageWriter.close();
        }
        c54093Qob.A03 = null;
    }

    public static final /* synthetic */ void A0D(C54093Qob c54093Qob, QNC qnc) {
        boolean zA04;
        ImageWriter imageWriter;
        try {
            ImageReader imageReader = c54093Qob.A0A;
            if (imageReader == null) {
                c54093Qob.A06.A05++;
                return;
            }
            c54093Qob.A06.A00++;
            Image imageAcquireLatestImage = imageReader.acquireLatestImage();
            if (imageAcquireLatestImage == null) {
                c54093Qob.A06.A04++;
                return;
            }
            if (!c54093Qob.A0F) {
                c54093Qob.A0F = true;
                c54093Qob.A0B = C53909QiR.A01(imageAcquireLatestImage.getTimestamp(), C18O.A1Y(c54093Qob.A0C, true));
                qnc.A00(Long.valueOf(imageAcquireLatestImage.getTimestamp()));
            }
            try {
                try {
                    C53909QiR c53909QiR = c54093Qob.A08;
                    long timestamp = imageAcquireLatestImage.getTimestamp();
                    C53777Qau c53777Qau = c54093Qob.A07;
                    long jA03 = c53909QiR.A03(c54093Qob.A0B, c54093Qob.A0C, c53777Qau != null ? Integer.valueOf(c53777Qau.A0A) : null, timestamp);
                    C53777Qau c53777Qau2 = c54093Qob.A07;
                    zA04 = c53777Qau2 != null ? c53777Qau2.A04(jA03, imageAcquireLatestImage.getTimestamp()) : false;
                    imageWriter = c54093Qob.A03;
                } catch (RuntimeException unused) {
                    c54093Qob.A06.A02++;
                }
                if (!c54093Qob.A0D || !zA04 || imageWriter == null) {
                    c54093Qob.A06.A03++;
                    return;
                }
                imageWriter.queueInputImage(imageAcquireLatestImage);
                if (c54093Qob.A0E) {
                    return;
                }
                c54093Qob.A0E = true;
                System.nanoTime();
                ((InterfaceC56158Rwx) qnc.A00.A01.AfK(InterfaceC56158Rwx.A00)).C3f(19, "recording_start_video_first_frame_queued_to_image_writer");
            } finally {
                imageAcquireLatestImage.close();
            }
        } catch (RuntimeException unused2) {
            c54093Qob.A06.A01++;
        }
    }

    public static final /* synthetic */ void A0E(C54093Qob c54093Qob, QNC qnc) {
        boolean zA04;
        ImageWriter imageWriter;
        ImageReader imageReader = c54093Qob.A0A;
        if (imageReader == null) {
            c54093Qob.A06.A05++;
            return;
        }
        while (true) {
            try {
                c54093Qob.A06.A00++;
                Image imageAcquireNextImage = imageReader.acquireNextImage();
                if (imageAcquireNextImage == null) {
                    c54093Qob.A06.A04++;
                    return;
                }
                if (!c54093Qob.A0F) {
                    c54093Qob.A0F = true;
                    c54093Qob.A0B = C53909QiR.A01(imageAcquireNextImage.getTimestamp(), C18O.A1Y(c54093Qob.A0C, true));
                    qnc.A00(Long.valueOf(imageAcquireNextImage.getTimestamp()));
                }
                try {
                    try {
                        C53909QiR c53909QiR = c54093Qob.A08;
                        long timestamp = imageAcquireNextImage.getTimestamp();
                        C53777Qau c53777Qau = c54093Qob.A07;
                        long jA03 = c53909QiR.A03(c54093Qob.A0B, c54093Qob.A0C, c53777Qau != null ? Integer.valueOf(c53777Qau.A0A) : null, timestamp);
                        C53777Qau c53777Qau2 = c54093Qob.A07;
                        zA04 = c53777Qau2 != null ? c53777Qau2.A04(jA03, imageAcquireNextImage.getTimestamp()) : false;
                        imageWriter = c54093Qob.A03;
                    } catch (RuntimeException unused) {
                    }
                    if (c54093Qob.A0D && zA04 && imageWriter != null) {
                        imageWriter.queueInputImage(imageAcquireNextImage);
                        try {
                            if (!c54093Qob.A0E) {
                                c54093Qob.A0E = true;
                                System.nanoTime();
                                ((InterfaceC56158Rwx) qnc.A00.A01.AfK(InterfaceC56158Rwx.A00)).C3f(19, "recording_start_video_first_frame_queued_to_image_writer");
                            }
                        } catch (RuntimeException unused2) {
                            imageAcquireNextImage = null;
                            c54093Qob.A06.A02++;
                            if (imageAcquireNextImage != null) {
                                imageAcquireNextImage.close();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else {
                        c54093Qob.A06.A03++;
                        imageAcquireNextImage.close();
                    }
                } finally {
                }
            } catch (RuntimeException unused3) {
                c54093Qob.A06.A01++;
                return;
            }
        }
    }
}
