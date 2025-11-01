package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ja4 */
/* loaded from: classes8.dex */
public final class C40974Ja4 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, C2KS c2ks, C6HV c6hv) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1755));
        if (c62112rgA0A.isSampled()) {
            C37729Hvg c37729Hvg = new C37729Hvg();
            c37729Hvg.A01(c2ks, "type");
            if (enumC81693qi != null) {
                C37728Hvf c37728Hvf = new C37728Hvf();
                c37728Hvf.A01(enumC81693qi, "type");
                c37729Hvg.A02(c37728Hvf, "button");
            }
            C37727Hve c37727Hve = new C37727Hve();
            AbstractC22358AkJ.A15(c2kn, c2ko, c37727Hve);
            c37727Hve.A01(C6HW.A00(c6hv), "entry_point");
            c62112rgA0A.A0C();
            c62112rgA0A.A7h(c37727Hve, "surface");
            c62112rgA0A.A7h(c37729Hvg, "target");
            c62112rgA0A.Beo();
        }
    }

    public final void A01(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, C2KS c2ks, C6HV c6hv, MessengerStoryCreationLoggerData messengerStoryCreationLoggerData) {
        C18O.A1L(c2ko, 1, c2ks);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1753));
        if (c62112rgA0A.isSampled()) {
            AbstractC09640Lv c37723Hva = new C37723Hva();
            c37723Hva.A01(c2ks, "type");
            if (enumC81693qi != null) {
                C37722HvZ c37722HvZ = new C37722HvZ();
                c37722HvZ.A01(enumC81693qi, "type");
                c37723Hva.A02(c37722HvZ, "button");
            }
            if (messengerStoryCreationLoggerData != null) {
                Long l = messengerStoryCreationLoggerData.A00;
                if (l != null) {
                    C37721HvY c37721HvY = new C37721HvY();
                    c37721HvY.A06("id", l);
                    c37723Hva.A02(c37721HvY, "audio");
                }
                List list = messengerStoryCreationLoggerData.A03;
                if (list != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        long jA07 = ECI.A07(it);
                        C37724Hvb c37724Hvb = new C37724Hvb();
                        c37724Hvb.A01(EnumC40069Izj.STICKER, "type");
                        c37724Hvb.A06("id", Long.valueOf(jA07));
                        arrayListA0t.add(c37724Hvb);
                    }
                    c37723Hva.A08("static_stickers", arrayListA0t);
                }
            }
            C37720HvX c37720HvX = new C37720HvX();
            AbstractC22358AkJ.A15(c2kn, c2ko, c37720HvX);
            c37720HvX.A01(C6HW.A00(c6hv), "entry_point");
            AbstractC09640Lv c37716HvT = new C37716HvT();
            if (messengerStoryCreationLoggerData != null) {
                Long l2 = messengerStoryCreationLoggerData.A01;
                if (l2 != null) {
                    C37719HvW c37719HvW = new C37719HvW();
                    c37719HvW.A06(AnonymousClass000.A00(StringTreeSet.OFFSET_BASE_ENCODING), l2);
                    c37716HvT.A02(c37719HvW, "video");
                }
                List<EnumC40069Izj> list2 = messengerStoryCreationLoggerData.A02;
                if (list2 != null || messengerStoryCreationLoggerData.A03 != null) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    if (list2 == null) {
                        list2 = C17700kr.A00;
                    }
                    for (EnumC40069Izj enumC40069Izj : list2) {
                        C37717HvU c37717HvU = new C37717HvU();
                        c37717HvU.A01(enumC40069Izj, "attribute_type");
                        arrayListA0t2.add(c37717HvU);
                    }
                    List list3 = messengerStoryCreationLoggerData.A03;
                    if (list3 != null && AbstractC165607oQ.A1b(list3)) {
                        C37717HvU c37717HvU2 = new C37717HvU();
                        c37717HvU2.A01(EnumC40069Izj.STICKER, "attribute_type");
                        arrayListA0t2.add(c37717HvU2);
                    }
                    C37718HvV c37718HvV = new C37718HvV();
                    c37718HvV.A08("creation_attributes", arrayListA0t2);
                    c37716HvT.A02(c37718HvV, C18M.A00(584));
                }
            }
            c62112rgA0A.A0C();
            c62112rgA0A.A7h(c37720HvX, "surface");
            c62112rgA0A.A7h(c37723Hva, "target");
            c62112rgA0A.A7h(c37716HvT, C18M.A00(154));
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC81693qi enumC81693qi, C6HV c6hv) {
        A01(enumC81693qi, C2KN.A0T, C2KO.A19, C2KS.A06, c6hv, null);
    }

    public final void A03(C2KN c2kn, C2KO c2ko, C2KS c2ks, C6HV c6hv) {
        C18P.A1J(c2ko, c2ks);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1754));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0B();
            C37725Hvc c37725Hvc = new C37725Hvc();
            AbstractC22358AkJ.A15(c2kn, c2ko, c37725Hvc);
            c37725Hvc.A01(C6HW.A00(c6hv), "entry_point");
            c62112rgA0A.A7h(c37725Hvc, "surface");
            C37726Hvd c37726Hvd = new C37726Hvd();
            c37726Hvd.A01(c2ks, "type");
            c62112rgA0A.A7h(c37726Hvd, "target");
            c62112rgA0A.Beo();
        }
    }
}
