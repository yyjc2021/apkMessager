package p000X;

import android.content.Context;
import android.widget.Toast;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Map;

/* renamed from: X.2er */
/* loaded from: classes2.dex */
public final class C56042er implements InterfaceC89954Hn, InterfaceC883149n {
    public final Context A00;
    public final C0M4 A01;

    public C56042er() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A01 = new C271818c(65663);
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        if (C18N.A0Q(this.A01).Ac7(AbstractC56222fA.A0E, false)) {
            String strA0c = c48442Bl.A05() != null ? AnonymousClass001.A0c("click_point", c48442Bl.A05()) : null;
            String str = c48442Bl.A04;
            String str2 = c48442Bl.A05;
            String str3 = c48442Bl.A02;
            Toast.makeText(this.A00, AbstractC10760Rg.A13("V2: ", AbstractC56232fB.A00(str2, str), " to ", AbstractC56232fB.A00(c48442Bl.A03, str3), " via ", strA0c), 0).show();
        }
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "NavigationToastProvider";
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        String strA0c;
        String strA0c2;
        String strA0c3;
        if (((FbSharedPreferences) this.A01.get()).Ac7(AbstractC56222fA.A0E, false)) {
            if (map != null) {
                strA0c = AnonymousClass001.A0c("click_point", map);
                strA0c2 = AnonymousClass001.A0c("source_module_class", map);
                strA0c3 = AnonymousClass001.A0c("dest_module_class", map);
            } else {
                strA0c = null;
                strA0c2 = null;
                strA0c3 = null;
            }
            Toast.makeText(this.A00, AbstractC10760Rg.A13("", AbstractC56232fB.A00(str, strA0c2), " to ", AbstractC56232fB.A00(str2, strA0c3), " via ", strA0c), 0).show();
        }
    }
}
