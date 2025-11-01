package p000X;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.KHg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42688KHg implements InterfaceC44353KvG {
    public TextUtils.TruncateAt A00;

    @Override // p000X.InterfaceC44353KvG
    public /* bridge */ /* synthetic */ StaticLayout AHL(Layout.Alignment alignment, Object obj, List list, int i, int i2, int i3) {
        TextPaint textPaint;
        CharSequence charSequence = (CharSequence) obj;
        Preconditions.checkNotNull(charSequence);
        Preconditions.checkArgument(AbstractC93754aD.A1R(i2));
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                textPaint = (TextPaint) list.get(AnonymousClass001.A05(list));
                break;
            }
            textPaint = (TextPaint) it.next();
            if (textPaint.measureText(charSequence, 0, charSequence.length()) <= i) {
                break;
            }
        }
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) charSequence);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (immutableListM411of == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator<E> it2 = immutableListM411of.iterator();
        boolean z = true;
        while (it2.hasNext()) {
            CharSequence charSequence2 = (CharSequence) it2.next();
            if (!z) {
                spannableStringBuilder.append((CharSequence) "\n");
            }
            spannableStringBuilder.append(charSequence2);
            z = false;
        }
        return new StaticLayout(spannableStringBuilder, 0, spannableStringBuilder.length(), textPaint, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET, alignment, 1.0f, 0.0f, false, this.A00, i);
    }
}
