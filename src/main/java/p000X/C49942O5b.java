package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.mlkit_vision_text_common.zza;
import com.google.android.gms.internal.mlkit_vision_text_common.zznl;
import com.google.android.gms.internal.mlkit_vision_text_common.zznn;
import com.google.android.gms.internal.mlkit_vision_text_common.zzno;
import com.google.android.gms.internal.mlkit_vision_text_common.zznq;
import com.google.android.gms.internal.mlkit_vision_text_common.zznx;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.O5b */
/* loaded from: classes9.dex */
public final class C49942O5b implements InterfaceC50545OXv {
    public Context A00;
    public N3T A01;
    public zznn A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.InterfaceC50545OXv
    public final C46773MPf DNW(MTD mtd) throws MMJ {
        if (this.A02 == null) {
            DNk();
        }
        zznn zznnVar = this.A02;
        C1ZW.A02(zznnVar);
        if (!this.A03) {
            try {
                int iA03 = C0DX.A03(-131919119);
                zznnVar.A02(zznnVar.A00(), 1);
                C0DX.A09(-1945397078, iA03);
                this.A03 = true;
            } catch (RemoteException e) {
                String strValueOf = String.valueOf(this.A01.A00());
                throw new MMJ(AbstractC44812L6r.A10(strValueOf.length(), "Failed to init text recognizer ", strValueOf), e);
            }
        }
        int i = mtd.A00;
        int i2 = mtd.A01;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        zznl zznlVar = new zznl();
        zznlVar.A00 = -1;
        zznlVar.A01 = i;
        zznlVar.A02 = i2;
        zznlVar.A03 = 0;
        zznlVar.A04 = jElapsedRealtime;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Bitmap bitmap = mtd.A02;
        C1ZW.A02(bitmap);
        ObjectWrapper objectWrapper = new ObjectWrapper(bitmap);
        try {
            int iA032 = C0DX.A03(-563486545);
            Parcel parcelA00 = zznnVar.A00();
            AbstractC44810L6p.A18(objectWrapper, parcelA00);
            parcelA00.writeInt(1);
            zznlVar.writeToParcel(parcelA00, 0);
            Parcel parcelA01 = zznnVar.A01(parcelA00, 3);
            Parcelable parcelable = parcelA01.readInt() == 0 ? null : (Parcelable) zznx.CREATOR.createFromParcel(parcelA01);
            parcelA01.recycle();
            C0DX.A09(-141459495, iA032);
            C46773MPf c46773MPf = new C46773MPf();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c46773MPf.A00 = arrayListA0t;
            List list = ((zznx) parcelable).A01;
            O3F o3f = new O3F();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.addAll(AbstractC47430Mi0.A00(o3f, list));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46773MPf;
        } catch (RemoteException e2) {
            String strValueOf2 = String.valueOf(this.A01.A00());
            throw new MMJ(AbstractC44812L6r.A10(strValueOf2.length(), "Failed to run text recognizer ", strValueOf2), e2);
        }
    }

    @Override // p000X.InterfaceC50545OXv
    public final void DNk() throws MMJ {
        IInterface zznoVar;
        zznn zznnVar;
        if (this.A02 == null) {
            try {
                Context context = this.A00;
                N3T n3t = this.A01;
                IBinder iBinderA09 = C48737NPs.A05(context, n3t.A01() ? C48737NPs.A09 : C48737NPs.A0A, true != n3t.A01() ? "com.google.android.gms.vision.ocr" : "com.google.mlkit.dynamite.text.latin").A09(true != n3t.A01() ? "com.google.android.gms.vision.text.mlkit.TextRecognizerCreator" : "com.google.mlkit.vision.text.bundled.latin.BundledLatinTextRecognizerCreator");
                if (iBinderA09 == null) {
                    zznoVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinderA09.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    if (iInterfaceQueryLocalInterface instanceof zznq) {
                        zznoVar = (zznq) iInterfaceQueryLocalInterface;
                    } else {
                        zznoVar = new zzno("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", iBinderA09);
                        C0DX.A09(-630259893, C0DX.A03(1458534025));
                    }
                }
                ObjectWrapper objectWrapper = new ObjectWrapper(context);
                zza zzaVar = (zza) zznoVar;
                int iA03 = C0DX.A03(-796736909);
                Parcel parcelA00 = zzaVar.A00();
                AbstractC44810L6p.A18(objectWrapper, parcelA00);
                Parcel parcelA01 = zzaVar.A01(parcelA00, 1);
                IBinder strongBinder = parcelA01.readStrongBinder();
                if (strongBinder == null) {
                    zznnVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizer");
                    if (iInterfaceQueryLocalInterface2 instanceof zznn) {
                        zznnVar = (zznn) iInterfaceQueryLocalInterface2;
                    } else {
                        zznnVar = new zznn("com.google.mlkit.vision.text.aidls.ITextRecognizer", strongBinder);
                        C0DX.A09(1084453230, C0DX.A03(559714607));
                    }
                }
                parcelA01.recycle();
                C0DX.A09(-1044201980, iA03);
                this.A02 = zznnVar;
            } catch (C46679MLh e) {
                N3T n3t2 = this.A01;
                if (n3t2.A01()) {
                    throw new MMJ(String.format("Failed to load text module %s. %s", n3t2.A00(), e.getMessage()), e);
                }
                if (!this.A04) {
                    NC6.A00(this.A00);
                    this.A04 = true;
                }
                throw new MMJ("Waiting for the text optional module to be downloaded. Please wait.", 14);
            } catch (RemoteException e2) {
                String strValueOf = String.valueOf(this.A01.A00());
                throw new MMJ(AbstractC44812L6r.A10(strValueOf.length(), "Failed to create text recognizer ", strValueOf), e2);
            }
        }
    }

    @Override // p000X.InterfaceC50545OXv
    public final void DNu() {
        zznn zznnVar = this.A02;
        if (zznnVar != null) {
            try {
                int iA03 = C0DX.A03(967230893);
                zznnVar.A02(zznnVar.A00(), 2);
                C0DX.A09(-474967504, iA03);
            } catch (RemoteException e) {
                String strValueOf = String.valueOf(this.A01.A00());
                Log.e("DecoupledTextDelegate", AbstractC44812L6r.A10(strValueOf.length(), "Failed to release text recognizer ", strValueOf), e);
            }
            this.A02 = null;
        }
        this.A03 = false;
    }
}
