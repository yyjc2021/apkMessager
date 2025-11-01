package p000X;

import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.composer.suggested.event.AfterSoftInputClosedEvent;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.80G, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C80G {
    public static boolean A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.7aj] */
    public static final boolean A00(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C1509770r c1509770r, String str, boolean z) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c1509770r, 4);
        if (!c1509770r.A01) {
            return false;
        }
        C1509770r c1509770r2 = (C1509770r) interfaceC1518978u.AWb(C1509770r.class);
        C157847aj c157847aj = c1509770r2 != null ? new C157847aj(c1509770r2) : new Object();
        c157847aj.A01 = false;
        interfaceC1518978u.Cvj(new C1509770r(c157847aj));
        COQ coq = COQ.A05;
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq, immutableMap));
        C154997Lu c154997Lu = new C154997Lu();
        c154997Lu.A00();
        c154997Lu.A01(str != null ? str.hashCode() : 0);
        AbstractC93744aC.A12(11, c154997Lu, true);
        AbstractC167517se.A02(c137236bs, new C1517073x(c154997Lu));
        if (c1509770r.A02) {
            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
            AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
            if (!z) {
                AbstractC167517se.A02(c137236bs, new UpdateSoftInputMode(16));
            }
        }
        return true;
    }
}
