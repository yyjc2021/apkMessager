package p000X;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayDeque;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0DK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DK {
    public final Resources A00;
    public final SpannableStringBuilder A01;
    public final ArrayDeque A02;

    public C0DK(Resources resources, SpannableStringBuilder spannableStringBuilder) {
        C24750yX.A0G(resources, 2);
        this.A01 = spannableStringBuilder;
        this.A00 = resources;
        this.A02 = new ArrayDeque();
    }

    @NeverInline
    public final SpannableString A00() {
        return new SpannableString(this.A01);
    }

    public final void A01() {
        ArrayDeque arrayDeque = this.A02;
        if (arrayDeque.isEmpty()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        C10620Qp c10620Qp = (C10620Qp) arrayDeque.removeFirst();
        SpannableStringBuilder spannableStringBuilder = this.A01;
        spannableStringBuilder.setSpan(c10620Qp.A02, c10620Qp.A01, spannableStringBuilder.length(), c10620Qp.A00);
    }

    public final void A02(int i) {
        this.A01.append((CharSequence) this.A00.getString(i));
    }

    public final void A03(CharSequence charSequence) {
        this.A01.append(charSequence);
    }

    public final void A04(CharSequence charSequence, String str, Object[] objArr, int i) {
        if (!this.A02.isEmpty()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        Pattern patternCompile = Pattern.compile(Pattern.quote(str));
        SpannableStringBuilder spannableStringBuilder = this.A01;
        Matcher matcher = patternCompile.matcher(spannableStringBuilder);
        if (matcher.find()) {
            int iStart = matcher.start();
            spannableStringBuilder.replace(iStart, matcher.end(), charSequence);
            for (Object obj : objArr) {
                if (charSequence == null) {
                    C24750yX.A08();
                    throw C0RU.createAndThrow();
                }
                spannableStringBuilder.setSpan(obj, iStart, charSequence.length() + iStart, i);
            }
        }
    }

    public final void A05(Object obj, int i) {
        this.A02.addFirst(new C10620Qp(this.A01.length(), i, obj));
    }

    public final void A07(String str, CharSequence charSequence) {
        A04(charSequence, str, new Object[]{C17700kr.A00}, 0);
    }

    @NeverInline
    public final void A06(Object obj, String str, String str2, int i) {
        A04(str2, str, new Object[]{obj}, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0DK(Resources resources) {
        this(resources, new SpannableStringBuilder());
        C24750yX.A0G(resources, 1);
    }
}
