package p000X;

import java.util.HashSet;
import java.util.List;

/* renamed from: X.Sjn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57255Sjn {
    public C57255Sjn A00;
    public NMM A01;
    public List A02;

    public final boolean A00(C57255Sjn c57255Sjn) {
        boolean z;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C57255Sjn c57255Sjn2 = this;
        while (true) {
            if (c57255Sjn2 == null) {
                z = false;
                break;
            }
            NMM nmm = c57255Sjn2.A01;
            if (hashSetA0x.contains(nmm)) {
                z = true;
                break;
            }
            hashSetA0x.add(nmm);
            c57255Sjn2 = c57255Sjn2.A00;
        }
        if (!z) {
            while (c57255Sjn != null) {
                if (C24750yX.areEqual(this.A01, c57255Sjn.A01)) {
                    return true;
                }
                c57255Sjn = c57255Sjn.A00;
            }
        }
        return false;
    }
}
