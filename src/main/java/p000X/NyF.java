package p000X;

import com.facebook.quicklog.EventBuilder;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NyF implements OYT {
    public C47339MgS A00;
    public EventBuilder A01;
    public C0K4 A02;

    @Override // p000X.OYT
    public void A5t(Exception exc) {
    }

    @Override // p000X.OYT
    public void A6j(String str) {
        this.A01.annotate("message", str);
    }

    @Override // p000X.OYT
    public void A8W(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.annotate(str, str2);
    }

    @Override // p000X.OYT
    public boolean isSampled() {
        return this.A01.isSampled();
    }

    @Override // p000X.OYT
    public void report() {
        EventBuilder eventBuilder = this.A01;
        if (eventBuilder.isSampled()) {
            Iterator it = C05A.A0E().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                eventBuilder.annotate(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
            }
            eventBuilder.report();
        }
    }
}
