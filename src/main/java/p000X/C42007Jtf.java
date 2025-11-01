package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.view.View;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.ocean.qrcodeencoder.QRCodeEncoder;
import com.facebook.payments.checkout.configuration.model.CheckoutEntityScreenComponent;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Date;
import java.util.EnumMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Jtf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42007Jtf {
    public static final C42007Jtf A00 = new C42007Jtf();

    public static final float A00(Canvas canvas, Layout.Alignment alignment, C41681s6 c41681s6, String str, float f, float f2, int i, int i2, boolean z) {
        C50122Iq c50122Iq = new C50122Iq();
        c50122Iq.A0G(str);
        c50122Iq.A09(i);
        c50122Iq.A0A(i2);
        int i3 = (int) (f - (2.0f * f2));
        c50122Iq.A0B(i3, i3 <= 0 ? 0 : 1);
        c50122Iq.A0E(alignment);
        c50122Iq.A04(1.0f);
        c50122Iq.A0H(true);
        if (z) {
            c50122Iq.A0D(C2I4.A02.A00(C41681s6.A00(c41681s6)));
        }
        Layout layoutA00 = c50122Iq.A00();
        if (layoutA00 == null) {
            return 0.0f;
        }
        canvas.save();
        AbstractC36440HSv.A0p(canvas, layoutA00, f2, 0.0f);
        canvas.translate(0.0f, layoutA00.getHeight());
        return layoutA00.getHeight();
    }

    private final RectF A01(Canvas canvas, C41681s6 c41681s6, MigColorScheme migColorScheme, String str, String str2, String str3, float f) {
        byte[] bArrEncodeTextToQRCodeWithErrorCorrectionCapacity;
        Canvas canvas2 = canvas;
        if (canvas == null) {
            canvas2 = new Canvas();
        }
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36437HSs.A18(migColorScheme.BCk(), paintA0U);
        canvas2.drawRoundRect(new RectF(0.0f, 0.0f, 640.0f, f), 40.0f, 40.0f, paintA0U);
        canvas2.translate(0.0f, 80.0f);
        float f2 = 0.0f + 80.0f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(240, 240, Bitmap.Config.ARGB_8888);
        C24750yX.A0C(bitmapCreateBitmap);
        C24750yX.A0F(str2);
        EnumC39800Iv7 enumC39800Iv7 = EnumC39800Iv7.A04;
        QRCodeEncoder qRCodeEncoder = QRCodeEncoder.INSTANCE;
        C24750yX.A0G(str2, 0);
        EnumMap enumMap = new EnumMap(EnumC39800Iv7.class);
        AnonymousClass001.A1E(EnumC39800Iv7.A03, enumMap, 1);
        AnonymousClass001.A1E(enumC39800Iv7, enumMap, 0);
        AnonymousClass001.A1E(EnumC39800Iv7.A05, enumMap, 3);
        AnonymousClass001.A1E(EnumC39800Iv7.A02, enumMap, 2);
        if (enumMap.containsKey(enumC39800Iv7)) {
            Object obj = enumMap.get(enumC39800Iv7);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            bArrEncodeTextToQRCodeWithErrorCorrectionCapacity = QRCodeEncoder.encodeTextToQRCodeWithErrorCorrectionCapacity(str2, 240, 1, AnonymousClass001.A01(obj));
        } else {
            bArrEncodeTextToQRCodeWithErrorCorrectionCapacity = new byte[0];
        }
        int i = 0;
        do {
            int i2 = 0;
            do {
                bitmapCreateBitmap.setPixel(i, i2, bArrEncodeTextToQRCodeWithErrorCorrectionCapacity[(i * 240) + i2] == 0 ? -16777216 : -1);
                i2++;
            } while (i2 < 240);
            i++;
        } while (i < 240);
        canvas2.drawBitmap(bitmapCreateBitmap, (Rect) null, AbstractC36435HSq.A0b((640.0f - 240.0f) / 2.0f, 0.0f, (640.0f + 240.0f) / 2.0f, 240.0f), (Paint) null);
        canvas2.translate(0.0f, 240.0f);
        canvas2.translate(0.0f, 40.0f);
        float fA00 = A00(canvas2, Layout.Alignment.ALIGN_CENTER, c41681s6, str, 640.0f, 80.0f, migColorScheme.B7S(), 34, true) + f2 + 240.0f + 40.0f;
        if (str3 != null) {
            canvas2.translate(0.0f, 20.0f);
            fA00 = fA00 + 20.0f + A00(canvas2, Layout.Alignment.ALIGN_CENTER, c41681s6, str3, 640.0f, 80.0f, migColorScheme.B7S(), 30, false);
        }
        return new RectF(0.0f, 0.0f, 640.0f, fA00 + 80.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final RectF A02(C2D2 c2d2, C41681s6 c41681s6, MigColorScheme migColorScheme, ImmutableList immutableList, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, float f) {
        float fA00;
        String str7;
        String str8;
        boolean z;
        int iBCT;
        String str9;
        Canvas canvasA0D = c2d2 != null ? AbstractC22360AkL.A0D(c2d2) : new Canvas();
        Paint paintA0U = AbstractC36435HSq.A0U();
        AbstractC36437HSs.A18(migColorScheme.AeB(), paintA0U);
        canvasA0D.drawRoundRect(new RectF(0.0f, 0.0f, 700.0f, f), 40.0f, 40.0f, paintA0U);
        canvasA0D.translate(0.0f, 20.0f);
        if (str6 == null || num == null || num2 == null) {
            fA00 = A00(canvasA0D, Layout.Alignment.ALIGN_CENTER, c41681s6, c41681s6.A0P(C95914eP.A03().A04() ? 2132030266 : 2132022703), 700.0f, 30.0f, migColorScheme.B7S(), 34, true);
        } else {
            canvasA0D.save();
            fA00 = (num.intValue() * 240.0f) / num2.intValue();
            Context context = c41681s6.A0C;
            C53E c53eA06 = C53C.A06(c41681s6);
            AbstractC22354AkF.A1E(c53eA06, str6);
            c53eA06.A15(migColorScheme.AeB());
            c53eA06.A0D();
            LithoView lithoViewA01 = LithoView.A01(context, c53eA06.A00);
            lithoViewA01.layout(0, 0, 240, (int) fA00);
            canvasA0D.translate(230.0f, 0.0f);
            lithoViewA01.draw(canvasA0D);
            canvasA0D.restore();
            canvasA0D.translate(0.0f, fA00);
        }
        canvasA0D.translate(0.0f, 20.0f);
        RectF rectFA01 = A01(null, c41681s6, migColorScheme, str, str2, str3, 0.0f);
        canvasA0D.save();
        canvasA0D.translate(30.0f, 0.0f);
        A01(canvasA0D, c41681s6, migColorScheme, str, str2, str3, rectFA01.height());
        canvasA0D.restore();
        canvasA0D.translate(0.0f, rectFA01.height());
        float fHeight = fA00 + 20.0f + 20.0f + 0.0f + rectFA01.height();
        CheckoutEntityScreenComponent checkoutEntityScreenComponent = (CheckoutEntityScreenComponent) C0CW.A01.A00(null).A00(new KJ7((Function1) C43838KmA.A00, 11)).A00(new KJ7((Function1) C50378OPo.A00, 11)).A00(new KJ7((Function1) C50379OPp.A00, 11)).A00;
        if (checkoutEntityScreenComponent == null || (str7 = checkoutEntityScreenComponent.A02) == null || (str8 = checkoutEntityScreenComponent.A05) == null) {
            str7 = str4;
            str8 = str5;
        }
        if (str7 != null && str8 != null) {
            canvasA0D.translate(0.0f, 20.0f);
            float f2 = fHeight + 20.0f;
            canvasA0D.save();
            Context context2 = c41681s6.A0C;
            C53E c53eA062 = C53C.A06(c41681s6);
            AbstractC22354AkF.A1E(c53eA062, str7);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            AbstractC165607oQ.A1J(c53gA0E, 50.0f);
            AbstractC165617oR.A18(c53eA062, c53gA0E);
            c53eA062.A15(migColorScheme.AeB());
            c53eA062.A0D();
            LithoView lithoViewA012 = LithoView.A01(context2, c53eA062.A00);
            lithoViewA012.layout(0, 0, 50, 50);
            canvasA0D.translate(30.0f, 0.0f);
            lithoViewA012.draw(canvasA0D);
            canvasA0D.translate(50.0f, 0.0f);
            float fA002 = A00(canvasA0D, Layout.Alignment.ALIGN_NORMAL, c41681s6, str8, (700.0f - 30.0f) - 50.0f, 30.0f, migColorScheme.B7S(), 24, false);
            canvasA0D.restore();
            float f3 = 50.0f <= fA002 ? fA002 : 50.0f;
            canvasA0D.translate(0.0f, f3);
            fHeight = f2 + f3;
        }
        if (!immutableList.isEmpty()) {
            canvasA0D.translate(0.0f, 20.0f);
            Paint paintA0U2 = AbstractC36435HSq.A0U();
            paintA0U2.setColor(migColorScheme.Aw9());
            paintA0U2.setStrokeWidth(1.0f);
            canvasA0D.drawLine(30.0f, 0.0f, 670.0f, 0.0f, paintA0U2);
            canvasA0D.translate(0.0f, 1.0f);
            canvasA0D.translate(0.0f, 20.0f);
            int iB7S = migColorScheme.B7S();
            String strA0P = c41681s6.A0P(2132029839);
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            float fA003 = fHeight + 20.0f + 1.0f + 20.0f + A00(canvasA0D, alignment, c41681s6, strA0P, 700.0f, 30.0f, iB7S, 34, true);
            canvasA0D.translate(0.0f, 20.0f);
            float f4 = fA003 + 20.0f;
            canvasA0D.save();
            int size = immutableList.size();
            float fA004 = 0.0f;
            for (int i = 0; i < size; i++) {
                if (i == size - 1) {
                    z = true;
                    canvasA0D.translate(0.0f, 20.0f);
                    fA004 += 20.0f;
                    iBCT = migColorScheme.B7S();
                } else {
                    z = false;
                    iBCT = migColorScheme.BCT();
                }
                if (((C46873MTx) immutableList.get(i)).A01 != null) {
                    str9 = ((C46873MTx) immutableList.get(i)).A01;
                    if (str9 == null) {
                        throw AnonymousClass001.A0O();
                    }
                } else {
                    str9 = "";
                }
                String str10 = ((C46873MTx) immutableList.get(i)).A02;
                C24750yX.A0B(str10);
                canvasA0D.save();
                A00(canvasA0D, alignment, c41681s6, str9, 700.0f, 30.0f, iBCT, 24, z);
                canvasA0D.restore();
                fA004 += A00(canvasA0D, Layout.Alignment.ALIGN_OPPOSITE, c41681s6, str10, 700.0f, 30.0f, iBCT, 24, z);
            }
            fHeight = f4 + fA004;
        }
        return new RectF(0.0f, 0.0f, 700.0f, fHeight + 60.0f);
    }

    public static final void A03(View.OnClickListener onClickListener, C41681s6 c41681s6, MigColorScheme migColorScheme, ImmutableList immutableList, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5) {
        AbstractC165617oR.A1W(c41681s6, 0, onClickListener);
        String strA0P = c41681s6.A0P(2132029942);
        C42007Jtf c42007Jtf = A00;
        RectF rectFA02 = c42007Jtf.A02(null, c41681s6, migColorScheme, immutableList, num, num2, strA0P, str, str2, str3, str4, str5, 0.0f);
        C2D2 c2d2A03 = C2CI.A00().A05().A03((int) rectFA02.width(), (int) rectFA02.height());
        c42007Jtf.A02(c2d2A03, c41681s6, migColorScheme, immutableList, num, num2, strA0P, str, str2, str3, str4, str5, rectFA02.height());
        Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A03);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("qr_code_%d.png", Long.valueOf(new Date().getTime()));
        Context contextA00 = C41681s6.A00(c41681s6);
        JWY jwy = new JWY(contextA00, new JTU(AnonymousClass001.A0t(), 2));
        C24750yX.A0F(strLocaleSafe);
        C4CW c4cwA00 = jwy.A00(strLocaleSafe, "image/png");
        try {
            bitmapA0C.compress(Bitmap.CompressFormat.PNG, 100, c4cwA00.BP7());
            c4cwA00.AH3();
        } catch (IOException unused) {
        }
        C2D2.A04(c2d2A03);
        AbstractC165607oQ.A1G(contextA00, c41681s6.A0P(2132029943), 0);
    }
}
