package p000X;

import org.json.JSONObject;

/* renamed from: X.Nyd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49774Nyd implements InterfaceC50524OWu {
    public final /* synthetic */ LT8 A00;
    public final /* synthetic */ String A01;

    public C49774Nyd(LT8 lt8, String str) {
        this.A00 = lt8;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC50524OWu
    public void C3P(String str, String str2) {
        C24750yX.A0G(str, 0);
        LT8 lt8 = this.A00;
        C273418w.A07(lt8.A0j).A06(new M07(lt8, this.A01, str, str2));
    }

    @Override // p000X.InterfaceC50524OWu
    public void CQ0(JSONObject jSONObject) {
        LT8 lt8 = this.A00;
        C273418w.A07(lt8.A0j).A06(new M02(lt8, this.A01, jSONObject));
    }
}
