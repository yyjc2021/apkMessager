package p000X;

import android.app.Activity;
import java.util.HashMap;

/* renamed from: X.MZm */
/* loaded from: classes9.dex */
public abstract class AbstractC46991MZm {
    public NKa A00() {
        return (NKa) C273418w.A0D(((C50394OQe) this).A01);
    }

    public InterfaceC44480KxM A01() {
        Activity activityA06 = ((AbstractC50395OQf) this).A06();
        return AbstractC44889LAi.A00(activityA06, AbstractC93754aD.A0M(activityA06));
    }

    public void A02() {
        C50394OQe c50394OQe = (C50394OQe) this;
        ((C40897JXa) C273418w.A0D(c50394OQe.A00)).A01(c50394OQe.A07());
    }

    public void A03() {
        String strAbq;
        String strAbp;
        NKa nKaA00 = A00();
        AbstractC50395OQf abstractC50395OQf = (AbstractC50395OQf) this;
        try {
            strAbq = abstractC50395OQf.A08().Abq();
        } catch (Exception unused) {
            strAbq = "";
        }
        try {
            strAbp = abstractC50395OQf.A08().Abp();
        } catch (Exception unused2) {
            strAbp = "";
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C24750yX.A0I(strAbq, strAbp);
        NKa.A00(nKaA00, "initial_async_controller_request_success", "", strAbq, strAbp, mapA0w);
    }

    public void A04() {
        C50394OQe c50394OQe = (C50394OQe) this;
        ((C40897JXa) C273418w.A0D(c50394OQe.A00)).A00(c50394OQe.A06(), c50394OQe.A07(), c50394OQe.A08().BE8());
    }

    public void A05(String str) {
        String strAbq;
        String strAbp;
        NKa nKaA00 = A00();
        AbstractC50395OQf abstractC50395OQf = (AbstractC50395OQf) this;
        try {
            strAbq = abstractC50395OQf.A08().Abq();
        } catch (Exception unused) {
            strAbq = "";
        }
        try {
            strAbp = abstractC50395OQf.A08().Abp();
        } catch (Exception unused2) {
            strAbp = "";
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C18P.A1I(strAbq, strAbp);
        NKa.A00(nKaA00, "initial_async_controller_request_error", str, strAbq, strAbp, mapA0w);
    }
}
