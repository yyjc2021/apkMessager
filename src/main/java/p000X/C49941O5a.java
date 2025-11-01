package p000X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_common.zza;
import com.google.android.gms.internal.mlkit_vision_text_common.zzd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzh;
import com.google.android.gms.internal.mlkit_vision_text_common.zzi;
import com.google.android.gms.internal.mlkit_vision_text_common.zzk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzl;
import com.google.android.gms.internal.mlkit_vision_text_common.zzp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.O5a */
/* loaded from: classes9.dex */
public final class C49941O5a implements InterfaceC50545OXv {
    public Context A00;
    public zzp A01;
    public zzh A02;
    public boolean A03;

    @Override // p000X.InterfaceC50545OXv
    public final C46773MPf DNW(MTD mtd) throws MMJ {
        String strA0j;
        if (this.A02 == null) {
            DNk();
        }
        if (this.A02 == null) {
            throw new MMJ("Waiting for the text recognition module to be downloaded. Please wait.", 14);
        }
        ObjectWrapper objectWrapper = new ObjectWrapper(mtd.A02);
        int i = mtd.A00;
        int i2 = mtd.A01;
        zzd zzdVar = new zzd();
        zzdVar.A00 = i;
        zzdVar.A01 = i2;
        zzdVar.A02 = 0;
        zzdVar.A04 = 0L;
        zzdVar.A03 = 0;
        try {
            zzh zzhVar = this.A02;
            C1ZW.A02(zzhVar);
            int iA03 = C0DX.A03(-559114030);
            Parcel parcelA00 = zzhVar.A00();
            AbstractC44810L6p.A18(objectWrapper, parcelA00);
            parcelA00.writeInt(1);
            zzdVar.writeToParcel(parcelA00, 0);
            Parcel parcelA01 = zzhVar.A01(parcelA00, 1);
            zzl[] zzlVarArr = (zzl[]) parcelA01.createTypedArray(zzl.CREATOR);
            parcelA01.recycle();
            C0DX.A09(304528109, iA03);
            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
            for (zzl zzlVar : zzlVarArr) {
                SparseArray sparseArrayA0f2 = (SparseArray) sparseArrayA0f.get(zzlVar.A02);
                if (sparseArrayA0f2 == null) {
                    sparseArrayA0f2 = AbstractC36435HSq.A0f();
                    sparseArrayA0f.append(zzlVar.A02, sparseArrayA0f2);
                }
                sparseArrayA0f2.append(zzlVar.A03, zzlVar);
            }
            MD5 md5 = AbstractC46518MCz.A00;
            MCt mCt = new MCt();
            mCt.A02 = new Object[4];
            mCt.A00 = 0;
            for (int i3 = 0; i3 < sparseArrayA0f.size(); i3++) {
                SparseArray sparseArray = (SparseArray) sparseArrayA0f.valueAt(i3);
                MCt mCt2 = new MCt();
                mCt2.A02 = new Object[4];
                mCt2.A00 = 0;
                for (int i4 = 0; i4 < sparseArray.size(); i4++) {
                    mCt2.A01(sparseArray.valueAt(i4));
                }
                AbstractC46518MCz abstractC46518MCzA00 = mCt2.A00();
                O3D o3d = new O3D();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                List listA00 = AbstractC47430Mi0.A00(o3d, abstractC46518MCzA00);
                zzf zzfVar = ((zzl) abstractC46518MCzA00.get(0)).A04;
                MD5 md5ListIterator = abstractC46518MCzA00.listIterator(0);
                int iMax = Integer.MIN_VALUE;
                int iMax2 = Integer.MIN_VALUE;
                int iMin = Integer.MAX_VALUE;
                int iMin2 = Integer.MAX_VALUE;
                while (md5ListIterator.hasNext()) {
                    zzf zzfVar2 = ((zzl) md5ListIterator.next()).A04;
                    int i5 = zzfVar.A01;
                    int i6 = zzfVar.A02;
                    double radians = Math.toRadians(zzfVar.A00);
                    double dSin = Math.sin(radians);
                    double dCos = Math.cos(radians);
                    Point point = new Point(zzfVar2.A01, zzfVar2.A02);
                    point.offset(-i5, -i6);
                    Point[] pointArr = {point, new Point(i, i), new Point(i, i), new Point(i, i)};
                    Point point2 = pointArr[0];
                    int i7 = point2.x;
                    double d = point2.y;
                    int i8 = (int) ((i7 * dCos) + (d * dSin));
                    int i9 = (int) (((-i7) * dSin) + (d * dCos));
                    point2.x = i8;
                    point2.y = i9;
                    int i10 = zzfVar2.A03 + i8;
                    int i11 = zzfVar2.A04 + i9;
                    int i12 = 0;
                    do {
                        Point point3 = pointArr[i12];
                        int i13 = point3.x;
                        iMin = Math.min(iMin, i13);
                        iMax = Math.max(iMax, i13);
                        int i14 = point3.y;
                        iMin2 = Math.min(iMin2, i14);
                        iMax2 = Math.max(iMax2, i14);
                        i12++;
                    } while (i12 < 4);
                }
                int i15 = zzfVar.A01;
                int i16 = zzfVar.A02;
                double radians2 = Math.toRadians(zzfVar.A00);
                double dSin2 = Math.sin(radians2);
                double dCos2 = Math.cos(radians2);
                Point[] pointArr2 = {new Point(iMin, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(iMin, iMax2)};
                int i17 = 0;
                do {
                    Point point4 = pointArr2[i17];
                    int i18 = point4.x;
                    double d2 = point4.y;
                    point4.x = (int) ((i18 * dCos2) - (d2 * dSin2));
                    point4.y = (int) ((i18 * dSin2) + (d2 * dCos2));
                    point4.offset(i15, i16);
                    i17++;
                } while (i17 < 4);
                List listAsList = Arrays.asList(pointArr2);
                String strA00 = Ml9.A00.A00(AbstractC47430Mi0.A00(O3I.A00, listA00));
                Rect rectA00 = AbstractC48462N6c.A00(listAsList);
                HashMap mapA0w = AnonymousClass001.A0w();
                Iterator it = listA00.iterator();
                while (it.hasNext()) {
                    String str = ((AbstractC48119Mu4) it.next()).A02;
                    AnonymousClass001.A1E(str, mapA0w, (mapA0w.containsKey(str) ? AnonymousClass001.A01(mapA0w.get(str)) : 0) + 1);
                }
                Set setEntrySet = mapA0w.entrySet();
                if (setEntrySet.isEmpty() || (strA0j = AnonymousClass001.A0j((Map.Entry) Collections.max(setEntrySet, Ml9.A01))) == null || strA0j.isEmpty()) {
                    strA0j = "und";
                }
                MEJ mej = new MEJ(rectA00, strA00, strA0j, listAsList);
                mej.A00 = listA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mCt.A01(mej);
            }
            AbstractC46518MCz abstractC46518MCzA002 = mCt.A00();
            Ml9.A00.A00(AbstractC47430Mi0.A00(O3J.A00, abstractC46518MCzA002));
            C46773MPf c46773MPf = new C46773MPf();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c46773MPf.A00 = arrayListA0t;
            arrayListA0t.addAll(abstractC46518MCzA002);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46773MPf;
        } catch (RemoteException e) {
            throw new MMJ("Failed to run legacy text recognizer.", e);
        }
    }

    @Override // p000X.InterfaceC50545OXv
    public final void DNk() throws MMJ {
        IInterface zziVar;
        zzh zzhVar;
        if (this.A02 == null) {
            try {
                Context context = this.A00;
                IBinder iBinderA09 = C48737NPs.A05(context, C48737NPs.A0A, "com.google.android.gms.vision.dynamite").A09("com.google.android.gms.vision.text.ChimeraNativeTextRecognizerCreator");
                if (iBinderA09 == null) {
                    zziVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderA09.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator");
                    if (iInterfaceQueryLocalInterface instanceof zzk) {
                        zziVar = (zzk) iInterfaceQueryLocalInterface;
                    } else {
                        zziVar = new zzi("com.google.android.gms.vision.text.internal.client.INativeTextRecognizerCreator", iBinderA09);
                        C0DX.A09(-1714970687, C0DX.A03(-1078268369));
                    }
                }
                ObjectWrapper objectWrapper = new ObjectWrapper(context);
                zzp zzpVar = this.A01;
                zza zzaVar = (zza) zziVar;
                int iA03 = C0DX.A03(1069776854);
                Parcel parcelA00 = zzaVar.A00();
                AbstractC44810L6p.A18(objectWrapper, parcelA00);
                parcelA00.writeInt(1);
                zzpVar.writeToParcel(parcelA00, 0);
                Parcel parcelA01 = zzaVar.A01(parcelA00, 1);
                IBinder strongBinder = parcelA01.readStrongBinder();
                if (strongBinder == null) {
                    zzhVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer");
                    if (iInterfaceQueryLocalInterface2 instanceof zzh) {
                        zzhVar = (zzh) iInterfaceQueryLocalInterface2;
                    } else {
                        zzhVar = new zzh("com.google.android.gms.vision.text.internal.client.INativeTextRecognizer", strongBinder);
                        C0DX.A09(-401952875, C0DX.A03(563648400));
                    }
                }
                parcelA01.recycle();
                C0DX.A09(672878838, iA03);
                this.A02 = zzhVar;
                if (zzhVar != null || this.A03) {
                    return;
                }
                NC6.A00(context);
                this.A03 = true;
            } catch (C46679MLh e) {
                throw new MMJ("Failed to load deprecated vision dynamite module.", e);
            } catch (RemoteException e2) {
                throw new MMJ("Failed to create legacy text recognizer.", e2);
            }
        }
    }

    @Override // p000X.InterfaceC50545OXv
    public final void DNu() {
        zzh zzhVar = this.A02;
        if (zzhVar != null) {
            try {
                int iA03 = C0DX.A03(476126879);
                zzhVar.A02(zzhVar.A00(), 2);
                C0DX.A09(-518064536, iA03);
            } catch (RemoteException e) {
                Log.e("LegacyTextDelegate", "Failed to release legacy text recognizer.", e);
            }
            this.A02 = null;
        }
    }
}
