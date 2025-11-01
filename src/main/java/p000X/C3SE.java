package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3SE */
/* loaded from: classes2.dex */
public final class C3SE implements C4DZ {

    /* renamed from: $t */
    public final int f312$t;
    public final Object A00;

    @NeverInline
    public C3SE(Object obj, int i) {
        this.f312$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4DZ
    public void CT8() {
        if (this.f312$t != 0) {
            ((ThreadListItemSupplierImplementation) this.A00).A0D.A00("THREAD_LIST", "selected threads changed");
            return;
        }
        com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation) this.A00;
        StaticUnitConfig staticUnitConfig = com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation.A0h;
        threadListItemSupplierImplementation.A0M.A00("MSYS_THREAD_LIST", AbstractC65732yL.A00(C0RG.A0C));
    }
}
