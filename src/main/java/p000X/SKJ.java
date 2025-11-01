package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.RemoteException;
import com.facebook.neko.directinstall.installer.XiaomiDirectInstallAgentManager$2;
import com.xiaomi.market.IMarketDownloadService;
import java.util.Map;

/* loaded from: classes11.dex */
public final class SKJ extends AbstractC58451TGp {
    public int A00;
    public ServiceConnection A01;
    public UAI A02;
    public U8E A03;
    public XiaomiDirectInstallAgentManager$2 A04;
    public NKE A05;
    public IMarketDownloadService A06;
    public String A07;
    public Map A08;
    public boolean A09;
    public boolean A0A;

    public static int A00(SKJ skj) {
        int iAWi = 1;
        try {
            IMarketDownloadService iMarketDownloadService = skj.A06;
            if (iMarketDownloadService == null) {
                return 1;
            }
            iAWi = iMarketDownloadService.AWi();
            return iAWi;
        } catch (RemoteException e) {
            e.getMessage();
            return iAWi;
        }
    }

    public static boolean A01(SKJ skj) {
        Intent intent = new Intent();
        NNP nnp = ((AbstractC58451TGp) skj).A05;
        NNP.A01(nnp, "IPC_SERVICE_BIND_REQUESTED");
        intent.setComponent(new ComponentName(AbstractC44809L6o.A00(374), "com.xiaomi.market.data.MarketDownloadService"));
        UAI uai = skj.A02;
        Context context = ((AbstractC58451TGp) skj).A01;
        ServiceConnection serviceConnection = skj.A01;
        boolean zABv = uai.ABv(context, intent, serviceConnection);
        if (zABv) {
            return zABv;
        }
        NNP.A01(nnp, "FALLBACK_TO_XIAOMI_DISCOVER_SERVICE");
        intent.setComponent(new ComponentName(AbstractC44809L6o.A00(373), "com.xiaomi.market.data.MarketDownloadService"));
        return uai.ABv(context, intent, serviceConnection);
    }
}
