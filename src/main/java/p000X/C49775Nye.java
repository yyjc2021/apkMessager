package p000X;

import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import org.json.JSONObject;

/* renamed from: X.Nye, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49775Nye implements InterfaceC50524OWu {
    public final /* synthetic */ QuicksilverWebviewService A00;
    public final /* synthetic */ String A01;

    public C49775Nye(QuicksilverWebviewService quicksilverWebviewService, String str) {
        this.A00 = quicksilverWebviewService;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC50524OWu
    public void C3P(String str, String str2) {
        C24750yX.A0G(str, 0);
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        C1CI c1ciA07 = C273418w.A07(quicksilverWebviewService.A0f);
        if (c1ciA07 != null) {
            c1ciA07.A06(new OF7(quicksilverWebviewService, this.A01, str, str2));
        }
    }

    @Override // p000X.InterfaceC50524OWu
    public void CQ0(JSONObject jSONObject) {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        C1CI c1ciA07 = C273418w.A07(quicksilverWebviewService.A0f);
        if (c1ciA07 != null) {
            c1ciA07.A06(new OEB(quicksilverWebviewService, this.A01, jSONObject));
        }
    }
}
