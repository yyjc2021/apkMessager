package p000X;

import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.5f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117205f3 implements InterfaceC09170Jg {
    public QuickPerformanceLogger A00;

    private void A00(String str, String str2) {
        EventBuilder eventBuilderMarkEventBuilder = this.A00.markEventBuilder(21371569, "");
        if (eventBuilderMarkEventBuilder.isSampled()) {
            eventBuilderMarkEventBuilder.annotate("type", str);
            eventBuilderMarkEventBuilder.annotate("new_state", str2);
            eventBuilderMarkEventBuilder.annotate("summary", AbstractC10760Rg.A0k(str, AnonymousClass000.A00(33), str2));
            eventBuilderMarkEventBuilder.report();
        }
    }

    @Override // p000X.InterfaceC09840My
    public void BoP(C04O c04o) {
        A00("address_space", c04o.name());
    }

    @Override // p000X.C0JR
    public void CAh(C04O c04o) {
        A00("java", c04o.name());
    }

    @Override // p000X.C0KZ
    public void CZ6(C04O c04o) {
        A00("system", c04o.name());
    }
}
