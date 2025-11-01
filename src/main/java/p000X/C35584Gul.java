package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.unknowncontact.reachabilitycontrols.model.ReachabilitySetting;
import java.util.AbstractMap;
import java.util.HashMap;

/* renamed from: X.Gul, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35584Gul implements UBW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FVu A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C35584Gul(FbUserSession fbUserSession, FVu fVu, String str, String str2, String str3) {
        this.A01 = fVu;
        this.A03 = str;
        this.A04 = str2;
        this.A00 = fbUserSession;
        this.A02 = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // p000X.UBW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        C33977FzF c33977FzF;
        AbstractMap abstractMap;
        F4C f4c = this.A01.A00;
        String str = this.A03;
        String str2 = this.A04;
        HashMap map = f4c.A02;
        String str3 = "reachabilitySetting";
        String strA17 = null;
        if (map == null || (abstractMap = (AbstractMap) map.get(str2)) == null) {
            c33977FzF = f4c.A00;
            if (c33977FzF != null) {
                str3 = "listener";
            } else {
                ReachabilitySetting reachabilitySetting = f4c.A01;
                if (reachabilitySetting != null) {
                    HOD hod = f4c.A05;
                    C24750yX.A0G(hod, 2);
                    AbstractC33452Fpr.A00(hod, reachabilitySetting, str, str2, strA17, new HIr(c33977FzF.A00, 1));
                    C34433GRo.A03(this.A02);
                    return;
                }
            }
        } else {
            ReachabilitySetting reachabilitySetting2 = f4c.A01;
            if (reachabilitySetting2 != null) {
                strA17 = AbstractC93734aB.A17(reachabilitySetting2.A06, abstractMap);
                c33977FzF = f4c.A00;
                if (c33977FzF != null) {
                }
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }
}
