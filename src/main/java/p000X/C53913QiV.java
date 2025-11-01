package p000X;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.QiV */
/* loaded from: classes10.dex */
public final class C53913QiV {
    public InterfaceC55970RtT A00;
    public ExecutorService A01;
    public final Context A02;
    public final C53917Qif A03;
    public final C54070Qnh A04;
    public final InterfaceC56077RvR A05;
    public final InterfaceC55970RtT A06;
    public final InterfaceC55726RnR A07;
    public final InterfaceC55877RrW A08;
    public final InterfaceC55918RsM A09;
    public final QZ6 A0A;
    public final InterfaceC55735Rna A0B;
    public final File A0C;
    public final HashMap A0D;
    public final List A0E;
    public final List A0F;
    public final AtomicBoolean A0G;
    public final Integer A0H;

    public C53913QiV(Context context, C53917Qif c53917Qif, C54070Qnh c54070Qnh, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, C54583RBs c54583RBs, QZ6 qz6, File file, Integer num) {
        AbstractC22361AkM.A0y(2, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW);
        C24750yX.A0G(qz6, 8);
        AbstractC165617oR.A1W(c53917Qif, 10, num);
        this.A02 = context;
        this.A05 = interfaceC56077RvR;
        this.A09 = interfaceC55918RsM;
        this.A07 = interfaceC55726RnR;
        this.A08 = interfaceC55877RrW;
        this.A04 = c54070Qnh;
        this.A0A = qz6;
        this.A03 = c53917Qif;
        this.A0B = c54583RBs;
        this.A0D = AnonymousClass001.A0w();
        this.A0G = new AtomicBoolean();
        this.A0C = file;
        this.A0E = AnonymousClass001.A0t();
        this.A0F = AnonymousClass001.A0t();
        this.A0H = num;
        this.A06 = new C54562RAx(this, 0);
    }

    private final QZ6 A00(C53733QZw c53733QZw, InterfaceC55970RtT interfaceC55970RtT, C54044Qmv c54044Qmv) {
        int iMax;
        int i;
        QZ6 qz6 = this.A0A;
        C53734QZx c53734QZx = qz6.A0A;
        if (c53734QZx != null) {
            iMax = (int) Math.max(c53734QZx.A0C, c53734QZx.A0A);
            i = c53734QZx.A01;
        } else {
            C53868Qhf c53868Qhf = C53868Qhf.A06;
            iMax = c53868Qhf.A03;
            i = c53868Qhf.A01;
        }
        boolean z = C53868Qhf.A06.A05;
        C53868Qhf c53868Qhf2 = new C53868Qhf();
        c53868Qhf2.A04 = -1;
        c53868Qhf2.A03 = iMax;
        c53868Qhf2.A01 = i;
        c53868Qhf2.A00 = 30.0f;
        c53868Qhf2.A02 = 10;
        c53868Qhf2.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53734QZx c53734QZxA04 = AbstractC54022QmM.A04(c53733QZw, c53868Qhf2, null, true, false);
        c53734QZxA04.A0F = new C53448QHu(true, 1500000L);
        C53692QXa c53692QXa = new C53692QXa(qz6);
        c53692QXa.A08 = c53734QZxA04;
        c53692QXa.A09 = interfaceC55970RtT;
        c53692QXa.A0A = c54044Qmv;
        c53692QXa.A0M = false;
        return new QZ6(c53692QXa);
    }

    private final void A01(PfR pfR, C53763Qaa c53763Qaa, C54044Qmv c54044Qmv) {
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        if (mapA0E != null) {
            int size = mapA0E.size();
            for (int i = 0; i < size; i++) {
                C53778Qax c53778Qax = (C53778Qax) AbstractC50863Ofy.A0o(mapA0E, i);
                if (c53778Qax != null) {
                    C53936QjG c53936QjG = new C53936QjG(c53778Qax.A01, c53778Qax.A02, c53778Qax.A00);
                    Iterator itA00 = C53778Qax.A00(c53778Qax);
                    while (itA00.hasNext()) {
                        C52891PvD c52891PvDA0W = AbstractC50863Ofy.A0W(itA00);
                        File file = c52891PvDA0W.A04.A01;
                        C51764P1g c51764P1g = c52891PvDA0W.A03;
                        HashMap map = this.A0D;
                        if (map.containsKey(c53778Qax)) {
                            file = (File) map.get(c53778Qax);
                            if (this.A0A.A0S) {
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                long jMax = (long) Math.max(0.0d, c51764P1g.A02(timeUnit));
                                long jA01 = c51764P1g.A01(timeUnit);
                                long j = c52891PvDA0W.A01;
                                if (jA01 < 0) {
                                    jA01 = j;
                                }
                                long j2 = j - jA01;
                                long j3 = j - jMax;
                                if (j2 == 0) {
                                    j2 = -1;
                                }
                                if (j3 == j) {
                                    j3 = -1;
                                }
                                c51764P1g = new C51764P1g(timeUnit, j2, j3);
                            } else {
                                c51764P1g = new C51764P1g(TimeUnit.SECONDS, -1L, -1L);
                            }
                        }
                        C53897QiD c53897QiDA00 = c52891PvDA0W.A00();
                        c53897QiDA00.A03 = c51764P1g;
                        c53897QiDA00.A04.A01 = file;
                        c53936QjG.A03(c53897QiDA00.A00());
                    }
                    Iterator itA1E = AbstractC50864Ofz.A1E(c53778Qax.A06);
                    while (itA1E.hasNext()) {
                        C52850PuV c52850PuV = (C52850PuV) itA1E.next();
                        float f = c52850PuV.A00;
                        if (f >= 0.0f || this.A0A.A0S) {
                            c53936QjG.A02(c52850PuV.A01, (float) Math.abs(f));
                        }
                    }
                    Iterator itA1E2 = AbstractC50864Ofz.A1E(c53778Qax.A05);
                    while (itA1E2.hasNext()) {
                        Object next = itA1E2.next();
                        C24750yX.A0G(next, 0);
                        c53936QjG.A06.add(next);
                    }
                    c53936QjG.A03.putAll(c53778Qax.A03);
                    c53936QjG.A05.addAll(c53778Qax.A07);
                    c53763Qaa.A04(new C53778Qax(c53936QjG));
                }
            }
            HashMap map2 = c54044Qmv.A01;
            if (map2.containsKey(pfR)) {
                HashMap map3 = c53763Qaa.A01;
                AbstractMap abstractMapA10 = map3.containsKey(pfR) ? AbstractC50863Ofy.A10(pfR, map3) : C18N.A10();
                abstractMapA10.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) map2.get(pfR);
                linkedHashMap.getClass();
                abstractMapA10.putAll(linkedHashMap);
                map3.put(pfR, abstractMapA10);
            }
            List listA14 = AbstractC50863Ofy.A14(pfR, c54044Qmv.A00);
            if (listA14 == null || listA14.isEmpty()) {
                return;
            }
            HashMap map4 = c53763Qaa.A00;
            List listA142 = map4.containsKey(pfR) ? AbstractC50863Ofy.A14(pfR, map4) : AnonymousClass001.A0t();
            listA142.addAll(listA14);
            map4.put(pfR, listA142);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:347:0x0407, code lost:
    
        throw p000X.AnonymousClass001.A0P("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:?, code lost:
    
        throw p000X.C18N.A0k();
     */
    /* JADX WARN: Removed duplicated region for block: B:391:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x04b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C54044Qmv A02(InterfaceC55970RtT interfaceC55970RtT, boolean z) {
        ExecutorService executorService;
        List list;
        C53917Qif c53917Qif;
        String str;
        QZ6 qz6;
        String name;
        String name2;
        C53778Qax c53778Qax;
        InterfaceC55735Rna interfaceC55735Rna;
        this.A00 = interfaceC55970RtT;
        try {
            list = this.A0E;
            if (list.isEmpty() && this.A0F.isEmpty()) {
                this.A0G.set(false);
            }
            c53917Qif = this.A03;
            this.A01 = c53917Qif.A01(this.A0H == C0RG.A01 ? C0RG.A1O : C0RG.A02);
            str = "unknown file";
            qz6 = this.A0A;
        } catch (Throwable th) {
            executorService = this.A01;
            if (executorService != null) {
            }
        }
        if (!qz6.A0L) {
            C54044Qmv c54044Qmv = qz6.A0C;
            AbstractC54086QoK.A08(c54044Qmv);
            PfR pfR = PfR.A05;
            HashMap mapA0E = c54044Qmv.A0E(pfR);
            if (mapA0E != null && !mapA0E.isEmpty()) {
                try {
                    File file = this.A0C;
                    if (file == null) {
                        throw AnonymousClass001.A0H("mTranscodeCacheFolder cannot be null");
                    }
                    if (!file.exists() && !file.mkdirs()) {
                        throw AbstractC50865Og0.A0e(file, "unable to create folder=", AnonymousClass001.A0k());
                    }
                    ExecutorService executorService2 = this.A01;
                    if (executorService2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    QNK qnk = new QNK(null, executorService2);
                    Iterator itA10 = AnonymousClass001.A10(mapA0E);
                    loop0: while (true) {
                        if (itA10.hasNext()) {
                            C53778Qax c53778Qax2 = (C53778Qax) C18P.A0g(itA10);
                            C24750yX.A0F(c53778Qax2);
                            List list2 = c53778Qax2.A06;
                            if (!AnonymousClass001.A0v(list2).isEmpty() && ((C52850PuV) AnonymousClass001.A0v(list2).get(0)).A00 < 0.0f) {
                                C53778Qax c53778Qax3 = c53778Qax2;
                                if (qz6.A0S) {
                                    ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
                                    if (!(arrayListA0v instanceof Collection) || !arrayListA0v.isEmpty()) {
                                        Iterator it = arrayListA0v.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (((C52850PuV) it.next()).A00 < 0.0f) {
                                                    C53936QjG c53936QjG = new C53936QjG(c53778Qax2.A01, "normalized_media_track_composition", 0L);
                                                    Iterator itA00 = C53778Qax.A00(c53778Qax2);
                                                    while (itA00.hasNext()) {
                                                        C52891PvD c52891PvDA0W = AbstractC50863Ofy.A0W(itA00);
                                                        C51764P1g c51764P1g = c52891PvDA0W.A03;
                                                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                        if (c51764P1g.A02(timeUnit) >= 0 || c51764P1g.A01(timeUnit) > 0) {
                                                            C52857Pud c52857Pud = c52891PvDA0W.A04;
                                                            C53897QiD c53897QiD = new C53897QiD(c52857Pud.A01);
                                                            c53897QiD.A01 = c52891PvDA0W.A01;
                                                            c53897QiD.A04.A02 = c52857Pud.A02;
                                                            c52891PvDA0W = c53897QiD.A00();
                                                        }
                                                        c53936QjG.A03(c52891PvDA0W);
                                                    }
                                                    c53936QjG.A01(-1.0f);
                                                    c53778Qax3 = new C53778Qax(c53936QjG);
                                                }
                                            }
                                        }
                                    }
                                }
                                try {
                                    File fileA0F = AnonymousClass001.A0F(file, AbstractC10760Rg.A0Z(AbstractC54086QoK.A04(C24750yX.A03(c53778Qax3.A02())), ".mp4"));
                                    if (fileA0F.exists()) {
                                        this.A0D.put(c53778Qax2, fileA0F);
                                    } else {
                                        float f = ((C52850PuV) AnonymousClass001.A0v(c53778Qax3.A06).get(0)).A00;
                                        Iterator itA002 = C53778Qax.A00(c53778Qax3);
                                        C54584RBt c54584RBt = null;
                                        while (itA002.hasNext()) {
                                            C52891PvD c52891PvDA0W2 = AbstractC50863Ofy.A0W(itA002);
                                            try {
                                                InterfaceC56077RvR interfaceC56077RvR = this.A05;
                                                File file2 = c52891PvDA0W2.A04.A01;
                                                if (file2 == null) {
                                                    break loop0;
                                                }
                                                C53733QZw c53733QZwA00 = InterfaceC56077RvR.A00(interfaceC56077RvR, file2);
                                                QSX qsx = qz6.A0E;
                                                if (qsx == null || !qsx.A2G()) {
                                                    C53936QjG c53936QjG2 = new C53936QjG(pfR, 0L);
                                                    c53936QjG2.A03(c52891PvDA0W2);
                                                    c53936QjG2.A01((float) Math.abs(f));
                                                    c53778Qax = new C53778Qax(c53936QjG2);
                                                    interfaceC55735Rna = this.A0B;
                                                } else {
                                                    int iA0C = qsx.A0C();
                                                    TimeUnit timeUnit2 = TimeUnit.MICROSECONDS;
                                                    TimeUnit timeUnit3 = TimeUnit.MILLISECONDS;
                                                    long jConvert = timeUnit2.convert(iA0C, timeUnit3);
                                                    long j = c52891PvDA0W2.A01;
                                                    long jConvert2 = timeUnit2.convert(j, timeUnit3);
                                                    C51764P1g c51764P1g2 = c52891PvDA0W2.A03;
                                                    long jMax = (long) Math.max(0.0d, c51764P1g2.A02(timeUnit2));
                                                    long jA01 = c51764P1g2.A01(timeUnit2);
                                                    if (jA01 >= 0) {
                                                        jConvert2 = jA01;
                                                    }
                                                    double d = jConvert2 - jMax;
                                                    long jMin = (long) Math.min(d, jConvert);
                                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                    int iCeil = (int) Math.ceil(d / jMin);
                                                    for (int i = 0; i < iCeil; i++) {
                                                        long jMin2 = (long) Math.min(jConvert2, r39 + jMin);
                                                        C53897QiD c53897QiD2 = new C53897QiD(c52891PvDA0W2.A04.A01);
                                                        c53897QiD2.A01 = j;
                                                        c53897QiD2.A03 = new C51764P1g(timeUnit2, jMax + (i * jMin), jMin2);
                                                        arrayListA0t.add(c53897QiD2.A00());
                                                    }
                                                    C0XM.A0D(arrayListA0t);
                                                    String str2 = c53778Qax3.A02;
                                                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                    int size = arrayListA0t.size();
                                                    int i2 = 0;
                                                    while (true) {
                                                        if (i2 >= size) {
                                                            break;
                                                        }
                                                        C52891PvD c52891PvD = (C52891PvD) arrayListA0t.get(i2);
                                                        C53936QjG c53936QjG3 = new C53936QjG(pfR, AbstractC10760Rg.A0h(str2, "_split_", i2), 0L);
                                                        c53936QjG3.A03(c52891PvD);
                                                        c53936QjG3.A01((float) Math.abs(f));
                                                        C53778Qax c53778Qax4 = new C53778Qax(c53936QjG3);
                                                        C53763Qaa c53763Qaa = new C53763Qaa();
                                                        c53763Qaa.A04(c53778Qax4);
                                                        QZ6 qz6A00 = A00(c53733QZwA00, new P6C(this.A06, c53778Qax4, this, true), new C54044Qmv(c53763Qaa));
                                                        try {
                                                            File fileA0F2 = AnonymousClass001.A0F(file, AbstractC10760Rg.A0Z(AbstractC54086QoK.A04(C24750yX.A03(c53778Qax4.A02())), ".mp4"));
                                                            if (fileA0F2.exists()) {
                                                                this.A0D.put(c53778Qax4, fileA0F2);
                                                                arrayListA0t2.add(fileA0F2);
                                                            } else {
                                                                Context context = this.A02;
                                                                InterfaceC55918RsM interfaceC55918RsM = this.A09;
                                                                if (interfaceC55918RsM == null) {
                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                }
                                                                InterfaceC55726RnR interfaceC55726RnR = this.A07;
                                                                InterfaceC55877RrW interfaceC55877RrW = this.A08;
                                                                InterfaceC55735Rna interfaceC55735Rna2 = this.A0B;
                                                                C54548RAj c54548RAj = new C54548RAj();
                                                                C54070Qnh c54070Qnh = this.A04;
                                                                C54558RAt c54558RAt = new C54558RAt();
                                                                c54558RAt.A00 = fileA0F2;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                C54557RAs c54557RAs = new C54557RAs(context, new RAA(), c53917Qif, c54548RAj, c54070Qnh, c53733QZwA00, interfaceC56077RvR, c54558RAt, interfaceC55726RnR, interfaceC55877RrW, interfaceC55918RsM, qz6A00, interfaceC55735Rna2);
                                                                if (this.A0G.get()) {
                                                                    arrayListA0t2 = null;
                                                                    break;
                                                                }
                                                                C54539RAa c54539RAaA00 = qnk.A00(c54557RAs);
                                                                List list3 = this.A0F;
                                                                list3.add(c54539RAaA00);
                                                                Iterator it2 = list3.iterator();
                                                                while (it2.hasNext()) {
                                                                    try {
                                                                        ((InterfaceC55873RrS) it2.next()).DLM();
                                                                    } catch (InterruptedException | ExecutionException unused) {
                                                                    }
                                                                }
                                                                list3.clear();
                                                                arrayListA0t2.add(fileA0F2);
                                                            }
                                                            i2++;
                                                        } catch (NoSuchAlgorithmException e) {
                                                            throw new C52313PkT("Error creating hash of mediaTrackComposition", e);
                                                        } catch (JSONException e2) {
                                                            throw new C52313PkT("Error creating hash of mediaTrackComposition", e2);
                                                        }
                                                    }
                                                    if (this.A0G.get()) {
                                                        break loop0;
                                                    }
                                                    if (arrayListA0t2 == null || arrayListA0t2.size() != arrayListA0t.size()) {
                                                        break loop0;
                                                    }
                                                    c53778Qax = AbstractC54083QoE.A08(pfR, arrayListA0t2);
                                                    if (c54584RBt == null) {
                                                        c54584RBt = new C54584RBt(new QYO(), new RBT());
                                                    }
                                                    interfaceC55735Rna = c54584RBt;
                                                }
                                                C53763Qaa c53763Qaa2 = new C53763Qaa();
                                                c53763Qaa2.A04(c53778Qax);
                                                QZ6 qz6A002 = A00(c53733QZwA00, new P6C(qz6.A0B, c53778Qax2, this, false), new C54044Qmv(c53763Qaa2));
                                                Context context2 = this.A02;
                                                InterfaceC55918RsM interfaceC55918RsM2 = this.A09;
                                                if (interfaceC55918RsM2 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                InterfaceC55726RnR interfaceC55726RnR2 = this.A07;
                                                InterfaceC55877RrW interfaceC55877RrW2 = this.A08;
                                                C54548RAj c54548RAj2 = new C54548RAj();
                                                C54070Qnh c54070Qnh2 = this.A04;
                                                C54558RAt c54558RAt2 = new C54558RAt();
                                                c54558RAt2.A00 = fileA0F;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C54557RAs c54557RAs2 = new C54557RAs(context2, new RAA(), c53917Qif, c54548RAj2, c54070Qnh2, c53733QZwA00, interfaceC56077RvR, c54558RAt2, interfaceC55726RnR2, interfaceC55877RrW2, interfaceC55918RsM2, qz6A002, interfaceC55735Rna);
                                                if (this.A0G.get()) {
                                                    break loop0;
                                                }
                                                list.add(qnk.A00(c54557RAs2));
                                            } catch (IOException e3) {
                                                File file3 = c52891PvDA0W2.A04.A01;
                                                if (file3 != null && (name2 = file3.getName()) != null) {
                                                    str = name2;
                                                }
                                                throw new C52313PkT(AbstractC10760Rg.A0Z("Error extracting meta data from ", str), e3);
                                            } catch (NullPointerException e4) {
                                                File file4 = c52891PvDA0W2.A04.A01;
                                                if (file4 != null && (name = file4.getName()) != null) {
                                                    str = name;
                                                }
                                                throw new C52313PkT(AbstractC10760Rg.A0Z("Error extracting meta data from ", str), e4);
                                            }
                                        }
                                    }
                                } catch (NoSuchAlgorithmException e5) {
                                    throw new C52313PkT("Error creating hash of mediaTrackComposition", e5);
                                } catch (JSONException e6) {
                                    throw new C52313PkT("Error creating hash of mediaTrackComposition", e6);
                                }
                            }
                        } else {
                            Iterator it3 = list.iterator();
                            while (it3.hasNext()) {
                                try {
                                    ((InterfaceC55873RrS) it3.next()).DLM();
                                } catch (InterruptedException | ExecutionException unused2) {
                                }
                            }
                            list.clear();
                        }
                    }
                    executorService = this.A01;
                    if (executorService != null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    executorService.shutdown();
                    throw th;
                } catch (IOException e7) {
                    throw new C52313PkT("Unable to create transcode cache folder", e7);
                }
            }
        }
        C54044Qmv c54044Qmv2 = qz6.A0C;
        AbstractC54086QoK.A08(c54044Qmv2);
        C53763Qaa c53763Qaa3 = new C53763Qaa();
        A01(PfR.A05, c53763Qaa3, c54044Qmv2);
        if (!z) {
            A01(PfR.A02, c53763Qaa3, c54044Qmv2);
        }
        C54044Qmv c54044Qmv3 = new C54044Qmv(c53763Qaa3);
        ExecutorService executorService3 = this.A01;
        if (executorService3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        executorService3.shutdown();
        return c54044Qmv3;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03() {
        boolean z;
        List list = this.A0E;
        if (list.isEmpty()) {
            z = this.A0F.isEmpty();
        }
        AtomicBoolean atomicBoolean = this.A0G;
        if (atomicBoolean.get() || z) {
            return;
        }
        atomicBoolean.set(true);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC55873RrS) it.next()).cancel();
        }
        List list2 = this.A0F;
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            ((InterfaceC55873RrS) it2.next()).cancel();
        }
        list.clear();
        list2.clear();
    }
}
