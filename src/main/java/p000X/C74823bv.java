package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function3;

/* renamed from: X.3bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C74823bv extends C0L1 implements Function3 {
    public static final C74823bv A00 = new C74823bv();

    public C74823bv() {
        super(3, C43121ut.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        C43121ut c43121ut = (C43121ut) obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C43121ut.A05;
        if (obj3 != AbstractC43131uu.A04) {
            return obj3;
        }
        Throwable thA0o = C18O.A0o(c43121ut);
        if (thA0o == null) {
            throw new C74733bg("Channel was closed");
        }
        throw thA0o;
    }
}
