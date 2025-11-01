package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5vQ */
/* loaded from: classes4.dex */
public final class C125465vQ implements InterfaceC44353KvG {
    public final C125455vP A00;
    public final C125475vR A01;
    public final Integer A02;

    public C125465vQ(Context context, C53762aQ c53762aQ, C125455vP c125455vP, InterfaceC77103i2 interfaceC77103i2, Integer num) {
        C24750yX.A0G(context, 2);
        C24750yX.A0G(c125455vP, 3);
        C24750yX.A0G(num, 4);
        C24750yX.A0G(c53762aQ, 5);
        this.A00 = c125455vP;
        this.A02 = num;
        this.A01 = new C125475vR(context, c53762aQ, interfaceC77103i2);
    }

    private final StaticLayout A00(Layout.Alignment alignment, TextPaint textPaint, List list, int i) {
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!z) {
                sb.append("\n");
            }
            sb.append(str);
            z = false;
        }
        C125475vR c125475vR = this.A01;
        String string = sb.toString();
        int textSize = (int) textPaint.getTextSize();
        SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(string);
        InterfaceC77103i2 interfaceC77103i2 = c125475vR.A01;
        if (interfaceC77103i2 != null) {
            C24750yX.A0F(spannableStringBuilderValueOf);
            interfaceC77103i2.A7c(spannableStringBuilderValueOf, textSize);
        }
        C24750yX.A0F(spannableStringBuilderValueOf);
        return new StaticLayout(spannableStringBuilderValueOf, 0, spannableStringBuilderValueOf.length(), textPaint, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, alignment, 1.0f, 0.0f, true, TextUtils.TruncateAt.END, i);
    }

    public final String A01(C53062Yh c53062Yh, int i) {
        String str;
        C24750yX.A0G(c53062Yh, 0);
        if (this.A02 == C0RG.A00 && (str = c53062Yh.A03) != null) {
            return str;
        }
        ImmutableList immutableList = c53062Yh.A02;
        if (i == -1 || immutableList.size() <= i) {
            return this.A01.A01(immutableList);
        }
        ImmutableList immutableListSubList = immutableList.subList(0, i);
        C24750yX.A0C(immutableListSubList);
        C125475vR c125475vR = this.A01;
        return AbstractC10760Rg.A0Z(c125475vR.A00.A01(immutableListSubList), c125475vR.A00(immutableList.size() - i));
    }

    @Override // p000X.InterfaceC44353KvG
    public /* bridge */ /* synthetic */ StaticLayout AHL(Layout.Alignment alignment, Object obj, List list, int i, int i2, int i3) {
        TextPaint textPaint;
        List listM411of;
        int i4;
        StaticLayout staticLayoutA00;
        String str;
        int i5 = i3;
        C53062Yh c53062Yh = (C53062Yh) obj;
        C24750yX.A0G(list, 1);
        C24750yX.A0G(alignment, 3);
        TextPaint textPaint2 = (TextPaint) list.get(0);
        if (c53062Yh == null) {
            staticLayoutA00 = A00(alignment, textPaint2, ImmutableList.m410of(), i);
            if (staticLayoutA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else if (this.A02 != C0RG.A00 || (str = c53062Yh.A03) == null) {
            ImmutableList immutableList = c53062Yh.A02;
            C125475vR c125475vR = this.A01;
            String strA01 = c125475vR.A01(immutableList);
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    textPaint = (TextPaint) it.next();
                    if (textPaint.measureText(strA01) <= i) {
                        break;
                    }
                } else {
                    if (i3 < 0) {
                        i5 = Integer.MAX_VALUE;
                    }
                    textPaint = (TextPaint) list.get(list.size() - 1);
                    if (immutableList.size() >= 2) {
                        J75 j75A00 = this.A00.A00(textPaint, immutableList, new float[]{textPaint.measureText(c125475vR.A00(8)), textPaint.measureText(c125475vR.A00(88)), textPaint.measureText(c125475vR.A00(888))}, i, i5, i2);
                        listM411of = j75A00.A01;
                        int size = listM411of.size();
                        if (listM411of.size() > 0 && (i4 = j75A00.A00) > 0) {
                            listM411of.set(size - 1, AbstractC10760Rg.A0Z(C18N.A0w(listM411of, size - 1), c125475vR.A00(i4)));
                        }
                    }
                }
            }
            listM411of = ImmutableList.m411of((Object) strA01);
            C24750yX.A0C(listM411of);
            C24750yX.A0G(textPaint, 1);
            staticLayoutA00 = A00(alignment, textPaint, listM411of, i);
            if (staticLayoutA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            staticLayoutA00 = A00(alignment, textPaint2, ImmutableList.m411of((Object) str), i);
            if (staticLayoutA00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return staticLayoutA00;
    }
}
