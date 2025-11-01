package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.util.SparseIntArray;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.QnS */
/* loaded from: classes10.dex */
public final class C54062QnS {
    public static SparseIntArray A00;
    public static SparseIntArray A01;
    public static SparseIntArray A02;
    public static final List A0Q = AbstractC16250gj.A1H(-144548, -14272);
    public static final int A0O = Color.rgb(255, 255, 255);
    public static final int A03 = Color.rgb(0, 0, 0);
    public static final int A07 = Color.rgb(94, 213, 255);
    public static final int A0B = Color.rgb(136, 191, 75);
    public static final int A0N = Color.rgb(248, 226, 76);
    public static final int A0J = Color.rgb(249, 203, 209);
    public static final int A0L = Color.rgb(248, 61, 61);
    public static final int A0F = Color.rgb(251, 62, 160);
    public static final int A0E = Color.rgb(220, 211, 239);
    public static final int A0H = Color.rgb(43, 69, 124);
    public static final int A0M = Color.rgb(88, 59, 154);
    public static final int A0K = Color.rgb(148, 31, 177);
    public static final int A04 = Color.rgb(41, 134, 174);
    public static final int A0C = Color.rgb(202, 237, 248);
    public static final int A0G = Color.rgb(185, 252, 203);
    public static final int A0I = Color.rgb(244, 146, 58);
    public static final int A09 = Color.rgb(241, 196, 58);
    public static final int A06 = Color.rgb(247, 114, 74);
    public static final int A05 = Color.rgb(112, 41, 41);
    public static final int A08 = Color.rgb(78, 86, 101);
    public static final int A0A = Color.rgb(142, 147, 156);
    public static final int A0D = Color.rgb(206, 208, 212);
    public static final ArrayList A0P = new Rd2(1);
    public static final Map A0R = new LGT(5);

    public static final double A00(double d) {
        return d > 0.03928d ? Math.pow((d + 0.054999999701976776d) / 1.0549999475479126d, 2.4d) : d / 12.92d;
    }

    public static final int A01(int i, int i2, int i3, int i4) {
        if (i3 >= i4) {
            throw C18N.A0k();
        }
        float[] fArr = new float[3];
        float[] fArr2 = {0.0f, f - (f * (f / f)), f - (f * f)};
        AbstractC43351vP.A09(i, fArr2);
        AbstractC43351vP.A09(i2, fArr);
        float f = fArr2[1];
        float f2 = f - fArr[1];
        float f3 = fArr2[2];
        float f4 = i4 - 1;
        float f5 = (f3 - fArr[2]) / f4;
        float f6 = i3;
        return AbstractC43351vP.A07(fArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a1, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A03(), 72340378980127550L) != false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int A02(int i, boolean z) {
        float[] fArr = new float[3];
        AbstractC43351vP.A09(i, fArr);
        if (i != -16777216) {
            if (i == -1) {
                return -16777216;
            }
            switch (i) {
                case -13068304:
                case -1245165:
                case -1226410:
                case -1210994:
                case -508611:
                case -160462:
                    C1BN.A0A();
                    break;
                default:
                    fArr[2] = 1.0f - ((1.0f - fArr[2]) / 9.0f);
                    float fA00 = (float) ((A00(Color.red(i) / 255.0d) * 0.2126d) + (A00(Color.green(i) / 255.0d) * 0.7152d) + (A00(Color.blue(i) / 255.0d) * 0.0722d));
                    if (!z) {
                        double d = fA00 + 0.05d;
                        if (d / 0.05d > 1.05d / d) {
                        }
                    } else if (fA00 > 0.45d) {
                        if (!AbstractC50864Ofz.A1Y(i | (-16777216), A0Q)) {
                            fArr[1] = 0.1f;
                            fArr[2] = fArr[2] - 0.85f;
                        }
                    }
                    return AbstractC43351vP.A07(fArr);
            }
        }
        return -1;
    }

    public static final ImmutableList A03(Context context, boolean z) throws Resources.NotFoundException {
        C24750yX.A0G(context, 1);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (z) {
            Iterator itA0z = C18N.A0z(A0P);
            while (itA0z.hasNext()) {
                int iA01 = AnonymousClass001.A01(C18N.A0o(itA0z));
                Number number = (Number) AbstractC93744aC.A0h(A0R, iA01);
                int iIntValue = number != null ? number.intValue() : 2132020222;
                String strA0k = AbstractC93744aC.A0k(context.getResources(), iIntValue);
                String string = iIntValue != 2132020222 ? context.getResources().getString(2132020169, strA0k) : strA0k;
                C24750yX.A0F(string);
                builder.add((Object) new C53463QIm(iA01, string, strA0k));
            }
        } else {
            builder.add((Object) new C53463QIm(A0O, A04(context, C0RG.A00), null));
            A05(context, builder, C0RG.A01, A03);
            A05(context, builder, C0RG.A0C, A07);
            A05(context, builder, C0RG.A0N, A0B);
            A05(context, builder, C0RG.A0Y, A0N);
            A05(context, builder, C0RG.A0j, A0J);
            A05(context, builder, C0RG.A0u, A0L);
            A05(context, builder, C0RG.A15, A0F);
            A05(context, builder, C0RG.A1G, A0E);
            A05(context, builder, C0RG.A1O, A0H);
            A05(context, builder, C0RG.A02, A0M);
            A05(context, builder, C0RG.A03, A0K);
            A05(context, builder, C0RG.A04, A04);
            A05(context, builder, C0RG.A05, A0C);
            A05(context, builder, C0RG.A06, A0G);
            A05(context, builder, C0RG.A07, A0I);
            A05(context, builder, C0RG.A08, A09);
            A05(context, builder, C0RG.A09, A06);
            A05(context, builder, C0RG.A0A, A05);
            A05(context, builder, C0RG.A0B, A08);
            A05(context, builder, C0RG.A0D, A0A);
            A05(context, builder, C0RG.A0E, A0D);
        }
        return C1C4.A01(builder);
    }

    public static final String A04(Context context, Integer num) {
        int i;
        C24750yX.A0G(num, 1);
        switch (num.intValue()) {
            case 0:
                i = 2132019427;
                break;
            case 1:
                i = 2132019407;
                break;
            case 2:
                i = 2132019411;
                break;
            case 3:
                i = 2132019415;
                break;
            case 4:
                i = 2132019428;
                break;
            case 5:
                i = 2132019423;
                break;
            case 6:
                i = 2132019425;
                break;
            case 7:
                i = 2132019419;
                break;
            case 8:
                i = 2132019418;
                break;
            case 9:
                i = 2132019421;
                break;
            case 10:
                i = 2132019426;
                break;
            case 11:
                i = 2132019424;
                break;
            case 12:
                i = 2132019408;
                break;
            case 13:
                i = 2132019416;
                break;
            case 14:
                i = 2132019420;
                break;
            case 15:
                i = 2132019422;
                break;
            case 16:
                i = 2132019413;
                break;
            case 17:
                i = 2132019410;
                break;
            case 18:
                i = 2132019409;
                break;
            case 19:
                i = 2132019412;
                break;
            case 20:
                i = 2132019414;
                break;
            default:
                i = 2132019417;
                break;
        }
        return AbstractC93744aC.A0k(context.getResources(), i);
    }

    public static void A05(Context context, ImmutableList.Builder builder, Integer num, int i) {
        builder.add((Object) new C53463QIm(i, A04(context, num), null));
    }
}
