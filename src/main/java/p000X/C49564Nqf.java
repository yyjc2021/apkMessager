package p000X;

import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import com.facebook.browserextensions.ipc.messengerplatform.permission.AskPermissionJSBridgeCall;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.messengerextensions.permission.PlatformAskPermissionDialogFragment;

/* renamed from: X.Nqf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49564Nqf implements OWT {
    public final /* synthetic */ PlatformAskPermissionDialogFragment A00;
    public final /* synthetic */ String A01;

    public C49564Nqf(PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment, String str) {
        this.A00 = platformAskPermissionDialogFragment;
        this.A01 = str;
    }

    @Override // p000X.OWT
    public void C4H(Throwable th) {
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment = this.A00;
        CallerContext callerContext = PlatformAskPermissionDialogFragment.A08;
        C49149NhZ c49149NhZ = platformAskPermissionDialogFragment.A03;
        if (c49149NhZ != null) {
            c49149NhZ.A00(th);
        }
        C47754Mnd c47754Mnd = platformAskPermissionDialogFragment.A04;
        if (c47754Mnd != null) {
            c47754Mnd.A00.finish();
        }
        C49150Nha c49150Nha = platformAskPermissionDialogFragment.A02;
        if (c49150Nha != null) {
            if (platformAskPermissionDialogFragment.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            String str = this.A01;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            BrowserLiteJSBridgeCall browserLiteJSBridgeCall = platformAskPermissionDialogFragment.A01;
            if (browserLiteJSBridgeCall == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c49150Nha.A01(browserLiteJSBridgeCall, str, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // p000X.OWT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CHK(C58462jc c58462jc) {
        C47754Mnd c47754Mnd;
        C49150Nha c49150Nha;
        PlatformAskPermissionDialogFragment platformAskPermissionDialogFragment = this.A00;
        CallerContext callerContext = PlatformAskPermissionDialogFragment.A08;
        C49149NhZ c49149NhZ = platformAskPermissionDialogFragment.A03;
        if (c49149NhZ == null) {
            c47754Mnd = platformAskPermissionDialogFragment.A04;
            if (c47754Mnd != null) {
                c47754Mnd.A00.finish();
            }
            c49150Nha = platformAskPermissionDialogFragment.A02;
            if (c49150Nha != null) {
                return;
            }
            if (platformAskPermissionDialogFragment.A00 != null) {
                String str = this.A01;
                if (str == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                BrowserLiteJSBridgeCall browserLiteJSBridgeCall = platformAskPermissionDialogFragment.A01;
                if (browserLiteJSBridgeCall == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c49150Nha.A01(browserLiteJSBridgeCall, str, false);
                return;
            }
        } else if (platformAskPermissionDialogFragment.A00 != null) {
            String[] strArrA00 = AbstractC47183Mdq.A00(c58462jc);
            AskPermissionJSBridgeCall askPermissionJSBridgeCall = c49149NhZ.A00;
            if (askPermissionJSBridgeCall == null) {
                C273418w.A06(c49149NhZ.A01).DBI("AskPermissionDataHandler", "JS bridge is empty");
            } else {
                askPermissionJSBridgeCall.AH7(askPermissionJSBridgeCall.A06(strArrA00));
            }
            c47754Mnd = platformAskPermissionDialogFragment.A04;
            if (c47754Mnd != null) {
            }
            c49150Nha = platformAskPermissionDialogFragment.A02;
            if (c49150Nha != null) {
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
