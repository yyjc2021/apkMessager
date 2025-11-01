package p000X;

import com.google.common.base.Predicate;

/* renamed from: X.Dc2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28512Dc2 implements Predicate {
    public static final C28512Dc2 A00 = new C28512Dc2();

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        C56K c56k;
        BTQ btq = (BTQ) obj;
        return ((btq == null || (c56k = (C56K) btq.A01) == null) ? null : c56k.A06) == C0RG.A00;
    }
}
