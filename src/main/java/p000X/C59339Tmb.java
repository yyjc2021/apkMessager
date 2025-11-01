package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Tmb */
/* loaded from: classes11.dex */
public final class C59339Tmb implements InterfaceC60103U8d {

    /* renamed from: $t */
    public final int f3419$t;
    public final Object A00;
    public final Object A01;

    public C59339Tmb(Object obj, Object obj2, int i) {
        this.f3419$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC60103U8d
    public /* bridge */ /* synthetic */ void CTG(Object obj) {
        C61452qX c61452qX;
        boolean z;
        switch (this.f3419$t) {
            case 0:
                C42039JuN c42039JuN = (C42039JuN) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C39293IlR c39293IlRA00 = C42039JuN.A00(c42039JuN, "on_change_wifi_banner", null);
                C42039JuN.A05(fbUserSession, c42039JuN, c39293IlRA00, "on_change_wifi_banner", null);
                C42039JuN.A0A(c42039JuN, c39293IlRA00, "end_on_change_wifi_banner");
                return;
            case 1:
                if (AnonymousClass001.A07(obj) != 0) {
                    C59350Tmm c59350Tmm = (C59350Tmm) this.A00;
                    Throwable th = new Throwable();
                    C1O2 c1o2 = (C1O2) this.A01;
                    FbUserSession fbUserSessionA01 = C1BN.A01();
                    Set set = c59350Tmm.A06;
                    synchronized (set) {
                        new HashSet(set);
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC879347t) it.next()).C5X(fbUserSessionA01, c1o2, "", th);
                        }
                    }
                    return;
                }
                return;
            case 2:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C59350Tmm c59350Tmm2 = (C59350Tmm) this.A00;
                if (!zA1U) {
                    c61452qX = (C61452qX) c59350Tmm2.A01.get();
                    z = false;
                } else {
                    if (C59350Tmm.A01(c59350Tmm2)) {
                        return;
                    }
                    c61452qX = (C61452qX) c59350Tmm2.A01.get();
                    z = true;
                }
                c61452qX.A01 = z;
                return;
            default:
                String str = (String) obj;
                C59350Tmm c59350Tmm3 = (C59350Tmm) this.A00;
                C0M4 c0m4 = c59350Tmm3.A02;
                ((C49Y) c0m4.get()).Cus(C18M.A00(82));
                InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) c59350Tmm3.A04.get()).A00;
                String str2 = (interfaceC78003jp == null ? C72403Ug.A0K : new C59308Tlw().get((C58412TDu) interfaceC78003jp.getState())).A0J;
                String strA00 = C18M.A00(250);
                String str3 = strA00;
                if (str2 != null) {
                    str3 = str2;
                }
                if (!AbstractC93754aD.A1W(c59350Tmm3.A03) || C59350Tmm.A01(c59350Tmm3)) {
                    return;
                }
                if ((C18N.A1V(C1DO.A07, C1CO.A08(), 2342168734501722858L) && str.equals(XplatRemoteAsset.UNKNOWN)) || str3.equals(strA00)) {
                    return;
                }
                C59350Tmm.A01(c59350Tmm3);
                Intent intentA08 = AnonymousClass001.A08("com.facebook.zero.ZERO_RATING_STATE_UNREGISTERED_REASON");
                intentA08.putExtra(C18M.A00(2201), str3);
                ((C49Y) c0m4.get()).Cur(intentA08);
                return;
        }
    }
}
