package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qae, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53766Qae {
    public static final RWr A06;
    public static final RWr A07;
    public long A00;
    public final List A01;
    public final Queue A02;
    public final long A03;
    public final QSX A04;
    public final Set A05;

    static {
        RWr rWr = new RWr();
        rWr.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = rWr;
        RWr rWr2 = new RWr();
        rWr2.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06 = rWr2;
    }

    public AbstractC53766Qae(QSX qsx, Map map, long j) {
        C24750yX.A0G(qsx, 3);
        this.A01 = AnonymousClass001.A0t();
        this.A02 = new PriorityQueue(16, A07);
        this.A00 = Long.MAX_VALUE;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            C51764P1g c51764P1g = (C51764P1g) entryA13.getValue();
            List list = this.A01;
            C18P.A1I(strA0j, c51764P1g);
            C52858Pue c52858Pue = new C52858Pue();
            c52858Pue.A01 = strA0j;
            c52858Pue.A00 = c51764P1g;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c52858Pue);
        }
        this.A03 = TimeUnit.MILLISECONDS.toMicros(j);
        this.A05 = AnonymousClass001.A0x();
        this.A04 = qsx;
    }

    private void A02(String str) {
        Map map;
        if (this instanceof C51852P6j) {
            C51852P6j c51852P6j = (C51852P6j) this;
            C24750yX.A0G(str, 0);
            InterfaceC55728RnT interfaceC55728RnT = c51852P6j.A00;
            Object obj = c51852P6j.A02.get(str);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            interfaceC55728RnT.CDx((C52606PqD) obj, str);
            return;
        }
        if (this instanceof C51851P6i) {
            C51851P6i c51851P6i = (C51851P6i) this;
            if (c51851P6i.f3120$t != 0) {
                C24750yX.A0G(str, 0);
                ((InterfaceC55730RnV) c51851P6i.A00).CET(str);
                return;
            }
            C24750yX.A0G(str, 0);
            C54033Qme c54033Qme = (C54033Qme) c51851P6i.A01;
            Object obj2 = ((Map) c51851P6i.A00).get(str);
            if (obj2 == null) {
                throw AnonymousClass001.A0O();
            }
            C52549PpI c52549PpI = (C52549PpI) obj2;
            String str2 = c52549PpI.A02;
            boolean zAreEqual = C24750yX.areEqual(str2, "-1");
            QOL qol = c54033Qme.A0F;
            if (zAreEqual) {
                MediaEffect mediaEffect = c52549PpI.A01;
                C24750yX.A0G(mediaEffect, 0);
                qol.A01.CoW(mediaEffect);
            } else {
                MediaEffect mediaEffect2 = c52549PpI.A01;
                C18O.A1K(str2, 0, mediaEffect2);
                qol.A01.CoY(mediaEffect2, str2);
            }
            map = c54033Qme.A0K;
            if (map.get(str2) == null) {
                return;
            }
        } else {
            C24750yX.A0G(str, 0);
            C54033Qme c54033Qme2 = ((C51850P6h) this).A00;
            c54033Qme2.A0F.A01.AOV(str);
            map = c54033Qme2.A0K;
        }
        map.remove(str);
    }

    private void A03(String str) {
        if ((this instanceof C51851P6i) || !(this instanceof C51850P6h)) {
            return;
        }
        C24750yX.A0G(str, 0);
        C54033Qme c54033Qme = ((C51850P6h) this).A00;
        Object objRemove = c54033Qme.A0L.remove(str);
        if (objRemove != null) {
            List list = c54033Qme.A0J;
            Future futureSubmit = c54033Qme.A0N.submit(new CallableC51116OkM(c54033Qme, objRemove, 16));
            C24750yX.A0C(futureSubmit);
            list.add(futureSubmit);
        }
    }

    public final void A00() {
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            String str = ((C52858Pue) it.next()).A01;
            A02(str);
            A03(str);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022e, code lost:
    
        p000X.C24750yX.A0G(r6, 0);
        r3 = ((p000X.C51850P6h) r26).A00;
        r3.A0F.A01.AQh(r6);
        r3.A0K.put(r6, p000X.C18N.A10());
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x024c, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0251, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0252, code lost:
    
        p000X.C0VB.A02(r11, r5);
        r3 = r11.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x025d, code lost:
    
        if (r3.hasNext() == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x025f, code lost:
    
        A03(((p000X.C52858Pue) r3.next()).A01);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x026b, code lost:
    
        r14.removeAll(r11);
        r26.A00 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0270, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0106, code lost:
    
        r13 = p000X.AnonymousClass001.A0t();
        r11 = p000X.AnonymousClass001.A0t();
        r12 = p000X.AnonymousClass001.A0t();
        r14 = r26.A05;
        r19 = r14.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011c, code lost:
    
        if (r19.hasNext() == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011e, code lost:
    
        r10 = (p000X.C52858Pue) r19.next();
        r2 = r10.A00;
        r9 = java.util.concurrent.TimeUnit.MICROSECONDS;
        r7 = new p000X.C51764P1g(r9, (long) java.lang.Math.max(0.0d, r2.A02(r9)), r10.A00());
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014d, code lost:
    
        if (r7.A05(r9, r27, r26.A04.A2H()) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0151, code lost:
    
        if (r10.A02 == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0153, code lost:
    
        r12.add(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0156, code lost:
    
        r2 = r26.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0160, code lost:
    
        if ((r27 - r2) > r7.A01(r9)) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016a, code lost:
    
        if ((r2 + r27) >= r7.A02(r9)) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x016c, code lost:
    
        r11.add(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0172, code lost:
    
        if (r10.A02 != false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0174, code lost:
    
        r13.add(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0178, code lost:
    
        r5 = p000X.AbstractC53766Qae.A06;
        p000X.C0VB.A02(r12, r5);
        r6 = r12.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0185, code lost:
    
        if (r6.hasNext() == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0187, code lost:
    
        r3 = (p000X.C52858Pue) r6.next();
        r3.A02 = false;
        A02(r3.A01);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0196, code lost:
    
        p000X.C0VB.A02(r13, p000X.AbstractC53766Qae.A07);
        r12 = r13.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a3, code lost:
    
        if (r12.hasNext() == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a5, code lost:
    
        r3 = (p000X.C52858Pue) r12.next();
        r3.A02 = true;
        r6 = r3.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b3, code lost:
    
        if ((r26 instanceof p000X.C51852P6j) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b5, code lost:
    
        r7 = (p000X.C51852P6j) r26;
        p000X.C24750yX.A0G(r6, 0);
        r3 = r7.A01;
        r2 = r7.A02.get(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01c3, code lost:
    
        if (r2 == null) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c5, code lost:
    
        r3.CDy((p000X.C52606PqD) r2, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01cd, code lost:
    
        if ((r26 instanceof p000X.C51851P6i) == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cf, code lost:
    
        r7 = (p000X.C51851P6i) r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d3, code lost:
    
        if (r7.f3120$t == 0) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d5, code lost:
    
        p000X.C24750yX.A0G(r6, 0);
        ((p000X.InterfaceC55731RnW) r7.A01).CEU(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e1, code lost:
    
        p000X.C24750yX.A0G(r6, 0);
        r9 = (p000X.C54033Qme) r7.A01;
        r8 = ((java.util.Map) r7.A00).get(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f1, code lost:
    
        if (r8 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f3, code lost:
    
        r8 = (p000X.C52549PpI) r8;
        r7 = r8.A02;
        r3 = p000X.C24750yX.areEqual(r7, "-1");
        r2 = r9.A0F;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ff, code lost:
    
        if (r3 == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0201, code lost:
    
        r3 = r8.A01;
        p000X.C24750yX.A0G(r3, 0);
        r2.A01.A5h(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x020b, code lost:
    
        r3 = r9.A0K;
        r2 = p000X.C18N.A12(r7, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0211, code lost:
    
        if (r2 != null) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0213, code lost:
    
        r2 = p000X.C18N.A10();
        r2.put(r6, r8);
        r3.put(r7, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021e, code lost:
    
        r3 = r8.A01;
        p000X.C18O.A1K(r7, 0, r3);
        r2.A01.A5i(r3, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0229, code lost:
    
        r2.put(r6, r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(long j) {
        boolean z;
        if (j < this.A00) {
            Queue queue = this.A02;
            queue.clear();
            queue.addAll(this.A01);
        }
        while (true) {
            Queue queue2 = this.A02;
            if (queue2.isEmpty()) {
                break;
            }
            long j2 = this.A03 + j;
            if (queue2.peek() == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (j2 < ((long) Math.max(0.0d, ((C52858Pue) r2).A00.A02(TimeUnit.MICROSECONDS)))) {
                break;
            }
            Object objPoll = queue2.poll();
            if (objPoll == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C52858Pue c52858Pue = (C52858Pue) objPoll;
            if (j < c52858Pue.A00()) {
                Set set = this.A05;
                if (set.contains(c52858Pue)) {
                    continue;
                } else {
                    set.add(c52858Pue);
                    String str = c52858Pue.A01;
                    if (!(this instanceof C51851P6i) && (this instanceof C51850P6h)) {
                        C24750yX.A0G(str, 0);
                        C54033Qme c54033Qme = ((C51850P6h) this).A00;
                        C54044Qmv c54044Qmv = c54033Qme.A08.A0C;
                        if (c54044Qmv == null) {
                            throw AnonymousClass001.A0O();
                        }
                        Map map = c54033Qme.A0M;
                        if (!map.containsKey(str)) {
                            InterfaceC56077RvR interfaceC56077RvR = c54033Qme.A0G;
                            boolean zA2I = c54033Qme.A08.A0E.A2I();
                            C53778Qax c53778QaxA08 = c54044Qmv.A08(PfR.A02, str);
                            if (c53778QaxA08 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Iterator itA00 = C53778Qax.A00(c53778QaxA08);
                            while (itA00.hasNext()) {
                                C52891PvD c52891PvDA0W = AbstractC50863Ofy.A0W(itA00);
                                if (!c52891PvDA0W.A04(zA2I)) {
                                    try {
                                        File file = c52891PvDA0W.A04.A01;
                                        if (file == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C53733QZw c53733QZwA00 = InterfaceC56077RvR.A00(interfaceC56077RvR, file);
                                        if (c53733QZwA00 == null || c53733QZwA00.A0M) {
                                            z = true;
                                            break;
                                        }
                                    } catch (Exception e) {
                                        AbstractC19000nL.A04("MediaCompositionUtil", "Failed to extract media metadata", e);
                                        z = true;
                                    }
                                }
                            }
                            z = false;
                            C18N.A1O(str, z, map);
                        }
                        Boolean bool = false;
                        if (!bool.equals(map.get(str))) {
                            c54033Qme.A0L.put(str, c54033Qme.A0N.submit(new CallableC55037RXz(c54044Qmv, c54033Qme, str, c54044Qmv.A05(PfR.A02, str), 3)));
                        }
                    }
                }
            }
        }
    }
}
