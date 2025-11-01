package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.88b, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C88b {
    public static InterfaceC90164Io A05;
    public static String A06;
    public static String A07;
    public PlayerOrigin A00;
    public final C82N A01;
    public final String A02;
    public final PlayerOrigin A03;
    public final C1734688c A04;

    public C88b(BTQ btq, C6I3 c6i3, PlayerOrigin playerOrigin, String str) {
        this.A02 = str;
        this.A03 = playerOrigin;
        this.A00 = playerOrigin;
        if (str != null && !str.equals("playback_default") && A01()) {
            C1734688c c1734688c = new C1734688c(btq, c6i3, playerOrigin, str);
            this.A04 = c1734688c;
            this.A00 = c1734688c.A00;
            this.A01 = c1734688c.A07;
            ((MobileConfigUnsafeContext) AbstractC188828v9.A00()).Ac4(36322005847132653L);
            return;
        }
        C115585c8 c115585c8A00 = AbstractC203929mD.A00();
        C24750yX.A0C(c115585c8A00);
        if (!c115585c8A00.A0A() && str != null && !str.equals("playback_default")) {
            C18960nH.A0E("GrootPlayerProfileProviderImpl", "no valid profile config");
            this.A01 = null;
            this.A04 = null;
        } else {
            C18960nH.A0F("GrootPlayerProfileProviderImpl", AbstractC10760Rg.A0Z("Enable default profile for productKey: ", str));
            C1734688c c1734688c2 = new C1734688c(btq, c6i3, playerOrigin, "playback_default");
            this.A04 = c1734688c2;
            this.A01 = c1734688c2.A07;
        }
    }

    public static final Set A00(String str) {
        List listA0N;
        if (str == null || (listA0N = AbstractC18130li.A0N(str, new String[]{";"}, 0)) == null) {
            return AbstractC165607oQ.A1B();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0N) {
            if (!AbstractC18130li.A0Q((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AnonymousClass177.A1Q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(C24750yX.A04(AnonymousClass001.A0h(it)));
        }
        return AbstractC12100Xa.A0w(arrayList2);
    }

    public final boolean A01() {
        String str = this.A02;
        if (str == null) {
            return false;
        }
        if (A07 == null) {
            String strBGD = ((MobileConfigUnsafeContext) AbstractC188828v9.A00()).BGD(36884955799881284L);
            A07 = strBGD;
            C18960nH.A0E("GrootPlayerProfileProviderImpl", AbstractC10760Rg.A0Z("supportedProduct: ", strBGD));
        }
        if (A06 == null) {
            String strBGU = ((MobileConfigUnsafeContext) AbstractC188828v9.A00()).BGU(C1DO.A0A, 36884955800471109L);
            A06 = strBGU;
            C18960nH.A0E("GrootPlayerProfileProviderImpl", AbstractC10760Rg.A0Z("launchedProducts: ", strBGU));
        }
        return AbstractC061104s.A00(A00(A06), A00(A07)).contains(str);
    }
}
