package p000X;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function3;

/* renamed from: X.7zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final /* synthetic */ class C171777zz extends C0L1 implements Function3 {
    public static final C171777zz A00 = new C171777zz();

    public C171777zz() {
        super(3, C43121ut.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C43121ut.A05;
        if (obj3 == AbstractC43131uu.A04) {
            obj3 = new C103774tF((Throwable) C43121ut.A05.get(obj));
        }
        return new C43241vC(obj3);
    }
}
