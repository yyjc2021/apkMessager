package p000X;

import java.util.Collection;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1F5, reason: invalid class name */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1F5 extends C0L1 implements Function1 {
    public C1F5(Object obj) {
        super(1, obj, C19F.class, "notifyOnDurableSyncListeners", "notifyOnDurableSyncListeners(Ljava/util/Collection;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Collection collection = (Collection) obj;
        C24750yX.A0G(collection, 0);
        C19F c19f = (C19F) this.receiver;
        C19H c19h = c19f.A08;
        Executor executor = (Executor) (((C02P) ((C19A) c19f.A02.A00.get()).A00.A00.get()).ordinal() == 1 ? c19f.A03 : c19f.A07).A00.get();
        C24750yX.A0G(executor, 2);
        c19h.A02.A05(c19f, collection, executor);
        c19h.A03.A05(c19f, collection, executor);
        return C0Es.A00;
    }
}
