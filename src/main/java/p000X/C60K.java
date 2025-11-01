package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.60K */
/* loaded from: classes4.dex */
public final class C60K {
    public ThreadKey A00;
    public InterfaceC36395HQu A01;
    public boolean A02;
    public final C4EB A03;
    public final C1Ae A04;

    public C60K(C1Ae c1Ae) {
        this.A04 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        C24750yX.A0G(context, 1);
        C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
        Object objA09 = AbstractC272018e.A09(interfaceC76673fl, 65926);
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(new C30201ECu(this, 20), "com.facebook.orca.ACTION_MULTIPLE_THREADS_REMOVED_FOR_UI");
        c1Dq.A05(new C30203ECw(objA09, this, 12), "com.facebook.orca.ACTION_SEND_PUB_ACK_RECEIVED");
        c1Dq.A05(new C30201ECu(this, 21), "com.facebook.orca.ACTION_SEND_FAIL_RETRY");
        c1Dq.A05(new C30201ECu(this, 22), "com.facebook.orca.ACTION_SEND_FAIL_NO_RETRY_ERROR");
        c1Dq.A05(new C30201ECu(this, 23), "quickbanner_broadcast");
        this.A03 = c1Dq.A02();
    }
}
