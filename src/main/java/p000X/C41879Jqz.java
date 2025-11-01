package p000X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.messaging.media.editing.virtualvideoplayer.view.MultimediaEditorVirtualVideoPlayerView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jqz */
/* loaded from: classes8.dex */
public final class C41879Jqz {
    public C2D2 A00;
    public C2D2 A01;
    public final C4KU A02 = (C4KU) AbstractC36436HSr.A0p();

    public static Bitmap A00(Bitmap.Config config, Bitmap bitmap, View view, View view2, JUD jud) {
        int width = view.getWidth();
        int height = view.getHeight();
        int i = jud.A02;
        Bitmap bitmapA0D = AbstractC22353AkE.A0D(HXY.A00((i == 0 || i == 2) ? Bitmap.createBitmap(width, height, config) : Bitmap.createBitmap(height, width, config)));
        AbstractC36435HSq.A0S(bitmapA0D).drawBitmap(bitmap, -AbstractC36435HSq.A0i(view).leftMargin, -(((AbstractC36435HSq.A05(view2) / 2.0f) - AbstractC36435HSq.A0i(view).bottomMargin) - AbstractC36436HSr.A02(view)), (Paint) null);
        return bitmapA0D;
    }

    public static void A01(Canvas canvas, View view, ViewGroup viewGroup, C41879Jqz c41879Jqz, JUD jud) {
        C2D2 c2d2A00;
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            MontageBackgroundColor montageBackgroundColor = jud.A05;
            if (montageBackgroundColor != null) {
                for (int i : montageBackgroundColor.A01) {
                    if (Color.alpha(i) < 255) {
                        c2d2A00 = HXY.A00(Bitmap.createBitmap(width, height, config));
                        break;
                    }
                }
                c2d2A00 = c41879Jqz.A02.A04(config, width, height);
                Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A00);
                view.draw(AbstractC36435HSq.A0S(bitmapA0D));
                canvas.drawBitmap(bitmapA0D, 0.0f, 0.0f, (Paint) null);
                c2d2A00.close();
            } else {
                c2d2A00 = HXY.A00(Bitmap.createBitmap(width, height, config));
                Bitmap bitmapA0D2 = AbstractC22353AkE.A0D(c2d2A00);
                view.draw(AbstractC36435HSq.A0S(bitmapA0D2));
                canvas.drawBitmap(bitmapA0D2, 0.0f, 0.0f, (Paint) null);
                c2d2A00.close();
            }
        }
        viewGroup.draw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:236:0x027a A[Catch: all -> 0x02aa, TryCatch #0 {all -> 0x02aa, blocks: (B:132:0x0000, B:135:0x0013, B:137:0x0017, B:164:0x00b4, B:166:0x00ba, B:170:0x00cf, B:172:0x00d9, B:174:0x00df, B:176:0x00e9, B:189:0x010e, B:190:0x0112, B:191:0x0116, B:193:0x0124, B:195:0x0129, B:198:0x0164, B:200:0x0173, B:202:0x017a, B:204:0x0199, B:206:0x01a1, B:212:0x01bc, B:213:0x01c0, B:215:0x01d5, B:216:0x01db, B:233:0x026d, B:234:0x0272, B:236:0x027a, B:238:0x0282, B:239:0x028f, B:240:0x0292, B:211:0x01b7, B:207:0x01aa, B:219:0x01eb, B:221:0x01ef, B:223:0x01f3, B:225:0x01fb, B:226:0x0203, B:231:0x025d, B:232:0x0263, B:227:0x0234, B:230:0x0240, B:201:0x0177, B:184:0x00f7, B:187:0x0100, B:188:0x0107, B:243:0x029e, B:245:0x02a9, B:167:0x00c3, B:142:0x002c, B:144:0x0030, B:146:0x0034, B:148:0x0045, B:162:0x00af, B:163:0x00b1, B:149:0x0056, B:151:0x005a, B:153:0x006e, B:157:0x007e, B:161:0x00ab, B:160:0x00a2, B:154:0x0076, B:244:0x02a5, B:158:0x0088, B:159:0x0094, B:139:0x0020, B:141:0x0024, B:134:0x0008), top: B:249:0x0000, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D2 A02(View view, View view2, ViewGroup viewGroup, JUD jud) {
        KDT kdt;
        int width;
        int height;
        boolean z;
        int width2;
        int height2;
        int childCount;
        int width3;
        int height3;
        KDT kdt2;
        Integer numValueOf;
        int i;
        Pair pairA09;
        try {
            C2D2 c2d2 = jud.A00;
            if (c2d2 != null) {
                try {
                    KDT kdt3 = new KDT();
                    kdt3.A00 = c2d2.A07();
                    C2D2 c2d22 = jud.A00;
                    kdt = kdt3;
                    if (c2d22 != null) {
                        c2d22.close();
                        jud.A00 = null;
                        kdt = kdt3;
                    }
                } catch (Throwable th) {
                    C2D2 c2d23 = jud.A00;
                    if (c2d23 == null) {
                        throw th;
                    }
                    c2d23.close();
                    jud.A00 = null;
                    throw th;
                }
            } else {
                View view3 = jud.A04;
                if (view3 == null) {
                    int i2 = jud.A03;
                    int i3 = jud.A01;
                    KDV kdv = new KDV();
                    kdv.A01 = i2;
                    kdv.A00 = i3;
                    kdt2 = kdv;
                } else if (view3 instanceof MultimediaEditorVirtualVideoPlayerView) {
                    MultimediaEditorVirtualVideoPlayerView multimediaEditorVirtualVideoPlayerView = (MultimediaEditorVirtualVideoPlayerView) view3;
                    boolean z2 = jud.A07;
                    KDW kdw = new KDW();
                    kdw.A01 = AbstractC93734aB.A1C(multimediaEditorVirtualVideoPlayerView);
                    if (z2) {
                        pairA09 = C18O.A09(Integer.valueOf(multimediaEditorVirtualVideoPlayerView.getWidth()), multimediaEditorVirtualVideoPlayerView.getHeight());
                    } else {
                        C40624JLs c40624JLs = multimediaEditorVirtualVideoPlayerView.A01;
                        if (c40624JLs == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C41890JrB c41890JrB = c40624JLs.A00.A01;
                        float f = c41890JrB.A09 / c41890JrB.A08;
                        float fA01 = c41890JrB.A01() == 0.0f ? c41890JrB.A0C / c41890JrB.A0B : c41890JrB.A01();
                        if (f > fA01) {
                            i = c41890JrB.A08;
                            numValueOf = Integer.valueOf((int) (i * fA01));
                        } else {
                            int i4 = c41890JrB.A09;
                            numValueOf = Integer.valueOf(i4);
                            i = (int) (i4 / fA01);
                        }
                        pairA09 = C18O.A09(numValueOf, i);
                    }
                    kdw.A00 = pairA09;
                    kdt2 = kdw;
                } else {
                    KDU kdu = new KDU();
                    kdu.A00 = AbstractC93734aB.A1C(view3);
                    kdt2 = kdu;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                kdt = kdt2;
            }
            boolean z3 = jud.A07;
            if (z3) {
                width = view.getWidth();
                height = view.getHeight();
            } else {
                width = kdt.getWidth();
                height = kdt.getHeight();
            }
            if (width == 0 || height == 0) {
                throw AnonymousClass001.A0P("Width and height for output must be > 0");
            }
            Bitmap.Config configAbW = kdt.AbW();
            int i5 = jud.A02;
            MontageBackgroundColor montageBackgroundColor = jud.A05;
            if (montageBackgroundColor == null) {
                z = true;
                break;
            }
            for (int i6 : montageBackgroundColor.A01) {
                if (Color.alpha(i6) < 255) {
                    z = true;
                    break;
                }
            }
            z = false;
            C2D2 c2d2A00 = z ? HXY.A00((i5 == 0 || i5 == 2) ? Bitmap.createBitmap(width, height, configAbW) : Bitmap.createBitmap(height, width, configAbW)) : (i5 == 0 || i5 == 2) ? this.A02.A04(configAbW, width, height) : this.A02.A04(configAbW, height, width);
            this.A01 = c2d2A00;
            Canvas canvasA0S = AbstractC36435HSq.A0S((Bitmap) c2d2A00.A09());
            if (montageBackgroundColor != null) {
                int[] iArr = montageBackgroundColor.A01;
                if (iArr.length >= 2) {
                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, r2.getWidth(), r2.getHeight(), iArr, (float[]) null, Shader.TileMode.CLAMP);
                    Paint paintA0U = AbstractC36435HSq.A0U();
                    paintA0U.setShader(linearGradient);
                    canvasA0S.drawRect(0.0f, 0.0f, r2.getWidth(), r2.getHeight(), paintA0U);
                }
            }
            if (i5 != 0) {
                float fMin = Math.min(width, height) / 2.0f;
                canvasA0S.rotate(i5 * (-90), fMin, fMin);
            }
            if (z3) {
                kdt.APa(canvasA0S);
            } else {
                kdt.APZ(canvasA0S);
            }
            float f2 = width;
            float fA03 = AbstractC36436HSr.A03(view, f2);
            float f3 = height;
            float fA04 = AbstractC36436HSr.A04(view, f3);
            float fMin2 = Math.min(fA03, fA04);
            float fMax = Math.max(fA03, fA04);
            if (fMin2 > 1.0f) {
                boolean zBooleanValue = jud.A06.booleanValue();
                if (zBooleanValue) {
                    width3 = viewGroup.getWidth();
                    height3 = viewGroup.getHeight();
                } else {
                    width3 = view.getWidth();
                    height3 = view.getHeight();
                }
                C2D2 c2d2A002 = HXY.A00((i5 == 0 || i5 == 2) ? Bitmap.createBitmap(width3, height3, configAbW) : Bitmap.createBitmap(height3, width3, configAbW));
                this.A00 = c2d2A002;
                Bitmap bitmapA00 = (Bitmap) c2d2A002.A09();
                A01(AbstractC36435HSq.A0S(bitmapA00), view2, viewGroup, this, jud);
                if (zBooleanValue) {
                    bitmapA00 = A00(configAbW, bitmapA00, view, viewGroup, jud);
                }
                Matrix matrixA0T = AbstractC36435HSq.A0T();
                matrixA0T.setScale(fMin2, fMin2);
                canvasA0S.drawBitmap(bitmapA00, matrixA0T, null);
            } else {
                if (fMax >= 1.0f || !((kdt instanceof KDT) || (kdt instanceof KDV))) {
                    canvasA0S.save();
                    canvasA0S.translate((width - view.getWidth()) / 2, (height - view.getHeight()) / 2);
                    A01(canvasA0S, view2, viewGroup, this, jud);
                    canvasA0S.restore();
                    for (childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View childAt = viewGroup.getChildAt(childCount);
                        if (childAt instanceof EditText) {
                            TextView textView = (TextView) childAt;
                            textView.setInputType(textView.getInputType() & (-524289));
                        }
                    }
                    return this.A01.A07();
                }
                boolean zBooleanValue2 = jud.A06.booleanValue();
                if (zBooleanValue2) {
                    width2 = viewGroup.getWidth();
                    height2 = viewGroup.getHeight();
                } else {
                    width2 = view.getWidth();
                    height2 = view.getHeight();
                }
                C2D2 c2d2A003 = HXY.A00(Bitmap.createBitmap(width2, height2, configAbW));
                this.A00 = c2d2A003;
                Bitmap bitmapA002 = (Bitmap) c2d2A003.A09();
                Canvas canvasA0S2 = AbstractC36435HSq.A0S(bitmapA002);
                canvasA0S2.save();
                canvasA0S2.translate(((f2 / fMax) - AbstractC36435HSq.A04(view)) / 2.0f, ((f3 / fMax) - AbstractC36435HSq.A05(view)) / 2.0f);
                A01(canvasA0S2, view2, viewGroup, this, jud);
                canvasA0S2.restore();
                if (zBooleanValue2) {
                    bitmapA002 = A00(configAbW, bitmapA002, view, viewGroup, jud);
                }
                Matrix matrixA0T2 = AbstractC36435HSq.A0T();
                matrixA0T2.setScale(fMax, fMax);
                canvasA0S.drawBitmap(bitmapA002, matrixA0T2, null);
            }
            this.A00.close();
            while (childCount >= 0) {
            }
            return this.A01.A07();
        } finally {
            C2D2.A04(this.A01);
        }
    }
}
