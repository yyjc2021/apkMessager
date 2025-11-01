package p000X;

import android.content.Context;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.NMi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48712NMi {
    public static C48643NDz A00(String str, List list) {
        try {
            return N0O.A00().A05(str, list);
        } catch (IOException e) {
            throw new C46678MLg(e);
        } catch (IllegalAccessException e2) {
            throw new C46678MLg(e2);
        } catch (InstantiationException e3) {
            throw new C46678MLg(e3);
        } catch (NoSuchMethodException e4) {
            throw new C46678MLg(e4);
        } catch (InvocationTargetException e5) {
            throw new C46678MLg(e5);
        } catch (InvalidAlgorithmParameterException e6) {
            throw new C46678MLg(e6);
        } catch (KeyStoreException e7) {
            throw new C46678MLg(e7);
        } catch (NoSuchAlgorithmException e8) {
            throw new C46678MLg(e8);
        } catch (NoSuchProviderException e9) {
            throw new C46678MLg(e9);
        } catch (CertificateException e10) {
            throw new C46678MLg(e10);
        }
    }

    public static C46905MVr A01(String str, String str2, String str3, String str4, String str5, HashSet hashSet, List list, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("flow_name", str3);
        mapA0w.put("ptt_auth_ticket_type", str2);
        mapA0w.put("ptt_operation", str);
        mapA0w.put("ptt_generation_type", "legacy");
        if (str4.startsWith("upl")) {
            mapA0w.put("session_id", str4);
        } else {
            mapA0w.put("session_id", AbstractC10760Rg.A0Z("upl_", str4));
        }
        NM4 nm4A00 = N0O.A00();
        HashSet hashSetA0y = C18N.A0y(list);
        MRZ mrz = new MRZ();
        mrz.A00 = map;
        mrz.A01 = hashSetA0y;
        C24750yX.A0G(nm4A00, 0);
        return AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4A00), hashSet), mrz, str, str5, null, null, str3, mapA0w, hashSet);
    }

    public static void A02(Context context, OXB oxb, Boolean bool, String str, String str2, String str3, String str4, List list, List list2, Map map) {
        C46905MVr c46905MVrA01;
        C48643NDz c48643NDzA00 = null;
        String strA0m = map.get("target_account_id") != null ? C18O.A0m("target_account_id", map) : null;
        if (bool != null && bool.booleanValue()) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            List list3 = N0O.A00().A04;
            boolean zEqualsIgnoreCase = str2.equalsIgnoreCase("GENERATE_AND_SEND_MFT_OTP");
            int size = list3.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                C48643NDz c48643NDz = (C48643NDz) list3.get(size);
                if ("PIN".equals(c48643NDz.A04) || zEqualsIgnoreCase) {
                    if (c48643NDz.A01 > System.currentTimeMillis() && c48643NDz.A05.equalsIgnoreCase("VALID")) {
                        hashSetA0x.add(c48643NDz);
                        break;
                    }
                }
            }
            C48294Mym c48294Mym = MNV.A00;
            if (c48294Mym == null) {
                c48294Mym = new C48294Mym();
                MNV.A00 = c48294Mym;
            }
            ConcurrentHashMap concurrentHashMap = c48294Mym.A00;
            List copyOnWriteArrayList = (List) concurrentHashMap.get(str4);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                concurrentHashMap.put(str4, new CopyOnWriteArrayList());
            }
            if (!copyOnWriteArrayList.isEmpty()) {
                hashSetA0x.addAll(copyOnWriteArrayList);
            }
            try {
                C48643NDz c48643NDzA03 = N0O.A00().A03();
                if (c48643NDzA03 != null) {
                    map.put("assoc_public_key", c48643NDzA03.A08);
                    hashSetA0x.add(c48643NDzA03);
                }
            } catch (KeyStoreException | NoSuchAlgorithmException unused) {
            }
            A03(BlueFBPayGatingProvider.A00(context), new C49856O1i(oxb, c48294Mym, str4), A01(str2, str, str3, str4, null, hashSetA0x, list2, map));
            return;
        }
        if (str2.equals("EDIT_CARD")) {
            c46905MVrA01 = A01(str2, str, str3, str4, strA0m, AnonymousClass001.A0x(), list2, map);
        } else {
            c48643NDzA00 = A00(str, list);
            map.put(DevicePkeKeypairStoreImplKt.PUBLIC_KEY_JSON_KEY, c48643NDzA00.A08);
            map.put("device_id", BlueDeviceInfoProvider.A00(context).A00());
            map.put("caps", list);
            map.put("app_id", context.getPackageName());
            map.put("auth_ticket_type", c48643NDzA00.A04);
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            hashSetA0x2.add(c48643NDzA00);
            try {
                C48643NDz c48643NDzA032 = N0O.A00().A03();
                if (c48643NDzA032 != null) {
                    map.put("assoc_public_key", c48643NDzA032.A08);
                    hashSetA0x2.add(c48643NDzA032);
                }
            } catch (KeyStoreException | NoSuchAlgorithmException unused2) {
            }
            c46905MVrA01 = A01(str2, str, str3, str4, strA0m, hashSetA0x2, list2, map);
            if (!str2.equals("ADD_CARD")) {
                A03(BlueFBPayGatingProvider.A00(context), new C49858O1k(context, oxb, c46905MVrA01, str3, str4, 1), c46905MVrA01);
                return;
            }
        }
        C24750yX.A0G(c46905MVrA01, 2);
        MZJ mzj = new MZJ();
        mzj.A00 = c48643NDzA00;
        mzj.A01 = c46905MVrA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        M7U m7uA00 = AbstractC47399MhU.A00(context, mzj, new C50236OHw(8), new C50236OHw(9), new C50236OHw(10));
        NKp.A03(m7uA00);
        C45036LLe c45036LLe = ((NKp) m7uA00).A03;
        SettableFuture settableFutureA0f = C18N.A0f();
        NPO.A04(c45036LLe, new LBf(settableFutureA0f, 53));
        LFk lFkA00 = LFk.A00(oxb, 52);
        NCU ncuA0D = C95914eP.A0D();
        C24750yX.A0C(ncuA0D);
        C1E6.A0E(lFkA00, settableFutureA0f, ncuA0D.A00.A03);
    }

    public static void A03(NOo nOo, OXB oxb, C46905MVr c46905MVr) {
        NCU ncuA0D = C95914eP.A0D();
        C24750yX.A0C(ncuA0D);
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        M7S m7sA02 = NHU.A02(nOo, n0oA0A, ncuA0D, c46905MVr);
        NKp.A03(m7sA02);
        NPO.A04(((NKp) m7sA02).A03, LBf.A00(oxb, 54));
    }
}
