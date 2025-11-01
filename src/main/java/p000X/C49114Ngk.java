package p000X;

import com.facebook.browser.lite.extensions.mfa.base.MfaJavaScriptMessageRequest;
import com.google.gson.Gson;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ngk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49114Ngk implements InterfaceC44213Ksv {
    public C49114Ngk() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC44213Ksv
    public Object BQm(String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        C24750yX.A0G(str, 0);
        Object objA06 = new Gson().A06(str, MfaJavaScriptMessageRequest.class);
        C24750yX.A0C(objA06);
        return AbstractC48423N4l.A01(AbstractC48423N4l.A00((MfaJavaScriptMessageRequest) objA06, new MMG("NotAllowedError", null, false)));
    }
}
