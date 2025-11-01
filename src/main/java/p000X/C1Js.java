package p000X;

import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1Js */
/* loaded from: classes2.dex */
public final class C1Js implements C4G9 {
    @Override // p000X.C4G9
    public InterfaceC09520Lc AKq() {
        return (InterfaceC09520Lc) AbstractC272018e.A05(16553);
    }

    @Override // p000X.C4G9
    public boolean isEnabled() {
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342162571224038802L)) {
            if (!((TriState) AbstractC272018e.A05(66263)).asBoolean(false)) {
                return false;
            }
            if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(C29521Jt.A06, false)) {
                return false;
            }
        }
        return true;
    }
}
