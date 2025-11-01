package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class KWV implements Runnable {
    public static final String __redex_internal_original_name = "VideoStripController$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K4R A01;
    public final /* synthetic */ ImmutableList A02;

    public KWV(FbUserSession fbUserSession, K4R k4r, ImmutableList immutableList) {
        this.A01 = k4r;
        this.A02 = immutableList;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d6, code lost:
    
        r7.A0E.execute(new p000X.RunnableC42924KRc(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e0, code lost:
    
        r6.A03.A03();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e6, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e7, code lost:
    
        p000X.C18960nH.A0H(p000X.K4R.__redex_internal_original_name, "Exception when releasing video trim frame retriever ", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ee, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String str;
        K4R k4r = this.A01;
        C40693JOk c40693JOk = k4r.A09;
        C8D8 c8d8 = new C8D8(false);
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(c40693JOk.A00, 2);
        arrayListA0v.add(c8d8);
        J5N j5nA1T = k4r.A07.A1T(k4r.A05, k4r.A0A, C18N.A0d(arrayListA0v));
        try {
            C4GG it = this.A02.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                K4M k4m = (K4M) it.next();
                if (!Thread.currentThread().isInterrupted()) {
                    C4KU c4ku = k4r.A06;
                    long j = k4m.A00;
                    float f = k4r.A00;
                    int i = k4r.A03;
                    int i2 = k4r.A02;
                    String str2 = k4m.A05;
                    File fileA0G = AnonymousClass001.A0G(str2);
                    if (!fileA0G.exists()) {
                        int i3 = (int) j;
                        int i4 = 0;
                        while (true) {
                            try {
                                try {
                                    C2D2 c2d2A02 = j5nA1T.A03.A02(f, i3);
                                    if (c2d2A02 != null) {
                                        c2d2A02.A09();
                                        c2d2A02.A09();
                                        Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A02);
                                        float width = i / bitmapA0D.getWidth();
                                        Matrix matrixA0T = AbstractC36435HSq.A0T();
                                        matrixA0T.setScale(width, width);
                                        C2D2 c2d2A04 = c4ku.A04(Bitmap.Config.RGB_565, i, i2);
                                        Bitmap bitmapA0D2 = AbstractC22353AkE.A0D(c2d2A04);
                                        AbstractC36435HSq.A0S(bitmapA0D2).drawBitmap(bitmapA0D, matrixA0T, null);
                                        File fileA0G2 = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(str2, ".tmp"));
                                        FileOutputStream fileOutputStream = new FileOutputStream(fileA0G2);
                                        bitmapA0D2.compress(Bitmap.CompressFormat.JPEG, 50, fileOutputStream);
                                        fileOutputStream.close();
                                        fileA0G2.renameTo(fileA0G);
                                        c2d2A02.close();
                                        c2d2A04.close();
                                        break;
                                    }
                                    i4++;
                                    if (i4 < 2) {
                                    }
                                } catch (FileNotFoundException e) {
                                    e = e;
                                    str = "No video file found at given location";
                                    C18960nH.A0H(K4R.__redex_internal_original_name, str, e);
                                    k4m.A03 = k4m.A04;
                                    k4r.A0E.execute(new RunnableC42924KRc(k4r));
                                } catch (IOException e2) {
                                    e = e2;
                                    str = "Ran into a problem extracting thumbnail";
                                    C18960nH.A0H(K4R.__redex_internal_original_name, str, e);
                                    k4m.A03 = k4m.A04;
                                    k4r.A0E.execute(new RunnableC42924KRc(k4r));
                                }
                            } catch (IOException e3) {
                                C18960nH.A0H(K4R.__redex_internal_original_name, "Unable to extract frame", e3);
                            }
                        }
                    }
                    k4m.A03 = k4m.A04;
                    k4r.A0E.execute(new RunnableC42924KRc(k4r));
                }
            }
        } catch (Throwable th) {
            try {
                j5nA1T.A03.A03();
                throw th;
            } catch (Exception e4) {
                C18960nH.A0H(K4R.__redex_internal_original_name, "Exception when releasing video trim frame retriever ", e4);
                throw th;
            }
        }
    }
}
