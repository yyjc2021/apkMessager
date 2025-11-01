package p000X;

import android.os.Handler;
import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JDH {
    public static C37744Hvw A00(InterfaceC44611KzV interfaceC44611KzV, L0H l0h, String str, String str2, String str3, String str4, String str5, long j, long j2, long j3, long j4, boolean z) {
        if (TextUtils.isEmpty(str)) {
            throw AnonymousClass001.A0L("\"groupishId\" must not be null or empty");
        }
        if (TextUtils.isEmpty(str5)) {
            throw AnonymousClass001.A0L("\"userId\" must not be null or empty");
        }
        C41844JqP c41844JqP = new C41844JqP();
        c41844JqP.A00 = str5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC37739Hvr abstractC37739HvrAJV = interfaceC44611KzV.AJV(str2, str3);
        InterfaceC44211Kst interfaceC44211KstAKz = interfaceC44611KzV.AKz();
        String strA0b = TextUtils.isEmpty(str4) ? "LocationSharingPresenter" : AbstractC10760Rg.A0b(str4, "LocationSharingPresenter", '.');
        C37744Hvw c37744Hvw = new C37744Hvw();
        ((AbstractC40147J2l) c37744Hvw).A00 = l0h;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC37745Hvx) c37744Hvw).A05 = AnonymousClass001.A0t();
        ((AbstractC37745Hvx) c37744Hvw).A03 = c41844JqP;
        ((AbstractC37745Hvx) c37744Hvw).A00 = abstractC37739HvrAJV;
        ((AbstractC37745Hvx) c37744Hvw).A01 = interfaceC44211KstAKz;
        if (TextUtils.isEmpty(strA0b)) {
            strA0b = "PresenterBase";
        }
        ((AbstractC37745Hvx) c37744Hvw).A04 = strA0b;
        RunnableC43189KaX.A00(c37744Hvw);
        c37744Hvw.A06 = new C42330K3j(c37744Hvw, 1);
        c37744Hvw.A05 = new C37742Hvu(c37744Hvw);
        c37744Hvw.A07 = new C42330K3j(c37744Hvw, 2);
        c37744Hvw.A04 = new Handler();
        c37744Hvw.A0L = str;
        c37744Hvw.A0O = str5;
        c37744Hvw.A0M = str2;
        c37744Hvw.A0N = str3;
        c37744Hvw.A0D = interfaceC44611KzV.AKy();
        c37744Hvw.A0G = interfaceC44611KzV.ALP();
        c37744Hvw.A0F = interfaceC44611KzV.ALF();
        c37744Hvw.A09 = interfaceC44611KzV.AKt();
        c37744Hvw.A0A = interfaceC44611KzV.AKu();
        c37744Hvw.A08 = interfaceC44611KzV.AKs();
        c37744Hvw.A0C = interfaceC44611KzV.AKw(str);
        c37744Hvw.A0B = interfaceC44611KzV.AKv(str);
        c37744Hvw.A0E = interfaceC44611KzV.ALf();
        c37744Hvw.A0P = z;
        c37744Hvw.A00 = j;
        c37744Hvw.A01 = j2;
        c37744Hvw.A03 = j4;
        c37744Hvw.A02 = j3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37744Hvw;
    }
}
