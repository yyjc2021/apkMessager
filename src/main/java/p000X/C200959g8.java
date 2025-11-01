package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C200959g8 {
    public C1Ae A00;
    public C273418w A01;

    public final void A00(ThreadKey threadKey, Function1 function1) {
        ViewerContext viewerContextBO7 = ((InterfaceC90234Iy) AbstractC93744aC.A0f(this.A00, 65552)).BO7();
        AbstractC165637oT.A0Z(threadKey, C273418w.A0D(this.A01)).A03(new C21183ABn(viewerContextBO7 != null ? viewerContextBO7.mUserId : null, function1));
    }
}
