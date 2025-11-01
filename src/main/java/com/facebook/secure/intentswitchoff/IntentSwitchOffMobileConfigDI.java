package com.facebook.secure.intentswitchoff;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Map;
import p000X.AbstractC272018e;
import p000X.C07950Cz;
import p000X.C09C;
import p000X.C0A5;
import p000X.C0D4;
import p000X.C0D5;
import p000X.C17I;
import p000X.C19p;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C46a;
import p000X.InterfaceC90164Io;
import p000X.InterfaceC90234Iy;

/* loaded from: classes.dex */
public final class IntentSwitchOffMobileConfigDI implements C17I, C46a {
    public Map A00;
    public C0A5[] A01;
    public C09C[] A02;
    public final Context A03 = FbInjector.A00();

    public static void A01(IntentSwitchOffMobileConfigDI intentSwitchOffMobileConfigDI, String str, String str2, String str3) {
        Context context;
        synchronized (intentSwitchOffMobileConfigDI) {
            context = intentSwitchOffMobileConfigDI.A03;
            intentSwitchOffMobileConfigDI.A01 = C0A5.A01(context, str);
        }
        synchronized (intentSwitchOffMobileConfigDI) {
            intentSwitchOffMobileConfigDI.A02 = C09C.A00(str2);
        }
        synchronized (intentSwitchOffMobileConfigDI) {
            intentSwitchOffMobileConfigDI.A00 = C0D4.A00(str3);
        }
        C0A5[] c0a5ArrAtx = intentSwitchOffMobileConfigDI.Atx();
        C09C[] c09cArrAiG = intentSwitchOffMobileConfigDI.AiG();
        Map mapAj4 = intentSwitchOffMobileConfigDI.Aj4();
        synchronized (C07950Cz.class) {
            C07950Cz.A00 = new C0D5(mapAj4, c0a5ArrAtx, c09cArrAiG);
            SharedPreferences sharedPreferencesA00 = C07950Cz.A00(context);
            if (sharedPreferencesA00 == null) {
                Log.w("DefaultSwitchOffs", "Could not write config to file");
            } else {
                sharedPreferencesA00.edit().putString("last_criteria", str).putString("last_custom_config", str2).putString("last_deeplink_config", str3).apply();
            }
        }
    }

    @Override // p000X.C17I
    public synchronized C09C[] AiG() {
        C09C[] c09cArrA00;
        c09cArrA00 = this.A02;
        if (c09cArrA00 == null) {
            c09cArrA00 = C09C.A00(A03());
            this.A02 = c09cArrA00;
        }
        return c09cArrA00;
    }

    @Override // p000X.C17I
    public synchronized Map Aj4() {
        Map mapA00;
        mapA00 = this.A00;
        if (mapA00 == null) {
            mapA00 = C0D4.A00(A04());
            this.A00 = mapA00;
        }
        return mapA00;
    }

    @Override // p000X.C17I
    public synchronized C0A5[] Atx() {
        C0A5[] c0a5ArrA01;
        c0a5ArrA01 = this.A01;
        if (c0a5ArrA01 == null) {
            c0a5ArrA01 = C0A5.A01(this.A03, A02());
            this.A01 = c0a5ArrA01;
        }
        return c0a5ArrA01;
    }

    public static final IntentSwitchOffMobileConfigDI A00() {
        return new IntentSwitchOffMobileConfigDI();
    }

    @Override // p000X.C46a
    public int Afn() {
        return 1312;
    }

    public String A02() {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return ((MobileConfigUnsafeContext) C1CO.A07()).BGD(36873488237199430L);
    }

    public String A03() {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return ((MobileConfigUnsafeContext) C1CO.A07()).BGD(36873488237396039L);
    }

    public String A04() {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return ((MobileConfigUnsafeContext) C1CO.A07()).BGD(36873788885172433L);
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        InterfaceC90164Io interfaceC90164IoA07 = C1CO.A07();
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA07;
        A01(this, mobileConfigUnsafeContext.BGU(c1do, 36873488237199430L), mobileConfigUnsafeContext.BGU(c1do, 36873488237396039L), mobileConfigUnsafeContext.BGU(c1do, 36873788885172433L));
    }

    @Override // p000X.C17I
    public boolean D7W() {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return ((MobileConfigUnsafeContext) C1CO.A07()).Ac4(2342153848145380931L);
    }

    @Override // p000X.C17I
    public boolean D7X() {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A00(), 65552));
        return ((MobileConfigUnsafeContext) C1CO.A07()).Ac4(36314592732783172L);
    }
}
