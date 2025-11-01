package p000X;

import com.facebook.omnistore.IndexedFields;
import java.nio.ByteBuffer;

/* renamed from: X.3KD */
/* loaded from: classes2.dex */
public final class C3KD {
    public static final IndexedFields A00(ByteBuffer byteBuffer) {
        String strA0C;
        String strA0i;
        IndexedFields indexedFields = new IndexedFields();
        C32423FJq c32423FJqA00 = C32423FJq.A00(byteBuffer);
        C32421FJo c32421FJoA0C = c32423FJqA00.A0C();
        if (c32421FJoA0C == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c32421FJoA0C.A0D()) {
            int iA08 = c32421FJoA0C.A08(6);
            if (iA08 != 0) {
                strA0C = C18O.A0i(c32421FJoA0C, iA08);
            }
            throw AnonymousClass001.A0P("Required value was null.");
        }
        strA0C = c32421FJoA0C.A0C();
        if (strA0C != null) {
            int iA082 = c32423FJqA00.A08(14);
            if (iA082 == 0 || (strA0i = C18O.A0i(c32423FJqA00, iA082)) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            indexedFields.addFieldValue("thread_key", strA0C);
            indexedFields.addFieldValue(ECE.A00(717), strA0i);
            return indexedFields;
        }
        throw AnonymousClass001.A0P("Required value was null.");
    }
}
