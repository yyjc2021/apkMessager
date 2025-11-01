package p000X;

import android.net.NetworkInfo;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* renamed from: X.2mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59392mT implements InterfaceC22265Ail {
    public volatile boolean A03;
    public final C273418w A00 = C273518x.A00(65824);
    public volatile String A02 = XplatRemoteAsset.UNKNOWN;
    public final CopyOnWriteArraySet A01 = new CopyOnWriteArraySet();

    public C59392mT() {
        ((Executor) C272118f.A01(16445)).execute(new Runnable() { // from class: X.2mU
            public static final String __redex_internal_original_name = "ConnectionTypeMonitorImpl$1";

            @Override // java.lang.Runnable
            public final void run() {
                C59392mT c59392mT = this.A00;
                C56982gs c56982gsA00 = ((C56912gl) C272118f.A01(67307)).A00();
                C59432md c59432md = new C59432md(c59392mT);
                c56982gsA00.A0J.add(c59432md);
                boolean z = c56982gsA00.A0R;
                C59392mT c59392mT2 = c59432md.A00;
                synchronized (c59392mT2) {
                    c59392mT2.A03 = z;
                    C59392mT.A00(c59392mT2);
                }
            }
        });
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.2mT) */
    public static final synchronized void A00(C59392mT c59392mT) {
        String typeName;
        String typeName2;
        synchronized (c59392mT) {
            NetworkInfo networkInfoA0B = ((FbNetworkManager) c59392mT.A00.A00.get()).A0B(null, false);
            if (networkInfoA0B == null || (typeName2 = networkInfoA0B.getTypeName()) == null || typeName2.length() == 0) {
                typeName = XplatRemoteAsset.UNKNOWN;
            } else {
                String subtypeName = networkInfoA0B.getSubtypeName();
                if (subtypeName == null || subtypeName.length() == 0) {
                    typeName = networkInfoA0B.getTypeName();
                    if (typeName == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                } else {
                    String typeName3 = networkInfoA0B.getTypeName();
                    String subtypeName2 = networkInfoA0B.getSubtypeName();
                    C24750yX.A0C(subtypeName2);
                    String strReplace = subtypeName2.replace('.', '_');
                    C24750yX.A0C(strReplace);
                    String strReplace2 = strReplace.replace(' ', '_');
                    C24750yX.A0C(strReplace2);
                    typeName = AbstractC10760Rg.A0b(typeName3, strReplace2, '.');
                }
            }
            if (C24750yX.areEqual(typeName, "MOBILE.LTE") && c59392mT.A03) {
                typeName = "MOBILE.NRNSA";
            }
            if (!C24750yX.areEqual(c59392mT.A02, typeName)) {
                c59392mT.A02 = typeName;
                Iterator it = c59392mT.A01.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    ((InterfaceC75583dI) it.next()).Bxg(c59392mT.A02);
                }
            }
        }
    }
}
