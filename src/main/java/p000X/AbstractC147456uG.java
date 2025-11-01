package p000X;

import com.facebook.xapp.messaging.composer.gif.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.6uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC147456uG {
    public static final String A00 = AbstractC147366u7.A00(C0RG.A0u);

    public static final boolean A00(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C70E c70e, C146906tL c146906tL, C146906tL c146906tL2, C147136ti c147136ti, String str, boolean z) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c70e, 2);
        C24750yX.A0G(c147136ti, 3);
        C24750yX.A0G(c146906tL, 6);
        C24750yX.A0G(c146906tL2, 7);
        if (!c70e.A00) {
            return false;
        }
        AbstractC167517se.A02(c137236bs, C7VK.A00(COP.A02, COS.A0H, RegularImmutableMap.A03, "", null, -1));
        interfaceC1518978u.Cvj(new C70E());
        boolean zAreEqual = C24750yX.areEqual(c146906tL2.A00, true);
        C80L c80l = C80L.A06;
        AbstractC167517se.A02(c137236bs, zAreEqual ? AnonymousClass814.A00(c80l) : new ComposeMessageUserFlowEvent(c80l, C0RG.A01, C0RG.A00));
        C154997Lu c154997Lu = new C154997Lu();
        c154997Lu.A00();
        c154997Lu.A01(str != null ? str.hashCode() : 0);
        AbstractC93744aC.A12(11, c154997Lu, true);
        AbstractC167517se.A02(c137236bs, new C1517073x(c154997Lu));
        if (C24750yX.areEqual(c146906tL.A00, true) && c70e.A01) {
            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
            AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
            if (!z) {
                AbstractC93744aC.A1K(c137236bs, 16);
            }
        }
        return true;
    }
}
