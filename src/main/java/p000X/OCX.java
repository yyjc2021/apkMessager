package p000X;

import android.text.TextUtils;
import android.util.Base64;
import com.google.common.collect.ImmutableList;
import java.io.ByteArrayInputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OCX implements Runnable {
    public static final String __redex_internal_original_name = "NetworkBoundResource$RequestObservableLiveData$1";
    public final /* synthetic */ MX4 A00;
    public final /* synthetic */ C45036LLe A01;

    public OCX(MX4 mx4, C45036LLe c45036LLe) {
        this.A01 = c45036LLe;
        this.A00 = mx4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x033d, code lost:
    
        if (r4 != null) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d2 A[PHI: r5
      0x02d2: PHI (r5v6 java.lang.Throwable) = (r5v3 java.lang.Throwable), (r5v2 java.lang.Throwable) binds: [B:186:0x03d0, B:146:0x02d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fc A[PHI: r1
      0x01fc: PHI (r1v16 java.lang.Throwable) = (r1v15 java.lang.Throwable), (r1v17 java.lang.Throwable) binds: [B:96:0x01f2, B:29:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        NPO npoA02;
        Object obj;
        Throwable thA00;
        Object obj2;
        Object obj3;
        String string;
        String string2;
        Object obj4;
        C46981MZb c46981MZb;
        Throwable th;
        String strEncodeToString;
        boolean z;
        String strA0m;
        C45036LLe c45036LLe = this.A01;
        NKp nKp = c45036LLe.A02;
        MX4 mx4 = this.A00;
        if (nKp instanceof M7H) {
            C0L8 c0l8 = ((M7H) nKp).A01;
            obj2 = mx4.A00;
            Throwable th2 = (Throwable) c0l8.apply(obj2);
            npoA02 = (th2 == null && (th2 = mx4.A01) == null) ? NPO.A02(obj2) : NPO.A03(null, th2);
        } else if (nKp instanceof M7J) {
            M7J m7j = (M7J) nKp;
            obj = null;
            if (AnonymousClass001.A1T(mx4.A01)) {
                Object obj5 = mx4.A00;
                C06D.A02(obj5);
                List list = (List) obj5;
                if (list.isEmpty()) {
                    thA00 = mx4.A01;
                } else {
                    String strA00 = M7J.A00(m7j, AbstractC104534v3.A01(), list);
                    if (TextUtils.isEmpty(strA00)) {
                        C06D.A02(obj5);
                        C46810MRa c46810MRa = new C46810MRa();
                        c46810MRa.A01 = Collections.unmodifiableList(list);
                        X509Certificate x509Certificate = null;
                        try {
                            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(AbstractC10760Rg.A0k("-----BEGIN CERTIFICATE-----\n", (String) C18N.A0p(list), "\n-----END CERTIFICATE-----").getBytes()));
                            if (certificateGenerateCertificate instanceof X509Certificate) {
                                x509Certificate = (X509Certificate) certificateGenerateCertificate;
                            }
                        } catch (Throwable unused) {
                        }
                        c46810MRa.A00 = x509Certificate;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        npoA02 = NPO.A02(c46810MRa);
                    } else {
                        thA00 = OKM.A00(strA00);
                    }
                }
                npoA02 = NPO.A03(obj, thA00);
            }
        } else if (nKp instanceof M7G) {
            M7G m7g = (M7G) nKp;
            th = mx4.A01;
            if (th == null) {
                MT6 mt6 = (MT6) mx4.A00;
                HashMap mapA0w = AnonymousClass001.A0w();
                NM4 nm4 = m7g.A01;
                Iterator itA10 = AnonymousClass001.A10(NM4.A02(nm4));
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    mapA0w.put(entryA13.getValue(), entryA13.getKey());
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C06D.A02(mt6);
                for (C46981MZb c46981MZb2 : mt6.A02) {
                    String str = c46981MZb2.A05;
                    if (mapA0w.containsKey(str)) {
                        Object objRemove = mapA0w.remove(str);
                        C06D.A02(objRemove);
                        String str2 = (String) objRemove;
                        String str3 = c46981MZb2.A03;
                        C06D.A02(str3);
                        if (str3.equalsIgnoreCase("VALID")) {
                            try {
                                NM4.A01(nm4, str2);
                                try {
                                    synchronized (nm4) {
                                        try {
                                            PublicKey publicKeyA00 = NM4.A00(nm4, str2);
                                            if (publicKeyA00 == null) {
                                                throw AbstractC44815L6u.A0m(str2, new Object[]{str2});
                                            }
                                            String algorithm = publicKeyA00.getAlgorithm();
                                            if (algorithm != null) {
                                                algorithm.contains("RSA");
                                            }
                                            strEncodeToString = Base64.encodeToString(publicKeyA00.getEncoded(), 2);
                                        } catch (Throwable th3) {
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                throw th;
                                            }
                                        }
                                    }
                                    synchronized (nm4) {
                                        try {
                                            PublicKey publicKeyA002 = NM4.A00(nm4, str2);
                                            z = false;
                                            if (publicKeyA002 == null) {
                                                throw AbstractC44815L6u.A0m(str2, new Object[]{str2});
                                            }
                                            String algorithm2 = publicKeyA002.getAlgorithm();
                                            if (algorithm2 != null && algorithm2.contains("RSA")) {
                                                z = true;
                                            }
                                            strA0m = AbstractC44811L6q.A0m(publicKeyA002.getEncoded());
                                        } catch (Throwable th5) {
                                            th = th5;
                                            throw th;
                                        }
                                    }
                                    arrayListA0t.add(C48643NDz.A00(c46981MZb2, z ? C0RG.A0C : C0RG.A00, str2, strEncodeToString, strA0m, mt6.A00));
                                } catch (KeyStoreException e) {
                                    C18960nH.A0H("DefaultAuthTicketManager", "Processing result", e);
                                }
                            } catch (GeneralSecurityException e2) {
                                C18960nH.A0H("DefaultAuthTicketManager", "Get Signature safe", e2);
                            }
                        }
                        Exception excA06 = nm4.A06(str2);
                        if (excA06 != null) {
                            C18960nH.A08(NM4.class, "When Deleting AT Server ID %s local alias", excA06, str, str2);
                        }
                    }
                }
                if (!mapA0w.isEmpty()) {
                    Iterator itA102 = AnonymousClass001.A10(mapA0w);
                    while (itA102.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                        Object value = entryA132.getValue();
                        C06D.A02(value);
                        Exception excA062 = nm4.A06((String) value);
                        if (excA062 != null) {
                            C18960nH.A08(NM4.class, "When Deleting AT* Server ID %s local alias", excA062, entryA132.getKey(), entryA132.getValue());
                        }
                    }
                }
                npoA02 = NPO.A02(new C82663sU(mt6.A01, arrayListA0t));
            } else {
                npoA02 = NPO.A03(null, th);
            }
        } else if (nKp instanceof M7I) {
            M7I m7i = (M7I) nKp;
            th = mx4.A01;
            if (th == null) {
                npoA02 = NPO.A02(m7i.A01);
            }
        } else if (nKp instanceof M7T) {
            M7T m7t = (M7T) nKp;
            C24750yX.A0G(mx4, 0);
            Throwable thA0T = mx4.A01;
            if (AnonymousClass001.A1T(thA0T)) {
                C46811MRb c46811MRb = (C46811MRb) mx4.A00;
                if (c46811MRb == null || (c46981MZb = (C46981MZb) c46811MRb.A00) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                for (C48643NDz c48643NDz : m7t.A01.A08) {
                    if (AbstractC18140lj.A0c(c46981MZb.A04, c48643NDz.A06, true)) {
                        npoA02 = NPO.A02(m7t.A00.A01.A04(c46981MZb, c48643NDz));
                        break;
                    }
                }
                thA0T = AnonymousClass001.A0T("Auth ticket not found in local");
            } else if (thA0T == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            npoA02 = NPO.A03(null, thA0T);
        } else if (nKp instanceof M7S) {
            int i = ((M7S) nKp).f2790$t;
            C24750yX.A0G(mx4, 0);
            Throwable th6 = mx4.A01;
            boolean zA1T = AnonymousClass001.A1T(th6);
            if (i != 0) {
                if (zA1T) {
                    C46811MRb c46811MRb2 = (C46811MRb) mx4.A00;
                    if (c46811MRb2 == null || (obj4 = c46811MRb2.A00) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    npoA02 = NPO.A02(obj4);
                } else {
                    if (th6 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    npoA02 = NPO.A03(null, th6);
                }
            } else if (zA1T) {
                Object obj6 = mx4.A00;
                if (obj6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                npoA02 = NPO.A02(((C46811MRb) obj6).A00);
            } else {
                if (th6 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                npoA02 = NPO.A03(null, th6);
            }
            C24750yX.A0F(npoA02);
        } else if (nKp instanceof M7U) {
            M7U m7u = (M7U) nKp;
            C24750yX.A0G(mx4, 0);
            Function1 function1 = m7u.A03;
            C46811MRb c46811MRb3 = (C46811MRb) mx4.A00;
            obj = null;
            thA00 = (Throwable) function1.invoke(c46811MRb3 != null ? c46811MRb3.A00 : null);
            if (thA00 != null) {
                if (c46811MRb3 != null) {
                    obj = c46811MRb3.A00;
                }
                npoA02 = NPO.A03(obj, thA00);
            } else {
                thA00 = mx4.A01;
                if (AnonymousClass001.A1T(thA00)) {
                    C48643NDz c48643NDz2 = m7u.A01.A00;
                    if (c48643NDz2 == null) {
                        if (c46811MRb3 != null) {
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Function1 function12 = m7u.A02;
                    if (c46811MRb3 == null || (obj3 = c46811MRb3.A00) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Object objInvoke = function12.invoke(obj3);
                    if (objInvoke instanceof CUv) {
                        NM4 nm4A00 = N0O.A00();
                        CUv cUv = (CUv) objInvoke;
                        C06D.A05(c48643NDz2.A06.equalsIgnoreCase(cUv.A02), "Local Auth Ticket and Server At fingerprint does not match");
                        C06D.A05(c48643NDz2.A04.equalsIgnoreCase(cUv.A01), "Auth Ticket and Server AT Type is differ!");
                        String str4 = c48643NDz2.A03;
                        String str5 = cUv.A03;
                        int i2 = cUv.A00;
                        System.currentTimeMillis();
                        TimeUnit.SECONDS.toMillis(i2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        nm4A00.A00.edit().putString(AbstractC10760Rg.A0Z(nm4A00.A03, str4), str5).apply();
                    } else if (objInvoke instanceof InterfaceC50826Oeu) {
                        NM4 nm4A002 = N0O.A00();
                        InterfaceC50826Oeu interfaceC50826Oeu = (InterfaceC50826Oeu) objInvoke;
                        C24750yX.A0G(interfaceC50826Oeu, 0);
                        String id = interfaceC50826Oeu.getId();
                        if (id == null) {
                            throw AnonymousClass001.A0P("id is null");
                        }
                        EnumC46618MIa enumC46618MIaAaB = interfaceC50826Oeu.AaB();
                        if (enumC46618MIaAaB == null || (string = enumC46618MIaAaB.toString()) == null) {
                            throw AnonymousClass001.A0P("status is null expected not null");
                        }
                        EnumC46619MIb enumC46619MIbAaC = interfaceC50826Oeu.AaC();
                        if (enumC46619MIbAaC == null || (string2 = enumC46619MIbAaC.toString()) == null) {
                            throw AnonymousClass001.A0P("authTicketType is null expected non null");
                        }
                        String strAot = interfaceC50826Oeu.Aot();
                        if (strAot == null) {
                            throw AnonymousClass001.A0P("finger print is null expected non null");
                        }
                        int iBLH = interfaceC50826Oeu.BLH();
                        String strAZi = interfaceC50826Oeu.AZi();
                        ImmutableList immutableListAaA = interfaceC50826Oeu.AaA();
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListAaA);
                        Iterator<E> it = immutableListAaA.iterator();
                        while (it.hasNext()) {
                            InterfaceC50799OeT interfaceC50799OeT = (InterfaceC50799OeT) it.next();
                            String strAdy = interfaceC50799OeT.Ady();
                            if (strAdy == null) {
                                throw AnonymousClass001.A0P("capability null , expected nonnull");
                            }
                            int iBLH2 = interfaceC50799OeT.BLH();
                            MZK mzk = new MZK();
                            mzk.A01 = strAdy;
                            mzk.A00 = iBLH2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1R.add(mzk);
                        }
                        C24750yX.A0J(string, string2);
                        C46981MZb c46981MZb3 = new C46981MZb();
                        c46981MZb3.A05 = id;
                        c46981MZb3.A03 = string;
                        c46981MZb3.A02 = string2;
                        c46981MZb3.A04 = strAot;
                        c46981MZb3.A06 = arrayListA1R;
                        c46981MZb3.A00 = iBLH;
                        c46981MZb3.A01 = strAZi;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        nm4A002.A04(c46981MZb3, c48643NDz2);
                    }
                    obj2 = c46811MRb3.A00;
                } else {
                    if (thA00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c46811MRb3 != null) {
                    }
                    npoA02 = NPO.A03(obj, thA00);
                }
            }
        } else {
            Throwable th7 = mx4.A01;
            npoA02 = th7 == null ? NPO.A02(AnonymousClass001.A0K()) : NPO.A03(C18N.A0g(), th7);
        }
        nKp.A02.A00.A03.execute(new OCY(c45036LLe, npoA02));
    }
}
