package com.facebook.tigon.nativeservice.common.p115fb;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.tigon.nativeservice.common.NativePlatformContextHolder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p000X.AbstractC061004r;
import p000X.AbstractC16250gj;
import p000X.AbstractC272018e;
import p000X.C02M;
import p000X.C18N;
import p000X.C1E9;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C32051Xu;
import p000X.C4GU;
import p000X.C59012lW;
import p000X.C59202lr;
import p000X.C59212ls;
import p000X.InterfaceC75703dU;
import p000X.InterfaceC76523fT;
import p000X.InterfaceC879947z;

/* loaded from: classes2.dex */
public final class NativeFBPlatformContextHolder extends NativePlatformContextHolder implements InterfaceC879947z, C4GU {
    public C32051Xu A00;
    public InterfaceC76523fT A01;
    public C59202lr A02;
    public final C273418w A03;
    public final C273418w A04;

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeFBPlatformContextHolder() {
        String strA01 = ((C32051Xu) C272118f.A01(98449)).A05.A01();
        C24750yX.A0C(strA01);
        String[] strArrAkH = ((InterfaceC76523fT) AbstractC272018e.A05(98451)).AkH();
        Object[] objArrCopyOf = Arrays.copyOf(strArrAkH, strArrAkH.length);
        C24750yX.A0G(objArrCopyOf, 0);
        Set setA0G = AbstractC061004r.A0G(objArrCopyOf);
        C59212ls c59212ls = ((C59012lW) ((InterfaceC75703dU) C272118f.A01(16876))).A00;
        Boolean bool = (Boolean) AbstractC272018e.A05(65724);
        super(strA01, setA0G, c59212ls, bool != null ? bool.booleanValue() : false);
        this.A04 = C273518x.A00(65663);
        this.A03 = C273518x.A00(98449);
        this.A01 = (InterfaceC76523fT) AbstractC272018e.A05(98451);
        this.A00 = (C32051Xu) this.A03.A00.get();
        this.A02 = (C59202lr) C272118f.A01(16856);
        C02M.A05("NativePlatformContextHolder.init", -1209766225);
        try {
            HashSet hashSet = new HashSet();
            hashSet.add(C1E9.A0e);
            ((FbSharedPreferences) this.A04.A00.get()).CmY(this, hashSet);
            Btu();
            Set set = this.A02.A0B;
            synchronized (set) {
                set.add(this);
            }
            C02M.A00(1935746120);
        } catch (Throwable th) {
            C02M.A00(-2065498183);
            throw th;
        }
    }

    @Override // p000X.InterfaceC879947z
    public void Btu() {
        C02M.A05("NativeFBPlatformContextHolder.onCellLocationChanged", -1726349317);
        try {
            C59202lr c59202lr = this.A02;
            String strA03 = c59202lr.A03();
            C24750yX.A0C(strA03);
            String strA05 = c59202lr.A05();
            C24750yX.A0C(strA05);
            String strA04 = c59202lr.A04();
            C24750yX.A0C(strA04);
            updateCarrierParameters(strA03, strA05, strA04);
            C02M.A00(-777455941);
        } catch (Throwable th) {
            C02M.A00(1760567156);
            throw th;
        }
    }

    @Override // p000X.C4GU
    public void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        C24750yX.A0G(c28051Cd, 1);
        if (C24750yX.areEqual(C1E9.A0e, c28051Cd)) {
            String[] strArrAkH = this.A01.AkH();
            Arrays.toString(strArrAkH);
            updateDomains(C18N.A0y(AbstractC16250gj.A1H(Arrays.copyOf(strArrAkH, strArrAkH.length))));
        }
    }
}
