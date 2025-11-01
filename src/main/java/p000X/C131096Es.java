package p000X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.6Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131096Es implements Iterator, C0SI {
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final C131086Er A08;
    public final ImmutableList A09;
    public final ImmutableList A0A;
    public final ArrayList A0B;
    public final Iterator A0C;
    public final Set A0D;

    public C131096Es(C6CN c6cn, C131086Er c131086Er, Iterator it) {
        C24750yX.A0G(it, 2);
        this.A0C = it;
        this.A08 = c131086Er;
        this.A09 = c6cn.A01;
        this.A0A = c6cn.A02;
        ImmutableList immutableList = c6cn.A00;
        HashSet hashSet = new HashSet();
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            hashSet.add(((C5W0) it2.next()).A06);
        }
        this.A0D = hashSet;
        this.A0B = new ArrayList();
        immutableList.isEmpty();
        this.A02 = Long.MIN_VALUE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A0C.hasNext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0125  */
    @Override // java.util.Iterator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object next() {
        InterfaceC21907AcR interfaceC21907AcR;
        InterfaceC118405he c186258ph;
        C139006fA c139006fA;
        boolean z;
        InterfaceC164647mX interfaceC164647mXDJ7 = (InterfaceC164647mX) this.A0C.next();
        if ((interfaceC164647mXDJ7 instanceof C6EX) || (interfaceC164647mXDJ7 instanceof C130856Dp) || (interfaceC164647mXDJ7 instanceof C6EM)) {
            return interfaceC164647mXDJ7;
        }
        if (!C6EI.A0H(interfaceC164647mXDJ7)) {
            boolean z2 = true;
            if (this.A06) {
                z = false;
            } else {
                this.A06 = true;
                z = true;
            }
            if (this.A07 || ((AbstractC187088rA) interfaceC164647mXDJ7).A0F) {
                z2 = false;
            } else {
                this.A07 = true;
            }
            if (z || z2) {
                interfaceC164647mXDJ7 = interfaceC164647mXDJ7.A6k(C131106Et.A00, new C186258ph(z, z2, 0));
            }
        }
        if (interfaceC164647mXDJ7 instanceof C113955Wf) {
            C113955Wf c113955Wf = (C113955Wf) interfaceC164647mXDJ7;
            InterfaceC22064Af0 interfaceC22064Af0 = c113955Wf.A06;
            Integer num = null;
            if ((interfaceC22064Af0 instanceof C139006fA) && (c139006fA = (C139006fA) interfaceC22064Af0) != null) {
                num = c139006fA.A02;
            }
            C186228pe c186228pe = (C186228pe) c113955Wf.B09(C1295168c.A00);
            if ((num == C0RG.A0C || num == C0RG.A0N || (c186228pe != null && c186228pe.A00 == 2009)) && !this.A03 && !((AbstractC187088rA) c113955Wf).A0F) {
                this.A03 = true;
                return c113955Wf.A6k(C139946gk.A00, C152247Ah.A00);
            }
        }
        C131086Er c131086Er = this.A08;
        C24750yX.A0G(interfaceC164647mXDJ7, 0);
        Set set = c131086Er.A00;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mXDJ7;
        C2ZY c2zy = abstractC187088rA.A04;
        if (!set.contains(c2zy)) {
            if (!abstractC187088rA.A0F) {
                long j = this.A02;
                long j2 = abstractC187088rA.A02;
                if (j < j2) {
                    this.A02 = j2;
                }
            }
            C186248pg c186248pg = (C186248pg) interfaceC164647mXDJ7.B09(C1299269r.A00);
            if (c186248pg == null || !c186248pg.A00) {
                int i = this.A01;
                ImmutableList immutableList = this.A0A;
                int size = immutableList.size();
                int i2 = 0;
                while (true) {
                    int i3 = this.A01;
                    if (i3 >= size) {
                        break;
                    }
                    C5W0 c5w0 = (C5W0) immutableList.get(i3);
                    String str = c5w0.A06;
                    String str2 = abstractC187088rA.A05.A06;
                    if (C24750yX.areEqual(str, str2) && this.A0D.remove(str2)) {
                        ArrayList arrayList = this.A0B;
                        String str3 = c5w0.A08;
                        if ((str3 == null || str3.length() == 0) && ((str3 = c5w0.A0A) == null || str3.length() == 0)) {
                            str3 = c5w0.A07;
                            C24750yX.A0F(str3);
                        }
                        if (arrayList.add(str3)) {
                        }
                        this.A01++;
                    } else {
                        long j3 = c5w0.A02;
                        long j4 = abstractC187088rA.A02;
                        if (j3 >= j4 && this.A0D.remove(str)) {
                            ArrayList arrayList2 = this.A0B;
                            String str4 = c5w0.A08;
                            if ((str4 == null || str4.length() == 0) && ((str4 = c5w0.A0A) == null || str4.length() == 0)) {
                                str4 = c5w0.A07;
                                C24750yX.A0F(str4);
                            }
                            if (arrayList2.add(str4)) {
                                i2++;
                            }
                            this.A01++;
                        }
                        if (j3 < j4) {
                            break;
                        }
                        this.A01++;
                    }
                }
                if (i2 > 0) {
                    C2ZY c2zy2 = C2ZY.A06;
                    ImmutableList immutableListSubList = immutableList.subList(i, this.A01);
                    C24750yX.A0C(immutableListSubList);
                    C02M.A05("AbstractMessage.updateSendState", 573453235);
                    try {
                        if (immutableListSubList.isEmpty()) {
                            C18960nH.A0G("AbstractMessage", "Attempting to set an invalid send state of SEEN but with no seenParticipants");
                        }
                        AbstractC187598s8 abstractC187598s8A05 = abstractC187088rA.A05();
                        abstractC187598s8A05.A04 = c2zy2;
                        abstractC187598s8A05.A04(immutableListSubList);
                        interfaceC164647mXDJ7 = abstractC187598s8A05.A00();
                        C02M.A00(-891731652);
                    } catch (Throwable th) {
                        C02M.A00(-1078926153);
                        throw th;
                    }
                } else {
                    if (this.A01 > 0) {
                        interfaceC164647mXDJ7 = interfaceC164647mXDJ7.DJ7(c131086Er.A01 ? C2ZY.A06 : C2ZY.A05);
                    }
                    if (this.A00 == 0) {
                        ImmutableList immutableList2 = this.A09;
                        int size2 = immutableList2.size();
                        while (true) {
                            int i4 = this.A00;
                            if (i4 >= size2 || ((C5W0) immutableList2.get(i4)).A00 < abstractC187088rA.A02) {
                                break;
                            }
                            this.A00++;
                        }
                    }
                    interfaceC164647mXDJ7 = interfaceC164647mXDJ7.DJ7(this.A00 <= 0 ? C2ZY.A02 : C2ZY.A08);
                    if (!this.A05) {
                        return interfaceC164647mXDJ7;
                    }
                    this.A05 = true;
                    interfaceC21907AcR = C131026El.A00;
                    c186258ph = new C186258ph(false, true, 1);
                }
                ArrayList arrayList3 = this.A0B;
                List listA0m = AbstractC12100Xa.A0m(arrayList3);
                boolean z3 = arrayList3.size() == immutableList.size();
                C24750yX.A0G(interfaceC164647mXDJ7, 2);
                if (c131086Er.A01 || listA0m.isEmpty()) {
                    return interfaceC164647mXDJ7;
                }
                interfaceC21907AcR = C139776gS.A00;
                c186258ph = new C139786gT(listA0m, z3);
            } else {
                if (this.A00 == 0) {
                }
                interfaceC164647mXDJ7 = interfaceC164647mXDJ7.DJ7(this.A00 <= 0 ? C2ZY.A02 : C2ZY.A08);
                if (!this.A05) {
                }
            }
        } else {
            if (c2zy != C2ZY.A07 || this.A04) {
                return interfaceC164647mXDJ7;
            }
            this.A04 = true;
            interfaceC21907AcR = C131026El.A00;
            c186258ph = new C186258ph(true, false, 1);
        }
        return interfaceC164647mXDJ7.A6k(interfaceC21907AcR, c186258ph);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0q(AnonymousClass000.A00(11));
    }
}
