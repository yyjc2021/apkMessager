package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.vision.zzb;
import com.google.android.gms.internal.vision.zzk;
import com.google.android.gms.internal.vision.zzl;
import com.google.android.gms.internal.vision.zzs;
import com.google.android.gms.vision.barcode.Barcode;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tcm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58794Tcm implements InterfaceC55626Rlo {
    public final /* synthetic */ C40829JUg A00;
    public final /* synthetic */ IYw A01;

    public C58794Tcm(C40829JUg c40829JUg, IYw iYw) {
        this.A00 = c40829JUg;
        this.A01 = iYw;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0213  */
    @Override // p000X.InterfaceC55626Rlo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onPreviewFrame(C52720PsD c52720PsD) {
        int i;
        C57194SiQ c57194SiQA01;
        TGa[] tGaArr;
        SkY skY;
        int i2;
        String strA03;
        TRl tRl;
        C57194SiQ c57194SiQA012;
        TGa[] tGaArr2;
        int i3;
        Context context;
        PackageManager packageManager;
        Barcode[] barcodeArr;
        String str;
        C40829JUg c40829JUg = this.A00;
        FbUserSession fbUserSession = this.A01.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        InterfaceC55529Rju[] interfaceC55529RjuArr = c52720PsD.A0C;
        if (interfaceC55529RjuArr != null) {
            int i4 = c52720PsD.A03;
            int i5 = c52720PsD.A00;
            int i6 = i4 * i5;
            byte[] bArr = new byte[((i6 / 4) * 2) + i6];
            InterfaceC55529Rju interfaceC55529Rju = interfaceC55529RjuArr[0];
            InterfaceC55529Rju interfaceC55529Rju2 = interfaceC55529RjuArr[1];
            InterfaceC55529Rju interfaceC55529Rju3 = interfaceC55529RjuArr[2];
            ByteBuffer byteBuffer = ((R2Q) interfaceC55529Rju).A02;
            C24750yX.A0C(byteBuffer);
            R2Q r2q = (R2Q) interfaceC55529Rju2;
            ByteBuffer byteBuffer2 = r2q.A02;
            C24750yX.A0C(byteBuffer2);
            R2Q r2q2 = (R2Q) interfaceC55529Rju3;
            ByteBuffer byteBuffer3 = r2q2.A02;
            C24750yX.A0C(byteBuffer3);
            R2Q r2q3 = (R2Q) interfaceC55529Rju;
            int i7 = r2q3.A01;
            int i8 = r2q.A01;
            int i9 = r2q.A00;
            if (r2q3.A00 != 1) {
                str = "expected to have the Y plane with pixelStride of 1";
            } else if (i8 != r2q2.A01) {
                str = "expected that rowStride would have the same value for both the U and V planes";
            } else {
                if (i9 == r2q2.A00) {
                    if (i7 == i4) {
                        byteBuffer.get(bArr, 0, i6);
                        i = i6;
                    } else {
                        i = 0;
                        for (int i10 = 0; i10 < i5; i10++) {
                            byteBuffer.position(i10 * i7);
                            byteBuffer.get(bArr, i, i4);
                            i += i4;
                        }
                    }
                    if (!byteBuffer2.isReadOnly() && byteBuffer2.capacity() > 1 && i9 == 2 && i7 == i4 && byteBuffer2.get(0) == byteBuffer3.get(1)) {
                        try {
                            byteBuffer3.put(1, (byte) (byteBuffer3.get(1) ^ (-1)));
                            boolean zA1P = AnonymousClass001.A1P(byteBuffer2.get(0), byteBuffer3.get(1));
                            byteBuffer3.put(1, (byte) (byteBuffer3.get(1) ^ (-1)));
                            if (zA1P) {
                                byteBuffer3.position(0);
                                byteBuffer2.position(0);
                                byteBuffer3.get(bArr, i6, 1);
                                byteBuffer2.get(bArr, i6 + 1, byteBuffer2.remaining());
                            }
                        } catch (Exception e) {
                            C18960nH.A0H("PreviewFrameUtil", "cannot check if vBuffer and uBuffer overlap", e);
                        }
                    } else {
                        int i11 = i5 / 2;
                        for (int i12 = 0; i12 < i11; i12++) {
                            int i13 = i12 * i8;
                            int i14 = i4 / 2;
                            for (int i15 = 0; i15 < i14; i15++) {
                                int i16 = (i15 * i9) + i13;
                                int i17 = i + 1;
                                bArr[i] = byteBuffer3.get(i16);
                                i = i17 + 1;
                                bArr[i17] = byteBuffer2.get(i16);
                            }
                        }
                    }
                    if (c40829JUg.A0D || c40829JUg.A0E || AnonymousClass001.A1U(c40829JUg.A02.getValue())) {
                        return;
                    }
                    TCF tcf = new TCF();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    int i18 = c52720PsD.A03;
                    int i19 = c52720PsD.A00;
                    if (byteBufferWrap == null) {
                        throw AnonymousClass001.A0L("Null image data supplied.");
                    }
                    if (byteBufferWrap.capacity() < i18 * i19) {
                        throw AnonymousClass001.A0L("Invalid image data size.");
                    }
                    tcf.A00 = byteBufferWrap;
                    TCE tce = tcf.A01;
                    tce.A00 = i18;
                    tce.A01 = i19;
                    try {
                        context = c40829JUg.A01;
                        packageManager = context.getPackageManager();
                    } catch (Exception unused) {
                    }
                    if (packageManager == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (packageManager.getPackageInfo(AnonymousClass000.A00(121), 0).versionCode >= 9452000) {
                        zzk zzkVar = new zzk();
                        zzkVar.A00 = 256;
                        MYE mye = new MYE();
                        mye.A02 = AnonymousClass001.A0S();
                        mye.A07 = false;
                        mye.A08 = false;
                        mye.A00 = context;
                        mye.A04 = "BarcodeNativeHandle";
                        String strValueOf = String.valueOf("barcode");
                        mye.A05 = AbstractC44812L6r.A10(strValueOf.length(), "com.google.android.gms.vision.dynamite.", strValueOf);
                        mye.A06 = "barcode";
                        mye.A01 = zzkVar;
                        mye.A00();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (mye.A00() != null) {
                            zzs zzsVar = new zzs();
                            zzsVar.A00 = tce.A00;
                            zzsVar.A01 = tce.A01;
                            zzsVar.A03 = 0;
                            zzsVar.A02 = 0;
                            zzsVar.A04 = 0L;
                            ByteBuffer byteBuffer4 = tcf.A00;
                            C1ZW.A02(byteBuffer4);
                            if (mye.A00() != null) {
                                try {
                                    ObjectWrapper objectWrapper = new ObjectWrapper(byteBuffer4);
                                    Object objA00 = mye.A00();
                                    C1ZW.A02(objA00);
                                    zzb zzbVar = (zzb) ((zzl) objA00);
                                    int iA03 = C0DX.A03(176351068);
                                    Parcel parcelA00 = zzbVar.A00();
                                    parcelA00.writeStrongBinder(objectWrapper.asBinder());
                                    parcelA00.writeInt(1);
                                    zzsVar.writeToParcel(parcelA00, 0);
                                    Parcel parcelA01 = zzbVar.A01(parcelA00);
                                    barcodeArr = (Barcode[]) parcelA01.createTypedArray(Barcode.CREATOR);
                                    parcelA01.recycle();
                                    C0DX.A09(-1206288851, iA03);
                                } catch (RemoteException e2) {
                                    Log.e("BarcodeNativeHandle", "Error calling native barcode detector", e2);
                                    barcodeArr = new Barcode[0];
                                }
                            } else {
                                barcodeArr = new Barcode[0];
                            }
                            SparseArray sparseArray = new SparseArray(barcodeArr.length);
                            for (Barcode barcode : barcodeArr) {
                                sparseArray.append(barcode.A0C.hashCode(), barcode);
                            }
                            if (sparseArray.size() <= 0) {
                                SSW ssw = new SSW();
                                ((Sl6) ssw).A01 = i18;
                                ((Sl6) ssw).A00 = i19;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (i18 > i18 || i19 > i19) {
                                    throw AnonymousClass001.A0L("Crop rectangle does not fit within image data.");
                                }
                                ssw.A02 = bArr;
                                ssw.A01 = i18;
                                ssw.A00 = i19;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                TRl tRl2 = c40829JUg.A0B;
                                if (tRl2 == null) {
                                    tRl2 = new TRl();
                                }
                                c40829JUg.A0B = tRl2;
                                HashMap mapA0w = c40829JUg.A0C;
                                if (mapA0w == null) {
                                    mapA0w = AnonymousClass001.A0w();
                                }
                                c40829JUg.A0C = mapA0w;
                                mapA0w.put(EnumC56743SUb.A04, AnonymousClass001.A0K());
                                HashMap map = c40829JUg.A0C;
                                if (map != null) {
                                    map.put(EnumC56743SUb.A01, "UTF-8");
                                }
                                SSU ssu = new SSU();
                                ((AbstractC57114Seh) ssu).A00 = ssw;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                byte[] bArr2 = SSU.A03;
                                ssu.A01 = bArr2;
                                ssu.A02 = new int[32];
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                try {
                                    tRl = c40829JUg.A0B;
                                } catch (SSX | SSY | SSZ unused2) {
                                }
                                if (tRl != null) {
                                    HashMap map2 = c40829JUg.A0C;
                                    if (map2 == null || !map2.containsKey(EnumC56743SUb.A03)) {
                                        C59559TsO c59559TsOA00 = ssu.A00();
                                        TS0 ts0 = new TS0();
                                        ts0.A00 = c59559TsOA00;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        Sfv sfvA03 = ts0.A03(map2);
                                        c57194SiQA012 = tRl.A00.A01(sfvA03.A00, map2);
                                        tGaArr2 = sfvA03.A01;
                                    } else {
                                        c57194SiQA012 = tRl.A00.A01(TRl.A00(ssu.A00()), map2);
                                        tGaArr2 = TRl.A01;
                                    }
                                    Object obj = c57194SiQA012.A02;
                                    if ((obj instanceof C57116Sej) && ((C57116Sej) obj).A00 && tGaArr2 != null && tGaArr2.length >= 3) {
                                        TGa tGa = tGaArr2[0];
                                        tGaArr2[0] = tGaArr2[2];
                                        tGaArr2[2] = tGa;
                                    }
                                    String str2 = c57194SiQA012.A04;
                                    byte[] bArr3 = c57194SiQA012.A06;
                                    System.currentTimeMillis();
                                    skY = new SkY();
                                    skY.A00 = str2;
                                    skY.A02 = bArr3;
                                    skY.A03 = tGaArr2;
                                    skY.A01 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    List list = c57194SiQA012.A05;
                                    if (list != null) {
                                        skY.A00(SUH.BYTE_SEGMENTS, list);
                                    }
                                    String str3 = c57194SiQA012.A03;
                                    if (str3 != null) {
                                        skY.A00(SUH.ERROR_CORRECTION_LEVEL, str3);
                                    }
                                    if (c57194SiQA012.A00 >= 0 && (i3 = c57194SiQA012.A01) >= 0) {
                                        skY.A00(SUH.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(i3));
                                        skY.A00(SUH.STRUCTURED_APPEND_PARITY, Integer.valueOf(c57194SiQA012.A00));
                                    }
                                } else {
                                    int i20 = ((Sl6) ssw).A01;
                                    int i21 = ((Sl6) ssw).A00;
                                    SSV ssv = new SSV();
                                    ssv.A01 = i20;
                                    ((Sl6) ssv).A00 = i21;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    ssv.A00 = ssw;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    SSU ssu2 = new SSU();
                                    ((AbstractC57114Seh) ssu2).A00 = ssv;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    ssu2.A01 = bArr2;
                                    ssu2.A02 = new int[32];
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    try {
                                        TRl tRl3 = c40829JUg.A0B;
                                        if (tRl3 == null) {
                                            return;
                                        }
                                        HashMap map3 = c40829JUg.A0C;
                                        if (map3 == null || !map3.containsKey(EnumC56743SUb.A03)) {
                                            C59559TsO c59559TsOA002 = ssu2.A00();
                                            TS0 ts02 = new TS0();
                                            ts02.A00 = c59559TsOA002;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            Sfv sfvA032 = ts02.A03(map3);
                                            c57194SiQA01 = tRl3.A00.A01(sfvA032.A00, map3);
                                            tGaArr = sfvA032.A01;
                                        } else {
                                            c57194SiQA01 = tRl3.A00.A01(TRl.A00(ssu2.A00()), map3);
                                            tGaArr = TRl.A01;
                                        }
                                        Object obj2 = c57194SiQA01.A02;
                                        if ((obj2 instanceof C57116Sej) && ((C57116Sej) obj2).A00 && tGaArr != null && tGaArr.length >= 3) {
                                            TGa tGa2 = tGaArr[0];
                                            tGaArr[0] = tGaArr[2];
                                            tGaArr[2] = tGa2;
                                        }
                                        String str4 = c57194SiQA01.A04;
                                        byte[] bArr4 = c57194SiQA01.A06;
                                        System.currentTimeMillis();
                                        skY = new SkY();
                                        skY.A00 = str4;
                                        skY.A02 = bArr4;
                                        skY.A03 = tGaArr;
                                        skY.A01 = null;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        List list2 = c57194SiQA01.A05;
                                        if (list2 != null) {
                                            skY.A00(SUH.BYTE_SEGMENTS, list2);
                                        }
                                        String str5 = c57194SiQA01.A03;
                                        if (str5 != null) {
                                            skY.A00(SUH.ERROR_CORRECTION_LEVEL, str5);
                                        }
                                        if (c57194SiQA01.A00 >= 0 && (i2 = c57194SiQA01.A01) >= 0) {
                                            skY.A00(SUH.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(i2));
                                            skY.A00(SUH.STRUCTURED_APPEND_PARITY, Integer.valueOf(c57194SiQA01.A00));
                                        }
                                    } catch (SSX | SSY | SSZ unused3) {
                                        return;
                                    }
                                }
                                strA03 = C24750yX.A03(skY);
                            } else {
                                Object obj3 = sparseArray.get(sparseArray.keyAt(0));
                                if (obj3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                strA03 = ((Barcode) obj3).A0C;
                                if (!c40829JUg.A0E) {
                                    C24750yX.A0F(strA03);
                                }
                            }
                        }
                    }
                    C40829JUg.A00(fbUserSession, c40829JUg, strA03);
                    return;
                }
                str = "expected that pixelStride would have the same value for both the U and V planes";
            }
            C18960nH.A0E("PreviewFrameUtil", str);
        }
    }
}
