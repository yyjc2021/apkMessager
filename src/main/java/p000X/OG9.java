package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.integrity.BinderC0393s;
import com.google.android.play.integrity.internal.C0395f;
import com.google.android.play.integrity.internal.InterfaceC0396h;
import java.util.ArrayList;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class OG9 implements Runnable {
    public static final String __redex_internal_original_name = "l";
    public AnonymousClass415 A00 = null;

    public OG9() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00(Exception exc) {
        AnonymousClass415 anonymousClass415 = this.A00;
        if (anonymousClass415 != null) {
            anonymousClass415.A04(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        List list;
        IInterface iInterface;
        try {
            if (this instanceof MDp) {
                NFU nfu = ((MDp) this).A00.A00;
                nfu.A06.A00("unlinkToDeath", new Object[0]);
                nfu.A04.asBinder().unlinkToDeath(nfu.A03, 0);
                nfu.A04 = null;
                nfu.A0C = false;
                return;
            }
            if (this instanceof MDr) {
                MDr mDr = (MDr) this;
                NFU nfu2 = mDr.A01.A00;
                IBinder iBinder = mDr.A00;
                if (iBinder == null) {
                    iInterface = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IIntegrityService");
                    boolean z = iInterfaceQueryLocalInterface instanceof InterfaceC0396h;
                    iInterface = iInterfaceQueryLocalInterface;
                    if (!z) {
                        C0395f c0395f = new C0395f();
                        int iA03 = C0DX.A03(-2133127086);
                        c0395f.A00 = iBinder;
                        C0DX.A09(194071447, iA03);
                        C0DX.A09(1440714087, C0DX.A03(-18162811));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        iInterface = c0395f;
                    }
                }
                nfu2.A04 = iInterface;
                C46918MWg c46918MWg = nfu2.A06;
                c46918MWg.A00("linkToDeath", new Object[0]);
                try {
                    nfu2.A04.asBinder().linkToDeath(nfu2.A03, 0);
                } catch (RemoteException e) {
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", AbstractC10760Rg.A0k(c46918MWg.A00, " : ", "linkToDeath failed"), e);
                    }
                }
                nfu2.A0C = false;
                list = nfu2.A09;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC44810L6p.A0g(it).run();
                }
            } else {
                if (this instanceof MDo) {
                    NFU nfu3 = ((MDo) this).A00;
                    if (nfu3.A04 != null) {
                        nfu3.A06.A00("Unbind from service.", new Object[0]);
                        nfu3.A00.unbindService(nfu3.A02);
                        nfu3.A0C = false;
                        nfu3.A04 = null;
                        nfu3.A02 = null;
                    }
                    NFU.A00(nfu3);
                    return;
                }
                if (!(this instanceof MDq)) {
                    C46524MDs c46524MDs = (C46524MDs) this;
                    try {
                        MTC mtc = c46524MDs.A02;
                        IInterface iInterface2 = mtc.A01.A04;
                        byte[] bArr = c46524MDs.A03;
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString("package.name", mtc.A02);
                        bundleA0G.putByteArray("nonce", bArr);
                        bundleA0G.putInt("playcore.integrity.version.major", 1);
                        bundleA0G.putInt("playcore.integrity.version.minor", 1);
                        bundleA0G.putInt("playcore.integrity.version.patch", 0);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        MDn mDn = new MDn();
                        mDn.A00 = jCurrentTimeMillis;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(mDn);
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        Iterator it2 = arrayListA0t.iterator();
                        while (it2.hasNext()) {
                            MN9 mn9 = (MN9) it2.next();
                            Bundle bundleA0G2 = C18N.A0G();
                            bundleA0G2.putInt("event_type", 3);
                            bundleA0G2.putLong(AbstractC93724aA.A00(334), ((MDn) mn9).A00);
                            arrayListA0t2.add(bundleA0G2);
                        }
                        bundleA0G.putParcelableArrayList("event_timestamps", AnonymousClass001.A0v(arrayListA0t2));
                        BinderC0393s binderC0393s = new BinderC0393s(c46524MDs.A00, mtc);
                        C0395f c0395f2 = (C0395f) iInterface2;
                        int iA032 = C0DX.A03(-1142241991);
                        int iA033 = C0DX.A03(495236924);
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.writeInterfaceToken("com.google.android.play.core.integrity.protocol.IIntegrityService");
                        C0DX.A09(-1299367711, iA033);
                        parcelObtain.writeInt(1);
                        bundleA0G.writeToParcel(parcelObtain, 0);
                        parcelObtain.writeStrongBinder(binderC0393s);
                        int iA034 = C0DX.A03(581613889);
                        try {
                            c0395f2.A00.transact(2, parcelObtain, null, 1);
                            parcelObtain.recycle();
                            C0DX.A09(-2122573271, iA034);
                            C0DX.A09(-1909476450, iA032);
                            return;
                        } catch (Throwable th) {
                            parcelObtain.recycle();
                            C0DX.A09(-1965590401, iA034);
                            throw th;
                        }
                    } catch (RemoteException e2) {
                        C46918MWg c46918MWg2 = c46524MDs.A02.A00;
                        Object[] objArr = {c46524MDs.A01};
                        String strA0h = "requestIntegrityToken(%s)";
                        if (Log.isLoggable("PlayCore", 6)) {
                            String str = c46918MWg2.A00;
                            try {
                                strA0h = String.format(Locale.US, "requestIntegrityToken(%s)", objArr);
                            } catch (IllegalFormatException e3) {
                                strA0h = AbstractC44813L6s.A0h(strA0h, e3, objArr);
                            }
                            Log.e("PlayCore", AbstractC10760Rg.A0k(str, " : ", strA0h), e2);
                        }
                        c46524MDs.A00.A04(new M82(-100, e2));
                        return;
                    }
                }
                MDq mDq = (MDq) this;
                NFU nfu4 = mDq.A01;
                OG9 og9 = mDq.A00;
                if (nfu4.A04 != null || nfu4.A0C) {
                    if (!nfu4.A0C) {
                        og9.run();
                        return;
                    } else {
                        nfu4.A06.A00("Waiting to bind to the service.", new Object[0]);
                        nfu4.A09.add(og9);
                        return;
                    }
                }
                C46918MWg c46918MWg3 = nfu4.A06;
                c46918MWg3.A00("Initiate binding to the service.", new Object[0]);
                list = nfu4.A09;
                list.add(og9);
                NR4 nr4 = new NR4(nfu4);
                nfu4.A02 = nr4;
                nfu4.A0C = true;
                if (nfu4.A00.bindService(nfu4.A01, nr4, 1)) {
                    return;
                }
                c46918MWg3.A00("Failed to bind to the service.", new Object[0]);
                nfu4.A0C = false;
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    ((OG9) it3.next()).A00(new OKK());
                }
            }
            list.clear();
        } catch (Exception e4) {
            A00(e4);
        }
    }
}
