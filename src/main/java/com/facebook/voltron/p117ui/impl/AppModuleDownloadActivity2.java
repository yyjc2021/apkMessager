package com.facebook.voltron.p117ui.impl;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Set;
import java.util.concurrent.Executor;
import p000X.AbstractC061004r;
import p000X.AbstractC08940Hq;
import p000X.AbstractC76803hP;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass518;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C25283Btk;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41681s6;
import p000X.C49832O0k;
import p000X.C4QL;
import p000X.C4T5;
import p000X.C4UO;
import p000X.C60842pM;
import p000X.C60942pY;
import p000X.C60952pZ;
import p000X.C672232p;
import p000X.C85463yV;
import p000X.C85473yW;
import p000X.EnumC60882pR;
import p000X.InterfaceC75983eJ;
import p000X.JJF;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class AppModuleDownloadActivity2 extends FbFragmentActivity implements CallerContextable, AnonymousClass518 {
    public Intent A01;
    public String A02;
    public String A03;
    public String A04;
    public String[] A05;
    public boolean A06;
    public boolean A07;
    public final Set A0C = AnonymousClass001.A0x();
    public int A00 = -1;
    public final C273418w A0A = C273518x.A00(65727);
    public final C273418w A08 = C273518x.A00(16880);
    public final C273418w A09 = C273518x.A00(114740);
    public final C273418w A0B = C273518x.A00(3);
    public final InterfaceC75983eJ A0D = new C49832O0k(this, 3);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0028. Please report as an issue. */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 com.facebook.voltron.ui.impl.AppModuleDownloadActivity2) */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1 A[Catch: all -> 0x00f2, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x0009, B:11:0x0012, B:13:0x0018, B:15:0x001c, B:16:0x0028, B:17:0x002b, B:18:0x0034, B:21:0x0057, B:23:0x005f, B:48:0x00b9, B:50:0x00c1, B:52:0x00c7, B:24:0x0062, B:26:0x006a, B:27:0x006d, B:29:0x0075, B:30:0x0078, B:32:0x0080, B:33:0x0083, B:35:0x008b, B:36:0x008e, B:38:0x0096, B:39:0x0099, B:41:0x00a1, B:42:0x00a4, B:44:0x00ac, B:45:0x00af, B:47:0x00b7, B:55:0x00cf, B:20:0x0052, B:56:0x00e9, B:19:0x0039), top: B:62:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A1A(AppModuleDownloadActivity2 appModuleDownloadActivity2, String str, short s) {
        C0M4 c0m4;
        C4T5 c4t5;
        synchronized (appModuleDownloadActivity2) {
            if (!appModuleDownloadActivity2.A06 && !appModuleDownloadActivity2.A07 && !appModuleDownloadActivity2.isFinishing()) {
                if (s == 2) {
                    Intent intentA00 = appModuleDownloadActivity2.A01;
                    if (intentA00 != null) {
                        String str2 = appModuleDownloadActivity2.A02;
                        if (str2 != null) {
                            C4UO c4uo = (C4UO) C273418w.A0D(appModuleDownloadActivity2.A09);
                            switch (str2.hashCode()) {
                                case -1652477971:
                                    if (str2.equals("com.facebook.pages.app.activity.helper.BizAppHideTitleBarComponentHelper")) {
                                        c0m4 = c4uo.A01;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                            if (c4t5.A01()) {
                                                intentA00 = c4t5.A00(appModuleDownloadActivity2, intentA00);
                                                if (intentA00 == null) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case -1542294190:
                                    if (str2.equals("com.facebook.zero.settings.MobileCenterURLHandler")) {
                                        c0m4 = c4uo.A06;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case -1254040140:
                                    if (str2.equals("com.facebook.timeline.componenthelper.TimelineUriMapHelper")) {
                                        c0m4 = c4uo.A09;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case -710510003:
                                    if (str2.equals("com.facebook.payments.receipt.PaymentsReceiptActivityComponentHelper")) {
                                        c0m4 = c4uo.A07;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case 121066537:
                                    if (str2.equals("com.facebook.growth.attribution.AttributionUriMapper")) {
                                        c0m4 = c4uo.A00;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case 139068275:
                                    if (str2.equals("com.facebook.account.login.annotations.LoginViaBrowserComponentHelper")) {
                                        c0m4 = c4uo.A05;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case 347059536:
                                    if (str2.equals("com.facebook.maps.GenericMapsUriMapHelper")) {
                                        c0m4 = c4uo.A04;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case 621389955:
                                    if (str2.equals("com.facebook.silverstone.deeplink.FbSilverstoneUriHandler")) {
                                        c0m4 = c4uo.A03;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                case 1719647294:
                                    if (str2.equals("com.facebook.payments.chromecustomtabs.CustomTabMainActivityComponentHelper")) {
                                        c0m4 = c4uo.A02;
                                        c4t5 = (C4T5) c0m4.get();
                                        if (c4t5 != null) {
                                        }
                                    }
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                                default:
                                    C18960nH.A0P("AppModuleDownloadActivity2", "Failed to get component helper %s", str2);
                                    break;
                            }
                            appModuleDownloadActivity2.finish();
                        }
                        intentA00.addFlags(33554432);
                        ((C06I) C273418w.A0D(appModuleDownloadActivity2.A0B)).A06().A0B(appModuleDownloadActivity2, intentA00);
                        appModuleDownloadActivity2.setResult(-1);
                        appModuleDownloadActivity2.finish();
                    } else {
                        C18960nH.A0G("AppModuleDownloadActivity2", "No redirect intent, failing");
                    }
                    C18960nH.A0F("AppModuleDownloadActivity2", "Failed to get destination intent");
                }
                Intent intentPutExtra = AbstractC76803hP.A03().putExtra("app_module_download_cancel_reason", str).putExtra("app_module_download_error", appModuleDownloadActivity2.A03);
                C24750yX.A0C(intentPutExtra);
                appModuleDownloadActivity2.setResult(0, intentPutExtra);
                appModuleDownloadActivity2.finish();
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        this.A07 = true;
        C60842pM c60842pM = (C60842pM) C273418w.A0D(this.A08);
        synchronized (c60842pM) {
            Set set = c60842pM.A07;
            synchronized (set) {
                set.remove(this);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws C85473yW, C85463yV {
        super.A31(bundle);
        C41681s6 c41681s6 = new C41681s6(this);
        C25283Btk c25283Btk = new C25283Btk();
        C4QL c4ql = new C4QL(c25283Btk, c41681s6, 0, 0);
        c4ql.A03 = new String[]{"fbUserSession"};
        BitSet bitSet = new BitSet(1);
        c4ql.A02 = bitSet;
        c4ql.A01 = c25283Btk;
        c4ql.A00 = c41681s6;
        bitSet.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4ql.A01.A00 = A2g();
        BitSet bitSet2 = c4ql.A02;
        bitSet2.set(0);
        AbstractC88894Cm.A01(bitSet2, c4ql.A03);
        c4ql.A0D();
        C25283Btk c25283Btk2 = c4ql.A01;
        C24750yX.A0C(c25283Btk2);
        setContentView(LithoView.A03(c25283Btk2, c41681s6));
        String[] strArr = this.A05;
        if (strArr != null) {
            C60942pY c60942pYA00 = ((C60842pM) C273418w.A0D(this.A08)).A00(new C672232p(EnumC60882pR.A04, "com.facebook.voltron.ui.impl.AppModuleDownloadActivity2", this.A04, AbstractC061004r.A0G(strArr), this.A00));
            Executor executor = JJF.A00;
            InterfaceC75983eJ interfaceC75983eJ = this.A0D;
            C24750yX.A0G(executor, 0);
            C24750yX.A0G(interfaceC75983eJ, 1);
            C60952pZ c60952pZ = new C60952pZ(new WeakReference(interfaceC75983eJ), executor);
            synchronized (c60942pYA00.A03) {
                c60942pYA00.A04.add(c60952pZ);
                C60942pY.A02(c60942pYA00);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        Intent intent = getIntent();
        this.A05 = intent.getStringArrayExtra("app_module_names");
        this.A01 = (Intent) intent.getParcelableExtra(AbstractC93724aA.A00(197));
        this.A02 = intent.getStringExtra("component_helper_name");
        this.A04 = intent.getStringExtra("redirect_component_name");
        this.A00 = intent.getIntExtra("redirect_fragment_id", -1);
        if (C18960nH.A01.BYv(3)) {
            C24750yX.A0C(Arrays.toString(this.A05));
        }
        String[] strArr = this.A05;
        if (strArr == null || strArr.length == 0) {
            C273418w.A06(this.A0A).DBI("AppModuleDownloadActivity2", "Null or empty value for EXTRA_MODULE_NAMES");
            A1A(this, "app_module_download_cancel_reason_error", (short) 3);
        }
        Set set = ((C60842pM) C273418w.A0D(this.A08)).A07;
        synchronized (set) {
            set.add(this);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        A1A(this, "app_module_download_cancel_reason_back", (short) 4);
        this.A06 = true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(-530854430);
        super.onPause();
        C0DX.A07(-127029568, iA00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(1425323756);
        super.onResume();
        C0DX.A07(215826944, iA00);
    }
}
