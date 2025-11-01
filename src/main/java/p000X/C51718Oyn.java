package p000X;

import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import com.facebook.blescan.BleScanOperation;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.Oyn */
/* loaded from: classes10.dex */
public final class C51718Oyn extends REG {
    public int A00;
    public BleScanOperation A01;
    public C52365Pm3 A02;
    public C45197LWs A03;
    public C42F A04;
    public C51717Oym A05;
    public Throwable A06;
    public Throwable A07;
    public Throwable A08;
    public ScheduledExecutorService A09;
    public InterfaceC12750aj A0A;
    public InterfaceC12750aj A0B;
    public InterfaceC12750aj A0C;

    /* JADX WARN: Removed duplicated region for block: B:196:0x003f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List A00(C56952gp c56952gp) {
        int mnc;
        CellIdentityWcdma cellIdentity;
        List<CellInfo> listA08 = c56952gp.A08("CellInfoUtil");
        if (listA08 == null) {
            return listA08;
        }
        ArrayList arrayListA0r = C18O.A0r(listA08);
        for (CellInfo cellInfo : listA08) {
            if (cellInfo instanceof CellInfoCdma) {
                CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
                if (cellIdentity2 != null && cellIdentity2.getBasestationId() != Integer.MAX_VALUE && cellIdentity2.getSystemId() != Integer.MAX_VALUE && cellIdentity2.getNetworkId() != Integer.MAX_VALUE) {
                    arrayListA0r.add(cellInfo);
                }
            } else if (cellInfo instanceof CellInfoGsm) {
                CellIdentityGsm cellIdentity3 = ((CellInfoGsm) cellInfo).getCellIdentity();
                if (cellIdentity3 != null && cellIdentity3.getCid() != Integer.MAX_VALUE && cellIdentity3.getLac() != Integer.MAX_VALUE && cellIdentity3.getMcc() != Integer.MAX_VALUE && cellIdentity3.getMnc() != Integer.MAX_VALUE) {
                    if (cellIdentity3.getMcc() == 0) {
                        mnc = cellIdentity3.getMnc();
                        if (mnc != 0) {
                            arrayListA0r.add(cellInfo);
                        }
                    } else {
                        arrayListA0r.add(cellInfo);
                    }
                }
            } else if (cellInfo instanceof CellInfoLte) {
                CellIdentityLte cellIdentity4 = ((CellInfoLte) cellInfo).getCellIdentity();
                if (cellIdentity4 != null && cellIdentity4.getCi() != Integer.MAX_VALUE && cellIdentity4.getMcc() != Integer.MAX_VALUE && cellIdentity4.getMnc() != Integer.MAX_VALUE) {
                    if (cellIdentity4.getMcc() == 0) {
                        mnc = cellIdentity4.getMnc();
                        if (mnc != 0) {
                        }
                    } else {
                        arrayListA0r.add(cellInfo);
                    }
                }
            } else if ((cellInfo instanceof CellInfoWcdma) && (cellIdentity = ((CellInfoWcdma) cellInfo).getCellIdentity()) != null && cellIdentity.getCid() != Integer.MAX_VALUE && cellIdentity.getLac() != Integer.MAX_VALUE && cellIdentity.getMcc() != Integer.MAX_VALUE && cellIdentity.getMnc() != Integer.MAX_VALUE) {
                if (cellIdentity.getMcc() == 0) {
                    mnc = cellIdentity.getMnc();
                    if (mnc != 0) {
                    }
                } else {
                    arrayListA0r.add(cellInfo);
                }
            }
        }
        return arrayListA0r;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.ArrayList] */
    public static void A01(C51718Oyn c51718Oyn, C52698Prq c52698Prq, Object obj, Object obj2, Object obj3) {
        C48673NGf c48673NGf;
        List list;
        List list2;
        C52714Ps6 c52714Ps6;
        C52638Pqk c52638Pqk;
        Double dValueOf;
        int baseStationLatitude;
        double d;
        int baseStationLongitude;
        double d2;
        Object obj4 = obj;
        boolean z = c52698Prq.A07;
        boolean z2 = c52698Prq.A08;
        int i = z ? 1 : 0;
        if (z2) {
            i = 2;
        }
        int i2 = (z ? 1 : 0) | i;
        int i3 = i2;
        if (c52698Prq.A05) {
            i3 = 4;
        }
        if (c51718Oyn.A00 == (i3 | i2)) {
            if (c51718Oyn.A03 == null) {
                obj4 = null;
            }
            List listA00 = null;
            if (obj4 instanceof C48673NGf) {
                c48673NGf = (C48673NGf) obj4;
                c51718Oyn.A07 = null;
            } else {
                c51718Oyn.A07 = (Throwable) obj4;
                c48673NGf = null;
            }
            boolean z3 = obj2 instanceof List;
            if (z3) {
                ?? A0u = (List) obj2;
                if (c52698Prq.A02 != null) {
                    if (A0u == 0) {
                        A0u = AnonymousClass001.A0t();
                    } else {
                        int size = A0u.size();
                        ArrayList arrayListA0v = AnonymousClass001.A0v(A0u);
                        Collections.sort(arrayListA0v, QC8.A00);
                        A0u = AnonymousClass001.A0u(Math.min(50, arrayListA0v.size()));
                        for (int i4 = 0; i4 < size && A0u.size() < 50; i4++) {
                            C4UK c4uk = (C4UK) arrayListA0v.get(i4);
                            if (c4uk.A00 >= -85 || A0u.size() < 10) {
                                A0u.add(c4uk);
                            }
                        }
                    }
                }
                c51718Oyn.A08 = null;
                list = A0u;
            } else {
                c51718Oyn.A08 = (Throwable) obj2;
                list = null;
            }
            C4UK c4ukA02 = c52698Prq.A08 ? c51718Oyn.A04.A02() : null;
            boolean z4 = obj3 instanceof List;
            if (z4) {
                list2 = (List) obj3;
                c51718Oyn.A06 = null;
            } else {
                c51718Oyn.A06 = (Throwable) obj3;
                list2 = null;
            }
            if (c52698Prq.A06) {
                try {
                    C56952gp c56952gp = c51718Oyn.A02.A00;
                    Preconditions.checkNotNull(c56952gp);
                    CellLocation cellLocationA07 = c56952gp.A07("CellInfoUtil");
                    TelephonyManager telephonyManager = c56952gp.A00;
                    int phoneType = telephonyManager.getPhoneType();
                    String str = phoneType != 0 ? phoneType != 1 ? phoneType != 2 ? phoneType != 3 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "SIP" : "CDMA" : "GSM" : "NONE";
                    String simCountryIso = telephonyManager.getSimCountryIso();
                    String simOperator = telephonyManager.getSimOperator();
                    String simOperatorName = telephonyManager.getSimOperatorName();
                    boolean zHasIccCard = telephonyManager.hasIccCard();
                    String strA00 = AbstractC112905Ra.A00(c56952gp.A05());
                    String networkCountryIso = telephonyManager.getNetworkCountryIso();
                    String networkOperator = telephonyManager.getNetworkOperator();
                    String networkOperatorName = telephonyManager.getNetworkOperatorName();
                    boolean zIsNetworkRoaming = telephonyManager.isNetworkRoaming();
                    if (cellLocationA07 instanceof CdmaCellLocation) {
                        CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocationA07;
                        Double dValueOf2 = null;
                        try {
                            baseStationLatitude = cdmaCellLocation.getBaseStationLatitude();
                            d = baseStationLatitude;
                        } catch (IllegalArgumentException unused) {
                            dValueOf = null;
                        }
                        if (Double.isNaN(d) || baseStationLatitude < -2592000 || baseStationLatitude > 2592000) {
                            throw AbstractC10760Rg.A03("Invalid coordiante value:", baseStationLatitude);
                        }
                        dValueOf = Double.valueOf(d / 14400.0d);
                        try {
                            baseStationLongitude = cdmaCellLocation.getBaseStationLongitude();
                            d2 = baseStationLongitude;
                        } catch (IllegalArgumentException unused2) {
                        }
                        if (Double.isNaN(d2) || baseStationLongitude < -2592000 || baseStationLongitude > 2592000) {
                            throw AbstractC10760Rg.A03("Invalid coordiante value:", baseStationLongitude);
                        }
                        dValueOf2 = Double.valueOf(d2 / 14400.0d);
                        int networkId = cdmaCellLocation.getNetworkId();
                        int systemId = cdmaCellLocation.getSystemId();
                        int baseStationId = cdmaCellLocation.getBaseStationId();
                        c52638Pqk = new C52638Pqk();
                        c52638Pqk.A01 = networkId;
                        c52638Pqk.A02 = systemId;
                        c52638Pqk.A00 = baseStationId;
                        c52638Pqk.A03 = dValueOf;
                        c52638Pqk.A04 = dValueOf2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c52638Pqk = null;
                    }
                    c52714Ps6 = new C52714Ps6();
                    c52714Ps6.A05 = str;
                    c52714Ps6.A06 = simCountryIso;
                    c52714Ps6.A07 = simOperator;
                    c52714Ps6.A08 = simOperatorName;
                    c52714Ps6.A09 = zHasIccCard;
                    c52714Ps6.A04 = strA00;
                    c52714Ps6.A01 = networkCountryIso;
                    c52714Ps6.A02 = networkOperator;
                    c52714Ps6.A03 = networkOperatorName;
                    c52714Ps6.A0A = zIsNetworkRoaming;
                    c52714Ps6.A00 = c52638Pqk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } catch (SecurityException unused3) {
                    c52714Ps6 = null;
                }
                try {
                    C56952gp c56952gp2 = c51718Oyn.A02.A00;
                    Preconditions.checkNotNull(c56952gp2);
                    listA00 = A00(c56952gp2);
                } catch (SecurityException | Exception unused4) {
                }
            } else {
                c52714Ps6 = null;
            }
            c51718Oyn.A03(new C48212Mw1(c52714Ps6, c48673NGf, c4ukA02, Boolean.valueOf(z4), c52698Prq.A04, null, Boolean.valueOf(z3), null, null, null, null, null, null, AbstractC10760Rg.A0k(C54376R3b.__redex_internal_original_name, ":", "LocationPackageOperation"), null, null, null, list2, listA00, null, null, null, null, list));
        }
    }
}
