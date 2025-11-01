package p000X;

import com.google.common.base.Predicate;

/* renamed from: X.Dc3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28513Dc3 implements Predicate {
    public static final C28513Dc3 A00 = new C28513Dc3();

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        BTQ btq = (BTQ) obj;
        if (btq == null) {
            return false;
        }
        C56K c56k = (C56K) btq.A01;
        return c56k.A03 > 0 && c56k.A06 != C0RG.A00;
    }
}
