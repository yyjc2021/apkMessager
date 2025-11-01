package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class NzI implements OX0 {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public NzI(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.OX0
    public void C4g(String str, String str2, Integer num, String str3) {
        NP2 np2;
        EnumC46668MKu enumC46668MKu;
        C24750yX.A0G(num, 3);
        if (num != C0RG.A0Y) {
            if (num == C0RG.A0j) {
                np2 = (NP2) C273418w.A0D(this.A00.A12);
                enumC46668MKu = EnumC46668MKu.A06;
            }
            this.A00.Cmi(str, str2, str3);
        }
        C18P.A0v();
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService).A07);
        np2 = (NP2) C273418w.A0D(quicksilverWebviewService.A12);
        enumC46668MKu = EnumC46668MKu.A0f;
        np2.A0C(enumC46668MKu, null);
        this.A00.Cmi(str, str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // p000X.OX0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CYG(Integer num, Object obj, String str) {
        NP2 np2;
        EnumC46668MKu enumC46668MKu;
        C24750yX.A0G(num, 2);
        if (num != C0RG.A0Y) {
            if (num == C0RG.A0j) {
                np2 = (NP2) C273418w.A0D(this.A00.A12);
                enumC46668MKu = EnumC46668MKu.A05;
            }
            QuicksilverWebviewService quicksilverWebviewService = this.A00;
            if (obj == null) {
                obj = "";
            }
            quicksilverWebviewService.CsM(str, obj);
        }
        C18P.A0v();
        QuicksilverWebviewService quicksilverWebviewService2 = this.A00;
        N6M.A01("Exception when trying to close overlay dialog activity", QuicksilverWebviewService.A00(quicksilverWebviewService2).A07);
        np2 = (NP2) C273418w.A0D(quicksilverWebviewService2.A12);
        enumC46668MKu = EnumC46668MKu.A0e;
        np2.A0C(enumC46668MKu, null);
        QuicksilverWebviewService quicksilverWebviewService3 = this.A00;
        if (obj == null) {
        }
        quicksilverWebviewService3.CsM(str, obj);
    }
}
