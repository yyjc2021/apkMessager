package p000X;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.facebook.common.stringformat.StringFormatUtil;
import java.io.File;
import java.nio.Buffer;

/* renamed from: X.AUz, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21653AUz implements Runnable {
    public static final String __redex_internal_original_name = "DefaultPhotoOutput$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ C199729cI A02;
    public final /* synthetic */ C9CC A03;
    public final /* synthetic */ Buffer A04;

    public RunnableC21653AUz(C199729cI c199729cI, C9CC c9cc, Buffer buffer, int i, int i2) {
        this.A03 = c9cc;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = c199729cI;
        this.A04 = buffer;
    }

    @Override // java.lang.Runnable
    public void run() {
        C209389xU c209389xU;
        Throwable thA0T;
        boolean zA00;
        C8D2 c8d2;
        C8DP c8dp;
        C9CC c9cc;
        C9CC c9cc2 = this.A03;
        InterfaceC22225Ai3 interfaceC22225Ai3 = c9cc2.A0B;
        int i = this.A01;
        int i2 = this.A00;
        Bitmap bitmapAJa = interfaceC22225Ai3.AJa(i, i2);
        if (bitmapAJa == null) {
            c209389xU = this.A02.A00;
            thA0T = AnonymousClass001.A0R(AbstractC10760Rg.A0C(i, i2, "Failed to create bitmap with dimensions: ", "x"));
            if (c209389xU == null) {
                return;
            }
        } else {
            try {
                bitmapAJa.copyPixelsFromBuffer(this.A04);
                C199729cI c199729cI = this.A02;
                File file = c199729cI.A01;
                if (file == null) {
                    C209389xU c209389xU2 = c199729cI.A00;
                    c209389xU2.A00(bitmapAJa);
                    c8d2 = c209389xU2.A01;
                    c8d2.A0R.post(new AP7(c209389xU2));
                    c8dp = c8d2.A0b;
                    c9cc = c209389xU2.A02;
                } else {
                    Bitmap bitmapAIc = interfaceC22225Ai3.AIc(bitmapAJa);
                    if (bitmapAIc != null) {
                        c209389xU = c199729cI.A00;
                        c209389xU.A00(bitmapAIc);
                        zA00 = C9CC.A00(bitmapAJa, c9cc2, file, true);
                    } else {
                        zA00 = C9CC.A00(bitmapAJa, c9cc2, file, false);
                        c209389xU = c199729cI.A00;
                        c209389xU.A00(bitmapAJa);
                    }
                    if (zA00) {
                        c8d2 = c209389xU.A01;
                        c8d2.A0R.post(new AP7(c209389xU));
                        c8dp = c8d2.A0b;
                        c9cc = c209389xU.A02;
                    } else {
                        thA0T = AnonymousClass001.A0T("Could not save file.");
                    }
                }
                c8dp.A04(c9cc);
                c8d2.A0r = false;
                return;
            } catch (Throwable th) {
                String string = th.toString();
                Integer numValueOf = Integer.valueOf(this.A04.capacity());
                Integer numValueOf2 = Integer.valueOf(bitmapAJa.getAllocationByteCount());
                Boolean boolValueOf = Boolean.valueOf(interfaceC22225Ai3.APG(new C174378Ce(i, i2)));
                Integer numValueOf3 = Integer.valueOf(c9cc2.A03);
                Integer numValueOf4 = Integer.valueOf(c9cc2.A00);
                Integer numValueOf5 = Integer.valueOf(i);
                Integer numValueOf6 = Integer.valueOf(i2);
                RectF rectF = c9cc2.A04;
                String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("Could not save photo, copyPixelsFromBuffer Failed: %s, ib.capacity: %d, bitmap-bytecount:%d, doesFitInMemory:%b, mWidth:%d, mHeight:%d, croppedWidth:%d, croppedHeight:%d, mCropRect:(l:%f,t:%f,r:%f,b:%f)", string, numValueOf, numValueOf2, boolValueOf, numValueOf3, numValueOf4, numValueOf5, numValueOf6, Float.valueOf(rectF.left), Float.valueOf(rectF.top), Float.valueOf(rectF.right), Float.valueOf(rectF.bottom));
                C18960nH.A0J("PhotoOutput", strLocaleSafe, th);
                c209389xU = this.A02.A00;
                thA0T = AnonymousClass001.A0T(strLocaleSafe);
                if (c209389xU == null) {
                    return;
                }
            }
        }
        c209389xU.A01(thA0T);
    }
}
