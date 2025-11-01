package p000X;

import android.view.View;
import com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation;

/* renamed from: X.ANu, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21466ANu implements EA0 {
    public final /* synthetic */ CallOptionsButtonImplementation A00;
    public final /* synthetic */ EA0 A01;
    public final /* synthetic */ boolean A02;

    public C21466ANu(CallOptionsButtonImplementation callOptionsButtonImplementation, EA0 ea0, boolean z) {
        this.A00 = callOptionsButtonImplementation;
        this.A01 = ea0;
        this.A02 = z;
    }

    @Override // p000X.EA0
    public void BsJ(View view, String str, int i) {
        C24750yX.A0G(view, 1);
        CallOptionsButtonImplementation callOptionsButtonImplementation = this.A00;
        EA0 ea0 = this.A01;
        new G5L(view, callOptionsButtonImplementation.A01, new C21232ADn(view, callOptionsButtonImplementation, ea0, str, i), AbstractC93754aD.A0Z(view.getContext(), 66203), this.A02).A00.A01();
    }

    @Override // p000X.EA0
    public void CDQ(int i) {
    }
}
