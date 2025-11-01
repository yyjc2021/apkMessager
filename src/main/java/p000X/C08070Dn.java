package p000X;

import com.facebook.privacy.zone.api.ZonedValue;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0Dn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08070Dn implements InterfaceC89954Hn, InterfaceC883149n {
    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        A03(str2, (map == null || map.get("dest_module_class") == null) ? null : (String) map.get("dest_module_class"), null);
    }

    public static final C08070Dn A02() {
        return new C08070Dn();
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "NavigationDetectorEventListener";
    }

    public static C48442Bl A00(C48442Bl c48442Bl) {
        final ZonedValue zonedValueA01 = c48442Bl.A01();
        if (zonedValueA01 != null) {
            C48442Bl c48442Bl2 = (C48442Bl) AbstractC130916Dv.A01(new InterfaceC162707jE() { // from class: X.0u9
                @Override // p000X.InterfaceC162707jE
                public final Object get() {
                    return C08070Dn.A01(zonedValueA01);
                }
            }, ZonePolicy.A0C, C0RG.A04);
            if (c48442Bl2 != null) {
                return c48442Bl2;
            }
        }
        return c48442Bl;
    }

    public static /* synthetic */ C48442Bl A01(ZonedValue zonedValue) {
        try {
            return (C48442Bl) AbstractC130916Dv.A02(zonedValue);
        } catch (C79413mX unused) {
            return null;
        }
    }

    public static void A03(String str, String str2, WeakReference weakReference) {
        String strA00 = AbstractC56232fB.A00(str, str2);
        if (strA00 == null) {
            strA00 = "";
        }
        if (str == null) {
            str = "";
        }
        C22840u7 c22840u7 = C22840u7.A03;
        if (c22840u7 != null) {
            c22840u7.A00(str, strA00, weakReference);
        }
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        C48442Bl c48442BlA00 = A00(c48442Bl);
        Map mapA05 = c48442BlA00.A05();
        A03(c48442BlA00.A04(), c48442BlA00.A03(), mapA05 != null ? (WeakReference) mapA05.get("dest_object_ref") : null);
    }
}
