package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.common.util.TriState;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class K5W implements InterfaceC44507Kxp {
    public final /* synthetic */ C41998JtT A00;

    public K5W(C41998JtT c41998JtT) {
        this.A00 = c41998JtT;
    }

    @Override // p000X.InterfaceC44507Kxp
    public void BeW() {
        C39051IfN c39051IfN;
        C41998JtT c41998JtT = this.A00;
        MutableLiveData mutableLiveData = c41998JtT.A07;
        Object value = mutableLiveData.getValue();
        if (!(value instanceof C39051IfN) || (c39051IfN = (C39051IfN) value) == null) {
            AbstractC22357AkI.A0G(c41998JtT.A0D).A00(mutableLiveData, C39053IfP.A00);
        } else {
            C41998JtT.A03(c41998JtT, c39051IfN.A01, true);
        }
    }

    @Override // p000X.InterfaceC44507Kxp
    public void C1Z() {
        C39051IfN c39051IfN;
        C41998JtT c41998JtT = this.A00;
        JQY jqy = (JQY) c41998JtT.A0J.getValue();
        if (jqy != null) {
            C273418w.A0C(((JPY) C273418w.A0D(jqy.A00)).A01).markerEnd(27656197, (short) 3);
        }
        MutableLiveData mutableLiveData = c41998JtT.A07;
        Object value = mutableLiveData.getValue();
        if (!(value instanceof C39051IfN) || (c39051IfN = (C39051IfN) value) == null) {
            AbstractC22357AkI.A0G(c41998JtT.A0D).A00(mutableLiveData, C39052IfO.A00);
        } else {
            C41998JtT.A03(c41998JtT, c39051IfN.A01, false);
        }
    }

    @Override // p000X.InterfaceC44507Kxp
    public void CWi(TriState triState, List list) {
        C22G c22gA0G;
        MutableLiveData mutableLiveData;
        Object obj;
        boolean zA0U = C24750yX.A0U(triState, list);
        TriState triState2 = TriState.NO;
        C41998JtT c41998JtT = this.A00;
        if (triState == triState2) {
            c22gA0G = AbstractC22357AkI.A0G(c41998JtT.A0D);
            mutableLiveData = c41998JtT.A07;
            obj = C39054IfQ.A00;
        } else {
            JQY jqy = (JQY) c41998JtT.A0J.getValue();
            if (jqy != null) {
                C24750yX.A0G(c41998JtT.A09, zA0U ? 1 : 0);
                if (!list.isEmpty()) {
                    List listA0p = AbstractC12100Xa.A0p(list, (int) (((MobileConfigUnsafeContext) C1CO.A03()).AxU(C1DO.A0A, 72620574056841226L) * 2));
                    if ((listA0p instanceof Collection) && listA0p.isEmpty()) {
                        C0M4 c0m4 = jqy.A00.A00;
                        c0m4.get();
                        JPY jpy = (JPY) c0m4.get();
                        C273418w.A0C(jpy.A01).markerAnnotate(27656197, "num_fetched_when_tray_visible", list.size());
                        C273418w.A0C(((JPY) c0m4.get()).A01).markerPoint(27656197, "stickers_fetched");
                        C273418w.A0G(jqy.A01);
                    } else {
                        Iterator it = listA0p.iterator();
                        while (it.hasNext()) {
                            if (((C22641Ap3) it.next()).A03 == null) {
                                C273418w.A0G(jqy.A00);
                                break;
                            }
                        }
                        C0M4 c0m42 = jqy.A00.A00;
                        c0m42.get();
                        JPY jpy2 = (JPY) c0m42.get();
                        C273418w.A0C(jpy2.A01).markerAnnotate(27656197, "num_fetched_when_tray_visible", list.size());
                        C273418w.A0C(((JPY) c0m42.get()).A01).markerPoint(27656197, "stickers_fetched");
                        C273418w.A0G(jqy.A01);
                    }
                }
            }
            if (!list.isEmpty()) {
                C41998JtT.A03(c41998JtT, list, zA0U);
                return;
            } else {
                c22gA0G = AbstractC22357AkI.A0G(c41998JtT.A0D);
                mutableLiveData = c41998JtT.A07;
                obj = C39053IfP.A00;
            }
        }
        c22gA0G.A00(mutableLiveData, obj);
    }
}
