package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.os.Environment;
import android.os.Parcel;
import com.meta.common.monad.railway.Result;
import com.meta.wearable.acdc.sdk.ACDCRegistrationCallback;
import com.meta.wearable.acdc.sdk.ACDCRegistrationCallback$Stub$Proxy;
import com.meta.wearable.acdc.sdk.ACDCRegistrationResponseFailure;
import com.meta.wearable.acdc.sdk.ACDCRegistrationResponseSuccess;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback$Stub$Proxy;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationResponseFailure;
import com.meta.wearable.acdc.sdk.ACDCUnregistrationResponseSuccess;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kkv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43773Kkv extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2586$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43773Kkv(String str, Object obj, int i) {
        super(1);
        this.f2586$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        Result resultA0q;
        String str;
        Object obj2;
        int i;
        int iA03;
        int i2;
        Parcel parcelObtain;
        int iA032;
        int i3;
        int i4;
        switch (this.f2586$t) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                Function1 function1 = ((C38558IPz) this.A00).A02;
                String strValueOf = String.valueOf(this.A01);
                if (bitmap != null) {
                    function1.invoke(new KMJ(strValueOf, bitmap));
                }
                return C0Es.A00;
            case 1:
                C41626Jkh c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = ((C40202J4q) this.A00).A00.getString(2132025585);
                c41626Jkh.A04 = this.A01;
                c41626Jkh.A00 = EnumC39807IvE.A02;
                return C0Es.A00;
            case 2:
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2 != null) {
                    Context context = (Context) this.A00;
                    String str2 = this.A01;
                    File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                    File fileA01 = AbstractC10760Rg.A01(str2, ".jpg", externalStoragePublicDirectory);
                    Intent intent = new Intent("com.meta.ai.notify.ACTION_DOWNLOAD_COMPLETE");
                    try {
                        externalStoragePublicDirectory.mkdir();
                        FileOutputStream fileOutputStream = new FileOutputStream(fileA01);
                        bitmap2.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        MediaScannerConnection.scanFile(context, new String[]{fileA01.toString()}, null, C42116Jvj.A00);
                        intent.putExtra("download_success", true);
                    } catch (IOException unused) {
                        intent.putExtra("download_success", false);
                    }
                    C18O.A0M().A0I(context, intent);
                }
                return C0Es.A00;
            case 3:
            case 4:
            default:
                C24750yX.A0G(obj, 0);
                ((Function2) this.A00).invoke(this.A01, obj);
                return C0Es.A00;
            case 5:
                C39705ItX.A00.mo3i("ACDCRegistrationServiceBinder", AbstractC10760Rg.A0Z(this.A01, " success"));
                ACDCRegistrationCallback aCDCRegistrationCallback = (ACDCRegistrationCallback) this.A00;
                ACDCRegistrationResponseSuccess aCDCRegistrationResponseSuccess = new ACDCRegistrationResponseSuccess("7.0.0.0.0");
                ACDCRegistrationCallback$Stub$Proxy aCDCRegistrationCallback$Stub$Proxy = (ACDCRegistrationCallback$Stub$Proxy) aCDCRegistrationCallback;
                iA03 = C0DX.A03(-1603547606);
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain2.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCRegistrationCallback");
                    parcelObtain2.writeInt(1);
                    aCDCRegistrationResponseSuccess.writeToParcel(parcelObtain2, 0);
                    aCDCRegistrationCallback$Stub$Proxy.A00.transact(4, parcelObtain2, null, 1);
                    parcelObtain2.recycle();
                    C0DX.A09(-1571383850, iA03);
                    iA03 = C0DX.A03(1339185984);
                    parcelObtain = Parcel.obtain();
                } catch (Throwable th) {
                    th = th;
                    parcelObtain2.recycle();
                    i2 = 1453415670;
                }
                try {
                    parcelObtain.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCRegistrationCallback");
                    aCDCRegistrationCallback$Stub$Proxy.A00.transact(2, parcelObtain, null, 1);
                    parcelObtain.recycle();
                    C0DX.A09(1537519799, iA03);
                    return C0Es.A00;
                } catch (Throwable th2) {
                    th = th2;
                    parcelObtain.recycle();
                    i2 = 1253328352;
                    C0DX.A09(i2, iA03);
                    throw th;
                }
            case 6:
                EnumC39931IxE enumC39931IxE = (EnumC39931IxE) obj;
                C24750yX.A0G(enumC39931IxE, 0);
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A01);
                c39705ItX.mo1e("ACDCRegistrationServiceBinder", AnonymousClass001.A0Z(enumC39931IxE, " failure ", sbA0k));
                if (enumC39931IxE != EnumC39931IxE.A07) {
                    ACDCRegistrationCallback aCDCRegistrationCallback2 = (ACDCRegistrationCallback) this.A00;
                    ACDCRegistrationResponseFailure aCDCRegistrationResponseFailure = new ACDCRegistrationResponseFailure("7.0.0.0.0", enumC39931IxE.errorCode, enumC39931IxE.message);
                    ACDCRegistrationCallback$Stub$Proxy aCDCRegistrationCallback$Stub$Proxy2 = (ACDCRegistrationCallback$Stub$Proxy) aCDCRegistrationCallback2;
                    iA03 = C0DX.A03(96356296);
                    Parcel parcelObtain3 = Parcel.obtain();
                    try {
                        parcelObtain3.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCRegistrationCallback");
                        parcelObtain3.writeInt(1);
                        aCDCRegistrationResponseFailure.writeToParcel(parcelObtain3, 0);
                        aCDCRegistrationCallback$Stub$Proxy2.A00.transact(5, parcelObtain3, null, 1);
                        parcelObtain3.recycle();
                        C0DX.A09(-1505464033, iA03);
                        int i5 = enumC39931IxE.errorCode;
                        String str3 = enumC39931IxE.message;
                        iA032 = C0DX.A03(-720733634);
                        Parcel parcelObtain4 = Parcel.obtain();
                        try {
                            parcelObtain4.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCRegistrationCallback");
                            parcelObtain4.writeInt(i5);
                            parcelObtain4.writeString(str3);
                            aCDCRegistrationCallback$Stub$Proxy2.A00.transact(3, parcelObtain4, null, 1);
                            parcelObtain4.recycle();
                            i4 = 2129854883;
                            C0DX.A09(i4, iA032);
                        } catch (Throwable th3) {
                            th = th3;
                            parcelObtain4.recycle();
                            i3 = 1328362690;
                            C0DX.A09(i3, iA032);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        parcelObtain3.recycle();
                        i2 = -449623942;
                        C0DX.A09(i2, iA03);
                        throw th;
                    }
                }
                return C0Es.A00;
            case 7:
                resultA0q = AbstractC36437HSs.A0q(obj);
                str = this.A01;
                obj2 = this.A00;
                resultA0q.A06(new C43773Kkv(str, obj2, 5));
                i = 6;
                resultA0q.A05(new C43773Kkv(str, obj2, i));
                return C0Es.A00;
            case 8:
                C39705ItX.A00.mo3i("ACDCRegistrationServiceBinder", AbstractC10760Rg.A0Z(this.A01, " success"));
                ACDCUnregistrationCallback aCDCUnregistrationCallback = (ACDCUnregistrationCallback) this.A00;
                ACDCUnregistrationResponseSuccess aCDCUnregistrationResponseSuccess = new ACDCUnregistrationResponseSuccess("7.0.0.0.0");
                ACDCUnregistrationCallback$Stub$Proxy aCDCUnregistrationCallback$Stub$Proxy = (ACDCUnregistrationCallback$Stub$Proxy) aCDCUnregistrationCallback;
                iA03 = C0DX.A03(-1690212470);
                Parcel parcelObtain5 = Parcel.obtain();
                try {
                    parcelObtain5.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback");
                    parcelObtain5.writeInt(1);
                    aCDCUnregistrationResponseSuccess.writeToParcel(parcelObtain5, 0);
                    aCDCUnregistrationCallback$Stub$Proxy.A00.transact(4, parcelObtain5, null, 1);
                    parcelObtain5.recycle();
                    C0DX.A09(352745755, iA03);
                    iA032 = C0DX.A03(-1837239482);
                    Parcel parcelObtain6 = Parcel.obtain();
                    try {
                        parcelObtain6.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback");
                        aCDCUnregistrationCallback$Stub$Proxy.A00.transact(2, parcelObtain6, null, 1);
                        parcelObtain6.recycle();
                        i4 = -896764731;
                        C0DX.A09(i4, iA032);
                        return C0Es.A00;
                    } catch (Throwable th5) {
                        th = th5;
                        parcelObtain6.recycle();
                        i3 = -121700551;
                        C0DX.A09(i3, iA032);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    parcelObtain5.recycle();
                    i2 = 1921109598;
                    C0DX.A09(i2, iA03);
                    throw th;
                }
            case 9:
                EnumC39931IxE enumC39931IxE2 = (EnumC39931IxE) obj;
                C24750yX.A0G(enumC39931IxE2, 0);
                C39705ItX c39705ItX2 = C39705ItX.A00;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append(this.A01);
                c39705ItX2.mo1e("ACDCRegistrationServiceBinder", AnonymousClass001.A0Z(enumC39931IxE2, " failure ", sbA0k2));
                if (enumC39931IxE2 != EnumC39931IxE.A07) {
                    ACDCUnregistrationCallback aCDCUnregistrationCallback2 = (ACDCUnregistrationCallback) this.A00;
                    ACDCUnregistrationResponseFailure aCDCUnregistrationResponseFailure = new ACDCUnregistrationResponseFailure("7.0.0.0.0", enumC39931IxE2.errorCode, enumC39931IxE2.message);
                    ACDCUnregistrationCallback$Stub$Proxy aCDCUnregistrationCallback$Stub$Proxy2 = (ACDCUnregistrationCallback$Stub$Proxy) aCDCUnregistrationCallback2;
                    iA03 = C0DX.A03(545523510);
                    Parcel parcelObtain7 = Parcel.obtain();
                    try {
                        parcelObtain7.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback");
                        parcelObtain7.writeInt(1);
                        aCDCUnregistrationResponseFailure.writeToParcel(parcelObtain7, 0);
                        aCDCUnregistrationCallback$Stub$Proxy2.A00.transact(5, parcelObtain7, null, 1);
                        parcelObtain7.recycle();
                        C0DX.A09(927946837, iA03);
                        int i6 = enumC39931IxE2.errorCode;
                        String str4 = enumC39931IxE2.message;
                        iA032 = C0DX.A03(2086980377);
                        Parcel parcelObtain8 = Parcel.obtain();
                        try {
                            parcelObtain8.writeInterfaceToken("com.meta.wearable.acdc.sdk.ACDCUnregistrationCallback");
                            parcelObtain8.writeInt(i6);
                            parcelObtain8.writeString(str4);
                            aCDCUnregistrationCallback$Stub$Proxy2.A00.transact(3, parcelObtain8, null, 1);
                            parcelObtain8.recycle();
                            i4 = -2046456243;
                            C0DX.A09(i4, iA032);
                        } catch (Throwable th7) {
                            th = th7;
                            parcelObtain8.recycle();
                            i3 = 2084475603;
                            C0DX.A09(i3, iA032);
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        parcelObtain7.recycle();
                        i2 = -238269208;
                        C0DX.A09(i2, iA03);
                        throw th;
                    }
                }
                return C0Es.A00;
            case 10:
                resultA0q = AbstractC36437HSs.A0q(obj);
                str = this.A01;
                obj2 = this.A00;
                resultA0q.A06(new C43773Kkv(str, obj2, 8));
                i = 9;
                resultA0q.A05(new C43773Kkv(str, obj2, i));
                return C0Es.A00;
        }
    }
}
