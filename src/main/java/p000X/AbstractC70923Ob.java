package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.3Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC70923Ob implements C4FJ {
    public void A01(C1A9 c1a9, int i) {
        if (this instanceof C31S) {
            if (22 == i) {
                ((C41771sF) C272118f.A01(16702)).A0I();
                return;
            } else {
                if (37 == i) {
                    C18N.A1I(((FbSharedPreferences) C272118f.A01(65663)).edit(), C18N.A0T(C18O.A0N().A02), c1a9.A06(i, false));
                    return;
                }
                return;
            }
        }
        if (this instanceof C31T) {
            C31T c31t = (C31T) this;
            if (21 == i && c1a9.A06(i, false)) {
                C0M4 c0m4 = c31t.A00;
                if (((InterfaceC76493fQ) ((C1079655a) c0m4.get()).A08.get()).D7d()) {
                    ((C1079655a) c0m4.get()).A03(C0RG.A0Y);
                    return;
                }
                return;
            }
            return;
        }
        C24750yX.A0G(c1a9, 0);
        Object objA05 = AbstractC272018e.A05(115511);
        TriState triStateA03 = c1a9.A03(i);
        C24750yX.A0C(triStateA03);
        C1BN.A0A();
        Context contextA00 = FbInjector.A00();
        if (contextA00 == null) {
            C18960nH.A0F(AnonymousClass001.A0Y(objA05), "Context not available");
            return;
        }
        SharedPreferences sharedPreferences = contextA00.getSharedPreferences("terminate_handler_flags_store", 0);
        if (i == 3) {
            sharedPreferences.edit().putBoolean("android_enable_terminate_handler", triStateA03 == TriState.YES).apply();
        }
    }

    @Override // p000X.C4FJ
    public /* bridge */ /* synthetic */ void ADG(Object obj, Object obj2) {
        A01((C1A9) obj, AnonymousClass001.A01(obj2));
    }
}
