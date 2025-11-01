package com.facebook.rtc.activities;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC16250gj;
import p000X.AbstractC36554HYh;
import p000X.AbstractC65092x8;
import p000X.AbstractC78323kT;
import p000X.AbstractC79973nY;
import p000X.AnonymousClass001;
import p000X.AnonymousClass463;
import p000X.C02P;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C24K;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C45661za;
import p000X.C51q;
import p000X.C6F3;
import p000X.C78343kV;
import p000X.C8BP;
import p000X.C8BQ;
import p000X.C92T;
import p000X.EnumC78313kS;
import p000X.L77;

/* loaded from: classes5.dex */
public final class CallPermissionsActivity extends FbFragmentActivity {
    public static final C8BP A09 = new C8BP();
    public static final String[] A0A = {"android.permission.RECORD_AUDIO"};
    public static final String[] A0B = {"android.permission.RECORD_AUDIO", "android.permission.CAMERA"};
    public FbUserSession A00;
    public RtcCallStartParams A01;
    public C51q A02;
    public String A03;
    public boolean A04;
    public final C273418w A05 = C273518x.A00(65681);
    public final C273418w A07 = C273318u.A00(135);
    public final C273418w A06 = C273518x.A00(65718);
    public final C273418w A08 = C273518x.A00(65777);

    private final boolean A1A(String[] strArr) {
        for (String str : strArr) {
            C0M4 c0m4 = this.A08.A00;
            if (!((L77) c0m4.get()).A08(str) && !((L77) c0m4.get()).A05(this, str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0242  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        boolean zA05;
        boolean zA052;
        RtcCallStartParams rtcCallStartParams;
        int i;
        EnumC78313kS enumC78313kS;
        super.A31(bundle);
        this.A00 = ((C19p) C272118f.A01(66011)).A03(this);
        this.A03 = AbstractC65092x8.A00(this, (C02P) C272118f.A01(131141), (C45661za) C272118f.A01(16709));
        this.A02 = ((C186188pa) this.A07.A00.get()).A0C(this);
        RtcCallStartParams rtcCallStartParams2 = (RtcCallStartParams) getIntent().getParcelableExtra("StartParams");
        this.A01 = rtcCallStartParams2;
        if (rtcCallStartParams2 != null) {
            Integer numA00 = rtcCallStartParams2.A00();
            Integer num = C0RG.A00;
            if (numA00 == num || numA00 == C0RG.A01) {
                RtcCallStartParams rtcCallStartParams3 = this.A01;
                if (rtcCallStartParams3 == null) {
                    throw AnonymousClass001.A0O();
                }
                boolean z = rtcCallStartParams3.A0M;
                String[] strArr = (String[]) A09.A01(z).keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList();
                int length = strArr.length;
                for (String str : strArr) {
                    if (!((L77) this.A08.A00.get()).A08(str)) {
                        arrayList.add(str);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (C24750yX.areEqual(next, "android.permission.CAMERA")) {
                        enumC78313kS = EnumC78313kS.A0U;
                    } else if (C24750yX.areEqual(next, "android.permission.RECORD_AUDIO")) {
                        enumC78313kS = EnumC78313kS.A0V;
                    }
                    AbstractC78323kT.A00(enumC78313kS, null, null, null, null);
                }
                C51q c51q = this.A02;
                String str2 = "runtimePermissionsManager";
                if (c51q != null) {
                    if (c51q.BRi(strArr)) {
                        boolean zA07 = AbstractC36554HYh.A07(this, "android.permission.CAMERA");
                        boolean zA072 = AbstractC36554HYh.A07(this, "android.permission.RECORD_AUDIO");
                        C0M4 c0m4 = this.A08.A00;
                        zA05 = ((L77) c0m4.get()).A05(this, "android.permission.RECORD_AUDIO");
                        zA052 = ((L77) c0m4.get()).A05(this, "android.permission.CAMERA");
                        if (zA05) {
                            AbstractC78323kT.A00(EnumC78313kS.A0P, null, null, null, null);
                        }
                        if (zA052) {
                            AbstractC78323kT.A00(EnumC78313kS.A0O, null, null, null, null);
                        }
                        rtcCallStartParams = this.A01;
                        if (rtcCallStartParams != null) {
                        }
                    } else {
                        C24K c24k = (C24K) this.A05.A00.get();
                        if (this.A00 != null) {
                            C24K.A00(new Intent("com.facebook.orca.chatheads.ACTION_COLLAPSE_CHATHEADS"), c24k);
                            boolean zA073 = AbstractC36554HYh.A07(this, "android.permission.CAMERA");
                            boolean zA0722 = AbstractC36554HYh.A07(this, "android.permission.RECORD_AUDIO");
                            C0M4 c0m42 = this.A08.A00;
                            zA05 = ((L77) c0m42.get()).A05(this, "android.permission.RECORD_AUDIO");
                            zA052 = ((L77) c0m42.get()).A05(this, "android.permission.CAMERA");
                            if (zA05 && arrayList.contains("android.permission.RECORD_AUDIO")) {
                                AbstractC78323kT.A00(EnumC78313kS.A0P, null, null, null, null);
                            }
                            if (zA052 && arrayList.contains("android.permission.CAMERA")) {
                                AbstractC78323kT.A00(EnumC78313kS.A0O, null, null, null, null);
                            }
                            rtcCallStartParams = this.A01;
                            if (rtcCallStartParams != null) {
                                throw AnonymousClass001.A0O();
                            }
                            Integer numA002 = rtcCallStartParams.A00();
                            C24750yX.A0C(numA002);
                            if (numA002 == C0RG.A01 || numA002 == num || A1A(strArr)) {
                                i = 0;
                                if (this.A00 != null) {
                                    int i2 = 1;
                                    if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378185759015314502L)) {
                                        i2 = 2;
                                        i = 3;
                                    }
                                    if (zA073 || zA052 || zA05 || zA0722) {
                                        i = i2;
                                    }
                                }
                            } else {
                                i = 0;
                            }
                            C6F3 c6f3 = new C6F3();
                            String string = getString(z ? 2132032255 : 2132032251, this.A03);
                            C24750yX.A0C(string);
                            c6f3.A03 = string;
                            String string2 = getString(z ? 2132032254 : 2132032253, this.A03);
                            C24750yX.A0C(string2);
                            c6f3.A00(string2);
                            c6f3.A00 = Integer.valueOf(i);
                            c6f3.A05 = false;
                            c6f3.A04 = false;
                            if (AbstractC16250gj.A1H(Arrays.copyOf(strArr, length)).contains("android.permission.CAMERA") && ((L77) c0m42.get()).A08("android.permission.RECORD_AUDIO") && !((L77) c0m42.get()).A08("android.permission.CAMERA")) {
                                c6f3.A00(getString(A1A(strArr) ? 2132032393 : 2132032392));
                            }
                            C51q c51q2 = this.A02;
                            if (c51q2 != null) {
                                c51q2.AHe(new RequestPermissionsConfig(c6f3), new C92T(arrayList, this, 2), strArr);
                                return;
                            }
                        }
                        str2 = "fbUserSession";
                    }
                }
                C24750yX.A0O(str2);
            } else {
                C0M4 c0m43 = this.A08.A00;
                if (((L77) c0m43.get()).A09((String[]) A09.A01(false).keySet().toArray(new String[0])) && ((L77) c0m43.get()).A05(this, "android.permission.CAMERA")) {
                    FbUserSession fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        AnonymousClass463 anonymousClass463 = (AnonymousClass463) C1C7.A05(fbUserSession, 66124);
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            anonymousClass463.A0J(fbUserSession2, rtcCallStartParams2);
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                }
            }
            throw C0RU.createAndThrow();
        }
        C78343kV.A03.A06("CallPermissionsActivity", "StartParams was null", C18N.A1Z());
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1957836801);
        if (!this.A04) {
            RtcCallStartParams rtcCallStartParams = this.A01;
            if (rtcCallStartParams == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A07(-524262310, iA00);
                throw illegalStateExceptionA0O;
            }
            String str = rtcCallStartParams.A0E;
            C24750yX.A0C(str);
            C8BQ.A00("NoDevicePermission", AbstractC79973nY.A02(str).A00);
        }
        super.onStop();
        C0DX.A07(-1968233252, iA00);
    }
}
