package p000X;

import java.util.Map;

/* renamed from: X.2f7 */
/* loaded from: classes2.dex */
public final class C56192f7 implements InterfaceC89954Hn, InterfaceC883149n {
    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        String str = c48442Bl.A05;
        String str2 = c48442Bl.A04;
        String str3 = c48442Bl.A03;
        String str4 = c48442Bl.A02;
        AbstractC29281Ij.A0A(AbstractC56232fB.A00(str, str2));
        AbstractC29281Ij.A0A(AbstractC56232fB.A00(str3, str4));
        AbstractC29281Ij.A0A(str);
        AbstractC29281Ij.A0A(str3);
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "AppNavigationListener";
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        String str3;
        String str4 = "";
        if (map != null) {
            str3 = map.get("dest_module_class") != null ? (String) map.get("dest_module_class") : "";
            if (map.get("source_module_class") != null) {
                str4 = (String) map.get("source_module_class");
            }
        } else {
            str3 = "";
        }
        AbstractC29281Ij.A0A(AbstractC56232fB.A00(str, str4));
        AbstractC29281Ij.A0A(AbstractC56232fB.A00(str2, str3));
        AbstractC29281Ij.A0A(str);
        AbstractC29281Ij.A0A(str2);
    }
}
