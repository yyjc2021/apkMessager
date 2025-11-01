package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public final class SKI extends AbstractC58451TGp {
    public ServiceConnection A00;
    public ServiceConnection A01;
    public Handler A02;
    public UAI A03;
    public IGalaxyStoreDownloadCallback A04;
    public AtomicReference A05;
    public AtomicReference A06;

    public static final Bundle A00(SKI ski, boolean z) throws UnsupportedEncodingException {
        String str = ((AbstractC58451TGp) ski).A06;
        String strA0k = AbstractC10760Rg.A0k("https://apps.samsung.com/appquery/appDetail.as?appId=", str, "&nonOrgType=fce692ba&ads=3b9e00d3&referrer=");
        String strEncode = ski.A08;
        if (strEncode != null) {
            try {
                strEncode = URLEncoder.encode(strEncode, "utf-8");
                C18960nH.A0N("DirectInstallAgentManagerSamsung", "%s %s", strA0k, strEncode);
            } catch (UnsupportedEncodingException e) {
                C18960nH.A0H("DirectInstallAgentManagerSamsung", "Referrer cannot be encoded.", e);
            }
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("linkInfo", AbstractC10760Rg.A0Z(strA0k, strEncode));
        if (z) {
            bundleA0G.putString("packageName", str);
            bundleA0G.putString("ads", "3b9e00d3");
            bundleA0G.putString("installReferrer", "fb_direct");
        }
        return bundleA0G;
    }

    public static final void A01(ServiceConnection serviceConnection, SKI ski) {
        NNP nnp = ((AbstractC58451TGp) ski).A05;
        NNP.A01(nnp, "IPC_SERVICE_BIND_REQUESTED");
        try {
            Intent intent = new Intent();
            intent.setClassName(AbstractC44809L6o.A00(372), "com.sec.android.app.samsungapps.downloadservice.GalaxyStoreDownloadService");
            UAI uai = ski.A03;
            Context context = ((AbstractC58451TGp) ski).A01;
            C24750yX.A0B(context);
            if (uai.ABv(context, intent, serviceConnection)) {
                return;
            }
            nnp.A02(EnumC46654MKg.ERROR_SERVICE_UNAVAILABLE);
            ((AbstractC58451TGp) ski).A04.A01(SUS.A04);
            ski.A02();
        } catch (SecurityException e) {
            NNP.A00(null, nnp, null, "FAILED_SERVICE_CONNECTION", e.getMessage(), null);
            ((AbstractC58451TGp) ski).A04.A01(SUS.A04);
            ski.A02();
        }
    }
}
