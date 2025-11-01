package p000X;

import com.google.common.base.Predicate;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C110425Fp implements Predicate {
    public final /* synthetic */ C275519z A00;
    public final /* synthetic */ C275519z A01;

    @NeverInline
    public C110425Fp(C275519z c275519z, C275519z c275519z2) {
        this.A00 = c275519z;
        this.A01 = c275519z2;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return ((C1AQ) obj).ASg() == this.A01;
    }
}
