package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.zbh;
import com.google.android.gms.auth.api.signin.internal.zbj;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.internal.service.zad;
import com.google.android.gms.internal.base.zaa;
import com.google.android.gms.internal.location.zzdf;
import com.google.android.gms.internal.location.zzdj;
import com.google.android.gms.internal.location.zzdn;
import com.google.android.gms.internal.location.zzdo;
import com.google.android.gms.internal.location.zzdy;
import com.google.android.gms.internal.location.zzee;
import com.google.android.gms.internal.location.zzeg;
import com.google.android.gms.internal.location.zzei;
import com.google.android.gms.internal.location.zzu;
import com.google.android.gms.internal.location.zzv;
import com.google.android.gms.internal.p136authapi.zba;
import com.google.android.gms.internal.safetynet.zza;
import com.google.android.gms.internal.safetynet.zzg;
import com.google.android.gms.location.LocationRequest;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class M8Q extends BasePendingResult implements OVI {
    public final C1c2 A00;
    public final C33511cA A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M8Q(C33511cA c33511cA, L7H l7h) {
        super(l7h);
        C1ZW.A03(l7h, "GoogleApiClient must not be null");
        C1ZW.A03(c33511cA, "Api must not be null");
        this.A00 = c33511cA.A01;
        this.A01 = c33511cA;
    }

    public static AnonymousClass415 A02(OVI ovi) {
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        AnonymousClass416 anonymousClass416 = anonymousClass415.A00;
        O3N o3n = new O3N();
        o3n.A00 = ovi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        anonymousClass416.A08(o3n);
        return anonymousClass415;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [X.4CQ] */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.os.Parcel] */
    /* JADX WARN: Type inference failed for: r7v7, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private void A0B(C4CQ c4cq) {
        int iA03;
        int i;
        MTA mta;
        zzdy zzdyVar;
        zzei zzeiVar;
        IInterface iInterface;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        if (this instanceof MDK) {
            MDK mdk = (MDK) this;
            C46496M8l c46496M8l = (C46496M8l) c4cq;
            zzg zzgVar = mdk.A00;
            byte[] bArr = mdk.A01;
            String str = "AIzaSyBHlykNqF68PUTD7PaeZcrUp3giniWh-EM";
            if (TextUtils.isEmpty("AIzaSyBHlykNqF68PUTD7PaeZcrUp3giniWh-EM")) {
                try {
                    Context context = c46496M8l.A00;
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null) {
                        str = "";
                    } else {
                        str = (String) bundle.get("com.google.android.safetynet.ATTEST_API_KEY");
                        if (str == null) {
                            str = "";
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "";
                }
            }
            zza zzaVar = (zza) c46496M8l.A04();
            iA03 = C0DX.A03(990618350);
            int iA032 = C0DX.A03(-248983834);
            ?? Obtain = Parcel.obtain();
            Obtain.writeInterfaceToken("com.google.android.gms.safetynet.internal.ISafetyNetService");
            C0DX.A09(762456587, iA032);
            ?? r7 = zzgVar;
            if (zzgVar == null) {
                r7 = 0;
            }
            Obtain.writeStrongBinder(r7);
            Obtain.writeByteArray(bArr);
            Obtain.writeString(str);
            int iA033 = C0DX.A03(-287847295);
            Parcel parcelObtain = Parcel.obtain();
            try {
                AbstractC44812L6r.A1J(zzaVar.A00, Obtain, parcelObtain, 7);
                Obtain.recycle();
                parcelObtain.recycle();
                C0DX.A09(555843415, iA033);
                i = 116234767;
            } catch (Throwable th) {
                Obtain.recycle();
                parcelObtain.recycle();
                C0DX.A09(2092951054, iA033);
                throw th;
            }
        } else {
            if (this instanceof M8N) {
                M8N m8n = (M8N) this;
                ((zzv) ((C4LL) c4cq).A04()).DNH(new zzdf(m8n), m8n.A00);
                return;
            }
            if (this instanceof MCV) {
                MCV mcv = (MCV) this;
                M8t m8t = (M8t) c4cq;
                PendingIntent pendingIntent = mcv.A00;
                AnonymousClass415 anonymousClass415A02 = A02(mcv);
                boolean zA02 = M8t.A02(AbstractC47630MlZ.A09, m8t);
                IInterface iInterface2 = (zzv) m8t.A04();
                if (zA02) {
                    zzee zzeeVar = new zzee(pendingIntent, null, null, null, 3);
                    zzdj zzdjVar = new zzdj(anonymousClass415A02);
                    com.google.android.gms.internal.location.zza zzaVar2 = (com.google.android.gms.internal.location.zza) iInterface2;
                    iA03 = C0DX.A03(2066989423);
                    Parcel parcelA00 = zzaVar2.A00();
                    NNv.A02(parcelA00, zzeeVar);
                    AbstractC44810L6p.A18(zzdjVar, parcelA00);
                    zzaVar2.A01(parcelA00, 89);
                    i = 137011865;
                } else {
                    zzeiVar = new zzei(pendingIntent, null, null, new zzdn(anonymousClass415A02), null, null, 2);
                    iInterface = iInterface2;
                    zzu zzuVar = (zzu) iInterface;
                    iA03 = C0DX.A03(1401061669);
                    Parcel parcelA002 = zzuVar.A00();
                    NNv.A02(parcelA002, zzeiVar);
                    zzuVar.A01(parcelA002, 59);
                    i = 2003044358;
                }
            } else if (this instanceof MCX) {
                MCX mcx = (MCX) this;
                M8t m8t2 = (M8t) c4cq;
                PendingIntent pendingIntent2 = mcx.A00;
                LocationRequest locationRequest = mcx.A01;
                AnonymousClass415 anonymousClass415A022 = A02(mcx);
                boolean zA022 = M8t.A02(AbstractC47630MlZ.A09, m8t2);
                zzv zzvVar = (zzv) m8t2.A04();
                if (zA022) {
                    zzvVar.DOu(new zzdj(anonymousClass415A022), new zzee(pendingIntent2, null, null, null, 3), locationRequest);
                    return;
                }
                zzeg zzegVar = new zzeg(locationRequest, null, Long.MAX_VALUE, false, false, false, false);
                zzdn zzdnVar = new zzdn(anonymousClass415A022);
                int iHashCode = pendingIntent2.hashCode();
                StringBuilder sbA0l = AnonymousClass001.A0l(String.valueOf(iHashCode).length() + 14);
                sbA0l.append("PendingIntent@");
                zzeiVar = new zzei(pendingIntent2, null, null, zzdnVar, zzegVar, AbstractC93734aB.A1A(sbA0l, iHashCode), 1);
                iInterface = zzvVar;
                zzu zzuVar2 = (zzu) iInterface;
                iA03 = C0DX.A03(1401061669);
                Parcel parcelA0022 = zzuVar2.A00();
                NNv.A02(parcelA0022, zzeiVar);
                zzuVar2.A01(parcelA0022, 59);
                i = 2003044358;
            } else {
                if (this instanceof MCW) {
                    MCW mcw = (MCW) this;
                    M8t m8t3 = (M8t) c4cq;
                    MTA mta2 = mcw.A00;
                    O3C o3c = new O3C();
                    o3c.A00 = mta2;
                    LocationRequest locationRequest2 = mcw.A01;
                    AnonymousClass415 anonymousClass415A023 = A02(mcw);
                    synchronized (o3c) {
                        mta = o3c.A00;
                    }
                    C46970MYp c46970MYp = mta.A01;
                    c46970MYp.getClass();
                    boolean zA023 = M8t.A02(AbstractC47630MlZ.A09, m8t3);
                    C0SJ c0sj = m8t3.A00;
                    synchronized (c0sj) {
                        zzdy zzdyVar2 = (zzdy) c0sj.get(c46970MYp);
                        if (zzdyVar2 == null || zA023) {
                            zzdyVar = new zzdy();
                            int iA034 = C0DX.A03(-419611457);
                            zzdyVar.A00 = o3c;
                            C0DX.A09(-2004612488, iA034);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c0sj.put(c46970MYp, zzdyVar);
                            if (zA023) {
                                zzv zzvVar2 = (zzv) m8t3.A04();
                                String strA0h = AbstractC10760Rg.A0h(c46970MYp.A01, "@", System.identityHashCode(c46970MYp.A00));
                                if (zzdyVar2 == null) {
                                    zzdyVar2 = null;
                                }
                                zzvVar2.DOu(new zzdj(anonymousClass415A023), new zzee(null, zzdyVar2, zzdyVar, strA0h, 1), locationRequest2);
                            }
                        } else {
                            int iA035 = C0DX.A03(-321935428);
                            O3C o3c2 = (O3C) zzdyVar2.A00;
                            synchronized (o3c2) {
                                MTA mta3 = o3c2.A00;
                                if (mta3 != mta) {
                                    mta3.A02 = null;
                                    mta3.A01 = null;
                                    o3c2.A00 = mta;
                                }
                            }
                            C0DX.A09(-1886079990, iA035);
                            zzdyVar = zzdyVar2;
                        }
                        zzv zzvVar3 = (zzv) m8t3.A04();
                        zzdy zzdyVar3 = zzdyVar;
                        zzei zzeiVar2 = new zzei(null, zzdyVar3, null, new zzdo(zzdyVar, anonymousClass415A023), new zzeg(locationRequest2, null, Long.MAX_VALUE, false, false, false, false), AbstractC10760Rg.A0h(c46970MYp.A01, "@", System.identityHashCode(c46970MYp.A00)), 1);
                        zzu zzuVar3 = (zzu) zzvVar3;
                        int iA036 = C0DX.A03(1401061669);
                        Parcel parcelA003 = zzuVar3.A00();
                        NNv.A02(parcelA003, zzeiVar2);
                        zzuVar3.A01(parcelA003, 59);
                        C0DX.A09(2003044358, iA036);
                    }
                    return;
                }
                if (this instanceof MAq) {
                    zaa zaaVar = (zaa) ((C4LL) c4cq).A04();
                    zad zadVar = new zad();
                    int iA037 = C0DX.A03(-1483749216);
                    zadVar.A00 = this;
                    C0DX.A09(-2017461297, iA037);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iA03 = C0DX.A03(1271216181);
                    Parcel parcelA004 = zaaVar.A00();
                    AbstractC44810L6p.A18(zadVar, parcelA004);
                    zaaVar.A01(parcelA004);
                    i = -1813667086;
                } else if (this instanceof C46469M7e) {
                    C46495M8k c46495M8k = (C46495M8k) c4cq;
                    zba zbaVar = (zba) c46495M8k.A04();
                    zbj zbjVar = new zbj((C46469M7e) this);
                    GoogleSignInOptions googleSignInOptions = c46495M8k.A00;
                    iA03 = C0DX.A03(-620025741);
                    Parcel parcelA005 = zbaVar.A00();
                    AbstractC44810L6p.A18(zbjVar, parcelA005);
                    NNr.A02(parcelA005, googleSignInOptions);
                    zbaVar.A01(parcelA005, 103);
                    i = -756663817;
                } else {
                    C46495M8k c46495M8k2 = (C46495M8k) c4cq;
                    zba zbaVar2 = (zba) c46495M8k2.A04();
                    zbh zbhVar = new zbh((C46468M7d) this);
                    GoogleSignInOptions googleSignInOptions2 = c46495M8k2.A00;
                    iA03 = C0DX.A03(856895497);
                    Parcel parcelA006 = zbaVar2.A00();
                    AbstractC44810L6p.A18(zbhVar, parcelA006);
                    NNr.A02(parcelA006, googleSignInOptions2);
                    zbaVar2.A01(parcelA006, 102);
                    i = 1117280424;
                }
            }
        }
        C0DX.A09(i, iA03);
    }

    public final void A0C(C4CQ c4cq) throws DeadObjectException {
        try {
            A0B(c4cq);
        } catch (DeadObjectException e) {
            Cyy(new Status(null, null, e.getLocalizedMessage(), 8));
            throw e;
        } catch (RemoteException e2) {
            Cyy(new Status(null, null, e2.getLocalizedMessage(), 8));
        }
    }

    @Override // p000X.OVI
    public final void Cyy(Status status) {
        C1ZW.A08(!ECH.A1Z(status.A00), "Failed result must not be success");
        A09(A06(status));
    }
}
