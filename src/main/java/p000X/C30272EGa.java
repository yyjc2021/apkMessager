package p000X;

import com.facebook.messaging.rtc.analytics.model.RtcListItemTrackableItem;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.EGa */
/* loaded from: classes7.dex */
public final class C30272EGa implements C4M3 {

    /* renamed from: $t */
    public final int f1660$t;
    public final Object A00;

    public C30272EGa(Object obj, int i) {
        this.f1660$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4M3
    public void Bhg(Collection collection) throws NumberFormatException {
        switch (this.f1660$t) {
            case 0:
                collection.size();
                ArrayList arrayList = ((GLJ) this.A00).A0B;
                arrayList.clear();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
                break;
            case 1:
                C24750yX.A0G(collection, 0);
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    C51802Rf c51802Rf = (C51802Rf) it2.next();
                    RtcListItemTrackableItem rtcListItemTrackableItem = (RtcListItemTrackableItem) c51802Rf.A05;
                    if (rtcListItemTrackableItem != null) {
                        G3N g3n = (G3N) this.A00;
                        if (G3N.A00(g3n, rtcListItemTrackableItem) != null) {
                            GIW giw = (GIW) C273418w.A0D(g3n.A02);
                            if (c51802Rf.A05 != null) {
                                AbstractC62122ri abstractC62122riA0G = ECF.A0G(EQ0.A00(ECH.A08(giw.A01)), C18M.A00(1808));
                                if (abstractC62122riA0G.A0C()) {
                                    AbstractC33254FmU.A00(abstractC62122riA0G, (RtcListItemTrackableItem) c51802Rf.A05);
                                    abstractC62122riA0G.A09("surface", "video_tab");
                                    abstractC62122riA0G.A08("session_id", GIW.A00(giw));
                                    abstractC62122riA0G.A08(PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP, c51802Rf.A02);
                                    abstractC62122riA0G.A03();
                                }
                            }
                        }
                    }
                }
                break;
            case 2:
                C24750yX.A0G(collection, 0);
                Iterator it3 = collection.iterator();
                while (it3.hasNext()) {
                    C51802Rf c51802Rf2 = (C51802Rf) it3.next();
                    InterfaceC88884Cl interfaceC88884Cl = c51802Rf2.A05;
                    if (interfaceC88884Cl != null) {
                        TET tet = ((C30231EEc) this.A00).A00;
                        tet.A00.A0D(((C5EG) interfaceC88884Cl).Auf(), tet);
                        InterfaceC88884Cl interfaceC88884Cl2 = c51802Rf2.A05;
                        C24750yX.A0F(interfaceC88884Cl2);
                        ((C5EG) interfaceC88884Cl2).Auf();
                    }
                }
                break;
            default:
                ELO elo = (ELO) this.A00;
                collection.size();
                Iterator it4 = collection.iterator();
                while (it4.hasNext()) {
                    C51802Rf c51802Rf3 = (C51802Rf) it4.next();
                    InterfaceC88884Cl interfaceC88884Cl3 = c51802Rf3.A05;
                    if (interfaceC88884Cl3 != null) {
                        try {
                            TET tet2 = elo.A01;
                            if (tet2.A00.A02(Long.parseLong(((EFT) interfaceC88884Cl3).A0C)) < 0) {
                                elo.A02.add(c51802Rf3);
                                tet2.A00.A0D(Long.parseLong(((EFT) c51802Rf3.A05).A0C), tet2);
                            }
                        } catch (NumberFormatException e) {
                            C18960nH.A0N("TrackableNullStateImpressionItemAccumulator", "Failed to parse id %s", ((EFT) c51802Rf3.A05).A0C, e);
                        }
                    }
                }
                break;
        }
    }
}
