package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.review.internal.zzd;
import com.google.android.play.core.review.internal.zzf;
import com.google.android.play.core.review.zzh;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class O9L implements Runnable {
    public static final String __redex_internal_original_name = "zzj";
    public AnonymousClass415 A00 = null;

    public O9L() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:213:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws RemoteException {
        AnonymousClass415 anonymousClass415;
        List<O9L> list;
        IInterface iInterface;
        Map map;
        try {
            if (this instanceof MDl) {
                MDl mDl = (MDl) this;
                try {
                    C48000Mrr c48000Mrr = mDl.A01;
                    IInterface iInterface2 = c48000Mrr.A00.A04;
                    String str = c48000Mrr.A01;
                    Bundle bundleA0G = C18N.A0G();
                    synchronized (AbstractC47604Ml8.class) {
                        map = AbstractC47604Ml8.A00;
                        C18N.A1N("java", map, 11004);
                    }
                    bundleA0G.putInt(AbstractC56223RyW.A00(40), AnonymousClass001.A01(map.get("java")));
                    if (map.containsKey("native")) {
                        bundleA0G.putInt("playcore_native_version", AnonymousClass001.A01(map.get("native")));
                    }
                    if (map.containsKey("unity")) {
                        bundleA0G.putInt("playcore_unity_version", AnonymousClass001.A01(map.get("unity")));
                    }
                    zzh zzhVar = new zzh(mDl.A00, c48000Mrr);
                    zzd zzdVar = (zzd) iInterface2;
                    int iA03 = C0DX.A03(1007289266);
                    int iA032 = C0DX.A03(961006206);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    C0DX.A09(-1288377358, iA032);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(1);
                    bundleA0G.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(zzhVar);
                    int iA033 = C0DX.A03(-638624634);
                    try {
                        zzdVar.A00.transact(2, parcelObtain, null, 1);
                        parcelObtain.recycle();
                        C0DX.A09(-1620789150, iA033);
                        C0DX.A09(2042102170, iA03);
                        return;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        C0DX.A09(-1452337255, iA033);
                        throw th;
                    }
                } catch (RemoteException e) {
                    C48297Myp c48297Myp = C48000Mrr.A02;
                    Object[] objArr = {mDl.A01.A01};
                    String strA0h = "error requesting in-app review for %s";
                    if (Log.isLoggable("PlayCore", 6)) {
                        String str2 = c48297Myp.A00;
                        try {
                            strA0h = String.format(Locale.US, "error requesting in-app review for %s", objArr);
                        } catch (IllegalFormatException e2) {
                            strA0h = AbstractC44813L6s.A0h(strA0h, e2, objArr);
                        }
                        Log.e("PlayCore", AbstractC10760Rg.A0k(str2, " : ", strA0h), e);
                    }
                    mDl.A00.A04(AnonymousClass001.A0U(e));
                    return;
                }
            }
            if (this instanceof MDi) {
                NFT nft = ((MDi) this).A00.A00;
                nft.A05.A00("unlinkToDeath", new Object[0]);
                nft.A04.asBinder().unlinkToDeath(nft.A03, 0);
                nft.A04 = null;
                nft.A0C = false;
                return;
            }
            if (this instanceof C46523MDk) {
                C46523MDk c46523MDk = (C46523MDk) this;
                NFT nft2 = c46523MDk.A01.A00;
                IBinder iBinder = c46523MDk.A00;
                if (iBinder == null) {
                    iInterface = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    boolean z = iInterfaceQueryLocalInterface instanceof zzf;
                    iInterface = iInterfaceQueryLocalInterface;
                    if (!z) {
                        zzd zzdVar2 = new zzd();
                        int iA034 = C0DX.A03(-304718635);
                        zzdVar2.A00 = iBinder;
                        C0DX.A09(2126014963, iA034);
                        C0DX.A09(959402253, C0DX.A03(-1162431932));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        iInterface = zzdVar2;
                    }
                }
                nft2.A04 = iInterface;
                C48297Myp c48297Myp2 = nft2.A05;
                c48297Myp2.A00("linkToDeath", new Object[0]);
                try {
                    nft2.A04.asBinder().linkToDeath(nft2.A03, 0);
                } catch (RemoteException e3) {
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", AbstractC10760Rg.A0k(c48297Myp2.A00, " : ", "linkToDeath failed"), e3);
                    }
                }
                nft2.A0C = false;
                list = nft2.A09;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC44810L6p.A0g(it).run();
                }
            } else {
                if (this instanceof MDh) {
                    NFT nft3 = ((MDh) this).A00;
                    if (nft3.A04 != null) {
                        nft3.A05.A00("Unbind from service.", new Object[0]);
                        nft3.A00.unbindService(nft3.A02);
                        nft3.A0C = false;
                        nft3.A04 = null;
                        nft3.A02 = null;
                    }
                    NFT.A00(nft3);
                    return;
                }
                MDj mDj = (MDj) this;
                NFT nft4 = mDj.A01;
                O9L o9l = mDj.A00;
                if (nft4.A04 != null || nft4.A0C) {
                    if (!nft4.A0C) {
                        o9l.run();
                        return;
                    } else {
                        nft4.A05.A00("Waiting to bind to the service.", new Object[0]);
                        nft4.A09.add(o9l);
                        return;
                    }
                }
                C48297Myp c48297Myp3 = nft4.A05;
                c48297Myp3.A00("Initiate binding to the service.", new Object[0]);
                list = nft4.A09;
                list.add(o9l);
                NR3 nr3 = new NR3(nft4);
                nft4.A02 = nr3;
                nft4.A0C = true;
                if (nft4.A00.bindService(nft4.A01, nr3, 1)) {
                    return;
                }
                c48297Myp3.A00("Failed to bind to the service.", new Object[0]);
                nft4.A0C = false;
                for (O9L o9l2 : list) {
                    OKJ okj = new OKJ();
                    AnonymousClass415 anonymousClass4152 = o9l2.A00;
                    if (anonymousClass4152 != null) {
                        anonymousClass4152.A04(okj);
                    }
                }
            }
            list.clear();
            return;
        } catch (Exception e4) {
            anonymousClass415 = this.A00;
            if (anonymousClass415 == null) {
            }
        }
        anonymousClass415 = this.A00;
        if (anonymousClass415 == null) {
            anonymousClass415.A04(e4);
        }
    }
}
