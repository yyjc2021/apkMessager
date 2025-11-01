package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.G3q */
/* loaded from: classes7.dex */
public final class C34078G3q {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static EYA A00(FbUserSession fbUserSession, FOZ foz, SingleTapActionConfig singleTapActionConfig, C34078G3q c34078G3q, ThreadSummary threadSummary, InterfaceC36422HSc interfaceC36422HSc, boolean z) {
        C5TN c5tnA04 = ((C5TM) C1C7.A03(c34078G3q.A04, fbUserSession, 65584)).A04(threadSummary);
        C0CO.A02(c5tnA04);
        String string = ((C125465vQ) c34078G3q.A03.get()).A01(c5tnA04, 3).toString();
        EYA eya = new EYA();
        eya.A06 = false;
        eya.A02 = threadSummary;
        eya.A00 = foz;
        eya.A03 = interfaceC36422HSc;
        eya.A04 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (z) {
            eya.A06 = true;
            ((AbstractC34804Gfb) eya).A01 = false;
            eya.A01 = singleTapActionConfig;
        }
        return eya;
    }
}
