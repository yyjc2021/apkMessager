package p000X;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Uri;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.video.plugins.SeekBarPreviewThumbnailView;
import java.util.concurrent.ExecutorService;

/* renamed from: X.Jtq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42015Jtq {
    public int A00;
    public int A01;
    public int A02;
    public SparseArray A03;
    public FbUserSession A04;
    public C2D2 A05;
    public C2D2 A06;
    public C2D2 A07;
    public C4KU A08;
    public C273418w A09;
    public C5LB A0A;
    public K4V A0B;
    public SeekBarPreviewThumbnailView A0C;
    public I7B A0D;
    public String A0E;
    public ExecutorService A0F;
    public boolean A0G;
    public boolean A0H;
    public volatile boolean A0I;

    public static final int A00(C42015Jtq c42015Jtq, int i) {
        C02M.A05("ScrubberPreviewThumbnailController.getImageIndexFromPlaybackTime", -385576752);
        try {
            I7B i7b = c42015Jtq.A0D;
            if (i7b == null) {
                C02M.A00(2078402797);
                return -1;
            }
            int iA01 = A01(i7b, i);
            C02M.A00(9050915);
            return iA01;
        } catch (Throwable th) {
            C02M.A00(-1299210820);
            throw th;
        }
    }

    public static final int A01(I7B i7b, int i) {
        C02M.A05("ScrubberPreviewThumbnailController.getImageIndexFromPlaybackTime", -854257666);
        try {
            if (AbstractC93764aE.A0R(i7b, 248549825).isEmpty() || i7b.getIntValue(887924417) == 0 || i7b.getIntValue(-858095076) == 0) {
                C02M.A00(-1763397174);
                return -1;
            }
            int iA04 = (int) (i / AbstractC22355AkG.A04(i7b.getIntValue(-858095076)));
            C02M.A00(-724732154);
            return iA04;
        } catch (Throwable th) {
            C02M.A00(697614657);
            throw th;
        }
    }

    public static final C2D2 A02(Bitmap bitmap, C42015Jtq c42015Jtq, int i) {
        int i2;
        C02M.A05("ScrubberPreviewThumbnailController.getValidThumbnail", 213478445);
        try {
            I7B i7b = c42015Jtq.A0D;
            C2D2 c2d2A05 = null;
            if (i7b == null) {
                i2 = 1682919875;
            } else {
                int intValue = i % i7b.getIntValue(887924417);
                double doubleValue = i7b.getDoubleValue(-147481638);
                double doubleValue2 = i7b.getDoubleValue(2087420083);
                double intValue2 = i7b.getIntValue(465337034) * doubleValue2;
                if (intValue2 > bitmap.getWidth()) {
                    double width = intValue2 / bitmap.getWidth();
                    doubleValue2 /= width;
                    doubleValue /= width;
                }
                double d = ((intValue % r11) * doubleValue2) + 1.0d;
                double d2 = ((intValue / r11) * doubleValue) + 1.0d;
                int i3 = ((int) doubleValue2) - 2;
                int i4 = ((int) doubleValue) - 2;
                if (i3 + d > bitmap.getWidth() || i4 + d2 > bitmap.getHeight()) {
                    i2 = 219150674;
                } else {
                    if (!bitmap.isRecycled()) {
                        try {
                            c2d2A05 = c42015Jtq.A08.A05(bitmap, (int) d, (int) d2, i3, i4);
                        } catch (RuntimeException unused) {
                        }
                        C02M.A00(1063534712);
                        return c2d2A05;
                    }
                    i2 = 574042588;
                }
            }
            C02M.A00(i2);
            return null;
        } catch (Throwable th) {
            C02M.A00(-1327432975);
            throw th;
        }
    }

    public static final void A03(FbUserSession fbUserSession, C2D2 c2d2, C42015Jtq c42015Jtq, int i, int i2, int i3, boolean z) {
        C02M.A05("ScrubberPreviewThumbnailController.updateCurrentShowingBitmapRefInBackgroundThread", 1982225842);
        try {
            c42015Jtq.A0F.execute(new RunnableC43148KZs(fbUserSession, c2d2, c42015Jtq, i, i2, i3, z));
            C02M.A00(-601575954);
        } catch (Throwable th) {
            C02M.A00(-247851042);
            throw th;
        }
    }

    public static final void A04(C42015Jtq c42015Jtq) {
        C02M.A05("ScrubberPreviewThumbnailController.cleanupCurrentBitmap", -1862875761);
        try {
            SeekBarPreviewThumbnailView seekBarPreviewThumbnailView = c42015Jtq.A0C;
            if (seekBarPreviewThumbnailView != null) {
                seekBarPreviewThumbnailView.A00.setImageBitmap(null);
            }
            if (!C24750yX.areEqual(c42015Jtq.A05, c42015Jtq.A07)) {
                C2D2.A04(c42015Jtq.A05);
            }
            c42015Jtq.A05 = null;
            C02M.A00(1309720696);
        } catch (Throwable th) {
            C02M.A00(436442954);
            throw th;
        }
    }

    public static final void A05(C42015Jtq c42015Jtq) {
        int i;
        C2D2 c2d2;
        Bitmap bitmap;
        C02M.A05("ScrubberPreviewThumbnailController.setDefaultBitmap", -1603631626);
        try {
            C2D2 c2d22 = c42015Jtq.A07;
            if (c2d22 == null || !c2d22.A0A() || (c2d2 = c42015Jtq.A07) == null || (bitmap = (Bitmap) c2d2.A09()) == null || bitmap.isRecycled()) {
                C4KU c4ku = c42015Jtq.A08;
                I7B i7b = c42015Jtq.A0D;
                if (i7b == null) {
                    throw AnonymousClass001.A0O();
                }
                int doubleValue = (int) i7b.getDoubleValue(2087420083);
                I7B i7b2 = c42015Jtq.A0D;
                if (i7b2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C2D2 c2d2A04 = c4ku.A04(Bitmap.Config.RGB_565, doubleValue, (int) i7b2.getDoubleValue(-147481638));
                c42015Jtq.A07 = c2d2A04;
                Paint paintA0U = AbstractC36435HSq.A0U();
                paintA0U.setColor(-16777216);
                paintA0U.setAlpha(100);
                AbstractC22360AkL.A0D(c2d2A04).drawPaint(paintA0U);
                i = 1374845884;
            } else {
                i = 1936596068;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1905788103);
            throw th;
        }
    }

    public static final void A06(C42015Jtq c42015Jtq, String str, int i) {
        C02M.A05("ScrubberPreviewThumbnailController.fetchThumbnailImage", 423781613);
        try {
            C5LB c5lb = c42015Jtq.A0A;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("thumbnail_sprite_uri_fetch_sprite_download_");
            AbstractC36440HSv.A1D(sbA0k, i);
            String strA0e = AnonymousClass001.A0e(c42015Jtq.A0E, sbA0k);
            K4V k4v = c42015Jtq.A0B;
            C24750yX.A0G(str, 1);
            C2DT c2dt = (C2DT) C273418w.A0D(k4v.A00);
            Uri uri = C0CP.A00;
            C2F8 c2f8A01 = C2F8.A01(Uri.parse(str));
            C2CA c2ca = new C2CA();
            c2ca.A00(Bitmap.Config.ARGB_8888);
            c2f8A01.A04 = new C2C8(c2ca);
            c5lb.A03(new C37814Hxw(i, 1, c42015Jtq), C39337InK.A00(c2dt.A09(c2f8A01.A04(), K4V.A02)), strA0e);
            C02M.A00(-1205179423);
        } catch (Throwable th) {
            C02M.A00(-1069823536);
            throw th;
        }
    }

    public final void A07() {
        C02M.A05("ScrubberPreviewThumbnailController.hideThumbnail", -1333361094);
        try {
            SeekBarPreviewThumbnailView seekBarPreviewThumbnailView = this.A0C;
            if (seekBarPreviewThumbnailView != null) {
                seekBarPreviewThumbnailView.A01.setVisibility(8);
            }
            A04(this);
            this.A0G = false;
            C02M.A00(-1588886231);
        } catch (Throwable th) {
            C02M.A00(1665151765);
            throw th;
        }
    }
}
