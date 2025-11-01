package com.meta.metaai.coreux.richresponse.inlineentity;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import p000X.AbstractC165607oQ;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC40254J6r;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C09T;
import p000X.C09U;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C10610Qo;
import p000X.C155057Ma;
import p000X.C155067Mb;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C40304J8z;
import p000X.C43298Kcg;
import p000X.C7MY;
import p000X.C7MZ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44491KxY;
import p000X.KLY;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RichResponseInlineEntityManagerImpl {
    public final InterfaceC44491KxY A00;
    public final InterfaceC44491KxY A01;
    public final InterfaceC44491KxY A02;
    public final InterfaceC44491KxY A03;

    public /* synthetic */ RichResponseInlineEntityManagerImpl(InterfaceC44491KxY interfaceC44491KxY, InterfaceC44491KxY interfaceC44491KxY2, InterfaceC44491KxY interfaceC44491KxY3, int i) {
        interfaceC44491KxY = (i & 2) != 0 ? new KLY(0) : interfaceC44491KxY;
        interfaceC44491KxY2 = (i & 4) != 0 ? new KLY(1) : interfaceC44491KxY2;
        KLY kly = new KLY(2);
        interfaceC44491KxY3 = (i & 16) != 0 ? new KLY(3) : interfaceC44491KxY3;
        C18O.A1L(interfaceC44491KxY, 2, interfaceC44491KxY2);
        C24750yX.A0G(interfaceC44491KxY3, 5);
        this.A02 = interfaceC44491KxY;
        this.A00 = interfaceC44491KxY2;
        this.A03 = kly;
        this.A01 = interfaceC44491KxY3;
    }

    private final void A00(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence, C10610Qo c10610Qo, int i) {
        int spanStart;
        int i2 = c10610Qo != null ? c10610Qo.A02().A01 + 1 : 0;
        if (i2 < i) {
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append(charSequence.subSequence(i2, i));
            if (charSequence instanceof Spannable) {
                Spanned spanned = (Spanned) charSequence;
                int length2 = charSequence.length() - 1;
                if (i > length2) {
                    i = length2;
                }
                C09U c09uA00 = C09T.A00(spanned.getSpans(i2, i, Object.class));
                while (c09uA00.hasNext()) {
                    Object next = c09uA00.next();
                    if (spanned.getSpanStart(next) < i2 && (spanStart = spannableStringBuilder.getSpanStart(next)) >= 0) {
                        int spanEnd = (spanned.getSpanEnd(next) - i2) + length;
                        int length3 = spannableStringBuilder.length() - 1;
                        if (spanEnd > length3) {
                            spanEnd = length3;
                        }
                        spannableStringBuilder.setSpan(next, spanStart, spanEnd, spanned.getSpanFlags(next));
                    }
                }
            }
        }
    }

    public CharSequence A01(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A("");
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C10610Qo c10610Qo = null;
        Iterator it = AbstractC22352AkD.A0y(AbstractC93724aA.A00(515)).A05(charSequence).iterator();
        while (true) {
            C10610Qo c10610Qo2 = c10610Qo;
            if (!it.hasNext()) {
                break;
            }
            c10610Qo = (C10610Qo) it.next();
            A00(spannableStringBuilderA0A, charSequence, c10610Qo2, c10610Qo.A02().A00);
            String strA01 = AbstractC22352AkD.A0y("[{}/]").A01(c10610Qo.A00(), "");
            if (AbstractC18130li.A0V(c10610Qo.A00(), "/", false)) {
                Number number = (Number) linkedHashMapA10.remove(strA01);
                if (number != null) {
                    int iIntValue = number.intValue();
                    C40304J8z c40304J8z = new C40304J8z();
                    c40304J8z.A00 = strA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    spannableStringBuilderA0A.setSpan(c40304J8z, iIntValue, spannableStringBuilderA0A.length(), 17);
                }
            } else {
                C18N.A1N(strA01, linkedHashMapA10, spannableStringBuilderA0A.length());
            }
        }
        if (c10610Qo == null) {
            return charSequence;
        }
        A00(spannableStringBuilderA0A, charSequence, c10610Qo, charSequence.length());
        return spannableStringBuilderA0A;
    }

    public CharSequence A02(CharSequence charSequence, List list) {
        Object next;
        InterfaceC44491KxY interfaceC44491KxY;
        boolean zA1Y = AbstractC22357AkI.A1Y(list);
        if (list.isEmpty()) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequence);
        Object[] spans = spannableStringBuilderA0A.getSpans(zA1Y ? 1 : 0, spannableStringBuilderA0A.length(), C40304J8z.class);
        C24750yX.A0C(spans);
        for (Object obj : spans) {
            C40304J8z c40304J8z = (C40304J8z) obj;
            int spanStart = spannableStringBuilderA0A.getSpanStart(c40304J8z);
            int spanEnd = spannableStringBuilderA0A.getSpanEnd(c40304J8z);
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C24750yX.areEqual(((AbstractC40254J6r) next).A00(), c40304J8z.A00)) {
                    break;
                }
            }
            AbstractC40254J6r abstractC40254J6r = (AbstractC40254J6r) next;
            if (abstractC40254J6r != null) {
                if (abstractC40254J6r instanceof C7MZ) {
                    interfaceC44491KxY = this.A01;
                } else if (abstractC40254J6r instanceof C155057Ma) {
                    interfaceC44491KxY = this.A02;
                } else if (abstractC40254J6r instanceof C7MY) {
                    interfaceC44491KxY = this.A00;
                } else {
                    if (!(abstractC40254J6r instanceof C155067Mb)) {
                        throw C18N.A16();
                    }
                    interfaceC44491KxY = this.A03;
                }
                interfaceC44491KxY.BQK(spannableStringBuilderA0A, abstractC40254J6r, spanStart, spanEnd);
            }
        }
        return spannableStringBuilderA0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008d -> B:47:0x0120). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b3 -> B:47:0x0120). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A03(Context context, CharSequence charSequence, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C43298Kcg c43298Kcg;
        SpannableStringBuilder spannableStringBuilderA0A;
        int i;
        Object[] spans;
        int length;
        RichResponseInlineEntityManagerImpl richResponseInlineEntityManagerImpl;
        Object next;
        InterfaceC44491KxY interfaceC44491KxY;
        C43298Kcg c43298Kcg2;
        SpannableStringBuilder spannableStringBuilder;
        AbstractC40254J6r abstractC40254J6r;
        InterfaceC44491KxY interfaceC44491KxY2;
        Context context2 = context;
        List list2 = list;
        if (interfaceC09350Kg instanceof C43298Kcg) {
            c43298Kcg = (C43298Kcg) interfaceC09350Kg;
            int i2 = c43298Kcg.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c43298Kcg.label = i2 - Integer.MIN_VALUE;
            } else {
                c43298Kcg = new C43298Kcg(this, interfaceC09350Kg);
            }
        }
        Object obj = c43298Kcg.result;
        C0AY c0ay = C0AY.A02;
        int i3 = c43298Kcg.label;
        if (i3 == 0) {
            C0AX.A01(obj);
            if (list2.isEmpty()) {
                return charSequence;
            }
            spannableStringBuilderA0A = AbstractC165607oQ.A0A(charSequence);
            i = 0;
            spans = spannableStringBuilderA0A.getSpans(0, spannableStringBuilderA0A.length(), C40304J8z.class);
            C24750yX.A0C(spans);
            length = spans.length;
            richResponseInlineEntityManagerImpl = this;
            if (i < length) {
            }
        } else {
            if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4 && i3 != 5) {
                throw AnonymousClass001.A0N();
            }
            length = c43298Kcg.I$1;
            i = c43298Kcg.I$0;
            spans = (Object[]) c43298Kcg.L$4;
            spannableStringBuilderA0A = (SpannableStringBuilder) c43298Kcg.L$3;
            list2 = (List) c43298Kcg.L$2;
            context2 = (Context) c43298Kcg.L$1;
            richResponseInlineEntityManagerImpl = (RichResponseInlineEntityManagerImpl) c43298Kcg.L$0;
            C0AX.A01(obj);
            i++;
            if (i < length) {
                C40304J8z c40304J8z = (C40304J8z) spans[i];
                int spanStart = spannableStringBuilderA0A.getSpanStart(c40304J8z);
                int spanEnd = spannableStringBuilderA0A.getSpanEnd(c40304J8z);
                spannableStringBuilderA0A.removeSpan(c40304J8z);
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C24750yX.areEqual(((AbstractC40254J6r) next).A00(), c40304J8z.A00)) {
                        break;
                    }
                }
                AbstractC40254J6r abstractC40254J6r2 = (AbstractC40254J6r) next;
                if (abstractC40254J6r2 != null) {
                    if (abstractC40254J6r2 instanceof C7MZ) {
                        InterfaceC44491KxY interfaceC44491KxY3 = richResponseInlineEntityManagerImpl.A01;
                        c43298Kcg.L$0 = richResponseInlineEntityManagerImpl;
                        c43298Kcg.L$1 = context2;
                        c43298Kcg.L$2 = list2;
                        c43298Kcg.L$3 = spannableStringBuilderA0A;
                        c43298Kcg.L$4 = spans;
                        c43298Kcg.I$0 = i;
                        c43298Kcg.I$1 = length;
                        c43298Kcg.label = 1;
                        c43298Kcg2 = c43298Kcg;
                        spannableStringBuilder = spannableStringBuilderA0A;
                        abstractC40254J6r = abstractC40254J6r2;
                        interfaceC44491KxY2 = interfaceC44491KxY3;
                    } else {
                        if (abstractC40254J6r2 instanceof C155057Ma) {
                            interfaceC44491KxY = richResponseInlineEntityManagerImpl.A02;
                            c43298Kcg.L$0 = richResponseInlineEntityManagerImpl;
                            c43298Kcg.L$1 = context2;
                            c43298Kcg.L$2 = list2;
                            c43298Kcg.L$3 = spannableStringBuilderA0A;
                            c43298Kcg.L$4 = spans;
                            c43298Kcg.I$0 = i;
                            c43298Kcg.I$1 = length;
                            c43298Kcg.label = 2;
                        } else if (abstractC40254J6r2 instanceof C7MY) {
                            interfaceC44491KxY = richResponseInlineEntityManagerImpl.A00;
                            c43298Kcg.L$0 = richResponseInlineEntityManagerImpl;
                            c43298Kcg.L$1 = context2;
                            c43298Kcg.L$2 = list2;
                            c43298Kcg.L$3 = spannableStringBuilderA0A;
                            c43298Kcg.L$4 = spans;
                            c43298Kcg.I$0 = i;
                            c43298Kcg.I$1 = length;
                            c43298Kcg.label = 3;
                        } else {
                            if (!(abstractC40254J6r2 instanceof C155067Mb)) {
                                throw C18N.A16();
                            }
                            interfaceC44491KxY = richResponseInlineEntityManagerImpl.A03;
                            c43298Kcg.L$0 = richResponseInlineEntityManagerImpl;
                            c43298Kcg.L$1 = context2;
                            c43298Kcg.L$2 = list2;
                            c43298Kcg.L$3 = spannableStringBuilderA0A;
                            c43298Kcg.L$4 = spans;
                            c43298Kcg.I$0 = i;
                            c43298Kcg.I$1 = length;
                            c43298Kcg.label = 4;
                        }
                        c43298Kcg2 = c43298Kcg;
                        spannableStringBuilder = spannableStringBuilderA0A;
                        abstractC40254J6r = abstractC40254J6r2;
                        interfaceC44491KxY2 = interfaceC44491KxY;
                    }
                    if (interfaceC44491KxY2.BPo(context2, spannableStringBuilder, abstractC40254J6r, c43298Kcg2, spanStart, spanEnd) == c0ay) {
                        return c0ay;
                    }
                }
                i++;
                if (i < length) {
                    return spannableStringBuilderA0A;
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RichResponseInlineEntityManagerImpl() {
        InterfaceC44491KxY interfaceC44491KxY = null;
        this(interfaceC44491KxY, interfaceC44491KxY, interfaceC44491KxY, 31);
    }
}
