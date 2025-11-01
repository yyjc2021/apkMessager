package com.meta.metaai.coreux.richresponse.inlineentity;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import p000X.AbstractC08010Dg;
import p000X.AbstractC11090Sv;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC40254J6r;
import p000X.AbstractC41987JtI;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C155057Ma;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C37181Hjz;
import p000X.C40344JAn;
import p000X.C43302Kck;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44491KxY;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RichResponseLatexInlineEntitySpanHandler implements InterfaceC44491KxY {
    public int A00;
    public int A01;

    public RichResponseLatexInlineEntitySpanHandler(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static final int A00(C155057Ma c155057Ma) {
        C24750yX.A0G(c155057Ma, 0);
        Float f = c155057Ma.A00.A01;
        if (f == null) {
            return 1;
        }
        int iFloatValue = (int) f.floatValue();
        if (Integer.valueOf(iFloatValue) == null || iFloatValue <= 0) {
            return 1;
        }
        return iFloatValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Context context, SpannableStringBuilder spannableStringBuilder, RichResponseLatexInlineEntitySpanHandler richResponseLatexInlineEntitySpanHandler, C155057Ma c155057Ma, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        C43302Kck c43302Kck;
        int iA00;
        int iIntValue;
        int iA002;
        int iIntValue2;
        int iA003;
        int i4 = i;
        int i5 = i2;
        int i6 = i3;
        if (interfaceC09350Kg instanceof C43302Kck) {
            c43302Kck = (C43302Kck) interfaceC09350Kg;
            int i7 = c43302Kck.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c43302Kck.label = i7 - Integer.MIN_VALUE;
            } else {
                c43302Kck = new C43302Kck(richResponseLatexInlineEntitySpanHandler, interfaceC09350Kg);
            }
        }
        Object objA03 = c43302Kck.result;
        C0AY c0ay = C0AY.A02;
        int i8 = c43302Kck.label;
        if (i8 == 0) {
            C0AX.A01(objA03);
            iA00 = 0 / A00(c155057Ma);
            C24750yX.A0G(c155057Ma, 0);
            Integer num = c155057Ma.A00.A04;
            if (num == null || (iIntValue = num.intValue()) <= 0) {
                iIntValue = 1;
            }
            iA002 = (iIntValue * richResponseLatexInlineEntitySpanHandler.A00) / A00(c155057Ma);
            Integer num2 = c155057Ma.A00.A03;
            if (num2 == null || (iIntValue2 = num2.intValue()) <= 0) {
                iIntValue2 = 1;
            }
            iA003 = (iIntValue2 * richResponseLatexInlineEntitySpanHandler.A00) / A00(c155057Ma);
            c43302Kck.L$0 = richResponseLatexInlineEntitySpanHandler;
            c43302Kck.L$1 = context;
            c43302Kck.L$2 = spannableStringBuilder;
            c43302Kck.I$0 = i4;
            c43302Kck.I$1 = i5;
            c43302Kck.I$2 = i6;
            c43302Kck.I$3 = iA00;
            c43302Kck.I$4 = iA002;
            c43302Kck.I$5 = iA003;
            c43302Kck.label = 1;
            C40344JAn c40344JAn = c155057Ma.A00;
            String strValueOf = String.valueOf(c40344JAn.A00);
            Long l = c40344JAn.A05;
            objA03 = AbstractC41987JtI.A03(context, strValueOf, c43302Kck, l != null ? l.longValue() : AbstractC08010Dg.A01.A08());
            if (objA03 == c0ay) {
                return c0ay;
            }
        } else {
            if (i8 != 1) {
                throw AnonymousClass001.A0N();
            }
            iA003 = c43302Kck.I$5;
            iA002 = c43302Kck.I$4;
            iA00 = c43302Kck.I$3;
            i6 = c43302Kck.I$2;
            i5 = c43302Kck.I$1;
            i4 = c43302Kck.I$0;
            spannableStringBuilder = (SpannableStringBuilder) c43302Kck.L$2;
            context = (Context) c43302Kck.L$1;
            richResponseLatexInlineEntitySpanHandler = (RichResponseLatexInlineEntitySpanHandler) c43302Kck.L$0;
            C0AX.A01(objA03);
        }
        Bitmap bitmap = (Bitmap) objA03;
        if (bitmap != null) {
            AbstractC11090Sv.A00(bitmap);
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iA002, iA003, true);
            C24750yX.A0C(bitmapCreateScaledBitmap);
            Integer numA0k = AbstractC22352AkD.A0k(richResponseLatexInlineEntitySpanHandler.A01);
            C24750yX.A0G(context, 1);
            C37181Hjz c37181Hjz = new C37181Hjz(context, bitmapCreateScaledBitmap, 0);
            c37181Hjz.A00 = iA00;
            int iIntValue3 = numA0k.intValue();
            Paint paintA0U = AbstractC36435HSq.A0U();
            AbstractC36437HSs.A1F(paintA0U, PorterDuff.Mode.SRC_IN, iIntValue3);
            c37181Hjz.A01 = paintA0U;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannableStringBuilder.setSpan(c37181Hjz, i4, i5, i6);
        }
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC44491KxY
    public /* bridge */ /* synthetic */ Object BPo(Context context, SpannableStringBuilder spannableStringBuilder, AbstractC40254J6r abstractC40254J6r, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        Object objA01 = A01(context, spannableStringBuilder, this, (C155057Ma) abstractC40254J6r, interfaceC09350Kg, i, i2, 17);
        return objA01 != C0AY.A02 ? C0Es.A00 : objA01;
    }

    @Override // p000X.InterfaceC44491KxY
    public /* bridge */ /* synthetic */ void BQK(SpannableStringBuilder spannableStringBuilder, AbstractC40254J6r abstractC40254J6r, int i, int i2) {
        C18P.A1I(spannableStringBuilder, abstractC40254J6r);
    }
}
