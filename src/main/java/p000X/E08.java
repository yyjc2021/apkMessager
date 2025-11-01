package p000X;

import com.facebook.messaging.memories.model.MemoryHiddenThreadModel;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E08 extends C0RQ implements Function1 {
    public static final E08 A00 = new E08();

    public E08() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C0BU c0bu = (C0BU) obj;
        C24750yX.A0G(c0bu, 0);
        Long l = ((MemoryHiddenThreadModel) c0bu.A01).A03;
        return l == null ? Integer.valueOf(c0bu.A00) : l;
    }
}
