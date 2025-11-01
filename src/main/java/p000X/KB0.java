package p000X;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KB0 implements C4M3 {
    public final C41571Jjn A00 = (C41571Jjn) AbstractC272018e.A05(115470);

    @Override // p000X.C4M3
    public void Bhg(Collection collection) {
        C24750yX.A0G(collection, 0);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C51802Rf c51802Rf = (C51802Rf) it.next();
            InterfaceC88884Cl interfaceC88884Cl = c51802Rf.A05;
            if (interfaceC88884Cl != null) {
                C41571Jjn c41571Jjn = this.A00;
                C42527KAz c42527KAz = (C42527KAz) interfaceC88884Cl;
                int i = c51802Rf.A01;
                C24750yX.A0G(c42527KAz, 0);
                AbstractC62122ri abstractC62122riA00 = C41571Jjn.A00(c41571Jjn, "messenger_built_in_composer_shortcut_impression");
                if (abstractC62122riA00 != null) {
                    abstractC62122riA00.A09("shortcut_id", c42527KAz.A00.A06);
                    abstractC62122riA00.A09("thread_id", null);
                    abstractC62122riA00.A07("position", i);
                    abstractC62122riA00.A03();
                }
            }
        }
    }
}
