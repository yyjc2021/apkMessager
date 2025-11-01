package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.51E, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C51E {
    public final C0M4 A00 = new C271818c(65723);

    @NeverInline
    public C51E() {
    }

    public void A00(String str, String str2, String str3) {
        C2R7 c2r7 = new C2R7("contact_upload_entry_event");
        c2r7.A0E("entry_point", str);
        c2r7.A0E("action", str2);
        c2r7.A0E("failure_reason", str3);
        c2r7.A0E("pigeon_reserved_keyword_module", "contacts_upload");
        C51F.A00((C35291fi) this.A00.get()).A03(c2r7);
    }
}
