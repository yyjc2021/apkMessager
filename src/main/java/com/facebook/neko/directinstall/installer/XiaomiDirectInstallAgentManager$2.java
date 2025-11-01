package com.facebook.neko.directinstall.installer;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.xiaomi.market.IDownloadCallback;
import com.xiaomi.market.IDownloadCallback$Stub$Proxy;
import java.util.Map;
import org.webrtc.VideoCodecInfo;
import p000X.AbstractC58451TGp;
import p000X.C0DX;
import p000X.NNP;
import p000X.RunnableC59598Ttd;
import p000X.RunnableC59698Tvk;
import p000X.SKJ;
import p000X.SUG;
import p000X.SUS;
import p000X.TMY;

/* loaded from: classes11.dex */
public final class XiaomiDirectInstallAgentManager$2 extends Binder implements IDownloadCallback {
    public final /* synthetic */ SKJ A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XiaomiDirectInstallAgentManager$2(SKJ skj) {
        this();
        this.A00 = skj;
        C0DX.A09(669819278, C0DX.A03(-1448477207));
    }

    public static IDownloadCallback A00(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.xiaomi.market.IDownloadCallback");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof IDownloadCallback)) {
            return (IDownloadCallback) iInterfaceQueryLocalInterface;
        }
        IDownloadCallback$Stub$Proxy iDownloadCallback$Stub$Proxy = new IDownloadCallback$Stub$Proxy();
        int iA03 = C0DX.A03(2001306125);
        iDownloadCallback$Stub$Proxy.A00 = iBinder;
        C0DX.A09(-1078892535, iA03);
        return iDownloadCallback$Stub$Proxy;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(int i, String str) {
        SUG sug;
        String str2;
        String str3;
        int iA03 = C0DX.A03(1240505979);
        SKJ skj = this.A00;
        NNP nnp = ((AbstractC58451TGp) skj).A05;
        nnp.A00 = skj.A07;
        nnp.A01 = str;
        String strValueOf = String.valueOf(i);
        if (strValueOf == null) {
            sug = SUG.A04;
        } else {
            int iHashCode = strValueOf.hashCode();
            if (iHashCode != 52) {
                if (iHashCode == 1568) {
                    str3 = "11";
                } else if (iHashCode == 1573) {
                    str3 = "16";
                } else if (iHashCode != 1601) {
                    if (iHashCode != 1629) {
                        if (iHashCode == 1507430) {
                            str2 = "1007";
                        } else if (iHashCode == 1507454) {
                            str2 = "1010";
                        } else if (iHashCode == 1606) {
                            str2 = "28";
                        } else if (iHashCode != 1607) {
                            switch (iHashCode) {
                                case 1633:
                                    str2 = "34";
                                    break;
                                case 1634:
                                    str2 = "35";
                                    break;
                                case 1635:
                                    str3 = "36";
                                    break;
                                case 1636:
                                    str3 = "37";
                                    break;
                            }
                        } else {
                            str2 = VideoCodecInfo.H264_LEVEL_4_1;
                        }
                    } else if (strValueOf.equals("30")) {
                        sug = SUG.A02;
                    }
                    sug = SUG.A04;
                } else {
                    str2 = "23";
                }
                if (strValueOf.equals(str3)) {
                    sug = SUG.A03;
                }
            } else {
                str2 = "4";
            }
            if (!strValueOf.equals(str2)) {
            }
        }
        ((AbstractC58451TGp) skj).A02.post(i == ((AbstractC58451TGp) skj).A00 ? new RunnableC59598Ttd(skj) : new RunnableC59698Tvk(skj, sug, i));
        C0DX.A09(-346782530, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(int i, String str) {
        String str2;
        Map map;
        Integer numValueOf;
        int iA03 = C0DX.A03(1093326931);
        final SKJ skj = this.A00;
        NNP nnp = ((AbstractC58451TGp) skj).A05;
        nnp.A00 = skj.A07;
        nnp.A01 = str;
        if (i == 3) {
            ((AbstractC58451TGp) skj).A04.A01(SUS.A07);
            str2 = "RUNNING_DOWNLOAD";
        } else {
            if (i != 6) {
                if (i == 9) {
                    TMY.A00(SUS.A0B, ((AbstractC58451TGp) skj).A04, 100.0d);
                    ((AbstractC58451TGp) skj).A02.post(new Runnable() { // from class: X.Ttf
                        public static final String __redex_internal_original_name = "XiaomiDirectInstallAgentManager$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            skj.A04(null, SUS.A0C, "SUCCESS_INSTALL", null);
                        }
                    });
                }
                map = skj.A08;
                numValueOf = Integer.valueOf(i);
                if (map.containsKey(numValueOf)) {
                    map.get(numValueOf);
                }
                C0DX.A09(2138474281, iA03);
            }
            ((AbstractC58451TGp) skj).A04.A01(SUS.A0A);
            str2 = "START_INSTALL";
        }
        NNP.A01(nnp, str2);
        map = skj.A08;
        numValueOf = Integer.valueOf(i);
        if (map.containsKey(numValueOf)) {
        }
        C0DX.A09(2138474281, iA03);
    }

    private void A03(String str, float f) {
        int iA03 = C0DX.A03(1065219540);
        SKJ skj = this.A00;
        NNP nnp = ((AbstractC58451TGp) skj).A05;
        nnp.A00 = skj.A07;
        nnp.A01 = str;
        NNP.A00(null, nnp, Long.valueOf((long) f), "RUNNING_DOWNLOAD", null, null);
        TMY.A00(SUS.A07, ((AbstractC58451TGp) skj).A04, f);
        C0DX.A09(2120750211, iA03);
    }

    @Override // com.xiaomi.market.IDownloadCallback
    public void C3O(String str, int i, String str2) {
        int i2;
        int iA03 = C0DX.A03(93185211);
        if (SKJ.A00(this.A00) >= 2) {
            i2 = 1253019088;
        } else {
            A01(i, "");
            i2 = -363791660;
        }
        C0DX.A09(i2, iA03);
    }

    @Override // com.xiaomi.market.IDownloadCallback
    public void CN2(String str, float f) {
        int i;
        int iA03 = C0DX.A03(1635341675);
        if (SKJ.A00(this.A00) >= 2) {
            i = -928569350;
        } else {
            A03("", f);
            i = 1818862744;
        }
        C0DX.A09(i, iA03);
    }

    @Override // com.xiaomi.market.IDownloadCallback
    public void CWF(String str, int i, String str2) {
        int i2;
        int iA03 = C0DX.A03(1139894094);
        if (SKJ.A00(this.A00) >= 2) {
            i2 = -1203952042;
        } else {
            A02(i, "");
            i2 = -935302539;
        }
        C0DX.A09(i2, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(-668395579, C0DX.A03(-762425002));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-2109416729);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface("com.xiaomi.market.IDownloadCallback");
                switch (i) {
                    case 1:
                        CWF(parcel.readString(), parcel.readInt(), parcel.readString());
                        break;
                    case 2:
                        C3O(parcel.readString(), parcel.readInt(), parcel.readString());
                        break;
                    case 3:
                        String string = parcel.readString();
                        parcel.readLong();
                        CN2(string, parcel.readFloat());
                        break;
                    case 4:
                        parcel.readString();
                        int i4 = parcel.readInt();
                        parcel.readString();
                        A02(i4, parcel.readString());
                        break;
                    case 5:
                        parcel.readString();
                        int i5 = parcel.readInt();
                        parcel.readString();
                        A01(i5, parcel.readString());
                        break;
                    case 6:
                        parcel.readString();
                        parcel.readLong();
                        A03(parcel.readString(), parcel.readFloat());
                        break;
                }
                parcel2.writeNoException();
                i3 = 1062406180;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString("com.xiaomi.market.IDownloadCallback");
                i3 = -1543774960;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(30349999, iA03);
        return zOnTransact;
    }

    public XiaomiDirectInstallAgentManager$2() {
        int iA03 = C0DX.A03(2052793266);
        attachInterface(this, "com.xiaomi.market.IDownloadCallback");
        C0DX.A09(1552423430, iA03);
    }
}
