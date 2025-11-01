package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.21i */
/* loaded from: classes2.dex */
public final class C461921i implements InterfaceC30531Og {
    public static final List A09 = AbstractC16250gj.A1H(C21j.A03, C21j.A04, C21j.A05);
    public InterfaceC880948m A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A05;
    public final C0K4 A07 = AnonymousClass016.A01(new C61812rB(this, 44));
    public final C0K4 A06 = AnonymousClass016.A01(new C61812rB(this, 43));
    public final C273418w A04 = C273318u.A00(68342);
    public final C273418w A03 = C273318u.A00(67133);
    public final C4D0 A08 = AbstractC43061un.A02(AbstractC43031uk.A05(false));

    public C461921i(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68548);
    }

    public static final void A00(C461921i c461921i, C51012Nm... c51012NmArr) {
        if (C18N.A1X(C461821h.A00((C461821h) C273418w.A0D(c461921i.A03)), 36317461772972571L)) {
            C182778iv c182778iv = (C182778iv) c461921i.A07.getValue();
            int length = c51012NmArr.length;
            ArrayList arrayListA0u = AnonymousClass001.A0u(length);
            for (C51012Nm c51012Nm : c51012NmArr) {
                C18N.A1R(arrayListA0u, c51012Nm.A01);
            }
            long[] jArrA19 = AbstractC12100Xa.A19(arrayListA0u);
            c182778iv.A00(Arrays.copyOf(jArrA19, jArrA19.length));
            ((C209309xK) C273418w.A0D(c461921i.A04)).A01(c461921i.A01, (C51012Nm[]) Arrays.copyOf(c51012NmArr, length));
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        switch (str.hashCode()) {
            case -2099842703:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnPause")) {
                    ((C2Aq) this.A06.getValue()).A01();
                    return;
                }
                break;
            case -812952152:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                    InterfaceC880948m interfaceC880948m = this.A00;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                        return;
                    }
                    return;
                }
                break;
            case -609719278:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnResume")) {
                    ((C2Aq) this.A06.getValue()).A02();
                    return;
                }
                break;
            case 1942735149:
                if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
                    this.A00 = AbstractC42681u7.A02(null, null, new C61712r0(this, null, 5), this.A08, 3);
                    return;
                }
                break;
        }
        throw C18P.A0c(str);
    }
}
