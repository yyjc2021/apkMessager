package p000X;

import android.util.Pair;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.OHz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50239OHz implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3034$t;
    public final Object A00;
    public final Object A01;

    public C50239OHz(Object obj, Object obj2, int i) {
        this.f3034$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static C36871Heg A00(Object obj, Object obj2, int i) {
        return new C36871Heg(new C50239OHz(obj, obj2, i));
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00ac: INVOKE (r2 I:java.lang.AutoCloseable), (r0 I:java.lang.Throwable) STATIC call: X.15W.A00(java.lang.AutoCloseable, java.lang.Throwable):void A[MD:(java.lang.AutoCloseable, java.lang.Throwable):void (m)], block:B:35:0x00ac */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AutoCloseable autoCloseableA00;
        ArrayList arrayListA0t;
        Object objA0p;
        try {
            switch (this.f3034$t) {
                case 0:
                    C48924NdQ.A00((C06A) obj, (InterfaceC50857OfT) this.A01, (C48924NdQ) this.A00);
                    return C0Es.A00;
                case 1:
                    C48924NdQ.A01((C06A) obj, (InterfaceC50857OfT) this.A01, (C48924NdQ) this.A00);
                    return C0Es.A00;
                case 2:
                    ((C103184s5) this.A00).A00.A02((InterfaceC50857OfT) obj, this.A01);
                    return null;
                case 3:
                    List list = ((C46896MVe) obj).A07;
                    if (list == null || list.isEmpty()) {
                        return null;
                    }
                    int iA01 = AnonymousClass001.A01(((Pair) this.A01).second);
                    if (iA01 >= list.size()) {
                        iA01 = AnonymousClass001.A05(list);
                    }
                    return list.get(iA01);
                case 4:
                    ((C48055Msp) this.A00).A01.A02((InterfaceC50857OfT) obj, this.A01);
                    return null;
                case 5:
                    ((C47967MrI) this.A00).A00.A02((InterfaceC50857OfT) obj, this.A01);
                    return null;
                case 6:
                    return ((C45046LLo) this.A01).A00((C46754MOi) obj);
                case 7:
                    return ((C45046LLo) this.A01).A00((C46754MOi) obj);
                case 8:
                    return ((C45046LLo) this.A01).A00((C46754MOi) obj);
                case 9:
                    NPO npo = (NPO) obj;
                    if (NPO.A05(npo)) {
                        return NPO.A03(null, npo.A02);
                    }
                    if (!NPO.A07(npo)) {
                        return NPO.A01(null);
                    }
                    Object obj2 = npo.A01;
                    C06D.A02(obj2);
                    C46981MZb c46981MZb = ((MPY) obj2).A00;
                    NM4 nm4 = ((N2K) this.A00).A02.A01;
                    for (C48643NDz c48643NDz : ((C46905MVr) this.A01).A08) {
                        if (c48643NDz.A06.equalsIgnoreCase(c46981MZb.A04)) {
                            return NPO.A02(nm4.A04(c46981MZb, c48643NDz));
                        }
                    }
                    throw AnonymousClass001.A0T("Not found!");
                case 10:
                    NPO npo2 = (NPO) obj;
                    Object obj3 = npo2.A01;
                    if (obj3 != null) {
                        arrayListA0t = AnonymousClass001.A0t();
                        Object obj4 = ((C82663sU) obj3).A01;
                        if (obj4 != null) {
                            Iterator itA10 = AbstractC22353AkE.A10(obj4);
                            while (itA10.hasNext()) {
                                Object next = itA10.next();
                                if (AnonymousClass001.A1U(((C0L8) this.A01).apply(next))) {
                                    arrayListA0t.add(next);
                                }
                            }
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    return NPO.A00(npo2, arrayListA0t);
                case 11:
                    NPO npo3 = (NPO) obj;
                    Object obj5 = npo3.A01;
                    if (obj5 != null) {
                        C46810MRa c46810MRa = (C46810MRa) obj5;
                        InterfaceC50570OZf interfaceC50570OZf = ((M7J) this.A00).A01;
                        if (interfaceC50570OZf != null) {
                            X509Certificate x509Certificate = c46810MRa.A00;
                            String string = x509Certificate != null ? Long.toString(TimeUnit.MILLISECONDS.toSeconds(x509Certificate.getNotAfter().getTime() - new Date().getTime())) : "na";
                            Map map = ((NGW) this.A01).A05;
                            HashMap mapA0w = map == null ? AnonymousClass001.A0w() : new HashMap(map);
                            mapA0w.put("sec_type", "use_encryption_key");
                            mapA0w.put("ptt_encryption_key_life_in_sec", string);
                            try {
                                interfaceC50570OZf.Beu("client_load_paysec_success", mapA0w);
                            } catch (Exception unused) {
                            }
                        }
                        objA0p = C18N.A0p(c46810MRa.A01);
                    } else {
                        objA0p = null;
                    }
                    return NPO.A00(npo3, objA0p);
                case 12:
                case 17:
                    ((Function1) this.A01).invoke(AbstractC44810L6p.A0e((C44871L9k) obj, 0));
                    return null;
                case 13:
                case 15:
                case 16:
                    AbstractC22352AkD.A1R(this.A01);
                    return null;
                case 14:
                case 18:
                case 19:
                    Function2 function2 = (Function2) this.A01;
                    List list2 = ((C44871L9k) obj).A00;
                    function2.invoke(list2.get(0), list2.get(1));
                    return null;
                case 20:
                    ((NOC) this.A00).A09.A00((InterfaceC50857OfT) obj, (Object[]) this.A01);
                    return C0Es.A00;
                case 21:
                    ((NOC) this.A00).A07.A00((InterfaceC50857OfT) obj, (Object[]) this.A01);
                    return C0Es.A00;
                case 22:
                    NOC noc = (NOC) this.A00;
                    Object[] objArr = (Object[]) this.A01;
                    InterfaceC50857OfT interfaceC50857OfT = (InterfaceC50857OfT) obj;
                    L80 l80 = noc.A04;
                    C24750yX.A0G(interfaceC50857OfT, 0);
                    InterfaceC44831L7o interfaceC44831L7oCiQ = interfaceC50857OfT.CiQ(l80.A00());
                    C09U c09u = new C09U(objArr);
                    while (c09u.hasNext()) {
                        Object next2 = c09u.next();
                        if (next2 != null) {
                            l80.A03(interfaceC44831L7oCiQ, next2);
                            interfaceC44831L7oCiQ.DD4();
                            interfaceC44831L7oCiQ.reset();
                        }
                    }
                    if (interfaceC44831L7oCiQ != null) {
                        interfaceC44831L7oCiQ.close();
                    }
                    return C0Es.A00;
                case 23:
                    NOC noc2 = (NOC) this.A00;
                    Object[] objArr2 = (Object[]) this.A01;
                    InterfaceC50857OfT interfaceC50857OfT2 = (InterfaceC50857OfT) obj;
                    LA2 la2 = noc2.A03;
                    C24750yX.A0G(interfaceC50857OfT2, 0);
                    int iA00 = 0;
                    InterfaceC44831L7o interfaceC44831L7oCiQ2 = interfaceC50857OfT2.CiQ(la2.A01());
                    C09U c09u2 = new C09U(objArr2);
                    while (c09u2.hasNext()) {
                        Object next3 = c09u2.next();
                        if (next3 != null) {
                            la2.A03(interfaceC44831L7oCiQ2, next3);
                            interfaceC44831L7oCiQ2.DD4();
                            interfaceC44831L7oCiQ2.reset();
                            iA00 += AbstractC103584ss.A00(interfaceC50857OfT2);
                        }
                    }
                    if (interfaceC44831L7oCiQ2 != null) {
                        interfaceC44831L7oCiQ2.close();
                    }
                    return Integer.valueOf(iA00);
                case 24:
                    ((NOC) this.A00).A08.A00((InterfaceC50857OfT) obj, (Object[]) this.A01);
                    return C0Es.A00;
                case 25:
                    ((NOC) this.A00).A0A.A00((InterfaceC50857OfT) obj, (Object[]) this.A01);
                    return C0Es.A00;
                default:
                    return null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C15W.A00(autoCloseableA00, th);
                throw th2;
            }
        }
    }
}
