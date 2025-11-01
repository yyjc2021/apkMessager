package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;

/* renamed from: X.Lzg */
/* loaded from: classes9.dex */
public final class C46411Lzg extends AbstractC1519779e {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:36:0x0030  */
    @Override // p000X.AbstractC1519779e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        Context context;
        PackageManager packageManager;
        int componentEnabledSetting;
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A03);
        C48076MtD c48076MtD = (C48076MtD) C273418w.A0D(this.A02);
        C24750yX.A0G(fbUserSessionA04, 0);
        FbSharedPreferences fbSharedPreferences = c48076MtD.A02;
        C28051Cd c28051Cd = C48076MtD.A03;
        if (fbSharedPreferences.Ac7(c28051Cd, false)) {
            if (!C18N.A1V(C1DO.A07, C1CO.A08(), 36320708766352111L)) {
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!c48076MtD.A02.Ac7(C48076MtD.A04, false) && (packageManager = (context = c48076MtD.A01).getPackageManager()) != null) {
                        C60152oA c60152oAA00 = new C60002nv(context, packageManager).A00();
                        if (C0RG.A0Y.equals(c60152oAA00.A02) && c60152oAA00.A06 && c60152oAA00.A05 && ((componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName("com.facebook.appmanager", C18M.A00(1155)))) == 1 || componentEnabledSetting == 0)) {
                            context.getPackageName();
                            if (new C60002nv(context, packageManager).A01(20)) {
                                return true;
                            }
                        }
                    }
                } else if (C18N.A1V(C1DO.A07, C1CO.A08(), 2342163717979980526L)) {
                    AbstractC22359AkK.A1Q(c48076MtD.A02.edit(), c28051Cd);
                    return false;
                }
            }
        }
        return false;
    }
}
