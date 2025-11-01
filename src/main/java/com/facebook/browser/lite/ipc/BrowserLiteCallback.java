package com.facebook.browser.lite.ipc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.facebook.browser.lite.extensions.moreinfo.MoreInfoStore$MoreInfoCallbackHandler;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.Map;
import p000X.AbstractC44812L6r;
import p000X.AbstractC47070Mbo;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C18O;
import p000X.C18P;

/* loaded from: classes9.dex */
public interface BrowserLiteCallback extends IInterface {

    public abstract class Stub extends Binder implements BrowserLiteCallback {

        public final class Proxy implements BrowserLiteCallback {
            public IBinder A00;

            public static void A00(Parcel parcel) {
                parcel.writeInterfaceToken("com.facebook.browser.lite.ipc.BrowserLiteCallback");
            }

            public static void A01(Parcel parcel, String str) {
                parcel.writeInterfaceToken("com.facebook.browser.lite.ipc.BrowserLiteCallback");
                parcel.writeString(str);
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void ACM(Bundle bundle, ZonePolicy zonePolicy, String str, Map map) {
                int iA03 = C0DX.A03(844923089);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeMap(map);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(45, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1360329999, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-665243539, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void ATS(AutofillContactDataCallback autofillContactDataCallback) {
                int iA03 = C0DX.A03(-1775449315);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeStrongInterface(autofillContactDataCallback);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 28);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1739297036, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-428878988, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void ATT(AutofillScriptCallback autofillScriptCallback) {
                int iA03 = C0DX.A03(1850332226);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeStrongInterface(autofillScriptCallback);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 27);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(337700036, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-350602278, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BPv(String str) {
                int iA03 = C0DX.A03(1759965785);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 43);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(408916704, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1263883452, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BQ0(String str) {
                int iA03 = C0DX.A03(1448447463);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 73);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-614731322, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1648740778, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BQ1(String str, String str2) {
                int iA03 = C0DX.A03(85103887);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 71);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1316329788, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(897873897, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public int BQN(String str) {
                int iA03 = C0DX.A03(-375372880);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 1);
                    int i = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1295392034, iA03);
                    return i;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1255314008, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public boolean BQQ(Bundle bundle, ZonePolicy zonePolicy, String str) {
                int iA03 = C0DX.A03(-843864128);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(42, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-312575520, iA03);
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-198971764, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public boolean BQe(String str) {
                int iA03 = C0DX.A03(789039959);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    this.A00.transact(24, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1808923312, iA03);
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(726175430, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public boolean BQz(String str, String str2) {
                int iA03 = C0DX.A03(-1970581553);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    this.A00.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    boolean z = parcelObtain2.readInt() != 0;
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2115193814, iA03);
                    return z;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-828393000, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BSz() {
                int iA03 = C0DX.A03(-822558360);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 34);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1969263594, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-51173231, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BT3() {
                int iA03 = C0DX.A03(-221088916);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 33);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1086948014, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1484213575, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BcI(IsUrlSavedCallback isUrlSavedCallback, String str) {
                int iA03 = C0DX.A03(951251318);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeStrongInterface(isUrlSavedCallback);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 48);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-31358295, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-453604295, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BdX(String str) {
                int iA03 = C0DX.A03(-37818060);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 35);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(8732916, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1898825193, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BfE(Bundle bundle, ZonePolicy zonePolicy, String str, Map map) {
                int iA03 = C0DX.A03(-2144255664);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeMap(map);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(44, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1371537218, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(956848384, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BfF(String str, String str2, Map map, long j) {
                int iA03 = C0DX.A03(1803477848);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeMap(map);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 74);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1143742853, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1470436474, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BfG(String str, String str2, Map map, long j) {
                int iA03 = C0DX.A03(1015320200);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeMap(map);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 72);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(612980792, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-450311687, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BfY(String str) {
                int iA03 = C0DX.A03(460088225);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 64);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2121647867, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-982652169, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Bft(Bundle bundle, String str, String str2, boolean z) {
                int iA03 = C0DX.A03(-2060855814);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeInt(z ? 1 : 0);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(9, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1801923260, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1186198032, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Bfw(Bundle bundle, ZonePolicy zonePolicy, String str, String str2, Map map, Map map2, int i, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4) {
                int iA03 = C0DX.A03(453135490);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeLong(j);
                    parcelObtain.writeLong(j2);
                    parcelObtain.writeLong(j3);
                    parcelObtain.writeLong(j4);
                    parcelObtain.writeLong(j5);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeInt(z2 ? 1 : 0);
                    parcelObtain.writeInt(z3 ? 1 : 0);
                    parcelObtain.writeMap(map);
                    parcelObtain.writeInt(z4 ? 1 : 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeMap(map2);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(10, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(481166511, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1915585145, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Bg3(Bundle bundle, String str, String str2, long j, boolean z) {
                int iA03 = C0DX.A03(1342596760);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeLong(j);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(8, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-893637694, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(2138048330, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BhA(String str, String str2) {
                int iA03 = C0DX.A03(-1492294979);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 63);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1401083466, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(914302173, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void BhS(Bundle bundle, Map map) {
                int iA03 = C0DX.A03(-1784579604);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeMap(map);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(18, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(530257631, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1661130105, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public String BjU(String str) {
                int iA03 = C0DX.A03(-1704342652);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 25);
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-19251795, iA03);
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(8888453, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Bqa(AutofillOptOutCallback autofillOptOutCallback, String str) {
                int iA03 = C0DX.A03(-1761575952);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeStrongInterface(autofillOptOutCallback);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 26);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2095973056, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(710765706, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void ByX(String str, Bundle bundle) {
                int iA03 = C0DX.A03(-1678923046);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1714557767, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1685312379, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void C3z(Bundle bundle, ZonePolicy zonePolicy, String str, String str2, Map map) {
                int iA03 = C0DX.A03(1284694047);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeMap(map);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(15, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1895056067, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(242326286, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void C6D() {
                int iA03 = C0DX.A03(49581761);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 41);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1006788848, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(660425260, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void C8c(Bundle bundle, IABEvent iABEvent, ZonePolicy zonePolicy) {
                int iA03 = C0DX.A03(1515294289);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC47070Mbo.A00(parcelObtain, iABEvent);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1088028676, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1984691087, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CAg(BrowserLiteJSBridgeCall browserLiteJSBridgeCall, BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback) {
                int iA03 = C0DX.A03(2002744335);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC47070Mbo.A00(parcelObtain, browserLiteJSBridgeCall);
                    parcelObtain.writeStrongInterface(browserLiteJSBridgeCallback);
                    this.A00.transact(21, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2042545552, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1361320787, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CFx(String str, String str2) {
                int iA03 = C0DX.A03(1411451947);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 58);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-399572908, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-317751930, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CFy(MoreInfoCallback moreInfoCallback, String str, String str2, String str3, String str4, String str5, boolean z) {
                int iA03 = C0DX.A03(205986200);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    parcelObtain.writeString(str3);
                    parcelObtain.writeString(str4);
                    parcelObtain.writeInt(z ? 1 : 0);
                    parcelObtain.writeString(str5);
                    parcelObtain.writeStrongInterface(moreInfoCallback);
                    this.A00.transact(49, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2040911565, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(222498453, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CII(Map map) {
                int iA03 = C0DX.A03(1347116685);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeMap(map);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 61);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(862349773, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(429425926, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CJ0(int i, String str, Bundle bundle) {
                int iA03 = C0DX.A03(-1302481321);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    parcelObtain.writeInt(i);
                    this.A00.transact(13, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1002261425, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1191521422, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CJ2(Bundle bundle, String str, int i, long j) {
                int iA03 = C0DX.A03(2086073855);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    parcelObtain.writeInt(i);
                    parcelObtain.writeLong(j);
                    this.A00.transact(12, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2039537454, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1456072416, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CJ8(Bundle bundle, String str, String str2) {
                int iA03 = C0DX.A03(-1619222897);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeString(str2);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(11, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(510790745, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-565490210, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CJM(Bundle bundle, ZonePolicy zonePolicy, String str, boolean z) {
                int iA03 = C0DX.A03(-1815910792);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    parcelObtain.writeInt(z ? 1 : 0);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(7, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1237399148, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1524282767, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CNo(Map map) {
                int iA03 = C0DX.A03(-1769196388);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeMap(map);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 16);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2107408683, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1160342537, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CQc(Bundle bundle, ZonePolicy zonePolicy, String str) {
                int iA03 = C0DX.A03(1537631812);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A01(parcelObtain, str);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    AbstractC47070Mbo.A00(parcelObtain, zonePolicy);
                    this.A00.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-378591134, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-658421847, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void CTY() {
                int iA03 = C0DX.A03(463162871);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 46);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1066070508, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-504628911, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Cco(String str, Bundle bundle) {
                int iA03 = C0DX.A03(991632442);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    parcelObtain.writeString(str);
                    this.A00.transact(40, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2117043841, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(318205377, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Ccr(Bundle bundle, Map map) {
                int iA03 = C0DX.A03(59897858);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeMap(map);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(17, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1587274681, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1893171265, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Cfq() {
                int iA03 = C0DX.A03(-1156139546);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 62);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-54410587, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-1435614980, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Cr3(Bundle bundle, long[] jArr) {
                int iA03 = C0DX.A03(989552937);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    parcelObtain.writeLongArray(jArr);
                    AbstractC47070Mbo.A00(parcelObtain, bundle);
                    this.A00.transact(14, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1161856798, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(1238210430, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void Cz0() {
                int iA03 = C0DX.A03(-13079558);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 29);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-2052614521, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(593532088, iA03);
                    throw th;
                }
            }

            @Override // com.facebook.browser.lite.ipc.BrowserLiteCallback
            public void DEW() {
                int iA03 = C0DX.A03(53440699);
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    A00(parcelObtain);
                    AbstractC44812L6r.A1J(this.A00, parcelObtain, parcelObtain2, 22);
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(2106614545, iA03);
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    C0DX.A09(-957228098, iA03);
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                int iA03 = C0DX.A03(1291148035);
                IBinder iBinder = this.A00;
                C0DX.A09(281641695, iA03);
                return iBinder;
            }
        }

        public Stub() {
            int iA03 = C0DX.A03(-48400316);
            attachInterface(this, "com.facebook.browser.lite.ipc.BrowserLiteCallback");
            C0DX.A09(-1722318555, iA03);
        }

        public static Bundle A00(Parcel parcel) {
            return (Bundle) A02(parcel, Bundle.CREATOR);
        }

        public static IBinder A01(Parcel parcel) {
            parcel.readString();
            parcel.readString();
            A02(parcel, Bundle.CREATOR);
            return parcel.readStrongBinder();
        }

        public static Object A02(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            C0DX.A09(1416617752, C0DX.A03(1175971799));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            int i3;
            int iA03;
            int i4;
            int iA032;
            int i5;
            IsUrlSavedCallback isUrlSavedCallback;
            AutofillContactDataCallback autofillContactDataCallback;
            AutofillScriptCallback autofillScriptCallback;
            AutofillOptOutCallback autofillOptOutCallback;
            BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback;
            int iBQQ;
            boolean z;
            int iBQz;
            int iA033 = C0DX.A03(-818611076);
            if (i < 1) {
                zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                i3 = -1944335588;
            } else {
                if (i <= 16777215) {
                    parcel.enforceInterface("com.facebook.browser.lite.ipc.BrowserLiteCallback");
                    int i6 = 0;
                    i6 = 0;
                    switch (i) {
                        case 1:
                            z = true;
                            iBQz = BQN(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQz);
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 2:
                            z = true;
                            iBQz = BQz(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQz);
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 3:
                            z = true;
                            parcel.readString();
                            parcel.readString();
                            parcel.readString();
                            parcel.readString();
                            parcel.readString();
                            C0DX.A09(-817499498, C0DX.A03(1396943976));
                            iBQz = 0;
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQz);
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 4:
                            z = true;
                            C8c(A00(parcel), (IABEvent) A02(parcel, IABEvent.CREATOR), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR));
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 5:
                            z = true;
                            ByX(parcel.readString(), A00(parcel));
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 6:
                            z = true;
                            CQc(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), parcel.readString());
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 7:
                            z = true;
                            CJM(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), parcel.readString(), parcel.readInt() != 0);
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 8:
                            z = true;
                            Bg3(A00(parcel), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt() != 0);
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 9:
                            z = true;
                            Bft(A00(parcel), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 10:
                            String string = parcel.readString();
                            long j = parcel.readLong();
                            long j2 = parcel.readLong();
                            long j3 = parcel.readLong();
                            long j4 = parcel.readLong();
                            long j5 = parcel.readLong();
                            int i7 = parcel.readInt();
                            boolean zA1S = C18P.A1S(parcel);
                            boolean zA1S2 = C18P.A1S(parcel);
                            boolean zA1S3 = C18P.A1S(parcel);
                            ClassLoader classLoaderA0Q = C18O.A0Q(this);
                            z = true;
                            Bfw(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), string, parcel.readString(), parcel.readHashMap(classLoaderA0Q), parcel.readHashMap(classLoaderA0Q), i7, j, j2, j3, j4, j5, zA1S, zA1S2, zA1S3, C18P.A1S(parcel));
                            parcel2.writeNoException();
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 11:
                            CJ8(A00(parcel), parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 12:
                            CJ2(A00(parcel), parcel.readString(), parcel.readInt(), parcel.readLong());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 13:
                            CJ0(parcel.readInt(), parcel.readString(), A00(parcel));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 14:
                            Cr3(A00(parcel), parcel.createLongArray());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 15:
                            C3z(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), parcel.readString(), parcel.readString(), parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 16:
                            CNo(parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 17:
                            Ccr(A00(parcel), parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 18:
                            BhS(A00(parcel), parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 19:
                            int iA034 = C0DX.A03(1447282565);
                            List<String> listA0t = AnonymousClass001.A0t();
                            C0DX.A09(-1931923237, iA034);
                            parcel2.writeNoException();
                            parcel2.writeStringList(listA0t);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 20:
                            parcel.readString();
                            iA032 = C0DX.A03(929274541);
                            i5 = 87199060;
                            C0DX.A09(i5, iA032);
                            iBQQ = i6;
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQQ);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 21:
                            BrowserLiteJSBridgeCall browserLiteJSBridgeCall = (BrowserLiteJSBridgeCall) A02(parcel, BrowserLiteJSBridgeCall.CREATOR);
                            IBinder strongBinder = parcel.readStrongBinder();
                            if (strongBinder == null) {
                                browserLiteJSBridgeCallback = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCallback");
                                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof BrowserLiteJSBridgeCallback)) {
                                    BrowserLiteJSBridgeCallback$Stub$Proxy browserLiteJSBridgeCallback$Stub$Proxy = new BrowserLiteJSBridgeCallback$Stub$Proxy();
                                    int iA035 = C0DX.A03(1706335356);
                                    browserLiteJSBridgeCallback$Stub$Proxy.A00 = strongBinder;
                                    C0DX.A09(2128347639, iA035);
                                    browserLiteJSBridgeCallback = browserLiteJSBridgeCallback$Stub$Proxy;
                                } else {
                                    browserLiteJSBridgeCallback = (BrowserLiteJSBridgeCallback) iInterfaceQueryLocalInterface;
                                }
                            }
                            CAg(browserLiteJSBridgeCall, browserLiteJSBridgeCallback);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 22:
                            DEW();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 23:
                            parcel.readString();
                            parcel.readArrayList(C18O.A0Q(this));
                            iA03 = C0DX.A03(206142598);
                            i4 = 2014928252;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 24:
                            iBQQ = BQe(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQQ);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 25:
                            String strBjU = BjU(parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeString(strBjU);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 26:
                            String string2 = parcel.readString();
                            IBinder strongBinder2 = parcel.readStrongBinder();
                            if (strongBinder2 == null) {
                                autofillOptOutCallback = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.facebook.browser.lite.ipc.AutofillOptOutCallback");
                                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof AutofillOptOutCallback)) {
                                    AutofillOptOutCallback$Stub$Proxy autofillOptOutCallback$Stub$Proxy = new AutofillOptOutCallback$Stub$Proxy();
                                    int iA036 = C0DX.A03(720787706);
                                    autofillOptOutCallback$Stub$Proxy.A00 = strongBinder2;
                                    C0DX.A09(464571067, iA036);
                                    autofillOptOutCallback = autofillOptOutCallback$Stub$Proxy;
                                } else {
                                    autofillOptOutCallback = (AutofillOptOutCallback) iInterfaceQueryLocalInterface2;
                                }
                            }
                            Bqa(autofillOptOutCallback, string2);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 27:
                            IBinder strongBinder3 = parcel.readStrongBinder();
                            if (strongBinder3 == null) {
                                autofillScriptCallback = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.facebook.browser.lite.ipc.AutofillScriptCallback");
                                if (iInterfaceQueryLocalInterface3 == null || !(iInterfaceQueryLocalInterface3 instanceof AutofillScriptCallback)) {
                                    AutofillScriptCallback$Stub$Proxy autofillScriptCallback$Stub$Proxy = new AutofillScriptCallback$Stub$Proxy();
                                    int iA037 = C0DX.A03(-1557325651);
                                    autofillScriptCallback$Stub$Proxy.A00 = strongBinder3;
                                    C0DX.A09(516694902, iA037);
                                    autofillScriptCallback = autofillScriptCallback$Stub$Proxy;
                                } else {
                                    autofillScriptCallback = (AutofillScriptCallback) iInterfaceQueryLocalInterface3;
                                }
                            }
                            ATT(autofillScriptCallback);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 28:
                            IBinder strongBinder4 = parcel.readStrongBinder();
                            if (strongBinder4 == null) {
                                autofillContactDataCallback = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.facebook.browser.lite.ipc.AutofillContactDataCallback");
                                if (iInterfaceQueryLocalInterface4 == null || !(iInterfaceQueryLocalInterface4 instanceof AutofillContactDataCallback)) {
                                    AutofillContactDataCallback$Stub$Proxy autofillContactDataCallback$Stub$Proxy = new AutofillContactDataCallback$Stub$Proxy();
                                    int iA038 = C0DX.A03(-846231890);
                                    autofillContactDataCallback$Stub$Proxy.A00 = strongBinder4;
                                    C0DX.A09(-1543772660, iA038);
                                    autofillContactDataCallback = autofillContactDataCallback$Stub$Proxy;
                                } else {
                                    autofillContactDataCallback = (AutofillContactDataCallback) iInterfaceQueryLocalInterface4;
                                }
                            }
                            ATS(autofillContactDataCallback);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 29:
                            Cz0();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 30:
                            iA032 = C0DX.A03(-1808719344);
                            i5 = 1342809810;
                            C0DX.A09(i5, iA032);
                            iBQQ = i6;
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQQ);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 31:
                            iA03 = C0DX.A03(-1176921101);
                            i4 = 1706699282;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 32:
                            iA03 = C0DX.A03(-1064494157);
                            i4 = 259457405;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                            BT3();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 34:
                            BSz();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            BdX(parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 36:
                            A02(parcel, Bundle.CREATOR);
                            iA03 = C0DX.A03(2041834319);
                            i4 = -817751298;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            A02(parcel, Bundle.CREATOR);
                            iA03 = C0DX.A03(-1030164397);
                            i4 = 428846441;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            parcel.readString();
                            iA03 = C0DX.A03(192201844);
                            i4 = -5293628;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            A02(parcel, Bundle.CREATOR);
                            iA03 = C0DX.A03(1340126013);
                            i4 = -255253685;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            Cco(parcel.readString(), A00(parcel));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            C6D();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                            iBQQ = BQQ(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), parcel.readString());
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQQ);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                            BPv(parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 44:
                            BfE(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), parcel.readString(), parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 45:
                            ACM(A00(parcel), (ZonePolicy) A02(parcel, ZonePolicy.CREATOR), parcel.readString(), parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 46:
                            CTY();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 47:
                            parcel.readString();
                            iA03 = C0DX.A03(1108819582);
                            i4 = -1570332119;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            String string3 = parcel.readString();
                            IBinder strongBinder5 = parcel.readStrongBinder();
                            if (strongBinder5 == null) {
                                isUrlSavedCallback = null;
                            } else {
                                IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.facebook.browser.lite.ipc.IsUrlSavedCallback");
                                if (iInterfaceQueryLocalInterface5 == null || !(iInterfaceQueryLocalInterface5 instanceof IsUrlSavedCallback)) {
                                    IsUrlSavedCallback$Stub$Proxy isUrlSavedCallback$Stub$Proxy = new IsUrlSavedCallback$Stub$Proxy();
                                    int iA039 = C0DX.A03(-690544592);
                                    isUrlSavedCallback$Stub$Proxy.A00 = strongBinder5;
                                    C0DX.A09(615095521, iA039);
                                    isUrlSavedCallback = isUrlSavedCallback$Stub$Proxy;
                                } else {
                                    isUrlSavedCallback = (IsUrlSavedCallback) iInterfaceQueryLocalInterface5;
                                }
                            }
                            BcI(isUrlSavedCallback, string3);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 49:
                            CFy(MoreInfoStore$MoreInfoCallbackHandler.A00(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            parcel.readString();
                            parcel.readString();
                            IBinder iBinderA01 = A01(parcel);
                            if (iBinderA01 != null) {
                                iBinderA01.queryLocalInterface("com.facebook.browser.lite.ipc.IABBloksGraphQLCallback");
                                C0DX.A09(319826482, C0DX.A03(-1834413364));
                            }
                            iA03 = C0DX.A03(-1925715939);
                            i4 = -448766169;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 51:
                            parcel.readString();
                            parcel.readString();
                            IBinder iBinderA012 = A01(parcel);
                            if (iBinderA012 != null) {
                                iBinderA012.queryLocalInterface("com.facebook.browser.lite.ipc.IABBloksFooterGraphQLCallback");
                                ExternalProvider externalProvider = ExternalProviders.A07;
                                externalProvider.A00().A00(256, 6, 22, 772730487, externalProvider.A00().A00(256, 6, 21, 1050958496, 0, 0L), 0L);
                            }
                            iA03 = C0DX.A03(-1779482211);
                            i4 = -1269739222;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 52:
                            parcel.readString();
                            parcel.readString();
                            parcel.readString();
                            parcel.readString();
                            parcel.readInt();
                            A02(parcel, Bundle.CREATOR);
                            IBinder strongBinder6 = parcel.readStrongBinder();
                            if (strongBinder6 != null) {
                                strongBinder6.queryLocalInterface("com.facebook.browser.lite.ipc.IABExpandableFooterCallback");
                                ExternalProvider externalProvider2 = ExternalProviders.A07;
                                externalProvider2.A00().A00(256, 6, 22, -1815032394, externalProvider2.A00().A00(256, 6, 21, 979870901, 0, 0L), 0L);
                            }
                            iA03 = C0DX.A03(1243541875);
                            i4 = 906370536;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 53:
                            parcel.readString();
                            IBinder iBinderA013 = A01(parcel);
                            if (iBinderA013 != null) {
                                iBinderA013.queryLocalInterface("com.facebook.browser.lite.ipc.IABExtensionEventHandlerCallback");
                                C0DX.A09(1487629942, C0DX.A03(-1190475058));
                            }
                            iA03 = C0DX.A03(-35045212);
                            i4 = -2058597473;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 54:
                            parcel.readString();
                            parcel.readString();
                            parcel.createStringArrayList();
                            IBinder iBinderA014 = A01(parcel);
                            if (iBinderA014 != null) {
                                iBinderA014.queryLocalInterface("com.facebook.browser.lite.ipc.IABBloksGraphQLCallback");
                                C0DX.A09(319826482, C0DX.A03(-1834413364));
                            }
                            iA03 = C0DX.A03(1831815735);
                            i4 = 1066841330;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 55:
                            parcel.readString();
                            IBinder iBinderA015 = A01(parcel);
                            if (iBinderA015 != null) {
                                iBinderA015.queryLocalInterface("com.facebook.browser.lite.ipc.IABExtensionEventHandlerCallback");
                                C0DX.A09(1487629942, C0DX.A03(-1190475058));
                            }
                            iA03 = C0DX.A03(1857859094);
                            i4 = 1463556319;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            parcel.readString();
                            parcel.readString();
                            parcel.createStringArrayList();
                            IBinder iBinderA016 = A01(parcel);
                            if (iBinderA016 != null) {
                                iBinderA016.queryLocalInterface("com.facebook.browser.lite.ipc.IABExtensionPreExitHandlerBloksCallback");
                                ExternalProvider externalProvider3 = ExternalProviders.A07;
                                externalProvider3.A00().A00(256, 6, 22, 2117773616, externalProvider3.A00().A00(256, 6, 21, 1293900710, 0, 0L), 0L);
                            }
                            iA03 = C0DX.A03(-1736457853);
                            i4 = -181946629;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 57:
                            parcel.readString();
                            IBinder iBinderA017 = A01(parcel);
                            if (iBinderA017 != null) {
                                iBinderA017.queryLocalInterface("com.facebook.browser.lite.ipc.IABExtensionStatesHandlerCallback");
                                ExternalProvider externalProvider4 = ExternalProviders.A07;
                                externalProvider4.A00().A00(256, 6, 22, 2017802123, externalProvider4.A00().A00(256, 6, 21, -539093955, 0, 0L), 0L);
                            }
                            iA03 = C0DX.A03(1122440842);
                            i4 = 482709689;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 58:
                            CFx(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 59:
                            parcel.readString();
                            parcel.readString();
                            MoreInfoStore$MoreInfoCallbackHandler.A00(parcel.readStrongBinder());
                            iA03 = C0DX.A03(-265171495);
                            i4 = 950412850;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 60:
                            A02(parcel, Bundle.CREATOR);
                            iA03 = C0DX.A03(1442027252);
                            i4 = -1237369093;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 61:
                            CII(parcel.readHashMap(C18O.A0Q(this)));
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 62:
                            Cfq();
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case StringTreeSet.PAYLOAD_MASK /* 63 */:
                            BhA(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 64:
                            BfY(parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 65:
                            parcel.readString();
                            parcel.readString();
                            parcel.readInt();
                            iA03 = C0DX.A03(-473667822);
                            i4 = -1069948608;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 66:
                            parcel.readString();
                            parcel.readString();
                            parcel.readInt();
                            iA03 = C0DX.A03(-1944343114);
                            i4 = -1061186111;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 67:
                            parcel.readString();
                            parcel.readString();
                            parcel.readLong();
                            iA03 = C0DX.A03(896597690);
                            i4 = 958624801;
                            C0DX.A09(i4, iA03);
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 68:
                            parcel.readString();
                            parcel.readString();
                            int i8 = parcel.readInt();
                            iA032 = C0DX.A03(-999229446);
                            i5 = -598849025;
                            i6 = i8;
                            C0DX.A09(i5, iA032);
                            iBQQ = i6;
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQQ);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 69:
                            parcel.readString();
                            parcel.readString();
                            int i9 = parcel.readInt() != 0 ? 1 : 0;
                            iA032 = C0DX.A03(355908493);
                            i5 = 2007672390;
                            i6 = i9;
                            C0DX.A09(i5, iA032);
                            iBQQ = i6;
                            parcel2.writeNoException();
                            parcel2.writeInt(iBQQ);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 70:
                            parcel.readString();
                            parcel.readString();
                            long j6 = parcel.readLong();
                            C0DX.A09(1287131258, C0DX.A03(-6646776));
                            parcel2.writeNoException();
                            parcel2.writeLong(j6);
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 71:
                            BQ1(parcel.readString(), parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 72:
                            BfG(parcel.readString(), parcel.readString(), parcel.readHashMap(C18O.A0Q(this)), parcel.readLong());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 73:
                            BQ0(parcel.readString());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                        case 74:
                            BfF(parcel.readString(), parcel.readString(), parcel.readHashMap(C18O.A0Q(this)), parcel.readLong());
                            parcel2.writeNoException();
                            z = true;
                            C0DX.A09(-399314222, iA033);
                            return z;
                    }
                }
                if (i == 1598968902) {
                    parcel2.writeString("com.facebook.browser.lite.ipc.BrowserLiteCallback");
                    i3 = -1800119072;
                }
                zOnTransact = super.onTransact(i, parcel, parcel2, i2);
                i3 = -1944335588;
            }
            C0DX.A09(i3, iA033);
            return zOnTransact;
        }
    }

    void ACM(Bundle bundle, ZonePolicy zonePolicy, String str, Map map);

    void ATS(AutofillContactDataCallback autofillContactDataCallback);

    void ATT(AutofillScriptCallback autofillScriptCallback);

    void BPv(String str);

    void BQ0(String str);

    void BQ1(String str, String str2);

    int BQN(String str);

    boolean BQQ(Bundle bundle, ZonePolicy zonePolicy, String str);

    boolean BQe(String str);

    boolean BQz(String str, String str2);

    void BSz();

    void BT3();

    void BcI(IsUrlSavedCallback isUrlSavedCallback, String str);

    void BdX(String str);

    void BfE(Bundle bundle, ZonePolicy zonePolicy, String str, Map map);

    void BfF(String str, String str2, Map map, long j);

    void BfG(String str, String str2, Map map, long j);

    void BfY(String str);

    void Bft(Bundle bundle, String str, String str2, boolean z);

    void Bfw(Bundle bundle, ZonePolicy zonePolicy, String str, String str2, Map map, Map map2, int i, long j, long j2, long j3, long j4, long j5, boolean z, boolean z2, boolean z3, boolean z4);

    void Bg3(Bundle bundle, String str, String str2, long j, boolean z);

    void BhA(String str, String str2);

    void BhS(Bundle bundle, Map map);

    String BjU(String str);

    void Bqa(AutofillOptOutCallback autofillOptOutCallback, String str);

    void ByX(String str, Bundle bundle);

    void C3z(Bundle bundle, ZonePolicy zonePolicy, String str, String str2, Map map);

    void C6D();

    void C8c(Bundle bundle, IABEvent iABEvent, ZonePolicy zonePolicy);

    void CAg(BrowserLiteJSBridgeCall browserLiteJSBridgeCall, BrowserLiteJSBridgeCallback browserLiteJSBridgeCallback);

    void CFx(String str, String str2);

    void CFy(MoreInfoCallback moreInfoCallback, String str, String str2, String str3, String str4, String str5, boolean z);

    void CII(Map map);

    void CJ0(int i, String str, Bundle bundle);

    void CJ2(Bundle bundle, String str, int i, long j);

    void CJ8(Bundle bundle, String str, String str2);

    void CJM(Bundle bundle, ZonePolicy zonePolicy, String str, boolean z);

    void CNo(Map map);

    void CQc(Bundle bundle, ZonePolicy zonePolicy, String str);

    void CTY();

    void Cco(String str, Bundle bundle);

    void Ccr(Bundle bundle, Map map);

    void Cfq();

    void Cr3(Bundle bundle, long[] jArr);

    void Cz0();

    void DEW();
}
