package p000X;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import org.json.JSONException;

/* renamed from: X.16H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16H {
    public Context A00;
    public C07870Cq A01;
    public C07900Ct A02;

    public LinkedList A01() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        LinkedList linkedList = new LinkedList();
        Map all = ((C07920Cv) AbstractC07930Cw.A00(this.A00, this.A01, C0RG.A1G)).getAll();
        LinkedList linkedList2 = new LinkedList();
        Iterator itA12 = AnonymousClass001.A12(all);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            try {
                entryA13.getKey();
                entryA13.getValue();
                C16D c16dA00 = C16D.A00(entryA13.getValue().toString());
                if (!c16dA00.A04) {
                    linkedList2.add(c16dA00);
                }
            } catch (JSONException e) {
                C18960nH.A0Q("RegistrationState", e, "Parse failed");
            }
        }
        linkedList.addAll(linkedList2);
        countDownLatch.countDown();
        try {
            countDownLatch.await();
            return linkedList;
        } catch (InterruptedException e2) {
            C18960nH.A0K("RegistrationState", "Waiting for latch was interrupted", e2, e2);
            return linkedList;
        }
    }

    public static boolean A00(C11T c11t, C16D c16d, String str) {
        try {
            String strA01 = c16d.A01();
            C11S c11sAQE = c11t.AQE();
            c11sAQE.CkG(str, strA01);
            c11sAQE.AGz();
            return true;
        } catch (JSONException e) {
            C18960nH.A0Q("RegistrationState", e, "RegistrationCacheEntry serialization failed");
            return false;
        }
    }

    public void A02() {
        C11T c11tA00 = AbstractC07930Cw.A00(this.A00, this.A01, C0RG.A1G);
        C07920Cv c07920Cv = (C07920Cv) c11tA00;
        Map all = c07920Cv.getAll();
        C11S c11sAQE = c11tA00.AQE();
        Iterator it = all.keySet().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0G(strA0h, 0);
            String string = c07920Cv.getString(strA0h, "");
            if (TextUtils.isEmpty(string)) {
                C18960nH.A0N("RegistrationState", "invalid value for %s", strA0h);
            } else {
                try {
                    C16D c16dA00 = C16D.A00(string);
                    c16dA00.A03 = "";
                    c16dA00.A00 = AnonymousClass002.A06();
                    try {
                        c11sAQE.CkG(strA0h, c16dA00.A01());
                    } catch (JSONException e) {
                        C18960nH.A0Q("RegistrationState", e, "RegistrationCacheEntry serialization failed");
                    }
                } catch (JSONException e2) {
                    C18960nH.A0Q("RegistrationState", e2, "Parse failed");
                    C18960nH.A0N("RegistrationState", "invalid value for %s", strA0h);
                }
            }
        }
        c11sAQE.AGz();
    }

    public void A03(InterfaceC266415z interfaceC266415z, String str) {
        C11M.A00(str);
        String string = ((C07920Cv) AbstractC07930Cw.A00(this.A00, this.A01, C0RG.A1G)).getString(str, "");
        if (TextUtils.isEmpty(string)) {
            interfaceC266415z.BpN(null);
            return;
        }
        try {
            interfaceC266415z.BpN(C16D.A00(string).A01);
        } catch (JSONException e) {
            C18960nH.A0Q("RegistrationState", e, "Parse failed");
            interfaceC266415z.BpN(null);
        }
    }
}
