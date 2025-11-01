package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class Nz8 implements InterfaceC44532KyE {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C48412N3v A01;

    public Nz8(FbUserSession fbUserSession, C48412N3v c48412N3v) {
        this.A01 = c48412N3v;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44532KyE
    public void AOn() {
        QuicksilverWebviewService quicksilverWebviewService;
        C8IE c8ie;
        WeakReference weakReference = this.A01.A0D;
        if (weakReference == null || (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) == null) {
            return;
        }
        if (quicksilverWebviewService.A0E()) {
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = quicksilverWebviewService.A08;
            if (dialogInterfaceC37358Hog == null || (c8ie = quicksilverWebviewService.A0A) == null || !c8ie.A0C) {
                return;
            }
            dialogInterfaceC37358Hog.dismiss();
            quicksilverWebviewService.A08 = null;
            return;
        }
        ((C41911Jra) C273418w.A0D(quicksilverWebviewService.A0q)).A08 = null;
        C40294J8p c40294J8p = quicksilverWebviewService.A0L;
        if (c40294J8p != null) {
            c40294J8p.A00();
        }
        C40965JZu c40965JZu = quicksilverWebviewService.A0G;
        if (c40965JZu != null) {
            c40965JZu.A00();
        }
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A08);
        C18P.A0v();
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A06);
        QuicksilverWebviewService.A00(quicksilverWebviewService).A05();
    }

    @Override // p000X.InterfaceC44532KyE
    public void ByE(MI4 mi4, String str) {
        QuicksilverWebviewService quicksilverWebviewService;
        C24750yX.A0G(mi4, 2);
        WeakReference weakReference = this.A01.A0D;
        if (weakReference == null || (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) == null || quicksilverWebviewService.A0E()) {
            return;
        }
        ((C41911Jra) C273418w.A0D(quicksilverWebviewService.A0q)).A03(C18P.A0K());
        ((NP2) C273418w.A0D(quicksilverWebviewService.A12)).A0F(mi4);
        NH0 nh0 = quicksilverWebviewService.A0E;
        if (nh0 != null) {
            nh0.A08(str);
        }
    }

    @Override // p000X.InterfaceC44532KyE
    public void C7Q(String str, String str2, String str3) {
        QuicksilverWebviewService quicksilverWebviewService;
        C48412N3v c48412N3v = this.A01;
        N6M.A01("Exception when trying to close overlay dialog activity", c48412N3v.A06);
        WeakReference weakReference = c48412N3v.A0D;
        if (weakReference == null || (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) == null) {
            return;
        }
        quicksilverWebviewService.A0D(str, str2, str3);
    }
}
