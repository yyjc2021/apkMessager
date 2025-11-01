package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.RcE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55192RcE extends Thread {
    public static final String __redex_internal_original_name = "SimpleDecoder$1";
    public final /* synthetic */ AbstractC54247Qyz A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55192RcE(AbstractC54247Qyz abstractC54247Qyz) {
        super("ExoPlayer:SimpleDecoder");
        this.A00 = abstractC54247Qyz;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws IllegalAccessException, C51434OtH, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        AbstractC52278Pjl e;
        int i;
        InterfaceC55899Rs1 interfaceC55899Rs1CgY;
        int i2;
        AbstractC54247Qyz abstractC54247Qyz = this.A00;
        while (true) {
            try {
                Object obj = abstractC54247Qyz.A08;
                synchronized (obj) {
                    while (!abstractC54247Qyz.A07 && (abstractC54247Qyz.A09.isEmpty() || abstractC54247Qyz.A01 <= 0)) {
                        try {
                            obj.wait();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (abstractC54247Qyz.A07) {
                        return;
                    }
                    C6KI c6ki = (C6KI) abstractC54247Qyz.A09.removeFirst();
                    AbstractC51498OuJ[] abstractC51498OuJArr = abstractC54247Qyz.A0C;
                    int i3 = abstractC54247Qyz.A01 - 1;
                    abstractC54247Qyz.A01 = i3;
                    AbstractC51498OuJ abstractC51498OuJ = abstractC51498OuJArr[i3];
                    abstractC54247Qyz.A06 = false;
                    if (c6ki.A00(4)) {
                        ((AbstractC50902Ogg) abstractC51498OuJ).A00 |= 4;
                    } else {
                        long j = c6ki.A00;
                        abstractC51498OuJ.A00 = j;
                        if (c6ki.A00(134217728)) {
                            ((AbstractC50902Ogg) abstractC51498OuJ).A00 = 134217728 | ((AbstractC50902Ogg) abstractC51498OuJ).A00;
                        }
                        synchronized (obj) {
                            try {
                                long j2 = abstractC54247Qyz.A03;
                                if (j2 != -9223372036854775807L) {
                                    z = j >= j2;
                                }
                            } finally {
                            }
                        }
                        if (!z) {
                            abstractC51498OuJ.A01 = true;
                        }
                        try {
                            if (abstractC54247Qyz instanceof AbstractC51439OtM) {
                                AbstractC51439OtM abstractC51439OtM = (AbstractC51439OtM) abstractC54247Qyz;
                                C51494OuF c51494OuF = (C51494OuF) c6ki;
                                AbstractC51497OuI abstractC51497OuI = (AbstractC51497OuI) abstractC51498OuJ;
                                try {
                                    ByteBuffer byteBuffer = c51494OuF.A01;
                                    AbstractC116205dI.A01(byteBuffer);
                                    byte[] bArrArray = byteBuffer.array();
                                    int iLimit = byteBuffer.limit();
                                    if (abstractC51439OtM instanceof C51492OuD) {
                                        C51492OuD c51492OuD = (C51492OuD) abstractC51439OtM;
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        C53588QQb c53588QQb = new C53588QQb();
                                        C6OJ c6oj = new C6OJ(bArrArray, iLimit);
                                        while (true) {
                                            Charset charset = StandardCharsets.UTF_8;
                                            String strA0P = c6oj.A0P(charset);
                                            if (strA0P != null) {
                                                if (strA0P.length() != 0) {
                                                    try {
                                                        Integer.parseInt(strA0P);
                                                        String strA0P2 = c6oj.A0P(charset);
                                                        if (strA0P2 == null) {
                                                            AbstractC103564sq.A03("HeroPlayer2SubripDecoder", "Unexpected end", new Object[0]);
                                                        } else {
                                                            Matcher matcher = C51492OuD.A01.matcher(strA0P2);
                                                            if (matcher.matches()) {
                                                                boolean z2 = true;
                                                                c53588QQb.A01(C51492OuD.A00(matcher, 1));
                                                                if (TextUtils.isEmpty(matcher.group(6))) {
                                                                    z2 = false;
                                                                } else {
                                                                    c53588QQb.A01(C51492OuD.A00(matcher, 6));
                                                                }
                                                                StringBuilder sb = c51492OuD.A00;
                                                                sb.setLength(0);
                                                                while (true) {
                                                                    String strA0P3 = c6oj.A0P(charset);
                                                                    if (TextUtils.isEmpty(strA0P3)) {
                                                                        String string = sb.toString();
                                                                        if (string == null) {
                                                                            string = "";
                                                                        }
                                                                        Spanned spannedFromHtml = Html.fromHtml(string);
                                                                        C53902QiI c53902QiI = new C53902QiI();
                                                                        c53902QiI.A0G = spannedFromHtml;
                                                                        c53902QiI.A0D = null;
                                                                        arrayListA0t.add(c53902QiI.A01());
                                                                        if (z2) {
                                                                            arrayListA0t.add(null);
                                                                        }
                                                                    } else {
                                                                        if (sb.length() > 0) {
                                                                            sb.append("<br>");
                                                                        }
                                                                        sb.append(strA0P3.trim());
                                                                    }
                                                                }
                                                            } else {
                                                                AbstractC103564sq.A03("HeroPlayer2SubripDecoder", AbstractC10760Rg.A0Z("Skipping invalid timing: ", strA0P2), new Object[0]);
                                                            }
                                                        }
                                                    } catch (NumberFormatException unused) {
                                                        AbstractC103564sq.A03("HeroPlayer2SubripDecoder", AbstractC10760Rg.A0Z("Skipping invalid index: ", strA0P), new Object[0]);
                                                    }
                                                }
                                            }
                                        }
                                        int size = arrayListA0t.size();
                                        C53730QZt[] c53730QZtArr = new C53730QZt[size];
                                        arrayListA0t.toArray(c53730QZtArr);
                                        long[] jArrCopyOf = Arrays.copyOf(c53588QQb.A01, c53588QQb.A00);
                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                        int iA09 = 0;
                                        while (iA09 < size) {
                                            C53730QZt c53730QZt = c53730QZtArr[iA09];
                                            long j3 = jArrCopyOf[iA09];
                                            RK9 rk9 = new RK9();
                                            rk9.A01 = c53730QZt;
                                            rk9.A00 = j3;
                                            iA09 = ECK.A09(rk9, arrayListA0t2, iA09);
                                        }
                                        Collections.sort(arrayListA0t2);
                                        for (i2 = 0; i2 < size; i2++) {
                                            RK9 rk92 = (RK9) arrayListA0t2.get(i2);
                                            c53730QZtArr[i2] = rk92.A01;
                                            jArrCopyOf[i2] = rk92.A00;
                                        }
                                        C54318R0m c54318R0m = new C54318R0m();
                                        c54318R0m.A01 = c53730QZtArr;
                                        c54318R0m.A00 = jArrCopyOf;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC55899Rs1CgY = c54318R0m;
                                    } else {
                                        interfaceC55899Rs1CgY = ((C51491OuC) abstractC51439OtM).A00.CgY(bArrArray, 0, iLimit);
                                    }
                                    long j4 = ((C6KI) c51494OuF).A00;
                                    long j5 = c51494OuF.A00;
                                    ((AbstractC51498OuJ) abstractC51497OuI).A00 = j4;
                                    abstractC51497OuI.A01 = interfaceC55899Rs1CgY;
                                    if (j5 == Long.MAX_VALUE) {
                                        j5 = j4;
                                    }
                                    abstractC51497OuI.A00 = j5;
                                    ((AbstractC51498OuJ) abstractC51497OuI).A01 = false;
                                } catch (C51434OtH | C51435OtI e2) {
                                    e = e2;
                                    synchronized (obj) {
                                        try {
                                            abstractC54247Qyz.A04 = e;
                                        } finally {
                                        }
                                    }
                                    return;
                                }
                            } else {
                                C51437OtK c51437OtK = (C51437OtK) abstractC51498OuJ;
                                ByteBuffer byteBuffer2 = c6ki.A01;
                                AbstractC116205dI.A01(byteBuffer2);
                                AbstractC116205dI.A06(byteBuffer2.hasArray());
                                AbstractC116205dI.A05(AnonymousClass001.A1O(byteBuffer2.arrayOffset()));
                                byte[] bArrArray2 = byteBuffer2.array();
                                int iRemaining = byteBuffer2.remaining();
                                try {
                                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrArray2, 0, iRemaining, null);
                                    if (bitmapDecodeByteArray == null) {
                                        throw new C152217Ae("Could not decode image data", AbstractC50863Ofy.A0g(), 1, true);
                                    }
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrArray2);
                                    try {
                                        C54098Qox c54098Qox = new C54098Qox(byteArrayInputStream);
                                        byteArrayInputStream.close();
                                        switch (c54098Qox.A0V("Orientation", 1)) {
                                            case 3:
                                            case 4:
                                                i = 180;
                                                Matrix matrixA0T = AbstractC36435HSq.A0T();
                                                matrixA0T.postRotate(i);
                                                int width = bitmapDecodeByteArray.getWidth();
                                                int height = bitmapDecodeByteArray.getHeight();
                                                AbstractC11090Sv.A00(bitmapDecodeByteArray);
                                                bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrixA0T, false);
                                                break;
                                            case 5:
                                            case 8:
                                                i = 270;
                                                Matrix matrixA0T2 = AbstractC36435HSq.A0T();
                                                matrixA0T2.postRotate(i);
                                                int width2 = bitmapDecodeByteArray.getWidth();
                                                int height2 = bitmapDecodeByteArray.getHeight();
                                                AbstractC11090Sv.A00(bitmapDecodeByteArray);
                                                bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width2, height2, matrixA0T2, false);
                                                break;
                                            case 6:
                                            case 7:
                                                i = 90;
                                                Matrix matrixA0T22 = AbstractC36435HSq.A0T();
                                                matrixA0T22.postRotate(i);
                                                int width22 = bitmapDecodeByteArray.getWidth();
                                                int height22 = bitmapDecodeByteArray.getHeight();
                                                AbstractC11090Sv.A00(bitmapDecodeByteArray);
                                                bitmapDecodeByteArray = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width22, height22, matrixA0T22, false);
                                                break;
                                        }
                                        c51437OtK.A00 = bitmapDecodeByteArray;
                                        ((AbstractC51498OuJ) c51437OtK).A00 = c6ki.A00;
                                    } catch (Throwable th2) {
                                        try {
                                            byteArrayInputStream.close();
                                            throw th2;
                                        } catch (Throwable th3) {
                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                            throw th2;
                                        }
                                    }
                                } catch (C152217Ae e3) {
                                    throw new C51434OtH(AbstractC10760Rg.A0q("Could not decode image data with BitmapFactory. (data.length = ", ", input length = ", ")", bArrArray2.length, iRemaining), e3);
                                } catch (IOException e4) {
                                    throw new C51434OtH(e4);
                                }
                            }
                        } catch (OutOfMemoryError | RuntimeException e5) {
                            e = abstractC54247Qyz instanceof AbstractC51439OtM ? new C51435OtI("Unexpected decode error", e5) : new C51434OtH("Unexpected decode error", e5);
                        }
                    }
                    synchronized (obj) {
                        try {
                            if (abstractC54247Qyz.A06) {
                                abstractC51498OuJ.A02();
                            } else if (abstractC51498OuJ.A01) {
                                abstractC54247Qyz.A02++;
                                abstractC51498OuJ.A02();
                            } else {
                                abstractC54247Qyz.A02 = 0;
                                abstractC54247Qyz.A0A.addLast(abstractC51498OuJ);
                            }
                            c6ki.A01();
                            C6KI[] c6kiArr = abstractC54247Qyz.A0B;
                            int i4 = abstractC54247Qyz.A00;
                            abstractC54247Qyz.A00 = i4 + 1;
                            c6kiArr[i4] = c6ki;
                        } finally {
                        }
                    }
                }
            } catch (InterruptedException e6) {
                throw new IllegalStateException(e6);
            }
        }
    }
}
