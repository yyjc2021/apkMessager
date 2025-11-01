package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.9hA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201419hA {
    public InterfaceC09250Jq A00;
    public String A01;
    public Map A02;

    public final void A00() {
        InterfaceC09250Jq interfaceC09250Jq = this.A00;
        if (interfaceC09250Jq != null) {
            interfaceC09250Jq.report();
        }
        C18960nH.A0E("RtcUnexpectedEvent", this.A01);
        Iterator itA12 = AnonymousClass001.A12(this.A02);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C18960nH.A0E("RtcUnexpectedEvent", AbstractC10760Rg.A0x("\t ", AnonymousClass001.A0j(entryA13), " = ", AnonymousClass001.A0i(entryA13)));
        }
    }

    @NeverInline
    public final void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        InterfaceC09250Jq interfaceC09250Jq = this.A00;
        if (interfaceC09250Jq != null) {
            interfaceC09250Jq.A8c(str, str2);
        }
        this.A02.put(str, str2);
    }
}
