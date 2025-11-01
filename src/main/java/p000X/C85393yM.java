package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.meta.common.appcontext.AppContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* renamed from: X.3yM */
/* loaded from: classes3.dex */
public final class C85393yM {
    public volatile int A02;
    public volatile boolean A03;
    public volatile boolean A04;
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(65727);

    public C85393yM() {
        if (C272118f.A01(131141) == C02P.A0Q) {
            try {
                AppContext.A01();
                this.A04 = true;
                A00(this).CmV(new Runnable() { // from class: X.3yN
                    public static final String __redex_internal_original_name = "MessengerPageAccountStorageHandler$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C85393yM c85393yM = this.A00;
                        if (c85393yM.A03) {
                            return;
                        }
                        if (c85393yM.A04 && c85393yM.A03) {
                            return;
                        }
                        C85393yM.A00(c85393yM);
                        C85393yM.A01(c85393yM);
                    }
                });
            } catch (IllegalStateException unused) {
            }
        }
    }

    public static final FbSharedPreferences A00(C85393yM c85393yM) {
        return (FbSharedPreferences) c85393yM.A01.A00.get();
    }

    public static final void A01(C85393yM c85393yM) {
        int size;
        synchronized (c85393yM) {
            C02M.A05("MessengerPageAccountStorageHandler.<get-accountEntriesCount>", -1276163732);
            try {
                size = A00(c85393yM).AmS(C30721Ph.A0C).entrySet().size();
                C02M.A00(1309465232);
            } catch (Throwable th) {
                C02M.A00(-1456256872);
                throw th;
            }
        }
        c85393yM.A02 = size;
        c85393yM.A03 = true;
    }

    public final ArrayList A02() {
        MessengerAccountInfo messengerAccountInfoA02;
        String str;
        String str2;
        A00(this);
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            for (Object obj : A00(this).AmS(C30721Ph.A0C).entrySet()) {
                C24750yX.A0C(obj);
                Object value = ((Map.Entry) obj).getValue();
                C24750yX.A0K(value, "null cannot be cast to non-null type kotlin.String");
                String str3 = (String) value;
                try {
                    messengerAccountInfoA02 = AbstractC85433yQ.A02(str3);
                } catch (JSONException e) {
                    C273418w.A06(this.A00).softReport("Corrupt MessengerAccountInfo Read", str3, e);
                    messengerAccountInfoA02 = null;
                }
                if (messengerAccountInfoA02 != null && (str = messengerAccountInfoA02.A05) != null && str.length() != 0 && (str2 = messengerAccountInfoA02.A0A) != null && str2.length() != 0) {
                    arrayList.add(messengerAccountInfoA02);
                }
            }
        }
        return arrayList;
    }

    public final synchronized void A03(Context context, C58462jc c58462jc) {
        C58462jc c58462jcA16;
        C58462jc c58462jcA0z;
        ImmutableList immutableListA1K;
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        String strA0t;
        C24750yX.A0G(context, 0);
        A00(this);
        ArrayList arrayListA02 = A02();
        TreeSet treeSet = new TreeSet();
        Iterator it = arrayListA02.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Object next = it.next();
            C24750yX.A0C(next);
            treeSet.add(((MessengerAccountInfo) next).A0A);
        }
        C48c c48cEdit = A00(this).edit();
        C28051Cd c28051Cd = C30721Ph.A0C;
        c48cEdit.Cph(c28051Cd);
        c48cEdit.commit();
        if (c58462jc != null && (c58462jcA16 = c58462jc.A16()) != null && (c58462jcA0z = c58462jcA16.A0z()) != null && (immutableListA1K = c58462jcA0z.A1K(-64262029, 1252421754)) != null) {
            C4GG it2 = immutableListA1K.iterator();
            C24750yX.A0C(it2);
            while (it2.hasNext()) {
                C58462jc c58462jc2 = (C58462jc) it2.next();
                String strA0t2 = c58462jc2.A0t(1615086568);
                if (strA0t2 != null && (strA0t = c58462jc2.A0t(3355)) != null) {
                    int intValue = c58462jc2.getIntValue(-1305806265);
                    MessengerAccountType messengerAccountType = MessengerAccountType.A07;
                    String strA0t3 = c58462jc2.A0t(1782139041);
                    String str = strA0t3 != null ? strA0t3 : null;
                    C58462jc c58462jc3 = (C58462jc) c58462jc2.A0L(687788958, C58462jc.class, -25121073);
                    MessengerAccountInfo messengerAccountInfo = new MessengerAccountInfo(messengerAccountType, c58462jc3 != null ? c58462jc3.A0t(-1938933922) : null, strA0t2, str, null, null, null, strA0t, intValue, -1L, 0L, false, false, true, false, false, false);
                    treeSet.remove(strA0t);
                    String str2 = messengerAccountInfo.A0A;
                    if (str2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C4JC c4jcA06 = c28051Cd.A06(str2);
                    C24750yX.A0C(c4jcA06);
                    C28051Cd c28051Cd2 = (C28051Cd) c4jcA06;
                    try {
                        try {
                            String strA00 = messengerAccountInfo.A00();
                            C48c c48cEdit2 = A00(this).edit();
                            c48cEdit2.CkF(c28051Cd2, strA00);
                            c48cEdit2.commit();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (JSONException e) {
                        C273418w.A06(this.A00).softReport("Corrupt MessengerAccountInfo Write", "", e);
                    }
                }
            }
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C110145Ef c110145Ef = (C110145Ef) C1Y5.A00("com_facebook_messaging_nativepagereply_plugins_interfaces_pageaccounteventlistenerinterface_PageAccountEventListenerInterfaceSpec", "All", new Object[]{C1BN.A06(interfaceC90234Iy), context});
            ArrayList arrayList = new ArrayList(treeSet);
            C110155Eg c110155Eg = c110145Ef.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c110155Eg.A05;
            c1ye.A05("messaging.nativepagereply.pageaccounteventlistenerinterface.PageAccountEventListenerInterfaceSpec", "onAccountsRemoved");
            try {
                if (c110155Eg.A01 == null) {
                    atomicInteger.getAndIncrement();
                    c1ye.A02("messaging.database.threads.switchaccountcacher.pageaccounteventlistener.switchaccountcacherpageaccountlistener.SwitchAccountCacherPageAccountListenerImplementation");
                    try {
                        try {
                            Boolean boolBZU = c110155Eg.A04.BZU("com.facebook.messaging.database.threads.switchaccountcacher.plugins.pageaccounteventlistener.DatabaseThreadsSwitchaccountcacherPageaccounteventlistenerKillSwitch");
                            if (boolBZU != null) {
                                zBooleanValue = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                int i3 = AbstractC110165Eh.A00;
                                if (i3 != i2 || (bool = AbstractC110165Eh.A01) == null) {
                                    if (AbstractC110165Eh.A01 == null || i3 != i2) {
                                        atomicInteger.getAndIncrement();
                                        c1ye.A03("messaging.database.threads.switchaccountcacher.pageaccounteventlistener.DatabaseThreadsSwitchaccountcacherPageaccounteventlistenerKillSwitch");
                                        try {
                                            try {
                                                AbstractC110165Eh.A01 = true;
                                                AbstractC110165Eh.A00 = i2;
                                            } finally {
                                                c1ye.A01();
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    }
                                    zBooleanValue = AbstractC110165Eh.A01.booleanValue();
                                } else {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                            c110155Eg.A01 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                            long j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, -1763805368);
                            }
                        } catch (Exception e3) {
                            c110155Eg.A01 = C1Y5.A03;
                            throw e3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = -1763805368;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                if (c110155Eg.A01 != C1Y5.A03) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.database.threads.switchaccountcacher.pageaccounteventlistener.switchaccountcacherpageaccountlistener.SwitchAccountCacherPageAccountListenerImplementation", "onAccountsRemoved");
                    try {
                        try {
                            FbUserSession fbUserSession2 = c110155Eg.A03;
                            C24750yX.A0G(fbUserSession2, 2);
                            C110175Ei c110175Ei = (C110175Ei) C1C7.A02(null, fbUserSession2, 131082);
                            Iterator it3 = AbstractC12100Xa.A0j(arrayList).iterator();
                            while (it3.hasNext()) {
                                c110175Ei.A00(AnonymousClass001.A0h(it3));
                            }
                            long j3 = c1ye.A00;
                            if (Systrace.A0F(j3)) {
                                C0CT.A00(j3, 820237276);
                            }
                        } catch (Exception e4) {
                            throw e4;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        i = 820237276;
                        C0CT.A00(j, i);
                        throw th;
                    }
                }
                c1ye.A00();
            } catch (Throwable th4) {
                c1ye.A00();
                throw th4;
            }
        }
        if (this.A04) {
            A01(this);
        }
    }
}
