package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;

/* renamed from: X.4X5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4X5 implements InterfaceC89324Ep, Serializable {
    public static final long serialVersionUID = 1;
    public final JsonDeserializer _deserializer;

    public C4X5(JsonDeserializer jsonDeserializer) {
        this._deserializer = jsonDeserializer;
    }

    @Override // p000X.InterfaceC89324Ep
    public /* synthetic */ Object AWl(C4MV c4mv) {
        return this._deserializer.A0U(c4mv);
    }

    @Override // p000X.InterfaceC89324Ep
    public Object B2d(C4MV c4mv) {
        return this._deserializer.A0U(c4mv);
    }
}
