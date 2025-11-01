package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.LUv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45177LUv extends NH4 implements InterfaceC50584Ob0, InterfaceC50582Oay, InterfaceC50581Oax {
    public FbUserSession A00;
    public boolean A01;

    private final void A00() {
        Bundle bundle;
        if (this.A01) {
            this.A01 = false;
            NOT notA00 = NOT.A00();
            Map mapEmptyMap = Collections.emptyMap();
            InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
            ZonePolicy zonePolicy = null;
            if (interfaceC50561OYr != null) {
                LLK llk = (LLK) interfaceC50561OYr;
                bundle = llk.A0A;
                zonePolicy = llk.A0g;
            } else {
                bundle = null;
            }
            notA00.A06(bundle, zonePolicy, "checkpoint_flow_closed", mapEmptyMap);
        }
    }

    private final void A01(String str) {
        Bundle bundle;
        if (this.A01) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("action_name", str);
            NOT notA00 = NOT.A00();
            InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
            ZonePolicy zonePolicy = null;
            if (interfaceC50561OYr != null) {
                LLK llk = (LLK) interfaceC50561OYr;
                bundle = llk.A0A;
                zonePolicy = llk.A0g;
            } else {
                bundle = null;
            }
            notA00.A06(bundle, zonePolicy, "checkpoint_flow_log_action", mapA0w);
        }
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onBrowserClose() {
        A00();
    }

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public boolean onHandleBackButtonPress() {
        InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
        if (interfaceC50561OYr != null) {
            interfaceC50561OYr.AGK(2, null);
        }
        A00();
        return true;
    }

    @Override // p000X.NH4, p000X.InterfaceC50581Oax
    public boolean onJsPrompt(String str, String str2, String str3, ORV orv) {
        C24750yX.A0G(orv, 3);
        ((C49136NhJ) orv).A00.cancel();
        return true;
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void onPageFinished(LVK lvk, String str) {
        Bundle bundle;
        Bundle extras;
        boolean zA0V = C24750yX.A0V(lvk, str);
        if (this.A01) {
            return;
        }
        this.A01 = zA0V;
        HashMap mapA0w = AnonymousClass001.A0w();
        Intent intent = this.mIntent;
        ZonePolicy zonePolicy = null;
        if (intent != null && intent.getExtras() != null) {
            Intent intent2 = this.mIntent;
            mapA0w.put("flow_id", (intent2 == null || (extras = intent2.getExtras()) == null) ? null : extras.getString(ECE.A00(281)));
        }
        NOT notA00 = NOT.A00();
        InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
        if (interfaceC50561OYr != null) {
            LLK llk = (LLK) interfaceC50561OYr;
            bundle = llk.A0A;
            zonePolicy = llk.A0g;
        } else {
            bundle = null;
        }
        notA00.A06(bundle, zonePolicy, "checkpoint_flow_opened", mapA0w);
    }

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public void shouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        String queryParameter;
        C24750yX.A0G(str, 1);
        Bundle bundle = null;
        Uri uriA04 = C0C4.A04(str);
        if (uriA04 != null) {
            ZonePolicy zonePolicy = null;
            if (NQ1.A06(uriA04) && (queryParameter = uriA04.getQueryParameter("cookie")) != null && queryParameter.length() != 0) {
                C54I c54iA00 = C54I.A00();
                try {
                    CookieManager.getInstance().removeAllCookies(null);
                    return;
                } catch (Exception unused) {
                    c54iA00.schedule(new OEJ(null, c54iA00, 0), 3 << 0, TimeUnit.SECONDS);
                    return;
                }
            }
            if (!NQ1.A06(uriA04) || !"/".equals(uriA04.getEncodedPath())) {
                if (NQ1.A06(uriA04) && ConstantsKt.CAMERA_ID_BACK.equals(uriA04.getQueryParameter("dismiss"))) {
                    A01("dismissed");
                } else {
                    if (!NQ1.A08(uriA04, NQ1.A01)) {
                        return;
                    }
                    A01("logout");
                    NOT notA00 = NOT.A00();
                    HashMap mapA0w = AnonymousClass001.A0w();
                    InterfaceC50561OYr interfaceC50561OYr = this.mFragmentController;
                    if (interfaceC50561OYr != null) {
                        LLK llk = (LLK) interfaceC50561OYr;
                        bundle = llk.A0A;
                        zonePolicy = llk.A0g;
                    }
                    notA00.A05(bundle, zonePolicy, "LOGOUT_USER", mapA0w);
                }
            }
            A00();
            InterfaceC50561OYr interfaceC50561OYr2 = this.mFragmentController;
            if (interfaceC50561OYr2 != null) {
                ((LLK) interfaceC50561OYr2).A00 = -1;
                interfaceC50561OYr2.AGL(str);
            }
        }
    }
}
