package p000X;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C74813bu extends C0L1 implements Function2 {
    public static final C74813bu A00 = new C74813bu();

    public C74813bu() {
        super(2, AbstractC43131uu.class, "createSegment", "createSegment(JLkotlinx/coroutines/channels/ChannelSegment;)Lkotlinx/coroutines/channels/ChannelSegment;", 1);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        long jA07 = AnonymousClass001.A07(obj);
        C43141uv c43141uv = (C43141uv) obj2;
        int i = AbstractC43131uu.A01;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = AbstractC878247c.A01;
        C43121ut c43121ut = c43141uv.A00;
        C24750yX.A0F(c43121ut);
        return new C43141uv(c43121ut, c43141uv, 0, jA07);
    }
}
