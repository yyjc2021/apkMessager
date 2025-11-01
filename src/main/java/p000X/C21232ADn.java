package p000X;

import android.view.View;
import com.facebook.messaging.rtc.plugins.threadviewbutton.calloptions.implementation.CallOptionsButtonImplementation;

/* renamed from: X.ADn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21232ADn implements HPK {
    public final /* synthetic */ int A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ CallOptionsButtonImplementation A02;
    public final /* synthetic */ EA0 A03;
    public final /* synthetic */ String A04;

    public C21232ADn(View view, CallOptionsButtonImplementation callOptionsButtonImplementation, EA0 ea0, String str, int i) {
        this.A02 = callOptionsButtonImplementation;
        this.A01 = view;
        this.A03 = ea0;
        this.A00 = i;
        this.A04 = str;
    }

    @Override // p000X.HPK
    public void Bq1() {
        CallOptionsButtonImplementation callOptionsButtonImplementation = this.A02;
        ((A2P) C273418w.A0D(callOptionsButtonImplementation.A06)).A01(callOptionsButtonImplementation.A01, callOptionsButtonImplementation.A0B);
        View view = this.A01;
        AbstractC1072652a.A01(view);
        callOptionsButtonImplementation.A00(false);
        this.A03.BsJ(view, this.A04, this.A00);
    }

    @Override // p000X.HPK
    public void CdK() {
        CallOptionsButtonImplementation callOptionsButtonImplementation = this.A02;
        ((A2P) C273418w.A0D(callOptionsButtonImplementation.A06)).A02(callOptionsButtonImplementation.A01, callOptionsButtonImplementation.A0B);
        View view = this.A01;
        AbstractC1072652a.A01(view);
        callOptionsButtonImplementation.A00(true);
        this.A03.BsJ(view, this.A04, this.A00);
    }
}
