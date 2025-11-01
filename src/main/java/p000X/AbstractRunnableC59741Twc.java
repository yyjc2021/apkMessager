package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.play.core.splitinstall.internal.zzbm;
import com.google.android.play.core.splitinstall.internal.zzbo;
import com.google.android.play.core.splitinstall.zzaw;
import com.google.android.play.core.splitinstall.zzaz;
import com.google.android.play.core.splitinstall.zzbc;
import com.google.android.play.core.splitinstall.zzbe;
import com.google.android.play.core.splitinstall.zzbg;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Twc */
/* loaded from: classes11.dex */
public abstract class AbstractRunnableC59741Twc implements Runnable {
    public static final String __redex_internal_original_name = "zzv";
    public AnonymousClass415 A00 = null;

    public AbstractRunnableC59741Twc() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static Parcel A00(Bundle bundle, IBinder iBinder, List list) {
        int iA03 = C0DX.A03(1945677728);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        C0DX.A09(-818381903, iA03);
        parcelObtain.writeString("com.facebook.orca");
        parcelObtain.writeTypedList(list);
        parcelObtain.writeInt(1);
        bundle.writeToParcel(parcelObtain, 0);
        parcelObtain.writeStrongBinder(iBinder);
        return parcelObtain;
    }

    public void A01() throws RemoteException {
        IInterface iInterface;
        if (this instanceof SSK) {
            SSK ssk = (SSK) this;
            C60632oz c60632oz = ssk.A01;
            synchronized (c60632oz.A07) {
                AnonymousClass415 anonymousClass415 = ssk.A00;
                c60632oz.A0A.add(anonymousClass415);
                AnonymousClass416 anonymousClass416 = anonymousClass415.A00;
                C59386TnQ c59386TnQ = new C59386TnQ();
                c59386TnQ.A01 = c60632oz;
                c59386TnQ.A00 = anonymousClass415;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass416.A08(c59386TnQ);
                if (c60632oz.A0B.getAndIncrement() > 0) {
                    c60632oz.A06.A03(AbstractC44809L6o.A00(186), C18N.A1Z());
                }
                AbstractRunnableC59741Twc abstractRunnableC59741Twc = ssk.A02;
                if (c60632oz.A01 == null && !c60632oz.A02) {
                    C60612ox c60612ox = c60632oz.A06;
                    c60612ox.A03(AbstractC44809L6o.A00(238), new Object[0]);
                    List<AbstractRunnableC59741Twc> list = c60632oz.A09;
                    list.add(abstractRunnableC59741Twc);
                    TWW tww = new TWW(c60632oz);
                    c60632oz.A00 = tww;
                    c60632oz.A02 = true;
                    if (!c60632oz.A03.bindService(c60632oz.A04, tww, 1)) {
                        c60612ox.A03(AbstractC44809L6o.A00(86), new Object[0]);
                        c60632oz.A02 = false;
                        for (AbstractRunnableC59741Twc abstractRunnableC59741Twc2 : list) {
                            C59886TzI c59886TzI = new C59886TzI();
                            AnonymousClass415 anonymousClass4152 = abstractRunnableC59741Twc2.A00;
                            if (anonymousClass4152 != null) {
                                anonymousClass4152.A04(c59886TzI);
                            }
                        }
                        list.clear();
                    }
                } else if (c60632oz.A02) {
                    c60632oz.A06.A03(AbstractC44809L6o.A00(288), new Object[0]);
                    c60632oz.A09.add(abstractRunnableC59741Twc);
                } else {
                    abstractRunnableC59741Twc.run();
                }
            }
            return;
        }
        if (this instanceof SSM) {
            SSM ssm = (SSM) this;
            try {
                C60602ow c60602ow = ssm.A01;
                IInterface iInterface2 = c60602ow.A00.A01;
                ArrayList arrayListA01 = C60602ow.A01(ssm.A02);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("playcore_version_code", 11004);
                zzaz zzazVar = new zzaz(ssm.A00, c60602ow);
                C0DX.A09(880255504, C0DX.A03(371321985));
                int iA03 = C0DX.A03(-1687629948);
                ((zzbm) iInterface2).A00(A00(bundleA0G, zzazVar, arrayListA01), 8);
                C0DX.A09(1282849471, iA03);
                return;
            } catch (RemoteException e) {
                C60602ow.A02.A05(e, C18M.A00(1210), ssm.A02);
                ssm.A00.A04(new RuntimeException(e));
                return;
            }
        }
        if (this instanceof SSI) {
            SSI ssi = (SSI) this;
            C60632oz c60632oz2 = ssi.A01.A00;
            IBinder iBinder = ssi.A00;
            if (iBinder == null) {
                iInterface = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
                boolean z = iInterfaceQueryLocalInterface instanceof zzbo;
                iInterface = iInterfaceQueryLocalInterface;
                if (!z) {
                    zzbm zzbmVar = new zzbm();
                    int iA032 = C0DX.A03(-1581730868);
                    zzbmVar.A00 = iBinder;
                    C0DX.A09(199081014, iA032);
                    C0DX.A09(1229888723, C0DX.A03(-174297378));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    iInterface = zzbmVar;
                }
            }
            c60632oz2.A01 = iInterface;
            C60612ox c60612ox2 = c60632oz2.A06;
            c60612ox2.A03("linkToDeath", new Object[0]);
            try {
                c60632oz2.A01.asBinder().linkToDeath(c60632oz2.A05, 0);
            } catch (RemoteException e2) {
                c60612ox2.A05(e2, AnonymousClass000.A00(310), new Object[0]);
            }
            c60632oz2.A02 = false;
            List list2 = c60632oz2.A09;
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            list2.clear();
            return;
        }
        if (this instanceof SSJ) {
            SSJ ssj = (SSJ) this;
            try {
                C60602ow c60602ow2 = ssj.A01;
                IInterface iInterface3 = c60602ow2.A00.A01;
                zzbe zzbeVar = new zzbe(ssj.A00, c60602ow2);
                C0DX.A09(2043325433, C0DX.A03(-83112058));
                int iA033 = C0DX.A03(-414491177);
                int iA034 = C0DX.A03(1945677728);
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
                C0DX.A09(-818381903, iA034);
                parcelObtain.writeString("com.facebook.orca");
                parcelObtain.writeStrongBinder(zzbeVar);
                ((zzbm) iInterface3).A00(parcelObtain, 6);
                C0DX.A09(2065796331, iA033);
                return;
            } catch (RemoteException e3) {
                C60602ow.A02.A05(e3, C18M.A00(1362), C18N.A1Z());
                ssj.A00.A04(new RuntimeException(e3));
                return;
            }
        }
        if (this instanceof SSO) {
            SSO sso = (SSO) this;
            Collection collection = sso.A03;
            ArrayList arrayListA012 = C60602ow.A01(collection);
            Collection collection2 = sso.A04;
            ArrayList arrayListA0u = AnonymousClass001.A0u(collection2.size());
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                Bundle bundleA0G2 = C18N.A0G();
                bundleA0G2.putString("language", strA0h);
                arrayListA0u.add(bundleA0G2);
            }
            arrayListA012.addAll(arrayListA0u);
            try {
                List<AbstractC57056Sd3> list3 = sso.A01.A00;
                long jCurrentTimeMillis = System.currentTimeMillis();
                SSG ssg = new SSG();
                ssg.A00 = 2;
                ssg.A01 = jCurrentTimeMillis;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list3.add(ssg);
                C60602ow c60602ow3 = sso.A02;
                IInterface iInterface4 = c60602ow3.A00.A01;
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putInt("playcore_version_code", 11004);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (AbstractC57056Sd3 abstractC57056Sd3 : list3) {
                    Bundle bundleA0G4 = C18N.A0G();
                    SSG ssg2 = (SSG) abstractC57056Sd3;
                    bundleA0G4.putInt("event_type", ssg2.A00);
                    bundleA0G4.putLong(AbstractC93724aA.A00(334), ssg2.A01);
                    arrayListA0t.add(bundleA0G4);
                }
                bundleA0G3.putParcelableArrayList(AbstractC44809L6o.A00(405), AnonymousClass001.A0v(arrayListA0t));
                zzbg zzbgVar = new zzbg(sso.A00, c60602ow3);
                C0DX.A09(-904801938, C0DX.A03(1330804082));
                int iA035 = C0DX.A03(377966662);
                ((zzbm) iInterface4).A00(A00(bundleA0G3, zzbgVar, arrayListA012), 2);
                C0DX.A09(1854901886, iA035);
                return;
            } catch (RemoteException e4) {
                C60602ow.A02.A05(e4, C18M.A00(2134), collection, collection2);
                sso.A00.A04(new RuntimeException(e4));
                return;
            }
        }
        if (!(this instanceof SSN)) {
            if (!(this instanceof SSL)) {
                C60632oz c60632oz3 = ((SSH) this).A00.A00;
                c60632oz3.A06.A03("unlinkToDeath", new Object[0]);
                c60632oz3.A01.asBinder().unlinkToDeath(c60632oz3.A05, 0);
                c60632oz3.A01 = null;
                c60632oz3.A02 = false;
                return;
            }
            SSL ssl = (SSL) this;
            try {
                C60602ow c60602ow4 = ssl.A01;
                IInterface iInterface5 = c60602ow4.A00.A01;
                ArrayList arrayListA013 = C60602ow.A01(ssl.A02);
                Bundle bundleA0G5 = C18N.A0G();
                bundleA0G5.putInt("playcore_version_code", 11004);
                zzbc zzbcVar = new zzbc(ssl.A00, c60602ow4);
                C0DX.A09(-1474874644, C0DX.A03(892919642));
                int iA036 = C0DX.A03(33175400);
                ((zzbm) iInterface5).A00(A00(bundleA0G5, zzbcVar, arrayListA013), 7);
                C0DX.A09(202285664, iA036);
                return;
            } catch (RemoteException e5) {
                C60602ow.A02.A05(e5, C18M.A00(1212), ssl.A02);
                ssl.A00.A04(new RuntimeException(e5));
                return;
            }
        }
        SSN ssn = (SSN) this;
        try {
            C60602ow c60602ow5 = ssn.A02;
            IInterface iInterface6 = c60602ow5.A00.A01;
            int i = ssn.A00;
            Bundle bundleA0G6 = C18N.A0G();
            bundleA0G6.putInt("playcore_version_code", 11004);
            zzaw zzawVar = new zzaw(ssn.A01, c60602ow5);
            C0DX.A09(-1826281722, C0DX.A03(2144096588));
            int iA037 = C0DX.A03(676484940);
            int iA038 = C0DX.A03(1945677728);
            Parcel parcelObtain2 = Parcel.obtain();
            parcelObtain2.writeInterfaceToken("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
            C0DX.A09(-818381903, iA038);
            parcelObtain2.writeString("com.facebook.orca");
            parcelObtain2.writeInt(i);
            parcelObtain2.writeInt(1);
            bundleA0G6.writeToParcel(parcelObtain2, 0);
            parcelObtain2.writeStrongBinder(zzawVar);
            ((zzbm) iInterface6).A00(parcelObtain2, 4);
            C0DX.A09(-1017211677, iA037);
        } catch (RemoteException e6) {
            C60602ow.A02.A05(e6, C18M.A00(1066), AnonymousClass001.A1Z(ssn.A00));
            ssn.A01.A04(new RuntimeException(e6));
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            A01();
        } catch (Exception e) {
            AnonymousClass415 anonymousClass415 = this.A00;
            if (anonymousClass415 != null) {
                anonymousClass415.A04(e);
            }
        }
    }
}
