package p000X;

import java.io.IOException;
import java.io.Writer;

/* renamed from: X.0IA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0IA {
    public static final ThreadLocal A01 = new ThreadLocal() { // from class: X.0IB
        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new C0IA();
        }
    };
    public final StringBuilder A00 = new StringBuilder(20);

    public void A00(Writer writer, Number number) throws IOException {
        int iByteValue;
        StringBuilder sb = this.A00;
        sb.delete(0, sb.length());
        if (number instanceof Float) {
            sb.append(number.floatValue());
        } else if (number instanceof Double) {
            sb.append(number.doubleValue());
        } else {
            if (number instanceof Integer) {
                iByteValue = number.intValue();
            } else if (number instanceof Long) {
                sb.append(number.longValue());
            } else if (number instanceof Short) {
                iByteValue = number.shortValue();
            } else {
                if (!(number instanceof Byte)) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    AnonymousClass001.A1D(number, "Type ", sbA0k);
                    throw AnonymousClass001.A0q(AnonymousClass001.A0e(" not supported", sbA0k));
                }
                iByteValue = number.byteValue();
            }
            sb.append(iByteValue);
        }
        int length = sb.length();
        for (int i = 0; i < length; i++) {
            writer.write(sb.charAt(i));
        }
    }
}
