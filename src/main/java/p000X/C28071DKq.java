package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPostSendViewerFragment;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.qrcode.fragments.bottomsheetfragment.QrCodeBottomSheetFragment;
import com.facebook.messaging.qrcode.fragments.fullscreenfragment.QrCodeFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.DKq */
/* loaded from: classes6.dex */
public final class C28071DKq implements InterfaceC44268Ktp {

    /* renamed from: $t */
    public final int f1237$t;
    public final Object A00;

    public C28071DKq(Object obj, int i) {
        this.f1237$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00a3  */
    @Override // p000X.InterfaceC44268Ktp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CRn() {
        String str;
        MemoryViewModel memoryViewModel;
        D9D d9d;
        FbUserSession fbUserSession;
        switch (this.f1237$t) {
            case 0:
                MemoryPostSendViewerFragment memoryPostSendViewerFragment = (MemoryPostSendViewerFragment) this.A00;
                MemoryPostSendViewerFragment.A0A(memoryPostSendViewerFragment);
                memoryPostSendViewerFragment.A08 = true;
                memoryViewModel = memoryPostSendViewerFragment.A06;
                if (memoryViewModel != null) {
                    C0M4 c0m4 = memoryPostSendViewerFragment.A0F.A00;
                    C120065lK.A02(AbstractC22358AkJ.A0i(((D9D) c0m4.get()).A04), memoryViewModel, null, 26L, false);
                    d9d = (D9D) c0m4.get();
                    fbUserSession = memoryPostSendViewerFragment.A00;
                    if (fbUserSession != null) {
                        d9d.A03(fbUserSession, memoryViewModel);
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 1:
                MemoryPresendViewerFragment memoryPresendViewerFragment = (MemoryPresendViewerFragment) this.A00;
                MemoryPresendViewerFragment.A0D(memoryPresendViewerFragment);
                memoryPresendViewerFragment.A0A = true;
                memoryViewModel = memoryPresendViewerFragment.A06;
                if (memoryViewModel != null) {
                    C0M4 c0m42 = memoryPresendViewerFragment.A0G.A00;
                    C120065lK.A02(AbstractC22358AkJ.A0i(((D9D) c0m42.get()).A04), memoryViewModel, null, 26L, false);
                    d9d = (D9D) c0m42.get();
                    fbUserSession = memoryPresendViewerFragment.A00;
                    if (fbUserSession != null) {
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 2:
                QrCodeBottomSheetFragment qrCodeBottomSheetFragment = (QrCodeBottomSheetFragment) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C22724AqU c22724AqU = qrCodeBottomSheetFragment.A00;
                if (c22724AqU != null) {
                    C22724AqU.A01(c22724AqU, new CommunityMessagingLoggerModel(null, null, QrCodeBottomSheetFragment.A0B(qrCodeBottomSheetFragment), null, QrCodeBottomSheetFragment.A0D(qrCodeBottomSheetFragment), null, null, qrCodeBottomSheetFragment.A1f(), "save_qr_code", QrCodeBottomSheetFragment.A0C(qrCodeBottomSheetFragment), null, null), "screenshot");
                    return;
                } else {
                    str = "communityMessagingLogger";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            default:
                QrCodeFragment qrCodeFragment = (QrCodeFragment) this.A00;
                BSf bSf = (BSf) ((C23102Ax9) qrCodeFragment.A0C.getValue()).A01.getValue();
                if (bSf != null) {
                    GLO glo = (GLO) C273418w.A0D(qrCodeFragment.A0A);
                    if (qrCodeFragment.A00 != null) {
                        String str2 = bSf.A05;
                        if (str2 == null) {
                            str2 = "";
                        }
                        C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), "screenshot_qr_code");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("qr_unique_id", str2);
                            c62112rgA0A.Beo();
                            return;
                        }
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
        }
    }
}
