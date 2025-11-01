package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.zact;
import com.google.android.gms.common.internal.zzk;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.1d6 */
/* loaded from: classes2.dex */
public final class C1d6 implements C4IC, C4H9, InterfaceC881648u {
    public boolean A02;
    public final int A03;
    public final InterfaceC880048b A04;
    public final C33591cI A05;
    public final C35061fG A06;
    public final zact A09;
    public final /* synthetic */ C33631cM A0C;
    public final Queue A0A = new LinkedList();
    public final Set A0B = new HashSet();
    public final Map A08 = new HashMap();
    public final List A07 = new ArrayList();
    public ConnectionResult A01 = null;
    public int A00 = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C1d6(AbstractC63332tk abstractC63332tk, C33631cM c33631cM) {
        this.A0C = c33631cM;
        Handler handler = c33631cM.A06;
        Looper looper = handler.getLooper();
        C34941f0 c34941f0 = C34941f0.A00;
        Set setEmptySet = Collections.emptySet();
        C0SN c0sn = new C0SN(0);
        c0sn.addAll(setEmptySet);
        Context context = abstractC63332tk.A01;
        String name = context.getClass().getName();
        context.getPackageName();
        InterfaceC880048b interfaceC880048bA01 = abstractC63332tk.A04.A00.A01(context, looper, this, this, new C34951f2(c34941f0, name, null, c0sn), abstractC63332tk.A03);
        String str = abstractC63332tk.A07;
        if (str != null && (interfaceC880048bA01 instanceof C4LL)) {
            ((C4LL) interfaceC880048bA01).A0R = str;
        }
        this.A04 = interfaceC880048bA01;
        this.A05 = abstractC63332tk.A06;
        this.A06 = new C35061fG();
        this.A03 = abstractC63332tk.A00;
        if (interfaceC880048bA01.Crm()) {
            this.A09 = abstractC63332tk.A03(c33631cM.A05, handler);
        } else {
            this.A09 = null;
        }
    }

    private final void A00(ConnectionResult connectionResult) {
        Set set = this.A0B;
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            set.clear();
            return;
        }
        it.next();
        if (AbstractC94814cG.A01(connectionResult, ConnectionResult.A04)) {
            C4LL c4ll = (C4LL) this.A04;
            if (!c4ll.isConnected() || c4ll.A0A == null) {
                throw AnonymousClass001.A0T("Failed to connect when checking package");
            }
        }
        throw AnonymousClass001.A0R("zac");
    }

    @NeverInline
    public static final void A01(Status status, C1d6 c1d6) {
        C1ZW.A01(c1d6.A0C.A06);
        c1d6.A02(status, null, false);
    }

    private final void A02(Status status, Exception exc, boolean z) {
        C1ZW.A01(this.A0C.A06);
        if ((status == null) == (exc == null)) {
            throw AnonymousClass001.A0L("Status XOR exception should be null");
        }
        Iterator it = this.A0A.iterator();
        while (it.hasNext()) {
            AbstractC65802yT abstractC65802yT = (AbstractC65802yT) it.next();
            if (!z || abstractC65802yT.A00 == 2) {
                if (status != null) {
                    abstractC65802yT.A00(status);
                } else {
                    abstractC65802yT.A03(exc);
                }
                it.remove();
            }
        }
    }

    public static final void A03(C1d6 c1d6) {
        Queue queue = c1d6.A0A;
        ArrayList arrayList = new ArrayList(queue);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC65802yT abstractC65802yT = (AbstractC65802yT) arrayList.get(i);
            if (!c1d6.A04.isConnected()) {
                return;
            }
            if (c1d6.A09(abstractC65802yT)) {
                queue.remove(abstractC65802yT);
            }
        }
    }

    public static final void A04(C1d6 c1d6) {
        Handler handler = c1d6.A0C.A06;
        C1ZW.A01(handler);
        c1d6.A01 = null;
        c1d6.A00(ConnectionResult.A04);
        if (c1d6.A02) {
            C33591cI c33591cI = c1d6.A05;
            handler.removeMessages(11, c33591cI);
            handler.removeMessages(9, c33591cI);
            c1d6.A02 = false;
        }
        Iterator it = c1d6.A08.values().iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("zaa");
        }
        A03(c1d6);
        A05(c1d6);
    }

    public static final void A05(C1d6 c1d6) {
        C33591cI c33591cI = c1d6.A05;
        C33631cM c33631cM = c1d6.A0C;
        Handler handler = c33631cM.A06;
        handler.removeMessages(12, c33591cI);
        handler.sendMessageDelayed(handler.obtainMessage(12, c33591cI), c33631cM.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C1d6 c1d6, int i) {
        Iterator itA0u;
        String str;
        C33631cM c33631cM = c1d6.A0C;
        Handler handler = c33631cM.A06;
        C1ZW.A01(handler);
        c1d6.A01 = null;
        c1d6.A02 = true;
        String str2 = ((C4LL) c1d6.A04).A0S;
        C35061fG c35061fG = c1d6.A06;
        StringBuilder sbA0o = AnonymousClass001.A0o("The connection to Google Play services was lost");
        if (i != 1) {
            str = i == 3 ? " due to dead object exception." : " due to service disconnection.";
            if (str2 != null) {
                sbA0o.append(" Last reason for disconnect: ");
                sbA0o.append(str2);
            }
            C35061fG.A00(new Status(20, sbA0o.toString()), c35061fG, true);
            C33591cI c33591cI = c1d6.A05;
            handler.sendMessageDelayed(Message.obtain(handler, 9, c33591cI), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            handler.sendMessageDelayed(Message.obtain(handler, 11, c33591cI), 120000L);
            c33631cM.A08.A01.clear();
            itA0u = C18O.A0u(c1d6.A08);
            if (itA0u.hasNext()) {
                return;
            }
            itA0u.next();
            throw AnonymousClass001.A0R("zac");
        }
        sbA0o.append(str);
        if (str2 != null) {
        }
        C35061fG.A00(new Status(20, sbA0o.toString()), c35061fG, true);
        C33591cI c33591cI2 = c1d6.A05;
        handler.sendMessageDelayed(Message.obtain(handler, 9, c33591cI2), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        handler.sendMessageDelayed(Message.obtain(handler, 11, c33591cI2), 120000L);
        c33631cM.A08.A01.clear();
        itA0u = C18O.A0u(c1d6.A08);
        if (itA0u.hasNext()) {
        }
    }

    public static /* bridge */ /* synthetic */ void A07(C1d6 c1d6, C68733Cu c68733Cu) {
        Feature[] featureArrA05;
        if (c1d6.A07.remove(c68733Cu)) {
            Handler handler = c1d6.A0C.A06;
            handler.removeMessages(15, c68733Cu);
            handler.removeMessages(16, c68733Cu);
            Feature feature = c68733Cu.A00;
            Queue<AbstractC65802yT> queue = c1d6.A0A;
            ArrayList arrayListA0u = AnonymousClass001.A0u(queue.size());
            for (AbstractC65802yT abstractC65802yT : queue) {
                if ((abstractC65802yT instanceof C37E) && (featureArrA05 = ((C37E) abstractC65802yT).A05(c1d6)) != null) {
                    int length = featureArrA05.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (!AbstractC94814cG.A01(featureArrA05[i], feature)) {
                            i++;
                        } else if (i >= 0) {
                            arrayListA0u.add(abstractC65802yT);
                        }
                    }
                }
            }
            int size = arrayListA0u.size();
            for (int i2 = 0; i2 < size; i2++) {
                AbstractC65802yT abstractC65802yT2 = (AbstractC65802yT) arrayListA0u.get(i2);
                queue.remove(abstractC65802yT2);
                C74593bR c74593bR = new C74593bR();
                c74593bR.zza = feature;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC65802yT2.A03(c74593bR);
            }
        }
    }

    private final boolean A08(ConnectionResult connectionResult) {
        synchronized (C33631cM.A0I) {
            C33631cM c33631cM = this.A0C;
            if (c33631cM.A01 == null || !c33631cM.A0A.contains(this.A05)) {
                return false;
            }
            c33631cM.A01.A09(connectionResult, this.A03);
            return true;
        }
    }

    private final boolean A09(AbstractC65802yT abstractC65802yT) {
        C37E c37e;
        Feature[] featureArrA05;
        int length;
        if ((abstractC65802yT instanceof C37E) && (featureArrA05 = (c37e = (C37E) abstractC65802yT).A05(this)) != null && (length = featureArrA05.length) != 0) {
            Object obj = this.A04;
            zzk zzkVar = ((C4LL) obj).A0Q;
            Feature[] featureArr = zzkVar == null ? null : zzkVar.A03;
            int i = 0;
            if (featureArr == null) {
                featureArr = new Feature[0];
            }
            C06A c06a = new C06A(featureArr.length);
            for (Feature feature : featureArr) {
                c06a.put(feature.A02, Long.valueOf(feature.A00()));
            }
            do {
                Feature feature2 = featureArrA05[i];
                Number number = (Number) c06a.get(feature2.A02);
                if (number == null || number.longValue() < feature2.A00()) {
                    String strA0Y = AnonymousClass001.A0Y(obj);
                    String str = feature2.A02;
                    long jA00 = feature2.A00();
                    StringBuilder sbA0n = AnonymousClass001.A0n(strA0Y);
                    sbA0n.append(" could not execute call because it requires feature (");
                    sbA0n.append(str);
                    AnonymousClass001.A1G(sbA0n);
                    sbA0n.append(jA00);
                    Log.w("GoogleApiManager", AnonymousClass001.A0e(").", sbA0n));
                    C33631cM c33631cM = this.A0C;
                    if (!c33631cM.A0E || !c37e.A04(this)) {
                        C74593bR c74593bR = new C74593bR();
                        c74593bR.zza = feature2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c37e.A03(c74593bR);
                        return true;
                    }
                    C33591cI c33591cI = this.A05;
                    C68733Cu c68733Cu = new C68733Cu();
                    c68733Cu.A01 = c33591cI;
                    c68733Cu.A00 = feature2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    List list = this.A07;
                    int iIndexOf = list.indexOf(c68733Cu);
                    if (iIndexOf >= 0) {
                        Object obj2 = list.get(iIndexOf);
                        Handler handler = c33631cM.A06;
                        handler.removeMessages(15, obj2);
                        handler.sendMessageDelayed(Message.obtain(handler, 15, obj2), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                        return false;
                    }
                    list.add(c68733Cu);
                    Handler handler2 = c33631cM.A06;
                    handler2.sendMessageDelayed(Message.obtain(handler2, 15, c68733Cu), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    handler2.sendMessageDelayed(Message.obtain(handler2, 16, c68733Cu), 120000L);
                    ConnectionResult connectionResult = new ConnectionResult(2, null);
                    if (A08(connectionResult)) {
                        return false;
                    }
                    c33631cM.A08(connectionResult, this.A03);
                    return false;
                }
                i++;
            } while (i < length);
        }
        C35061fG c35061fG = this.A06;
        InterfaceC880048b interfaceC880048b = this.A04;
        abstractC65802yT.A01(c35061fG, interfaceC880048b.Crm());
        try {
            abstractC65802yT.A02(this);
            return true;
        } catch (DeadObjectException unused) {
            Bxf(1);
            interfaceC880048b.AOc("DeadObjectException thrown while running ApiCallRunner.");
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.48b, X.OfM] */
    public final void A0A() {
        int i;
        C33631cM c33631cM = this.A0C;
        C1ZW.A01(c33631cM.A06);
        InterfaceC880048b interfaceC880048b = this.A04;
        if (interfaceC880048b.isConnected() || interfaceC880048b.BW3()) {
            return;
        }
        try {
            int iA00 = c33631cM.A08.A00(c33631cM.A05, interfaceC880048b);
            if (iA00 != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iA00, null);
                Log.w("GoogleApiManager", AbstractC10760Rg.A0x("The service for ", AnonymousClass001.A0Y(interfaceC880048b), " is not available: ", connectionResult.toString()));
                A0D(connectionResult, null);
                return;
            }
            C35071fH c35071fH = new C35071fH(interfaceC880048b, this.A05, c33631cM);
            if (interfaceC880048b.Crm()) {
                final zact zactVar = this.A09;
                C1ZW.A02(zactVar);
                int iA03 = C0DX.A03(-32086994);
                InterfaceC50850OfM interfaceC50850OfM = zactVar.A05;
                if (interfaceC50850OfM != null) {
                    interfaceC50850OfM.disconnect();
                }
                C34951f2 c34951f2 = zactVar.A04;
                c34951f2.A00 = Integer.valueOf(System.identityHashCode(zactVar));
                L7I l7i = zactVar.A02;
                Context context = zactVar.A00;
                Handler handler = zactVar.A01;
                zactVar.A05 = l7i.A01(context, handler.getLooper(), zactVar, zactVar, c34951f2, c34951f2.A01);
                zactVar.A03 = c35071fH;
                Set set = zactVar.A06;
                if (set == null || set.isEmpty()) {
                    handler.post(new Runnable() { // from class: X.3XL
                        public static final String __redex_internal_original_name = "zacq";

                        @Override // java.lang.Runnable
                        public final void run() {
                            zactVar.A03.DMy(new ConnectionResult(4));
                        }
                    });
                    i = 741814066;
                } else {
                    C4LL c4ll = (C4LL) zactVar.A05;
                    c4ll.A08 = new C72473Un(c4ll);
                    C4LL.A00(null, c4ll, 2);
                    i = -1918310273;
                }
                C0DX.A09(i, iA03);
            }
            C4LL c4ll2 = (C4LL) interfaceC880048b;
            c4ll2.A08 = c35071fH;
            C4LL.A00(null, c4ll2, 2);
        } catch (IllegalStateException | SecurityException e) {
            A0D(new ConnectionResult(10), e);
        }
    }

    public final void A0B() {
        C1ZW.A01(this.A0C.A06);
        Status status = C33631cM.A0G;
        A01(status, this);
        C35061fG.A00(status, this.A06, false);
        for (C46970MYp c46970MYp : (C46970MYp[]) this.A08.keySet().toArray(new C46970MYp[0])) {
            AnonymousClass415 anonymousClass415 = new AnonymousClass415();
            C37D c37d = new C37D(4);
            c37d.A01 = anonymousClass415;
            c37d.A00 = c46970MYp;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A0E(c37d);
        }
        A00(new ConnectionResult(4));
        if (this.A04.isConnected()) {
            final C3H1 c3h1 = new C3H1(this);
            c3h1.A00.A0C.A06.post(new Runnable() { // from class: X.3XK
                public static final String __redex_internal_original_name = "zabo";

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC880048b interfaceC880048b = c3h1.A00.A04;
                    interfaceC880048b.AOc(String.valueOf(AnonymousClass001.A0Y(interfaceC880048b)).concat(" disconnecting because it was signed out."));
                }
            });
        }
    }

    public final void A0C(ConnectionResult connectionResult) {
        C1ZW.A01(this.A0C.A06);
        InterfaceC880048b interfaceC880048b = this.A04;
        interfaceC880048b.AOc(AbstractC10760Rg.A0x("onSignInFailed for ", AnonymousClass001.A0Y(interfaceC880048b), " with ", String.valueOf(connectionResult)));
        A0D(connectionResult, null);
    }

    public final void A0D(ConnectionResult connectionResult, Exception exc) {
        Status statusA00;
        int i;
        C33631cM c33631cM = this.A0C;
        Handler handler = c33631cM.A06;
        C1ZW.A01(handler);
        zact zactVar = this.A09;
        if (zactVar != null) {
            int iA03 = C0DX.A03(1292349397);
            InterfaceC50850OfM interfaceC50850OfM = zactVar.A05;
            if (interfaceC50850OfM != null) {
                interfaceC50850OfM.disconnect();
                i = -762160796;
            } else {
                i = 1129041158;
            }
            C0DX.A09(i, iA03);
        }
        C1ZW.A01(handler);
        this.A01 = null;
        c33631cM.A08.A01.clear();
        A00(connectionResult);
        if ((this.A04 instanceof C44977LFo) && connectionResult.A01 != 24) {
            c33631cM.A03 = true;
            handler.sendMessageDelayed(handler.obtainMessage(19), 300000L);
        }
        int i2 = connectionResult.A01;
        if (i2 == 4) {
            statusA00 = C33631cM.A0H;
        } else {
            Queue queue = this.A0A;
            if (queue.isEmpty()) {
                this.A01 = connectionResult;
                return;
            }
            if (exc != null) {
                C1ZW.A01(handler);
                A02(null, exc, false);
                return;
            }
            boolean z = c33631cM.A0E;
            C33591cI c33591cI = this.A05;
            if (z) {
                A02(C33631cM.A00(connectionResult, c33591cI), null, true);
                if (queue.isEmpty() || A08(connectionResult) || c33631cM.A08(connectionResult, this.A03)) {
                    return;
                }
                if (i2 == 18) {
                    this.A02 = true;
                }
                if (this.A02) {
                    handler.sendMessageDelayed(Message.obtain(handler, 9, c33591cI), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    return;
                }
            }
            statusA00 = C33631cM.A00(connectionResult, c33591cI);
        }
        A01(statusA00, this);
    }

    public final void A0E(AbstractC65802yT abstractC65802yT) {
        C1ZW.A01(this.A0C.A06);
        if (this.A04.isConnected()) {
            if (A09(abstractC65802yT)) {
                A05(this);
                return;
            } else {
                this.A0A.add(abstractC65802yT);
                return;
            }
        }
        this.A0A.add(abstractC65802yT);
        ConnectionResult connectionResult = this.A01;
        if (connectionResult == null || !connectionResult.A01()) {
            A0A();
        } else {
            A0D(connectionResult, null);
        }
    }

    @Override // p000X.C44r
    public final void BxP(Bundle bundle) {
        C33631cM c33631cM = this.A0C;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = c33631cM.A06;
        if (looperMyLooper == handler.getLooper()) {
            A04(this);
        } else {
            handler.post(new Runnable() { // from class: X.3XJ
                public static final String __redex_internal_original_name = "zabm";

                @Override // java.lang.Runnable
                public final void run() {
                    C1d6.A04(this.A00);
                }
            });
        }
    }

    @Override // p000X.C4F5
    public final void Bxa(ConnectionResult connectionResult) {
        A0D(connectionResult, null);
    }

    @Override // p000X.C44r
    public final void Bxf(final int i) {
        C33631cM c33631cM = this.A0C;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = c33631cM.A06;
        if (looperMyLooper == handler.getLooper()) {
            A06(this, i);
        } else {
            handler.post(new Runnable() { // from class: X.3Yg
                public static final String __redex_internal_original_name = "zabn";

                @Override // java.lang.Runnable
                public final void run() {
                    C1d6.A06(this.A01, i);
                }
            });
        }
    }

    @Override // p000X.C4IC
    public final void DMp(ConnectionResult connectionResult, C33511cA c33511cA, boolean z) {
        throw null;
    }
}
