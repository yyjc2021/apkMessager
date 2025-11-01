package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.musicpicker.models.MusicLyricsLineModel;
import com.facebook.musicpicker.models.MusicLyricsLineWordOffsetsModel;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P0Q extends AbstractC51757P0p {
    public List A00;
    public int A01;
    public int A02;
    public Bitmap A03;
    public Canvas A04;
    public final int A05;
    public final int A06;
    public final Context A07;
    public final QNX A08;
    public final boolean A09;
    public final int A0A;
    public final int A0B;
    public final Paint A0C;
    public final TextPaint A0D;
    public final FbUserSession A0E;
    public final QZj A0F;

    public P0Q(Context context, FbUserSession fbUserSession, C53765Qac c53765Qac, boolean z) {
        this.A0E = fbUserSession;
        this.A07 = context;
        List listEmptyList = Collections.emptyList();
        C24750yX.A0C(listEmptyList);
        this.A00 = listEmptyList;
        super.A01 = c53765Qac;
        this.A06 = this.A07.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190099);
        this.A05 = this.A07.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190071);
        this.A0F = new QZj(c53765Qac, 0, 500);
        this.A09 = c53765Qac.A04;
        TextPaint textPaint = new TextPaint(1);
        this.A0D = textPaint;
        AbstractC50867Og2.A0o(context, textPaint, AbstractC51757P0p.A06(c53765Qac));
        this.A0A = Color.alpha(C41601rw.A02.A00(context));
        Paint paintA0U = AbstractC36435HSq.A0U();
        this.A0C = paintA0U;
        paintA0U.setColor(AbstractC51757P0p.A05(c53765Qac));
        QNX qnx = new QNX();
        qnx.A01 = textPaint;
        qnx.A00 = AbstractC36435HSq.A0Y();
        qnx.A02 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = qnx;
        this.A0B = (int) ((16.0f * C18O.A08(context).widthPixels) / 1080.0f);
        if (z) {
            Rect rect = new Rect(0, 0, this.A06, this.A05);
            Bitmap bitmapA07 = AbstractC51759P0r.A07(rect);
            this.A04 = AbstractC36435HSq.A0S(bitmapA07);
            this.A03 = bitmapA07;
            setBounds(rect);
            C52665PrH c52665PrH = c53765Qac.A02;
            this.A01 = c52665PrH.A00;
            this.A02 = c52665PrH.A01;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(Canvas canvas, int i) {
        C52531Poy c52531Poy;
        boolean z;
        float fMin;
        C24750yX.A0C(getBounds());
        canvas.save();
        canvas.translate(r1.left, r1.top + this.A0B);
        QZj qZj = this.A0F;
        qZj.A02(i);
        int i2 = qZj.A01;
        if (i2 < 0 || i2 >= this.A00.size()) {
            return;
        }
        Integer num = qZj.A02;
        List list = ((C52371Pm9) this.A00.get(i2)).A00;
        if (list.isEmpty()) {
            return;
        }
        int size = list.size();
        int i3 = 0;
        if (size == 1) {
            c52531Poy = (C52531Poy) list.get(i3);
            if (c52531Poy == null) {
                return;
            }
        } else {
            while (i3 < size) {
                c52531Poy = (C52531Poy) list.get(i3);
                if (i <= c52531Poy.A00) {
                    break;
                } else {
                    i3++;
                }
            }
            i3 = size - 1;
            c52531Poy = (C52531Poy) list.get(i3);
            if (c52531Poy == null) {
            }
        }
        List list2 = c52531Poy.A02;
        int size2 = list2.size();
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            z = c53765Qac.A00 != 0;
        }
        if (this.A09) {
            QHR qhr = qZj.A03;
            qhr.A01 -= c52531Poy.A01;
            boolean zA1W = C18O.A1W(num, C0RG.A0C);
            int i4 = 0;
            while (i4 < size2) {
                C52785PtL c52785PtL = (C52785PtL) list2.get(i4);
                if (i4 < size2 - 1) {
                    boolean z2 = c52785PtL.A03 == ((C52785PtL) list2.get(i4 + 1)).A03;
                    if (!zA1W) {
                        int i5 = qhr.A01;
                        if (i4 > i5) {
                            break;
                        }
                        fMin = i4 < i5 ? 1.0f : Math.min(Math.max(0.0f, 1.0f), Math.max(Math.min(0.0f, 1.0f), qhr.A00 * 2.0f));
                        if (fMin == -1.0f) {
                            break;
                        }
                    } else {
                        fMin = 1.0f;
                    }
                    c52785PtL.A00(this.A07, canvas, this.A0C, this.A0D, (int) (this.A0A * fMin), z2, z);
                    i4++;
                }
            }
        } else {
            float f = num == C0RG.A01 ? qZj.A00 : 1.0f;
            for (int i6 = 0; i6 < size2; i6++) {
                C52785PtL c52785PtL2 = (C52785PtL) list2.get(i6);
                if (i6 < size2 - 1) {
                    boolean z3 = c52785PtL2.A03 == ((C52785PtL) list2.get(i6 + 1)).A03;
                    float f2 = 1.0f / size2;
                    float f3 = i6 * f2;
                    if (f < f3) {
                        break;
                    }
                    float f4 = (f3 + (f2 * 0.5f)) - f3;
                    float fMin2 = Math.min(Math.max(0.0f, 1.0f), Math.max(Math.min(0.0f, 1.0f), (AbstractC50863Ofy.A02(f, f3, f4, (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1))) * (1.0f - 0.0f)) + 0.0f));
                    if (fMin2 == -1.0f) {
                        break;
                    }
                    c52785PtL2.A00(this.A07, canvas, this.A0C, this.A0D, (int) (this.A0A * fMin2), z3, z);
                }
            }
        }
        canvas.restore();
    }

    @Override // p000X.AbstractC37058Hhr
    public void A0B(FbUserSession fbUserSession) {
        Bitmap bitmap = this.A03;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.A03 = null;
        this.A04 = null;
    }

    @Override // p000X.InterfaceC55717RnI
    public Bitmap APf(int i) {
        int i2 = this.A02 + (i % this.A01);
        Bitmap bitmap = this.A03;
        if (bitmap == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        bitmap.eraseColor(0);
        Canvas canvas = this.A04;
        if (canvas == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A00(canvas, i2);
        Bitmap bitmap2 = this.A03;
        if (bitmap2 != null) {
            return bitmap2;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        A00(canvas, super.A00);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.A05;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.A06;
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x0425, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x032e A[PHI: r2 r10 r21
      0x032e: PHI (r2v7 float) = (r2v6 float), (r2v6 float), (r2v10 float) binds: [B:58:0x01d7, B:79:0x0223, B:127:0x032d] A[DONT_GENERATE, DONT_INLINE]
      0x032e: PHI (r10v9 int) = (r10v6 int), (r10v6 int), (r10v11 int) binds: [B:58:0x01d7, B:79:0x0223, B:127:0x032d] A[DONT_GENERATE, DONT_INLINE]
      0x032e: PHI (r21v3 float) = (r21v2 float), (r21v2 float), (r21v6 float) binds: [B:58:0x01d7, B:79:0x0223, B:127:0x032d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x033c A[Catch: Exception -> 0x0426, TryCatch #1 {Exception -> 0x0426, blocks: (B:20:0x00d1, B:22:0x00d7, B:27:0x00eb, B:31:0x0121, B:30:0x010d, B:33:0x0147, B:35:0x014d, B:37:0x015c, B:39:0x0183, B:41:0x0187, B:43:0x0191, B:46:0x0197, B:48:0x019d, B:51:0x01ab, B:53:0x01af, B:55:0x01d1, B:56:0x01d3, B:165:0x03f9, B:174:0x0425, B:61:0x01dd, B:66:0x01ec, B:74:0x020a, B:76:0x0215, B:78:0x0219, B:80:0x0225, B:98:0x02a5, B:100:0x02ab, B:103:0x02b0, B:106:0x02b8, B:108:0x02d8, B:110:0x02ea, B:112:0x02fd, B:114:0x0301, B:116:0x030b, B:144:0x0375, B:166:0x03fe, B:107:0x02c5, B:117:0x030e, B:120:0x031a, B:122:0x031e, B:167:0x0403, B:125:0x0329, B:83:0x022f, B:84:0x0237, B:86:0x023d, B:87:0x0249, B:89:0x0251, B:91:0x0263, B:92:0x0274, B:93:0x0284, B:95:0x028a, B:97:0x029f, B:96:0x029a, B:168:0x0408, B:169:0x040d, B:75:0x020f, B:130:0x0332, B:131:0x0338, B:133:0x033c, B:135:0x0340, B:137:0x0345, B:139:0x0361, B:141:0x036a, B:170:0x0412, B:171:0x0417, B:145:0x0379, B:147:0x037f, B:148:0x0387, B:150:0x038d, B:151:0x0399, B:153:0x03a1, B:155:0x03af, B:156:0x03bb, B:157:0x03c7, B:159:0x03cd, B:161:0x03e2, B:160:0x03dd, B:172:0x041c, B:162:0x03e5, B:173:0x0421), top: B:184:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0417 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e9  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBoundsChange(Rect rect) {
        int length;
        int i;
        float fFloatValue;
        C52370Pm8 c52370Pm8;
        String strA0N;
        float fFloatValue2;
        float f;
        int i2;
        int size;
        boolean z;
        String strA0u;
        C24750yX.A0G(rect, 0);
        super.onBoundsChange(rect);
        C53765Qac c53765Qac = super.A01;
        if (c53765Qac != null) {
            Context context = this.A07;
            Rect bounds = getBounds();
            C24750yX.A0C(bounds);
            QNX qnx = this.A08;
            int iA04 = AbstractC93754aD.A04(context, qnx, 0);
            AbstractC93754aD.A13(context);
            float[] fArr = QBR.A00;
            C52370Pm8[] c52370Pm8Arr = new C52370Pm8[4];
            float fWidth = bounds.width();
            float fHeight = bounds.height();
            int i3 = 0;
            do {
                float fA00 = PxP.A00(context, fArr[i3]);
                C52370Pm8 c52370Pm82 = new C52370Pm8();
                c52370Pm82.A00 = fA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52370Pm8Arr[i3] = c52370Pm82;
                i3++;
            } while (i3 < 4);
            float f2 = (15.0f * C18O.A08(context).widthPixels) / 1080.0f;
            ArrayList arrayListA0u = AnonymousClass001.A0u(c53765Qac.A01());
            this.A00 = arrayListA0u;
            int iA01 = c53765Qac.A01();
            loop1: for (int i4 = 0; i4 < iA01; i4++) {
                boolean z2 = this.A09;
                MusicLyricsLineModel musicLyricsLineModelA04 = c53765Qac.A04(i4);
                String str = musicLyricsLineModelA04.A03;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C52371Pm9 c52371Pm9 = new C52371Pm9();
                c52371Pm9.A00 = arrayListA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (str != null && (length = str.length()) != 0) {
                    C41852JqX c41852JqX = C41852JqX.A03;
                    boolean zBae = (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C41852JqX.A04 : C41852JqX.A03).A01.Bae(str, length);
                    Random random = new Random(str.hashCode());
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ImmutableList immutableList = musicLyricsLineModelA04.A02;
                    C24750yX.A0C(immutableList);
                    if (z2) {
                        i = 0;
                        while (i < immutableList.size()) {
                            try {
                                MusicLyricsLineWordOffsetsModel musicLyricsLineWordOffsetsModel = (MusicLyricsLineWordOffsetsModel) immutableList.get(i);
                                int i5 = musicLyricsLineWordOffsetsModel.A03;
                                int i6 = musicLyricsLineWordOffsetsModel.A00;
                                if (i5 <= i6) {
                                    z = i6 <= length;
                                }
                                Preconditions.checkArgument(z, StringFormatUtil.formatStrLocaleSafe("bad wordOffsets indices: startIdx: %d, endIdx: %d, phraseText (len:%d): '%s'", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(length), str), new Object[0]);
                                if (i5 == i6) {
                                    strA0u = "";
                                } else {
                                    String strA05 = C24750yX.A05(str, i5, i6 + musicLyricsLineWordOffsetsModel.A02);
                                    Locale locale = Locale.getDefault();
                                    C24750yX.A0C(locale);
                                    strA0u = AbstractC44810L6p.A0u(locale, strA05);
                                }
                                arrayListA0t2.add(strA0u);
                                i++;
                            } catch (Exception e) {
                                e = e;
                                C52665PrH c52665PrH = c53765Qac.A02;
                                C18960nH.A0M("DynamicRevealPhraseLayoutCalculator", "Line Layout Error for songId: %s, title: %s, artist: %s, lineIdx: %d, wordIndex: %d, lineText:'%s'", e, c52665PrH.A04, c52665PrH.A05, c52665PrH.A02, Integer.valueOf(i4), Integer.valueOf(i), str);
                                throw AnonymousClass001.A0U(e);
                            }
                        }
                    } else {
                        try {
                            Locale locale2 = Locale.getDefault();
                            C24750yX.A0C(locale2);
                            String[] strArrSplit = TextUtils.split(AbstractC44810L6p.A0u(locale2, str), " ");
                            Collections.addAll(arrayListA0t2, Arrays.copyOf(strArrSplit, strArrSplit.length));
                            i = 0;
                        } catch (Exception e2) {
                            e = e2;
                            i = 0;
                            C52665PrH c52665PrH2 = c53765Qac.A02;
                            C18960nH.A0M("DynamicRevealPhraseLayoutCalculator", "Line Layout Error for songId: %s, title: %s, artist: %s, lineIdx: %d, wordIndex: %d, lineText:'%s'", e, c52665PrH2.A04, c52665PrH2.A05, c52665PrH2.A02, Integer.valueOf(i4), Integer.valueOf(i), str);
                            throw AnonymousClass001.A0U(e);
                        }
                    }
                    if (arrayListA0t2.isEmpty()) {
                        continue;
                    } else {
                        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                        C52531Poy c52531Poy = new C52531Poy();
                        c52531Poy.A02 = arrayListA0t3;
                        c52531Poy.A01 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        List list = c52371Pm9.A00;
                        list.add(c52531Poy);
                        float fA01 = 0.0f;
                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                        String str2 = (String) AbstractC50863Ofy.A0n(arrayListA0t2, 0);
                        int iNextInt = 3 - random.nextInt(iA04);
                        while (true) {
                            if (iNextInt <= 0) {
                                iNextInt = 0;
                                break;
                            }
                            C52370Pm8 c52370Pm83 = c52370Pm8Arr[iNextInt];
                            if (c52370Pm83 == null) {
                                break loop1;
                            } else if (qnx.A01(str2, c52370Pm83.A00) <= fWidth) {
                                break;
                            } else {
                                iNextInt--;
                            }
                        }
                        float f3 = 0.0f;
                        int i7 = 0;
                        while (i7 < arrayListA0t2.size()) {
                            String strA0N2 = (String) AbstractC50863Ofy.A0n(arrayListA0t2, i7);
                            if (fA01 == 0.0f) {
                                C52370Pm8 c52370Pm84 = c52370Pm8Arr[iNextInt];
                                if (c52370Pm84 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                float f4 = c52370Pm84.A00;
                                C24750yX.A0G(strA0N2, 0);
                                TextPaint textPaint = qnx.A01;
                                float textSize = textPaint.getTextSize();
                                textPaint.setTextSize(f4);
                                int length2 = strA0N2.length();
                                Rect rect2 = qnx.A00;
                                textPaint.getTextBounds(strA0N2, 0, length2, rect2);
                                textPaint.setTextSize(textSize);
                                fA01 += ((float) rect2.left) < 0.0f ? -r14 : 0.0f;
                            }
                            if (fA01 == 0.0f) {
                                if (!z2 && i7 != 0) {
                                    strA0N2 = AbstractC10760Rg.A0N(strA0N2, ' ');
                                }
                                c52370Pm8 = c52370Pm8Arr[iNextInt];
                                if (c52370Pm8 != null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                float f5 = c52370Pm8.A00;
                                float f6 = zBae ? fWidth - fA01 : fA01;
                                C24750yX.A0G(strA0N2, 3);
                                C52785PtL c52785PtL = new C52785PtL();
                                c52785PtL.A01 = f5;
                                c52785PtL.A00 = -1.0f;
                                c52785PtL.A02 = f6;
                                c52785PtL.A03 = -1.0f;
                                c52785PtL.A04 = strA0N2;
                                c52785PtL.A05 = zBae;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t4.add(c52785PtL);
                                C52370Pm8 c52370Pm85 = c52370Pm8Arr[iNextInt];
                                if (c52370Pm85 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                fA01 += qnx.A01(strA0N2, c52370Pm85.A00);
                            } else {
                                if (z2) {
                                    int iA03 = AbstractC44810L6p.A03(strA0N2, 1);
                                    int i8 = 0;
                                    boolean z3 = false;
                                    while (i8 <= iA03) {
                                        int i9 = iA03;
                                        if (!z3) {
                                            i9 = i8;
                                        }
                                        boolean zA1Z = ECH.A1Z(C24750yX.A00(strA0N2.charAt(i9), 32));
                                        if (z3) {
                                            if (!zA1Z) {
                                                break;
                                            } else {
                                                iA03--;
                                            }
                                        } else if (zA1Z) {
                                            i8++;
                                        } else {
                                            z3 = true;
                                        }
                                    }
                                    strA0N = AbstractC93754aD.A0o(iA03, i8, strA0N2);
                                } else {
                                    strA0N = AbstractC10760Rg.A0N(strA0N2, ' ');
                                }
                                C52370Pm8 c52370Pm86 = c52370Pm8Arr[iNextInt];
                                if (c52370Pm86 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                if (fA01 + qnx.A01(strA0N, c52370Pm86.A00) > fWidth) {
                                    fA01 = 0.0f;
                                    if (arrayListA0t4.isEmpty()) {
                                        f = 0.0f;
                                    } else {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        Iterator it = arrayListA0t4.iterator();
                                        while (it.hasNext()) {
                                            sbA0k.append(((C52785PtL) it.next()).A04);
                                        }
                                        String string = sbA0k.toString();
                                        C52370Pm8 c52370Pm87 = c52370Pm8Arr[iNextInt];
                                        if (c52370Pm87 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        float f7 = c52370Pm87.A00;
                                        HashMap map = qnx.A02;
                                        Float fValueOf = Float.valueOf(f7);
                                        Number numberA0j = AbstractC50863Ofy.A0j(fValueOf, map);
                                        if (numberA0j == null) {
                                            fFloatValue2 = QNX.A00(qnx, null, f7);
                                            map.put(fValueOf, Float.valueOf(fFloatValue2));
                                        } else {
                                            fFloatValue2 = numberA0j.floatValue();
                                        }
                                        float fMax = Math.max(fFloatValue2, QNX.A00(qnx, string, f7));
                                        Iterator it2 = arrayListA0t4.iterator();
                                        while (it2.hasNext()) {
                                            C52785PtL c52785PtL2 = (C52785PtL) it2.next();
                                            c52785PtL2.A00 = fMax;
                                            c52785PtL2.A03 = f3;
                                            c52531Poy.A02.add(c52785PtL2);
                                        }
                                        arrayListA0t4.clear();
                                        f = fMax + f2;
                                        f3 += f;
                                    }
                                    if (f3 + f > fHeight) {
                                        int i10 = i7 - 1;
                                        if (i7 == 0) {
                                            i10 = 0;
                                        }
                                        if (immutableList.isEmpty() || !z2) {
                                            int i11 = musicLyricsLineModelA04.A00 - musicLyricsLineModelA04.A01;
                                            i2 = musicLyricsLineModelA04.A01;
                                            size = (int) (((i10 + 1) / arrayListA0t2.size()) * i11);
                                        } else {
                                            i2 = ((MusicLyricsLineWordOffsetsModel) immutableList.get(i10)).A01;
                                            size = musicLyricsLineModelA04.A01;
                                        }
                                        c52531Poy.A00 = i2 + size;
                                        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                        c52531Poy = new C52531Poy();
                                        c52531Poy.A02 = arrayListA0t5;
                                        c52531Poy.A01 = i7;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        list.add(c52531Poy);
                                        i7--;
                                        iNextInt = 3 - random.nextInt(iA04);
                                        while (true) {
                                            if (iNextInt <= 0) {
                                                iNextInt = 0;
                                                break;
                                            }
                                            C52370Pm8 c52370Pm88 = c52370Pm8Arr[iNextInt];
                                            if (c52370Pm88 == null) {
                                                throw AnonymousClass001.A0P("Required value was null.");
                                            }
                                            if (qnx.A01(str2, c52370Pm88.A00) <= fWidth) {
                                                break;
                                            } else {
                                                iNextInt--;
                                            }
                                        }
                                        f3 = 0.0f;
                                    } else {
                                        int iNextInt2 = random.nextInt(4);
                                        while (true) {
                                            if (iNextInt2 <= 0) {
                                                iNextInt2 = 0;
                                                break;
                                            }
                                            if (iNextInt2 != iNextInt) {
                                                C52370Pm8 c52370Pm89 = c52370Pm8Arr[iNextInt2];
                                                if (c52370Pm89 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                if (qnx.A01(strA0N2, c52370Pm89.A00) <= fWidth) {
                                                    break;
                                                }
                                            }
                                            iNextInt2--;
                                        }
                                        iNextInt = iNextInt2;
                                        if (!z2) {
                                            strA0N2 = AbstractC10760Rg.A0N(strA0N2, ' ');
                                        }
                                        c52370Pm8 = c52370Pm8Arr[iNextInt];
                                        if (c52370Pm8 != null) {
                                        }
                                    }
                                }
                            }
                            i7++;
                        }
                        if (!arrayListA0t4.isEmpty()) {
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            Iterator it3 = arrayListA0t4.iterator();
                            while (it3.hasNext()) {
                                sbA0k2.append(((C52785PtL) it3.next()).A04);
                            }
                            String string2 = sbA0k2.toString();
                            C52370Pm8 c52370Pm810 = c52370Pm8Arr[iNextInt];
                            if (c52370Pm810 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            float f8 = c52370Pm810.A00;
                            HashMap map2 = qnx.A02;
                            Float fValueOf2 = Float.valueOf(f8);
                            Number numberA0j2 = AbstractC50863Ofy.A0j(fValueOf2, map2);
                            if (numberA0j2 == null) {
                                fFloatValue = QNX.A00(qnx, null, f8);
                                map2.put(fValueOf2, Float.valueOf(fFloatValue));
                            } else {
                                fFloatValue = numberA0j2.floatValue();
                            }
                            float fMax2 = Math.max(fFloatValue, QNX.A00(qnx, string2, f8));
                            Iterator it4 = arrayListA0t4.iterator();
                            while (it4.hasNext()) {
                                C52785PtL c52785PtL3 = (C52785PtL) it4.next();
                                c52785PtL3.A00 = fMax2;
                                c52785PtL3.A03 = f3;
                                c52531Poy.A02.add(c52785PtL3);
                            }
                            arrayListA0t4.clear();
                        }
                        c52531Poy.A00 = musicLyricsLineModelA04.A00;
                    }
                }
                arrayListA0u.add(c52371Pm9);
            }
        }
    }
}
