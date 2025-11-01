package p000X;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.facebook.endtoend.EndToEnd;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4vO */
/* loaded from: classes4.dex */
public final class C104714vO extends AbstractC22714AqG {
    public final C104494uz A00;
    public final InterfaceC164807mn A01;
    public final C104524v2 A02;
    public final C104694vM A03;
    public final C104704vN A04;
    public final PurchaseHistoryControllerCoro A05;
    public final EAO A06;

    public C104714vO(C104494uz c104494uz, InterfaceC164807mn interfaceC164807mn, C104524v2 c104524v2, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, C104694vM c104694vM, C104704vN c104704vN, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        this.A02 = c104524v2;
        this.A01 = interfaceC164807mn;
        this.A00 = c104494uz;
        this.A06 = eao;
        this.A05 = purchaseHistoryControllerCoro;
        this.A04 = c104704vN;
        this.A03 = c104694vM;
    }

    /* JADX WARN: Not initialized variable reg: 15, insn: 0x024e: IGET (r1 I:X.4vN) = (r15 I:X.4vO) X.4vO.A04 X.4vN, block:B:226:0x024e */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01b1 A[PHI: r12
      0x01b1: PHI (r12v2 X.7TU) = (r12v1 X.7TU), (r12v5 X.7TU), (r12v5 X.7TU) binds: [B:170:0x0146, B:178:0x0163, B:180:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.4vO] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(BRR brr, Map map) {
        ?? r15;
        NDJ ndj;
        String str;
        String str2;
        String str3;
        BT1 bt1A02;
        C104634vF c104634vF;
        C7RR c7rr;
        WeakReference weakReference;
        Activity activity;
        WeakReference weakReference2;
        try {
            C104704vN c104704vN = this.A04;
            if (c104704vN.A03() != null && ((c7rr = (c104634vF = ((AbstractC22714AqG) c104704vN).A00).A04) == null || (weakReference2 = c7rr.A02) == null || ((Activity) weakReference2.get()) == null || brr.A0D || EndToEnd.isRunningEndToEndTest())) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put(MJX.A0J.value, "true");
                c104704vN.A02.A0U("100", "USD", linkedHashMap);
                C7RR c7rr2 = c104634vF.A04;
                if (c7rr2 == null || (weakReference = c7rr2.A02) == null || (activity = (Activity) weakReference.get()) == null) {
                    return;
                }
                CwM cwM = new CwM(c104704vN, linkedHashMap);
                new AlertDialog.Builder(activity).setMessage(2132021338).setPositiveButton(2132021612, new DBT(cwM, brr, 2)).setNegativeButton(2132021593, new DialogInterface.OnClickListener() { // from class: X.7bJ
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                }).setOnCancelListener(new DialogInterfaceOnCancelListenerC42076Jv4(cwM, 1)).create().show();
                return;
            }
            String str4 = brr.A06;
            List list = this.A05.A00;
            C104524v2 c104524v2 = this.A02;
            String strA05 = A05();
            C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, C18M.A00(1091));
            C153007Dl c153007DlA0E = c104524v2.A0E(brr);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (str4 != null) {
                linkedHashMapA10.put(AbstractC156287Uo.A00(C0RG.A00), str4);
            }
            if (list != null) {
                linkedHashMapA10.put(AbstractC156287Uo.A00(C0RG.A01), C18O.A0j(", ", list, C160647fq.A00));
            }
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
                C104524v2.A06(TIA.A00(strA05), c153007DlA0E, c62112rgA0A, c104524v2, linkedHashMapA10);
            }
            C24750yX.A0C(Collections.singletonList(brr.A07));
            BT1 bt1 = null;
            if (this.A00.A03()) {
                C29977E3s c29977E3s = new C29977E3s(brr, 28);
                Object obj = null;
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (AnonymousClass001.A1U(c29977E3s.invoke(next))) {
                            obj = next;
                            break;
                        }
                    }
                    C7TU c7tu = (C7TU) obj;
                    if (c7tu != null) {
                        c104524v2.A0Q(brr, A05(), true);
                        c104704vN.A07(C24750yX.A07(c7tu), false);
                        return;
                    }
                }
            }
            C104634vF c104634vF2 = super.A00;
            c104634vF2.A08.AW6().A02.A04("payments_dcp_sync_required", true);
            if (str4 != null && str4.length() != 0) {
                C22373AkZ c22373AkZ = new C22373AkZ(str4, 23);
                C7TU c7tu2 = null;
                Object obj2 = null;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (AnonymousClass001.A1U(c22373AkZ.invoke(next2))) {
                            obj2 = next2;
                            break;
                        }
                    }
                    c7tu2 = (C7TU) obj2;
                    if (c7tu2 == null || (bt1A02 = c7tu2.A02()) == null) {
                        str = null;
                    } else {
                        str = bt1A02.A00;
                        if (str != null && str.length() != 0) {
                            bt1 = new BT1(str, c7tu2.A08(), 13);
                        }
                    }
                    if (!C18N.A1X(C104494uz.A00(), 36314262023577814L) || (str2 = brr.A08) == null || str2.length() == 0 || (str3 = brr.A03) == null || str3.length() == 0) {
                        c104524v2.A0M(null, brr, A05(), c7tu2 != null ? (str == null || str.length() == 0) ? "No original obfuscatedAccountId found" : AbstractC10760Rg.A0Z("XGrade failed for previous purchase ", str) : "No previous purchase found", str4);
                        throw new C28970Djo(MI9.A0V, "");
                    }
                    bt1 = new BT1(str2, str3, 13);
                }
            }
            this.A01.BiQ("fetch_product_start");
            C22419AlJ c22419AlJ = new C22419AlJ(36, this, bt1, list, map, brr);
            C22437Alb c22437Alb = new C22437Alb(this, 1);
            C104614vC c104614vC = c104634vF2.A07;
            String str5 = brr.A07;
            C24750yX.A0G(str5, 0);
            OYk oYk = (OYk) c104614vC.A00.get(str5);
            if (oYk != null) {
                c22419AlJ.invoke(oYk);
                return;
            }
            List listA07 = C24750yX.A07(brr.A07);
            int iOrdinal = brr.A0A.ordinal();
            if (iOrdinal == 1) {
                ndj = new NDJ(listA07, C17700kr.A00, null);
            } else {
                if (iOrdinal != 0) {
                    throw C18N.A16();
                }
                ndj = new NDJ(C17700kr.A00, listA07, null);
            }
            NGU nguA03 = A03();
            if (nguA03 != null) {
                nguA03.A02(ndj, new E49(17, c22419AlJ, brr, this, c22437Alb), false);
            }
        } catch (Throwable th) {
            r15.A04.A06(th instanceof C28970Djo ? th.dcpResultCode : MI9.A0S, null);
        }
    }
}
