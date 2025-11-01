package p000X;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.8DC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8DC {
    public int A00;
    public final int A01;
    public final AbstractC52530Pox A02;
    public final List A03;
    public final Map A04;

    public C8DC(C8DB c8db) {
        this.A04 = Collections.unmodifiableMap(c8db.A04);
        this.A03 = c8db.A03;
        this.A02 = c8db.A01;
        this.A01 = c8db.A00;
        this.A00 = c8db.A02;
    }
}
