package com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BR7;
import p000X.BTL;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17700kr;
import p000X.C18170lm;
import p000X.C22451Alr;
import p000X.C22550AnU;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.C29030Dls;
import p000X.C29054DmG;
import p000X.CJN;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC76223ei;

/* loaded from: classes6.dex */
public final class ThirdPartyAppsSettingsRepository {
    public LiveData A00;
    public MutableLiveData A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public BTL A05;
    public CJN A06;
    public InterfaceC76223ei A07;
    public InterfaceC76223ei A08;
    public String A09;
    public Map A0A;
    public Set A0B;
    public C0WC A0C;
    public C0WC A0D;
    public C0WF A0E;
    public C0WF A0F;
    public boolean A0G;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Enum A00(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        if (C22451Alr.A01(15, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 15);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c22451AlrA00, AbstractC22353AkE.A14(), 5);
            if (objA01 == c0ay) {
                return c0ay;
            }
            thirdPartyAppsSettingsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        CJN cjn = AnonymousClass001.A1U(objA01) ? CJN.A02 : CJN.A04;
        thirdPartyAppsSettingsRepository.A06 = cjn;
        return cjn;
    }

    public final Object A01(String str, InterfaceC09350Kg interfaceC09350Kg) {
        if (str == null || str.length() == 0) {
            return new BTL((Object) AbstractC22352AkD.A0k(4364005), (String) null, 3, false);
        }
        return AbstractC42681u7.A00(interfaceC09350Kg, AbstractC22353AkE.A14(), new C22550AnU((CuckooApiManager) C273418w.A0D(this.A03), str, null, 27));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, InterfaceC09350Kg interfaceC09350Kg, boolean z) throws Throwable {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(15, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 15);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            Collection collection = this.A0B;
            if (collection == null) {
                collection = C18170lm.A00;
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(collection);
            CJN cjn = this.A06;
            if (cjn == CJN.A03) {
                cjn = CJN.A04;
            }
            c29006DkwA00.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29006DkwA00, AbstractC22353AkE.A14(), new C29030Dls(cuckooApiManager, arrayListA0v, cjn, str, null, 4, z));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return Boolean.valueOf(AnonymousClass001.A1U(objA00));
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        if (C22451Alr.A01(12, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 12);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c22451AlrA00, AbstractC22353AkE.A14(), 4);
            if (objA01 == c0ay) {
                return c0ay;
            }
            thirdPartyAppsSettingsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        List list = (List) objA01;
        if (list == null) {
            thirdPartyAppsSettingsRepository.A0G = true;
            list = C17700kr.A00;
        } else {
            thirdPartyAppsSettingsRepository.A0G = false;
        }
        Set set = thirdPartyAppsSettingsRepository.A0B;
        if (set == null) {
            thirdPartyAppsSettingsRepository.A0B = AbstractC165607oQ.A1B();
        } else {
            set.clear();
        }
        Set set2 = thirdPartyAppsSettingsRepository.A0B;
        if (set2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (((BR7) obj).A03) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            arrayListA1S.add(AbstractC22352AkD.A0k(((BR7) it.next()).A00));
        }
        set2.addAll(arrayListA1S);
        ArrayList<BR7> arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            if (((BR7) obj2).A03) {
                arrayListA0t2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(arrayListA0t2));
        for (BR7 br7 : arrayListA0t2) {
            linkedHashMapA0s.put(AbstractC22352AkD.A0k(br7.A00), br7.A02);
        }
        thirdPartyAppsSettingsRepository.A0A = linkedHashMapA0s;
        thirdPartyAppsSettingsRepository.A0C.DG3(list);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A04(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        if (C22451Alr.A01(13, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 13);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c22451AlrA00, AbstractC22353AkE.A14(), 6);
            if (objA01 == c0ay) {
                return c0ay;
            }
            thirdPartyAppsSettingsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        thirdPartyAppsSettingsRepository.A0D.DG3(objA01);
        return objA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A05(InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(16, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 16);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c29006DkwA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c29006DkwA00, AbstractC22353AkE.A14(), 9);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        return Boolean.valueOf(AnonymousClass001.A1U(objA01));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A06(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        if (C22451Alr.A01(14, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 14);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c22451AlrA00, AbstractC22353AkE.A14(), 1);
            if (objA01 == c0ay) {
                return c0ay;
            }
            thirdPartyAppsSettingsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        List<BR7> list = (List) objA01;
        if (list == null) {
            list = C17700kr.A00;
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        for (BR7 br7 : list) {
            linkedHashMapA0s.put(AbstractC22352AkD.A0k(br7.A00), br7.A02);
        }
        thirdPartyAppsSettingsRepository.A0A = linkedHashMapA0s;
        return linkedHashMapA0s.keySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A07(InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(17, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 17);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c29006DkwA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c29006DkwA00, AbstractC22353AkE.A14(), 2);
            if (objA01 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA01);
        }
        return objA01 == null ? "" : objA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        if (C22451Alr.A01(16, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 16);
            }
        }
        Object objA01 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            CuckooApiManager cuckooApiManager = (CuckooApiManager) C273418w.A0D(this.A03);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            objA01 = C29054DmG.A01(cuckooApiManager, c22451AlrA00, AbstractC22353AkE.A14(), 8);
            if (objA01 == c0ay) {
                return c0ay;
            }
            thirdPartyAppsSettingsRepository = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) c22451AlrA00.A01;
            C0AX.A01(objA01);
        }
        thirdPartyAppsSettingsRepository.A01.postValue(objA01);
        return objA01;
    }
}
