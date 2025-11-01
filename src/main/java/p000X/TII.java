package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TextAppearanceSpan;
import android.text.style.TypefaceSpan;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TII {
    public static Pair A00(Spanned spanned, Object obj) {
        return new Pair(Integer.valueOf(spanned.getSpanStart(obj)), Integer.valueOf(spanned.getSpanEnd(obj)));
    }

    public static List A01(Layout layout, NMM nmm, CharSequence charSequence, Collection collection, int i, int i2) {
        if (!(charSequence instanceof Spanned)) {
            return Collections.emptyList();
        }
        Spanned spanned = (Spanned) charSequence;
        C57265Sjy c57265Sjy = new C57265Sjy();
        c57265Sjy.A05 = AnonymousClass001.A0t();
        c57265Sjy.A04 = nmm;
        c57265Sjy.A03 = spanned;
        c57265Sjy.A02 = layout;
        c57265Sjy.A00 = i;
        c57265Sjy.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int length = spanned.length();
        float fA05 = AbstractC36438HSt.A05(nmm.A0X().getContext());
        for (ClickableSpan clickableSpan : (ClickableSpan[]) spanned.getSpans(0, length, ClickableSpan.class)) {
            Pair pairA00 = A00(spanned, clickableSpan);
            Context context = nmm.A0X().getContext();
            SMO smo = new SMO(clickableSpan);
            smo.A01 = layout;
            smo.A00 = context;
            smo.A02 = clickableSpan;
            c57265Sjy.A00(pairA00, smo);
        }
        TEF tef = nmm.A0c().A0u().A00;
        for (TextAppearanceSpan textAppearanceSpan : (TextAppearanceSpan[]) spanned.getSpans(0, length, TextAppearanceSpan.class)) {
            Pair pairA002 = A00(spanned, textAppearanceSpan);
            View viewA0X = nmm.A0X();
            SMR smr = new SMR(textAppearanceSpan);
            smr.A01 = textAppearanceSpan;
            smr.A00 = fA05;
            smr.A02 = viewA0X;
            smr.A03 = tef;
            c57265Sjy.A00(pairA002, smr);
        }
        for (ForegroundColorSpan foregroundColorSpan : (ForegroundColorSpan[]) spanned.getSpans(0, length, ForegroundColorSpan.class)) {
            Pair pairA003 = A00(spanned, foregroundColorSpan);
            SMJ smj = new SMJ(foregroundColorSpan);
            smj.A00 = foregroundColorSpan;
            c57265Sjy.A00(pairA003, smj);
        }
        for (BackgroundColorSpan backgroundColorSpan : (BackgroundColorSpan[]) spanned.getSpans(0, length, BackgroundColorSpan.class)) {
            Pair pairA004 = A00(spanned, backgroundColorSpan);
            SMI smi = new SMI(backgroundColorSpan);
            smi.A00 = backgroundColorSpan;
            c57265Sjy.A00(pairA004, smi);
        }
        for (AbsoluteSizeSpan absoluteSizeSpan : (AbsoluteSizeSpan[]) spanned.getSpans(0, length, AbsoluteSizeSpan.class)) {
            Pair pairA005 = A00(spanned, absoluteSizeSpan);
            SMN smn = new SMN(absoluteSizeSpan);
            smn.A01 = absoluteSizeSpan;
            smn.A00 = fA05;
            c57265Sjy.A00(pairA005, smn);
        }
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) spanned.getSpans(0, length, RelativeSizeSpan.class)) {
            Pair pairA006 = A00(spanned, relativeSizeSpan);
            SMP smp = new SMP(relativeSizeSpan);
            smp.A02 = relativeSizeSpan;
            smp.A00 = fA05;
            smp.A01 = layout;
            c57265Sjy.A00(pairA006, smp);
        }
        for (TypefaceSpan typefaceSpan : (TypefaceSpan[]) spanned.getSpans(0, length, TypefaceSpan.class)) {
            Pair pairA007 = A00(spanned, typefaceSpan);
            Context context2 = nmm.A0X().getContext();
            SMQ smq = new SMQ(typefaceSpan);
            smq.A02 = typefaceSpan;
            smq.A00 = context2;
            smq.A01 = layout;
            smq.A03 = tef;
            c57265Sjy.A00(pairA007, smq);
        }
        for (StyleSpan styleSpan : (StyleSpan[]) spanned.getSpans(0, length, StyleSpan.class)) {
            Pair pairA008 = A00(spanned, styleSpan);
            SMK smk = new SMK(styleSpan);
            smk.A00 = styleSpan;
            c57265Sjy.A00(pairA008, smk);
        }
        if (collection != null && !collection.isEmpty()) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Sfc sfc = (Sfc) it.next();
                c57265Sjy.A00(sfc.A00, sfc.A01);
            }
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (C58376TCc c58376TCc : c57265Sjy.A05) {
            List list = c58376TCc.A02;
            Pair pair = new Pair(Integer.valueOf(c58376TCc.A01), Integer.valueOf(c58376TCc.A00));
            Layout layout2 = c57265Sjy.A02;
            int i3 = c57265Sjy.A00;
            int i4 = c57265Sjy.A01;
            Spanned spanned2 = c57265Sjy.A03;
            C59563TsS c59563TsS = new C59563TsS();
            c59563TsS.A05 = list;
            c59563TsS.A04 = pair;
            c59563TsS.A02 = layout2;
            c59563TsS.A00 = i3;
            c59563TsS.A01 = i4;
            c59563TsS.A03 = spanned2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(c59563TsS);
            arrayListA0t2.add(c59563TsS);
        }
        if (!arrayListA0t2.isEmpty()) {
            Spanned spanned3 = c57265Sjy.A03;
            int length2 = spanned3.length();
            Collections.sort(arrayListA0t2);
            Iterator it2 = arrayListA0t2.iterator();
            C59563TsS c59563TsS2 = null;
            while (true) {
                if (it2.hasNext()) {
                    C59563TsS c59563TsS3 = (C59563TsS) it2.next();
                    int iA07 = AbstractC50864Ofz.A07(c59563TsS3.A04);
                    int iA06 = (c59563TsS2 == null ? -1 : AbstractC50864Ofz.A06(c59563TsS2.A04)) + 1;
                    while (iA06 < length2 && !Character.isLetterOrDigit(spanned3.charAt(iA06))) {
                        iA06++;
                    }
                    if (iA07 > iA06) {
                        break;
                    }
                    c59563TsS2 = c59563TsS3;
                } else if (c59563TsS2 != null) {
                    int iA062 = AbstractC50864Ofz.A06(c59563TsS2.A04) + 1;
                    while (iA062 < length2 && !Character.isLetterOrDigit(spanned3.charAt(iA062))) {
                        iA062++;
                    }
                    if (iA062 >= length2 - 1) {
                        c57265Sjy.A04.A0i().remove(SUN.TEXT);
                    }
                }
            }
        }
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        int iA09 = 0;
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spanned.getSpans(0, spanned.length(), ClickableSpan.class);
        int length3 = clickableSpanArr.length;
        while (iA09 < length3) {
            ClickableSpan clickableSpan2 = clickableSpanArr[iA09];
            List listSingletonList = Collections.singletonList(new SMH(clickableSpan2));
            Pair pair2 = new Pair(Integer.valueOf(spanned.getSpanStart(clickableSpan2)), Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
            SMS sms = new SMS();
            sms.A05 = listSingletonList;
            sms.A04 = pair2;
            sms.A02 = layout;
            sms.A00 = i;
            sms.A01 = i2;
            sms.A03 = spanned;
            iA09 = ECK.A09(sms, arrayListA0t3, iA09);
        }
        arrayListA0t.addAll(arrayListA0t3);
        return arrayListA0t;
    }
}
