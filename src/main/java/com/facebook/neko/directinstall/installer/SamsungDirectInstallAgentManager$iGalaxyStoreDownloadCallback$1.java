package com.facebook.neko.directinstall.installer;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC58451TGp;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.NNP;
import p000X.RunnableC59598Ttd;
import p000X.RunnableC59599Tte;
import p000X.RunnableC59698Tvk;
import p000X.SKI;
import p000X.SUG;
import p000X.SUS;
import p000X.TMY;

/* loaded from: classes11.dex */
public final class SamsungDirectInstallAgentManager$iGalaxyStoreDownloadCallback$1 extends Binder implements IGalaxyStoreDownloadCallback {
    public final /* synthetic */ SKI A00;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SamsungDirectInstallAgentManager$iGalaxyStoreDownloadCallback$1(SKI ski) {
        this();
        this.A00 = ski;
        C0DX.A09(678009440, C0DX.A03(1308273485));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3N(String str, int i) {
        SUG sug;
        String str2;
        String str3;
        int iA03 = C0DX.A03(953962677);
        SKI ski = this.A00;
        String strValueOf = String.valueOf(i);
        if (strValueOf != null) {
            switch (strValueOf.hashCode()) {
                case 1447:
                    str3 = "-4";
                    if (!strValueOf.equals(str3)) {
                        sug = SUG.A04;
                        break;
                    } else {
                        sug = SUG.A03;
                        break;
                    }
                case 1335965481:
                    str3 = "-20004";
                    if (!strValueOf.equals(str3)) {
                    }
                    break;
                case 1448635040:
                    str2 = "100001";
                    if (!strValueOf.equals(str2)) {
                        sug = SUG.A02;
                        break;
                    }
                    break;
                case 1448635042:
                    str2 = "100003";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1448635047:
                    str3 = "100008";
                    if (!strValueOf.equals(str3)) {
                    }
                    break;
                case 1448635134:
                    str2 = "100032";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1448635166:
                    str2 = "100043";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1448635167:
                    str2 = "100044";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1477268034:
                    str2 = "200400";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1477268035:
                    str2 = "200401";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1477268037:
                    str2 = "200403";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1477268997:
                    str2 = "200502";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
                case 1477268998:
                    str2 = "200503";
                    if (!strValueOf.equals(str2)) {
                    }
                    break;
            }
        }
        ((AbstractC58451TGp) ski).A02.post(i == ((AbstractC58451TGp) ski).A00 ? new RunnableC59598Ttd(ski) : new RunnableC59698Tvk(ski, sug, i));
        C0DX.A09(-1949017307, iA03);
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback
    public void CN1(String str, float f, long j) {
        int iA03 = C0DX.A03(-429939291);
        C24750yX.A0G(str, 0);
        SKI ski = this.A00;
        NNP.A00(null, ((AbstractC58451TGp) ski).A05, j == 0 ? null : Long.valueOf((((long) (j * f)) * 100) / j), "RUNNING_DOWNLOAD", null, null);
        TMY.A00(SUS.A07, ((AbstractC58451TGp) ski).A04, f * 100.0d);
        C0DX.A09(-1332060998, iA03);
    }

    @Override // com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback
    public void CWF(String str, int i, String str2) {
        NNP nnp;
        String str3;
        int iA03 = C0DX.A03(-177021894);
        SKI ski = this.A00;
        if (i == 0) {
            ((AbstractC58451TGp) ski).A04.A01(SUS.A0D);
            nnp = ((AbstractC58451TGp) ski).A05;
            str3 = "DOWNLOAD_WAITING";
        } else if (i == 1) {
            ((AbstractC58451TGp) ski).A04.A01(SUS.A07);
            nnp = ((AbstractC58451TGp) ski).A05;
            str3 = "RUNNING_DOWNLOAD";
        } else if (i != 3) {
            if (i == 4) {
                ski.A02.post(new RunnableC59599Tte(ski));
            }
            C0DX.A09(82889272, iA03);
        } else {
            ((AbstractC58451TGp) ski).A04.A01(SUS.A0A);
            nnp = ((AbstractC58451TGp) ski).A05;
            str3 = "START_INSTALL";
        }
        NNP.A01(nnp, str3);
        C0DX.A09(82889272, iA03);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        C0DX.A09(485096436, C0DX.A03(-1077808869));
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3;
        int iA03 = C0DX.A03(-509569779);
        String strA00 = AbstractC50862Ofx.A00(77);
        if (i >= 1) {
            if (i <= 16777215) {
                parcel.enforceInterface(strA00);
                if (i == 1) {
                    CWF(parcel.readString(), parcel.readInt(), parcel.readString());
                } else if (i == 2) {
                    C3N(parcel.readString(), parcel.readInt());
                } else if (i == 3) {
                    CN1(parcel.readString(), parcel.readFloat(), parcel.readLong());
                }
                i3 = -461081625;
                C0DX.A09(i3, iA03);
                return true;
            }
            if (i == 1598968902) {
                parcel2.writeString(strA00);
                i3 = -1435321624;
                C0DX.A09(i3, iA03);
                return true;
            }
        }
        boolean zOnTransact = super.onTransact(i, parcel, parcel2, i2);
        C0DX.A09(-1117603650, iA03);
        return zOnTransact;
    }

    public SamsungDirectInstallAgentManager$iGalaxyStoreDownloadCallback$1() {
        int iA03 = C0DX.A03(1964293957);
        attachInterface(this, AbstractC50862Ofx.A00(77));
        C0DX.A09(1552819372, iA03);
    }
}
