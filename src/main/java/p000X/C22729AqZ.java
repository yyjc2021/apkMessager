package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quickpromotion.plugins.quickpromotionbottomsheet.threadviewbottomsheet.ThreadviewBottomSheetImplementation;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.AqZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22729AqZ implements InterfaceC121625o4 {
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ C30185ECc A01;
    public final /* synthetic */ ThreadviewBottomSheetImplementation A02;

    @NeverInline
    public C22729AqZ(ThreadSummary threadSummary, C30185ECc c30185ECc, ThreadviewBottomSheetImplementation threadviewBottomSheetImplementation) {
        this.A01 = c30185ECc;
        this.A02 = threadviewBottomSheetImplementation;
        this.A00 = threadSummary;
    }

    @Override // p000X.InterfaceC121625o4
    public final void C11(DialogC39082Ift dialogC39082Ift) {
        C30185ECc.A03(this.A02.A00, AbstractC165607oQ.A12(this.A00.A0i), 34, 9);
    }
}
