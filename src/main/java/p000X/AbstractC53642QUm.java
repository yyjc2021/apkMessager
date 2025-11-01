package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import p000X.AbstractC90784Lo;
import p000X.C4MK;

/* renamed from: X.QUm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53642QUm {
    public static final JsonSerializer A00 = new StdSerializer() { // from class: com.fasterxml.jackson.databind.ser.std.StdKeySerializers$StringKeySerializer
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            c4mk.A16((String) obj);
        }
    };

    public AbstractC53642QUm() {
        throw C0RU.createAndThrow();
    }
}
