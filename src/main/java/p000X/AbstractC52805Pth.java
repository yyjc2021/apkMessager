package p000X;

import android.os.Handler;
import android.os.RemoteException;
import com.facebook.neko.directinstall.installer.FakeGalaxyStoreDownloadService;
import com.facebook.neko.directinstall.installer.FakeXiaomiStoreDownloadService;
import com.facebook.tigon.tigonhuc.HucClient;
import com.sec.android.app.samsungapps.downloadservice.aidl.IGalaxyStoreDownloadCallback;
import com.xiaomi.market.IDownloadCallback;

/* renamed from: X.Pth */
/* loaded from: classes10.dex */
public abstract class AbstractC52805Pth {
    public final void A00() {
        EnumC52192Pex[] enumC52192PexArr;
        EnumC52192Pex enumC52192Pex;
        int iIntValue = NKQ.A00().intValue();
        if (iIntValue == 0) {
            enumC52192PexArr = new EnumC52192Pex[8];
            enumC52192PexArr[0] = EnumC52192Pex.A07;
            enumC52192PexArr[1] = EnumC52192Pex.A06;
            enumC52192PexArr[2] = EnumC52192Pex.A03;
            enumC52192PexArr[3] = EnumC52192Pex.A04;
            enumC52192PexArr[4] = EnumC52192Pex.A05;
            enumC52192PexArr[5] = EnumC52192Pex.A02;
            enumC52192PexArr[6] = EnumC52192Pex.A0B;
            enumC52192Pex = EnumC52192Pex.A0C;
        } else {
            if (iIntValue == 1) {
                enumC52192PexArr = new EnumC52192Pex[]{EnumC52192Pex.A07, EnumC52192Pex.A06, EnumC52192Pex.A03, EnumC52192Pex.A04, EnumC52192Pex.A05, EnumC52192Pex.A08};
                C0CN c0cn = new C0CN();
                Handler handlerA09 = AnonymousClass001.A09();
                C03b c03bA01 = AnonymousClass016.A01(new C22687Apn(11, c0cn, this, handlerA09, enumC52192PexArr));
                handlerA09.removeCallbacks((Runnable) c03bA01.getValue());
                handlerA09.postDelayed((Runnable) c03bA01.getValue(), 1000L);
            }
            if (iIntValue == 2) {
                enumC52192PexArr = new EnumC52192Pex[8];
                enumC52192PexArr[0] = EnumC52192Pex.A07;
                enumC52192PexArr[1] = EnumC52192Pex.A06;
                enumC52192PexArr[2] = EnumC52192Pex.A03;
                enumC52192PexArr[3] = EnumC52192Pex.A04;
                enumC52192PexArr[4] = EnumC52192Pex.A05;
                enumC52192PexArr[5] = EnumC52192Pex.A02;
                enumC52192PexArr[6] = EnumC52192Pex.A0B;
                enumC52192Pex = EnumC52192Pex.A0A;
            } else {
                if (iIntValue != 3) {
                    throw C18N.A16();
                }
                enumC52192PexArr = new EnumC52192Pex[8];
                enumC52192PexArr[0] = EnumC52192Pex.A07;
                enumC52192PexArr[1] = EnumC52192Pex.A06;
                enumC52192PexArr[2] = EnumC52192Pex.A03;
                enumC52192PexArr[3] = EnumC52192Pex.A04;
                enumC52192PexArr[4] = EnumC52192Pex.A05;
                enumC52192PexArr[5] = EnumC52192Pex.A02;
                enumC52192PexArr[6] = EnumC52192Pex.A0B;
                enumC52192Pex = EnumC52192Pex.A09;
            }
        }
        enumC52192PexArr[7] = enumC52192Pex;
        C0CN c0cn2 = new C0CN();
        Handler handlerA092 = AnonymousClass001.A09();
        C03b c03bA012 = AnonymousClass016.A01(new C22687Apn(11, c0cn2, this, handlerA092, enumC52192PexArr));
        handlerA092.removeCallbacks((Runnable) c03bA012.getValue());
        handlerA092.postDelayed((Runnable) c03bA012.getValue(), 1000L);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a5: INVOKE (r4 I:java.lang.String), (r5 I:java.lang.String), (r0 I:java.lang.Throwable) STATIC call: X.0nH.A0H(java.lang.String, java.lang.String, java.lang.Throwable):void A[MD:(java.lang.String, java.lang.String, java.lang.Throwable):void (m)], block:B:111:0x00a5 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00a5: INVOKE (r4v0 ?? I:java.lang.String), (r5 I:java.lang.String), (r0 I:java.lang.Throwable) STATIC call: X.0nH.A0H(java.lang.String, java.lang.String, java.lang.Throwable):void A[MD:(java.lang.String, java.lang.String, java.lang.Throwable):void (m)], block:B:111:0x00a5 */
    public void A01(EnumC52192Pex enumC52192Pex) {
        String strA0H;
        String strA0H2;
        String str;
        String str2;
        int i;
        float f;
        int i2;
        String str3;
        String strA00;
        int i3;
        String str4;
        int i4;
        float f2;
        try {
            if (this instanceof P2D) {
                FakeXiaomiStoreDownloadService fakeXiaomiStoreDownloadService = ((P2D) this).A00;
                IDownloadCallback iDownloadCallback = fakeXiaomiStoreDownloadService.A00;
                String str5 = fakeXiaomiStoreDownloadService.A01;
                str = "FakeXiaomiStoreDownloadService";
                if (iDownloadCallback != null) {
                    if (str5 != null) {
                        switch (enumC52192Pex.ordinal()) {
                            case 0:
                                str4 = "Download Waiting";
                                i4 = 2;
                                iDownloadCallback.CWF(str5, i4, str4);
                                return;
                            case 1:
                                str4 = "Download Started";
                                i4 = 3;
                                iDownloadCallback.CWF(str5, i4, str4);
                                return;
                            case 2:
                                f2 = 20.0f;
                                iDownloadCallback.CN2(str5, f2);
                                return;
                            case 3:
                                f2 = 50.0f;
                                iDownloadCallback.CN2(str5, f2);
                                return;
                            case 4:
                                f2 = 70.0f;
                                iDownloadCallback.CN2(str5, f2);
                                return;
                            case 5:
                                f2 = 100.0f;
                                iDownloadCallback.CN2(str5, f2);
                                return;
                            case 6:
                                str4 = "Install Started";
                                i4 = 6;
                                iDownloadCallback.CWF(str5, i4, str4);
                                return;
                            case 7:
                                str4 = "Install Successful";
                                i4 = 9;
                                iDownloadCallback.CWF(str5, i4, str4);
                                return;
                            case 8:
                                strA00 = ECE.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                                i3 = 23;
                                iDownloadCallback.C3O(str5, i3, strA00);
                                return;
                            case 9:
                                strA00 = "Insufficient space before installation";
                                i3 = 37;
                                iDownloadCallback.C3O(str5, i3, strA00);
                                return;
                            case 10:
                                strA00 = "N/A - There is no installation package for this model.";
                                i3 = 1;
                                iDownloadCallback.C3O(str5, i3, strA00);
                                return;
                            default:
                                return;
                        }
                    }
                    str3 = "sendEvent: packageName shouldn't be null.";
                }
                str3 = "sendEvent: callback shouldn't be null.";
            } else {
                C24750yX.A0G(enumC52192Pex, 0);
                FakeGalaxyStoreDownloadService fakeGalaxyStoreDownloadService = ((P2C) this).A00;
                IGalaxyStoreDownloadCallback iGalaxyStoreDownloadCallback = fakeGalaxyStoreDownloadService.A00;
                String str6 = fakeGalaxyStoreDownloadService.A01;
                str = "FakeGalaxyStoreDownloadService";
                if (iGalaxyStoreDownloadCallback != null) {
                    if (str6 != null) {
                        switch (enumC52192Pex.ordinal()) {
                            case 0:
                                str2 = "Download Waiting";
                                i = 0;
                                iGalaxyStoreDownloadCallback.CWF(str6, i, str2);
                                return;
                            case 1:
                                str2 = "Download Started";
                                i = 1;
                                iGalaxyStoreDownloadCallback.CWF(str6, i, str2);
                                return;
                            case 2:
                                f = 0.2f;
                                iGalaxyStoreDownloadCallback.CN1(str6, f, 100L);
                                return;
                            case 3:
                                f = 0.5f;
                                iGalaxyStoreDownloadCallback.CN1(str6, f, 100L);
                                return;
                            case 4:
                                f = 0.7f;
                                iGalaxyStoreDownloadCallback.CN1(str6, f, 100L);
                                return;
                            case 5:
                                f = 1.0f;
                                iGalaxyStoreDownloadCallback.CN1(str6, f, 100L);
                                return;
                            case 6:
                                str2 = "Install Started";
                                i = 3;
                                iGalaxyStoreDownloadCallback.CWF(str6, i, str2);
                                return;
                            case 7:
                                str2 = "Install Successful";
                                i = 4;
                                iGalaxyStoreDownloadCallback.CWF(str6, i, str2);
                                return;
                            case 8:
                                i2 = 100001;
                                iGalaxyStoreDownloadCallback.C3N(str6, i2);
                                return;
                            case 9:
                                i2 = -4;
                                iGalaxyStoreDownloadCallback.C3N(str6, i2);
                                return;
                            case 10:
                                i2 = 1004;
                                iGalaxyStoreDownloadCallback.C3N(str6, i2);
                                return;
                            default:
                                throw C18N.A16();
                        }
                    }
                    str3 = "sendEvent: packageName shouldn't be null.";
                }
                str3 = "sendEvent: callback shouldn't be null.";
            }
            C18960nH.A0E(str, str3);
        } catch (RemoteException e) {
            C18960nH.A0H(strA0H, strA0H2, e);
        }
    }
}
