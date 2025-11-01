package p000X;

import java.util.List;

/* renamed from: X.Rc4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55184Rc4 extends RuntimeException {
    public static final long serialVersionUID = -7466929953374883507L;
    public final List missingFields;

    public C55184Rc4() {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.missingFields = null;
    }
}
