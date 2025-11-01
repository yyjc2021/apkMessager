package p000X;

import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.msys.threadlist.plugins.core.itemsupplier.ThreadListItemSupplierImplementation;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.List;

/* renamed from: X.3Rt */
/* loaded from: classes2.dex */
public final class C71843Rt implements InterfaceC21957AdG {

    /* renamed from: $t */
    public final int f311$t;
    public final Object A00;

    @NeverInline
    public C71843Rt(Object obj, int i) {
        this.f311$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC21957AdG
    public final void CQR(List list) {
        if (this.f311$t == 0) {
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A00;
            if (list == null) {
                abstractC62992t9.set(ImmutableList.m410of());
                return;
            }
            try {
                abstractC62992t9.set(ImmutableList.copyOf((Collection) list));
                return;
            } catch (Exception e) {
                abstractC62992t9.setException(e);
                return;
            }
        }
        if (list != null) {
            list.size();
            ThreadListItemSupplierImplementation threadListItemSupplierImplementation = (ThreadListItemSupplierImplementation) this.A00;
            StaticUnitConfig staticUnitConfig = ThreadListItemSupplierImplementation.A0h;
            threadListItemSupplierImplementation.A01 = list.size() >= threadListItemSupplierImplementation.A03 ? 1 : 5;
            ThreadListItemSupplierImplementation.A09(threadListItemSupplierImplementation, list, 0);
            if (threadListItemSupplierImplementation.A01 == 5) {
                ThreadListItemSupplierImplementation.A06(threadListItemSupplierImplementation);
            }
        }
    }
}
