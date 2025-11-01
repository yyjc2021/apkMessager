package p000X;

import com.facebook.xapp.messaging.threadview.model.businessfeedback.BusinessFeedbackMetadata;

/* renamed from: X.69x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1299869x implements C68G {
    public static final C1299869x A00 = new C1299869x();
    public static final InterfaceC21907AcR A01 = C1299969y.A00;

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return A01;
    }

    @Override // p000X.C68G
    public /* bridge */ /* synthetic */ InterfaceC118405he B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        AbstractC187648sH abstractC187648sHA02;
        C24750yX.A0G(interfaceC165077nI, 1);
        Object objB8u = interfaceC165077nI.B8u(i);
        if (objB8u == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8u).A02(AnonymousClass632.class, "business_thread_response_feedback")) == null) {
            return null;
        }
        return new BusinessFeedbackMetadata(new C152507Bj(abstractC187648sHA02.A00).A0C("is_feedback_button_enabled_for_message"));
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}
