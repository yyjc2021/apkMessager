package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Nob, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49455Nob implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "GetContactsUploadSettingsMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        return new C864740u(C0RG.A01, "getGlobalKillSwitchForContactsUpload", "GET", "me/contactsmessengersync", AnonymousClass001.A0t());
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        boolean zA1X = AbstractC44812L6r.A1X(c867842a.A01(), "enabled");
        C46748MOc c46748MOc = new C46748MOc();
        c46748MOc.A00 = zA1X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46748MOc;
    }
}
