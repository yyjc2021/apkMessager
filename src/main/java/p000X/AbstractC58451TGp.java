package p000X;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import com.facebook.neko.directinstall.installer.DirectInstallDownloadEvent;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadService;
import com.xiaomi.market.IMarketDownloadService;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.CRC32;
import redex.C$StoreFenceHelper;

/* renamed from: X.TGp */
/* loaded from: classes11.dex */
public abstract class AbstractC58451TGp {
    public int A00;
    public final Context A01;
    public final Handler A02 = AnonymousClass001.A09();
    public final UAH A03;
    public final TMY A04;
    public final NNP A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final U8E A0A;
    public final InterfaceC50421ORx A0B;

    public AbstractC58451TGp(Context context, C57203Sil c57203Sil, String str) {
        this.A01 = context;
        this.A06 = c57203Sil.A06;
        this.A04 = c57203Sil.A02;
        this.A08 = c57203Sil.A08;
        this.A05 = c57203Sil.A04;
        this.A03 = c57203Sil.A00;
        this.A07 = c57203Sil.A07;
        this.A09 = str;
        this.A0A = c57203Sil.A03;
        this.A0B = c57203Sil.A01.BOk();
    }

    public void A02() {
        AtomicReference atomicReference;
        if (this instanceof SKJ) {
            SKJ skj = (SKJ) this;
            NNP.A01(((AbstractC58451TGp) skj).A05, "IPC_SERVICE_UNBIND_REQUESTED");
            try {
                IMarketDownloadService iMarketDownloadService = skj.A06;
                if (iMarketDownloadService != null) {
                    iMarketDownloadService.DGI(skj.A04);
                }
                skj.A02.DGT(((AbstractC58451TGp) skj).A01, skj.A01);
                skj.A06 = null;
                return;
            } catch (RemoteException | IllegalArgumentException e) {
                e.getMessage();
                return;
            }
        }
        if (this instanceof SKI) {
            SKI ski = (SKI) this;
            ServiceConnection serviceConnection = ski.A00;
            NNP.A01(((AbstractC58451TGp) ski).A05, "IPC_SERVICE_UNBIND_REQUESTED");
            UAI uai = ski.A03;
            Context context = ((AbstractC58451TGp) ski).A01;
            C24750yX.A0B(context);
            uai.DGT(context, serviceConnection);
            atomicReference = ski.A06;
        } else {
            if (this instanceof SKG) {
                NNP.A01(this.A05, "IPC_SERVICE_UNBIND_REQUESTED");
                return;
            }
            SKH skh = (SKH) this;
            NNP.A01(((AbstractC58451TGp) skh).A05, "IPC_SERVICE_UNBIND_REQUESTED");
            UAI uai2 = skh.A05;
            Context context2 = ((AbstractC58451TGp) skh).A01;
            C24750yX.A0B(context2);
            uai2.DGT(context2, skh.A01);
            atomicReference = skh.A06;
        }
        atomicReference.set(null);
    }

    public void A03() {
        TMY tmy;
        if (!(this instanceof SKJ)) {
            if (this instanceof SKI) {
                SKI ski = (SKI) this;
                NNP nnp = ((AbstractC58451TGp) ski).A05;
                NNP.A01(nnp, "IPC_SERVICE_INSTALL_REQUESTED");
                IGalaxyStoreDownloadService iGalaxyStoreDownloadService = (IGalaxyStoreDownloadService) ski.A06.get();
                if (iGalaxyStoreDownloadService == null) {
                    NNP.A01(nnp, "IPC_SERVICE_INSTALL_REQUEST_SKIPPED");
                    return;
                }
                try {
                    iGalaxyStoreDownloadService.APK(SKI.A00(ski, true), ski.A04);
                    NNP.A01(nnp, "IPC_SERVICE_INSTALL_START");
                    return;
                } catch (RemoteException e) {
                    nnp.A03(e.getMessage());
                    tmy = ((AbstractC58451TGp) ski).A04;
                }
            } else if (!(this instanceof SKG)) {
                NNP nnp2 = this.A05;
                NNP.A01(nnp2, "IPC_SERVICE_INSTALL_REQUESTED");
                NNP.A01(nnp2, "IPC_SERVICE_INSTALL_REQUEST_SKIPPED");
                return;
            } else {
                NNP nnp3 = this.A05;
                NNP.A01(nnp3, "IPC_SERVICE_INSTALL_REQUESTED");
                try {
                    throw new C25040zi(AnonymousClass000.A00(16));
                } catch (Exception e2) {
                    nnp3.A03(e2.getMessage());
                    tmy = this.A04;
                }
            }
            tmy.A01(SUS.A04);
            return;
        }
        SKJ skj = (SKJ) this;
        NNP nnp4 = ((AbstractC58451TGp) skj).A05;
        NNP.A01(nnp4, "IPC_SERVICE_INSTALL_REQUESTED");
        if (skj.A06 == null) {
            NNP.A01(nnp4, "IPC_SERVICE_INSTALL_REQUEST_SKIPPED");
            skj.A09 = true;
            return;
        }
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("ref", ((AbstractC58451TGp) skj).A07);
            bundleA0G.putString("callerPackage", ((AbstractC58451TGp) skj).A01.getPackageName());
            bundleA0G.putString("packageName", ((AbstractC58451TGp) skj).A06);
            long jNextLong = new SecureRandom().nextLong();
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 60000);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(jNextLong);
            sbA0k.append(':');
            bundleA0G.putString("nonce", AbstractC93734aB.A1A(sbA0k, iCurrentTimeMillis));
            C22210sx c22210sx = new C22210sx('a', 'z');
            C22210sx c22210sx2 = new C22210sx('A', 'Z');
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            AbstractC11850Vz.A05(c22210sx, arrayListA0t);
            AbstractC11850Vz.A05(c22210sx2, arrayListA0t);
            ArrayList arrayListA0e = AbstractC12100Xa.A0e(new C22210sx('0', '9'), arrayListA0t);
            C066307b c066307b = new C066307b(1, 10);
            ArrayList arrayListA1S = AnonymousClass177.A1S(c066307b);
            Iterator it = c066307b.iterator();
            while (it.hasNext()) {
                ((AbstractC09700Me) it).A00();
                C08020Dh c08020Dh = AbstractC08010Dg.A00;
                AnonymousClass001.A1J(arrayListA1S, AbstractC08010Dg.A01.A06(0, arrayListA0e.size()));
            }
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
            Iterator it2 = arrayListA1S.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(arrayListA0e.get(C18P.A08(it2)));
            }
            String strA0b = AbstractC12100Xa.A0b("", "", "", arrayListA1S2, null, -1);
            String strA0Z = AbstractC10760Rg.A0Z(strA0b, "mimarket");
            CRC32 crc32 = new CRC32();
            crc32.update(AbstractC44812L6r.A1Z(strA0Z));
            long value = crc32.getValue();
            StringBuilder sbA0n = AnonymousClass001.A0n(strA0b);
            sbA0n.append(':');
            String strA0u = AbstractC50863Ofy.A0u(sbA0n, value);
            skj.A07 = strA0u;
            bundleA0G.putString("requestId", strA0u);
            bundleA0G.putString("referrer", ((AbstractC58451TGp) skj).A08);
            bundleA0G.toString();
            if (skj.A06.API(bundleA0G)) {
                NNP.A01(nnp4, "IPC_SERVICE_INSTALL_START");
            } else {
                skj.A02();
            }
        } catch (RemoteException | SecurityException e3) {
            nnp4.A03(e3.getMessage());
        }
    }

    public void A04(SUG sug, SUS sus, String str, String str2) {
        if (sug != null) {
            TMY tmy = this.A04;
            DirectInstallDownloadEvent directInstallDownloadEvent = new DirectInstallDownloadEvent();
            directInstallDownloadEvent.A01 = sus;
            directInstallDownloadEvent.A00 = sug;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tmy.A02(directInstallDownloadEvent);
        } else {
            this.A04.A01(sus);
        }
        A02();
        boolean zEquals = "SUCCESS_INSTALL".equals(str);
        NNP nnp = this.A05;
        if (!zEquals) {
            nnp.A03(str2);
            return;
        }
        NNP.A00(null, nnp, null, "SUCCESS_INSTALL", null, null);
        UAH uah = this.A03;
        uah.AAe(this.A01, nnp);
        uah.D9e(this.A06);
    }
}
