package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.omnistore.Omnistore;
import com.facebook.omnistore.OmnistoreCollections;
import com.facebook.omnistore.OmnistoreMqtt;
import com.facebook.omnistore.module.OmnistoreComponent;
import com.facebook.omnistore.module.OmnistoreStoredProcedureComponent;
import com.facebook.omnistore.util.DeviceIdUtil;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2jz */
/* loaded from: classes2.dex */
public final class C58632jz {
    public Omnistore A00;
    public OmnistoreCollections A01;
    public OmnistoreMqtt A02;
    public boolean A03;
    public boolean A04;
    public final C0NH A05;
    public final C02S A06;
    public final C58702k9 A07;
    public final C58662k3 A08;
    public final C58712kA A09;

    public C58632jz() {
        C02S c02s = (C02S) C272118f.A01(131140);
        C58642k0 c58642k0 = (C58642k0) C272118f.A01(16842);
        C58662k3 c58662k3 = (C58662k3) C272118f.A01(16845);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        C58702k9 c58702k9 = (C58702k9) AbstractC272018e.A05(16849);
        C58712kA c58712kA = (C58712kA) C272118f.A01(16850);
        this.A00 = null;
        this.A01 = null;
        this.A03 = false;
        this.A04 = true;
        this.A06 = c02s;
        OmnistoreMqtt omnistoreMqtt = OmnistoreMqtt.$redex_init_class;
        this.A02 = new OmnistoreMqtt(c58642k0, new C58722kM());
        this.A08 = c58662k3;
        this.A05 = c0nh;
        this.A07 = c58702k9;
        this.A09 = c58712kA;
    }

    public static C59692nN A00(C58632jz c58632jz) {
        Collection collectionValues;
        C58712kA c58712kA = c58632jz.A09;
        synchronized (c58712kA) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            Iterator it = c58712kA.A02.iterator();
            while (it.hasNext()) {
                C58712kA.A00((OmnistoreComponent) it.next(), c58712kA);
            }
            Iterator it2 = C1C7.A07(((C19p) C272118f.A01(66011)).A02(), 139).iterator();
            while (it2.hasNext()) {
                C58712kA.A00((OmnistoreComponent) it2.next(), c58712kA);
            }
            collectionValues = c58712kA.A00.values();
        }
        synchronized (c58712kA) {
            Set<OmnistoreStoredProcedureComponent> set = c58712kA.A03;
            for (OmnistoreStoredProcedureComponent omnistoreStoredProcedureComponent : set) {
                synchronized (c58712kA) {
                    if (!set.contains(omnistoreStoredProcedureComponent)) {
                        throw AnonymousClass001.A0T("Tried to init an unregistered stored procedure component");
                    }
                    HashMap map = c58712kA.A01;
                    if (((InterfaceC59602n9) map.get(omnistoreStoredProcedureComponent)) == null) {
                        map.put(omnistoreStoredProcedureComponent, new C59672nH(omnistoreStoredProcedureComponent));
                    }
                }
            }
            return new C59692nN(new Iterable[]{collectionValues, c58712kA.A01.values()});
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2jz) */
    public static synchronized Omnistore A01(C58632jz c58632jz) {
        Omnistore omnistore;
        synchronized (c58632jz) {
            omnistore = c58632jz.A00;
            if (omnistore == null) {
                if (!DeviceIdUtil.isSupportedApp("256002347743983")) {
                    throw new C79533mm(AbstractC10760Rg.A0Z("Trying to use omnistore from unexpected app:", "256002347743983"));
                }
                if (!c58632jz.A04) {
                    throw new C79533mm("Trying to open omnistore between logout and login");
                }
                C58782kV c58782kVA00 = c58632jz.A08.A00(c58632jz.A02.getProtocolProvider());
                Omnistore omnistore2 = c58782kVA00.A00;
                c58632jz.A00 = omnistore2;
                c58632jz.A01 = c58782kVA00.A01;
                C58702k9 c58702k9 = c58632jz.A07;
                omnistore2.addDeltaReceivedCallback(c58702k9);
                omnistore2.setCollectionIndexerFunction(c58702k9);
                omnistore2.addDeltaClusterCallback(c58702k9);
                omnistore2.addSnapshotStateChangedCallback(c58702k9);
                omnistore = c58632jz.A00;
            }
        }
        return omnistore;
    }
}
