package p000X;

import java.io.IOException;

/* renamed from: X.2LU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2LU extends C4L0 {
    @Override // p000X.C4EF
    public /* bridge */ /* synthetic */ void A05(Object obj, int i) throws IOException {
        C2CF c2cf = (C2CF) obj;
        if (c2cf == null) {
            ((C4L0) this).A00.CHQ(null, i);
            return;
        }
        if (c2cf.A02 < 0 || c2cf.A05 < 0 || c2cf.A01 < 0) {
            c2cf.A07();
        }
        ((C4L0) this).A00.CHQ(c2cf, i);
    }
}
