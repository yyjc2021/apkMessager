package p000X;

import java.io.IOException;
import java.util.Formattable;
import java.util.Formatter;
import java.util.List;

/* loaded from: classes10.dex */
public final class RK4 implements CharSequence, Formattable {
    public int A00;
    public int A01;
    public int A02;
    public List A03;

    private final void A00(StringBuilder sb) {
        int i = this.A00;
        for (int i2 = this.A02; i2 < i; i2++) {
            CharSequence charSequenceA0d = AbstractC50863Ofy.A0d(this.A03, i2);
            if (charSequenceA0d instanceof RK4) {
                ((RK4) charSequenceA0d).A00(sb);
            } else {
                sb.append(charSequenceA0d);
            }
        }
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return toString().charAt(i);
    }

    @Override // java.util.Formattable
    public void formatTo(Formatter formatter, int i, int i2, int i3) throws IOException {
        C24750yX.A0G(formatter, 0);
        try {
            formatter.out().append(this);
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.A01;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return toString().subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        StringBuilder sbA0l = AnonymousClass001.A0l(length());
        A00(sbA0l);
        return C24750yX.A03(sbA0l);
    }
}
