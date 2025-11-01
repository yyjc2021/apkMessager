package p000X;

import com.google.common.collect.ImmutableList;
import java.text.BreakIterator;
import java.util.Locale;

/* loaded from: classes5.dex */
public final class A1e {
    public final BreakIterator A00;

    public A1e() {
        BreakIterator wordInstance = BreakIterator.getWordInstance(Locale.US);
        C24750yX.A0C(wordInstance);
        this.A00 = wordInstance;
    }

    public static final ImmutableList A00(A1e a1e, String str) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        synchronized (a1e) {
            BreakIterator breakIterator = a1e.A00;
            breakIterator.setText(str);
            int iFirst = breakIterator.first();
            int next = breakIterator.next();
            while (true) {
                int i = iFirst;
                iFirst = next;
                if (next != -1) {
                    if (Character.isLetterOrDigit(str.charAt(i)) || str.codePointAt(i) == 95) {
                        builderA0x.add((Object) C24750yX.A05(str, i, next));
                    }
                    next = breakIterator.next();
                }
            }
        }
        return C1C4.A01(builderA0x);
    }

    public final ImmutableList A01(String str) {
        C24750yX.A0G(str, 0);
        return A00(this, str);
    }
}
