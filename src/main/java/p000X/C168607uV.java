package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadpre.events.events.common.messagelist.MessageListOnDataBoundRendered;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168607uV extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A03;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A04;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A05;
    public C89744Gn A06;
    public C89744Gn A07;
    public C89744Gn A08;
    public C89744Gn A09;
    public C89744Gn A0A;
    public C89744Gn A0B;
    public C89744Gn A0C;
    public C89744Gn A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6BA A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22138AgO A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22147AgX A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C143636nW A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22249AiT A0I;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C168337u4 A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C147666uc A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C144736pJ A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0M;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    public C168607uV() {
        super("ThreadViewGroupSection");
        this.A0N = true;
        this.A0O = true;
        this.A00 = 5;
        this.A01 = 1;
    }

    @NeverInline
    public static void A00(C44101wk c44101wk, AtomicBoolean atomicBoolean, boolean z) {
        C89744Gn c89744Gn;
        atomicBoolean.set(z);
        if (c44101wk.A0V() == null || (c89744Gn = ((C168607uV) c44101wk.A0V()).A08) == null) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        C206659r5 c206659r5 = new C206659r5();
        c206659r5.A00 = boolValueOf;
        c89744Gn.A00(c206659r5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zEquals;
        String str;
        String str2;
        C186278pj c186278pj;
        List listB9h;
        Integer num;
        C89744Gn c89744Gn2;
        switch (c89744Gn.A01) {
            case -1726014645:
                C82803sj c82803sj = (C82803sj) obj;
                Object obj2 = c82803sj.A01;
                Object obj3 = c82803sj.A00;
                if (obj2 != null && obj3 != null) {
                    zEquals = obj2.equals(obj3);
                    break;
                } else {
                    zEquals = false;
                    break;
                }
            case -1669298002:
                C171697zp c171697zp = (C171697zp) obj;
                C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
                Integer num2 = c171697zp.A01;
                long j = c171697zp.A00;
                C24750yX.A0G(c44101wk, 0);
                C24750yX.A0G(num2, 3);
                if (c44101wk.A0V() != null && (c89744Gn2 = ((C168607uV) c44101wk.A0V()).A09) != null) {
                    C171697zp c171697zp2 = new C171697zp();
                    c171697zp2.A01 = num2;
                    c171697zp2.A00 = j;
                    c89744Gn2.A00(c171697zp2);
                    return null;
                }
                return null;
            case 239257522:
                C2QO c2qo = (C2QO) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C44101wk c44101wk2 = (C44101wk) c1gf.A00;
                int i = c2qo.A00;
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) c2qo.A01;
                C168607uV c168607uV = (C168607uV) c4aq;
                InterfaceC22249AiT interfaceC22249AiT = c168607uV.A0I;
                C6BA c6ba = c168607uV.A0E;
                C168337u4 c168337u4 = c168607uV.A0J;
                boolean z = c168607uV.A0O;
                boolean z2 = c168607uV.A0R;
                boolean z3 = c168607uV.A0S;
                C147666uc c147666uc = c168607uV.A0K;
                C24750yX.A0G(c44101wk2, 0);
                C24750yX.A0G(interfaceC22249AiT, 1);
                C24750yX.A0G(c6ba, 2);
                C24750yX.A0G(c168337u4, 3);
                C24750yX.A0G(interfaceC21908AcS, 9);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if (c147666uc != null) {
                    C24750yX.A0G(interfaceC164647mX, 0);
                    boolean z4 = interfaceC164647mX instanceof C5W2;
                    boolean z5 = interfaceC164647mX instanceof C6Fb;
                    if (interfaceC164647mX instanceof C113955Wf) {
                        boolean z6 = C83s.A02((C113955Wf) interfaceC164647mX);
                        if (z5) {
                            num = C0RG.A00;
                        } else if (c147666uc.A00.A16() && ((z4 || z6) && C6EI.A09(interfaceC164647mX))) {
                            num = c147666uc.A02 ? C6EI.A0A(interfaceC164647mX) ? C0RG.A0Y : C0RG.A0N : C0RG.A01;
                        } else if (c147666uc.A01 && ((AbstractC187088rA) interfaceC164647mX).A0F && ((z4 || z6) && c147666uc.A02)) {
                            num = C0RG.A0C;
                        } else {
                            c186278pj = null;
                        }
                        c186278pj = new C186278pj(num, 7);
                    }
                } else {
                    c186278pj = null;
                }
                if (z3) {
                    listB9h = C17700kr.A00;
                } else {
                    listB9h = interfaceC22249AiT.B9h();
                    if (listB9h == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
                C2Q5 c2q5 = new C2Q5();
                C29Y c29y = C29X.A02;
                c2q5.A00 = new C169217vZ(new C29X(new C29X(null, new C61692qy(C0RG.A0C, Boolean.valueOf(z), 2)), new C61692qy(C0RG.A0D, c186278pj, 2)), c44101wk2, c6ba, interfaceC21908AcS, c168337u4, listB9h, i, z2);
                c2q5.A01 = AbstractC90174Ip.A05(C1GE.A03, c44101wk2, C168607uV.class, "ThreadViewGroupSection", null, -1669298002);
                return new C2Q6(c2q5);
            case 1614108033:
                C2QD c2qd = (C2QD) obj;
                InterfaceC21908AcS interfaceC21908AcS2 = (InterfaceC21908AcS) c2qd.A01;
                InterfaceC21908AcS interfaceC21908AcS3 = (InterfaceC21908AcS) c2qd.A00;
                zEquals = false;
                if (interfaceC21908AcS2 != null && interfaceC21908AcS3 != null) {
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) ((C131016Ek) interfaceC21908AcS2).A00;
                    AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) ((C131016Ek) interfaceC21908AcS3).A00;
                    if ((C24750yX.areEqual(abstractC187088rA.A08, abstractC187088rA2.A08) || ((str = abstractC187088rA.A0A) != null && (str2 = abstractC187088rA2.A0A) != null && str.equals(str2))) && abstractC187088rA.A00 == abstractC187088rA2.A00) {
                        C5W1 c5w1 = abstractC187088rA.A03;
                        C5W1 c5w12 = abstractC187088rA2.A03;
                        if (c5w1 == c5w12 || c5w12 == C5W1.A03) {
                            zEquals = true;
                            break;
                        }
                    }
                }
                break;
            default:
                return null;
        }
        return Boolean.valueOf(zEquals);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C168667uc c168667uc = (C168667uc) abstractC64162vT;
        C168667uc c168667uc2 = (C168667uc) abstractC64162vT2;
        c168667uc2.A00 = c168667uc.A00;
        c168667uc2.A02 = c168667uc.A02;
        c168667uc2.A03 = c168667uc.A03;
        c168667uc2.A01 = c168667uc.A01;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        ImmutableList immutableList;
        InterfaceC164647mX interfaceC164647mX;
        String str;
        C89744Gn c89744Gn;
        InterfaceC22249AiT interfaceC22249AiT = this.A0I;
        C144736pJ c144736pJ = this.A0L;
        InterfaceC22138AgO interfaceC22138AgO = this.A0F;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c45201yg, 6);
        C24750yX.A0G(interfaceC22249AiT, 8);
        ThreadKey threadKeyBIw = interfaceC22249AiT.BIw();
        if (threadKeyBIw != null) {
            int iHashCode = threadKeyBIw.hashCode();
            List listB9h = interfaceC22249AiT.B9h();
            if (listB9h != null) {
                listB9h.size();
            }
            List listB9h2 = interfaceC22249AiT.B9h();
            if (listB9h2 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB9h2) {
                    if (((C131016Ek) ((InterfaceC21908AcS) obj)).A00.AzT() == C5W3.A0Z) {
                        arrayList.add(obj);
                    }
                }
                arrayList.size();
            }
            C25W.A01(null, new MessageListOnDataBoundRendered(iHashCode));
        }
        if (c44101wk.A0V() != null && (c89744Gn = ((C168607uV) c44101wk.A0V()).A0B) != null) {
            C170917yR c170917yR = new C170917yR();
            c170917yR.A03 = interfaceC22249AiT;
            c170917yR.A04 = z;
            c170917yR.A00 = i;
            c170917yR.A01 = i2;
            c170917yR.A02 = c45201yg;
            c89744Gn.A00(c170917yR);
        }
        if (z) {
            if (c144736pJ != null) {
                List<InterfaceC21908AcS> listB9h3 = interfaceC22249AiT.B9h();
                synchronized (c144736pJ) {
                    if (listB9h3 != null) {
                        if (!listB9h3.isEmpty()) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int i4 = 0;
                            for (InterfaceC21908AcS interfaceC21908AcS : listB9h3) {
                                int i5 = i4 + 1;
                                Function1 function1 = c144736pJ.A06;
                                InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
                                linkedHashMap.put(function1.invoke(interfaceC164647mX2), Integer.valueOf(i4));
                                C186408pw c186408pw = (C186408pw) interfaceC164647mX2.B09(C1298169g.A00);
                                if (c186408pw != null && (interfaceC164647mX = (InterfaceC164647mX) c186408pw.A00) != null && (interfaceC164647mX instanceof C113935Wc) && C5x9.A03(((C113935Wc) interfaceC164647mX).A03) && (str = (String) c144736pJ.A08.invoke(interfaceC164647mX)) != null) {
                                    C18N.A1N(str, linkedHashMap, i4);
                                }
                                C6EC c6ec = (C6EC) interfaceC164647mX2.B09(C1296068l.A00);
                                if (c6ec != null && (immutableList = c6ec.A02) != null) {
                                    C4GG it = immutableList.iterator();
                                    C24750yX.A0C(it);
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        Integer numValueOf = Integer.valueOf(i4);
                                        Function1 function12 = c144736pJ.A07;
                                        C24750yX.A0F(next);
                                        linkedHashMap.put(function12.invoke(next), numValueOf);
                                    }
                                }
                                i4 = i5;
                            }
                            c144736pJ.A00 = ImmutableMap.copyOf((Map) linkedHashMap);
                            C4B1 c4b1 = c144736pJ.A05;
                            for (String str2 : c4b1.keySet()) {
                                Integer num = (Integer) linkedHashMap.get(str2);
                                if (num != null) {
                                    int iIntValue = num.intValue();
                                    for (C170757y8 c170757y8 : c4b1.AWR(str2)) {
                                        if (iIntValue != c170757y8.A00) {
                                            c170757y8.A00 = iIntValue;
                                            C9HO c9hoA00 = C144736pJ.A00(c144736pJ.A04.A02(), c144736pJ, iIntValue);
                                            if (c9hoA00 != null) {
                                                C170637xv.A01(c170757y8.A01.A00, c9hoA00);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (interfaceC22138AgO != null) {
                interfaceC22138AgO.CHD(interfaceC22249AiT.B9h());
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C168667uc c168667uc = (C168667uc) super.A03;
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        AtomicReference atomicReference2 = new AtomicReference();
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        c168667uc.A01 = atomicBoolean;
        c168667uc.A02 = atomicReference;
        c168667uc.A03 = atomicReference2;
        c168667uc.A00 = atomicBoolean2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0c(C44101wk c44101wk) {
        String str;
        C168667uc c168667uc = (C168667uc) super.A03;
        InterfaceC22249AiT interfaceC22249AiT = this.A0I;
        int i = this.A01;
        AtomicBoolean atomicBoolean = c168667uc.A01;
        AtomicReference atomicReference = c168667uc.A02;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(interfaceC22249AiT, 1);
        C24750yX.A0G(atomicBoolean, 4);
        C24750yX.A0G(atomicReference, 5);
        if (c44101wk.A0V() != null) {
            c44101wk.A0V();
        }
        List listB9h = interfaceC22249AiT.B9h();
        if (listB9h != null) {
            int size = listB9h.size();
            if (i >= size) {
                i = size;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    break;
                }
                InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) listB9h.get(i2);
                C24750yX.A0F(interfaceC21908AcS);
                InterfaceC21908AcS interfaceC21908AcS2 = (InterfaceC21908AcS) atomicReference.get();
                if (interfaceC21908AcS2 != null) {
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                    InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS2).A00;
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                    String str2 = abstractC187088rA.A08;
                    if ((str2.length() > 0 && str2.equals(((AbstractC187088rA) interfaceC164647mX2).A08)) || ((str = abstractC187088rA.A0A) != null && str.equals(((AbstractC187088rA) interfaceC164647mX2).A0A))) {
                        break;
                    }
                    InterfaceC164647mX interfaceC164647mX3 = ((C131016Ek) interfaceC21908AcS).A00;
                    C24750yX.A0C(interfaceC164647mX3);
                    if (C6E4.A02(interfaceC164647mX3) && ((AbstractC187088rA) interfaceC164647mX3).A0F) {
                        atomicReference.set(interfaceC21908AcS);
                        atomicBoolean.set(true);
                        break;
                    }
                    i2 = 1;
                }
            }
        }
        if (atomicBoolean.get()) {
            AbstractC90174Ip.A0I(c44101wk, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        C89744Gn c89744Gn;
        C89744Gn c89744Gn2;
        InterfaceC21908AcS interfaceC21908AcS;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        C168667uc c168667uc = (C168667uc) super.A03;
        FbUserSession fbUserSession = this.A02;
        InterfaceC22249AiT interfaceC22249AiT = this.A0I;
        InterfaceC22147AgX interfaceC22147AgX = this.A0G;
        int i6 = this.A00;
        boolean z = this.A0Q;
        boolean z2 = this.A0N;
        C143636nW c143636nW = this.A0H;
        boolean z3 = this.A0P;
        AtomicBoolean atomicBoolean = c168667uc.A01;
        AtomicReference atomicReference = c168667uc.A03;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(fbUserSession, 6);
        C24750yX.A0G(interfaceC22249AiT, 7);
        C24750yX.A0G(atomicBoolean, 16);
        C24750yX.A0G(atomicReference, 17);
        if (interfaceC22147AgX != null && !z && z2) {
            if (i2 + 1 >= i3 - i6 && interfaceC22249AiT.Awd().Ar7() && interfaceC22147AgX.CrS(interfaceC22249AiT.Awd()) && c44101wk.A0V() != null && (c89744Gn4 = ((C168607uV) c44101wk.A0V()).A0C) != null) {
                C1724883q c1724883q = new C1724883q();
                c1724883q.A00 = interfaceC22249AiT;
                c89744Gn4.A00(c1724883q);
            }
            if (i - 5 <= 0 && interfaceC22249AiT.Awd().Ar6() && z3 && interfaceC22147AgX.CrQ(interfaceC22249AiT.Awd()) && c44101wk.A0V() != null && (c89744Gn3 = ((C168607uV) c44101wk.A0V()).A0C) != null) {
                C1724883q c1724883q2 = new C1724883q();
                c1724883q2.A00 = interfaceC22249AiT;
                c89744Gn3.A00(c1724883q2);
            }
        }
        if (i4 != 0 && i5 + 1 >= i3 && interfaceC22147AgX != null) {
            interfaceC22249AiT.Awd();
        }
        List listB9h = interfaceC22249AiT.B9h();
        InterfaceC21908AcS interfaceC21908AcS2 = (listB9h == null || listB9h.size() <= 0) ? null : (InterfaceC21908AcS) listB9h.get(0);
        if (i4 == 0) {
            atomicBoolean.set(false);
            if (interfaceC21908AcS2 != null && c143636nW != null) {
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS2).A00;
                C130586Cm c130586CmBJ4 = interfaceC22249AiT.BJ4();
                C24750yX.A0C(c130586CmBJ4);
                C24750yX.A0G(interfaceC164647mX, 0);
                String str = ((AbstractC187088rA) interfaceC164647mX).A08;
                if (!C24750yX.areEqual(str, c143636nW.A0A.get())) {
                    boolean z4 = c130586CmBJ4.A00;
                    boolean z5 = c143636nW.A09.get();
                    if (z4) {
                        if (z5) {
                            c143636nW.A0B.set(str);
                        } else {
                            C143636nW.A00(c143636nW.A00, c143636nW, str);
                        }
                    }
                }
            }
        }
        InterfaceC21908AcS interfaceC21908AcS3 = (InterfaceC21908AcS) atomicReference.get();
        List listB9h2 = interfaceC22249AiT.B9h();
        if (listB9h2 != null && listB9h2.size() > i && (interfaceC21908AcS = (InterfaceC21908AcS) listB9h2.get(i)) != null && (interfaceC21908AcS3 == null || ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A02 > ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS3).A00).A02)) {
            atomicReference.getAndSet(interfaceC21908AcS);
            C89744Gn c89744Gn5 = c44101wk.A0V() == null ? null : ((C168607uV) c44101wk.A0V()).A06;
            if (i == 0 && c89744Gn5 != null) {
                InterfaceC164647mX interfaceC164647mX2 = ((C131016Ek) interfaceC21908AcS).A00;
                C170837yG c170837yG = new C170837yG();
                c170837yG.A00 = interfaceC164647mX2;
                c89744Gn5.A00(c170837yG);
            }
            interfaceC21908AcS3 = interfaceC21908AcS;
        }
        if (c44101wk.A0V() != null && (c89744Gn2 = ((C168607uV) c44101wk.A0V()).A07) != null) {
            C170847yH c170847yH = new C170847yH();
            c170847yH.A01 = i;
            c170847yH.A02 = i2;
            c170847yH.A00 = i4;
            c89744Gn2.A00(c170847yH);
        }
        if (interfaceC21908AcS3 == null || interfaceC21908AcS2 == null) {
            return;
        }
        InterfaceC164647mX interfaceC164647mX3 = ((C131016Ek) interfaceC21908AcS2).A00;
        if (interfaceC164647mX3 instanceof C6EX) {
            return;
        }
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX3;
        if (abstractC187088rA.A0F || abstractC187088rA.A02 <= ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS3).A00).A02 || c44101wk.A0V() == null || (c89744Gn = ((C168607uV) c44101wk.A0V()).A0D) == null) {
            return;
        }
        C206629r2 c206629r2 = new C206629r2();
        c206629r2.A00 = interfaceC164647mX3;
        c89744Gn.A00(c206629r2);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0056  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        boolean z;
        C1GB c1gb;
        List listB9h;
        boolean z2;
        boolean z3;
        C89744Gn c89744Gn;
        C168667uc c168667uc = (C168667uc) super.A03;
        FbUserSession fbUserSession = this.A02;
        InterfaceC22249AiT interfaceC22249AiT = this.A0I;
        C168337u4 c168337u4 = this.A0J;
        C1GB c1gb2 = this.A05;
        C1GB c1gb3 = this.A04;
        C1GB c1gb4 = this.A03;
        String str = this.A0M;
        boolean z4 = this.A0U;
        boolean z5 = this.A0T;
        AtomicBoolean atomicBoolean = c168667uc.A00;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC22249AiT, 2);
        C24750yX.A0G(c168337u4, 3);
        C24750yX.A0G(atomicBoolean, 12);
        C45131yY c45131yY = new C45131yY();
        int iAwf = interfaceC22249AiT.Awf();
        int iApc = interfaceC22249AiT.Awd().Apc();
        List listB9h2 = interfaceC22249AiT.B9h();
        if (listB9h2 != null) {
            z = listB9h2.isEmpty();
        }
        boolean z6 = !z;
        boolean zAr6 = interfaceC22249AiT.Awd().Ar6();
        if (!zAr6) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A01.A19(1);
            anonymousClass273A01.A15(0);
            c51502PvA00.A05(anonymousClass273A01.A00);
            c45131yY.A01(c51502PvA00.A01());
        }
        if (c1gb4 != null && !zAr6) {
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            c51502PvA002.A05(c1gb4);
            if (str != null) {
                ((C4DK) c51502PvA002).A00.A07 = str;
            }
            c45131yY.A01(c51502PvA002.A01());
        }
        if (iApc == 1 || (z5 && interfaceC22249AiT.Awd().Ar6())) {
            if (!z) {
                C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
                if (c1gb2 == null) {
                    C1287364s c1287364sA05 = C1287264r.A05(c44101wk);
                    c1287364sA05.A0D();
                    c1gb = c1287364sA05.A01;
                    C24750yX.A0C(c1gb);
                } else {
                    c1gb = c1gb2;
                }
                c51502PvA003.A05(c1gb);
                c45131yY.A01(c51502PvA003.A01());
                if (!interfaceC22249AiT.AZ0().A02) {
                    if (atomicBoolean.get()) {
                        A00(c44101wk, atomicBoolean, false);
                    }
                    C2Q0 c2q0 = new C2Q0();
                    if (listB9h2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c2q0.A05 = listB9h2;
                    C1GE c1ge = C1GE.A02;
                    c2q0.A02 = AbstractC90174Ip.A05(c1ge, c44101wk, C168607uV.class, "ThreadViewGroupSection", null, 239257522);
                    c2q0.A01 = AbstractC90174Ip.A05(c1ge, c44101wk, C168607uV.class, "ThreadViewGroupSection", null, 1614108033);
                    c2q0.A00 = AbstractC90174Ip.A05(c1ge, c44101wk, C168607uV.class, "ThreadViewGroupSection", null, -1726014645);
                    c2q0.A07 = c168337u4.A02;
                    c45131yY.A01(c2q0);
                }
            }
        } else if (!z) {
            if (!interfaceC22249AiT.AZ0().A02) {
            }
        }
        if ((iAwf == 1 || iAwf == 0) && ((listB9h = interfaceC22249AiT.B9h()) == null || listB9h.isEmpty())) {
            z2 = true;
        } else {
            z2 = false;
            if (interfaceC22249AiT.AZ0().A02) {
            }
        }
        if (z4) {
            z3 = interfaceC22249AiT.Awd().Ar7();
        }
        if (z2 || z3) {
            if (interfaceC22249AiT.AZ0().A02 && !atomicBoolean.get()) {
                A00(c44101wk, atomicBoolean, true);
            }
            C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
            if (c1gb2 == null) {
                C1287364s c1287364sA052 = C1287264r.A05(c44101wk);
                if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                    c1287364sA052.A0D();
                }
                c1gb2 = c1287364sA052.A01;
                C24750yX.A0C(c1gb2);
            }
            c51502PvA004.A05(c1gb2);
            c45131yY.A01(c51502PvA004.A01());
        }
        if (c1gb3 != null) {
            C51502Pv c51502PvA005 = C2Pu.A00(c44101wk);
            c51502PvA005.A05(c1gb3);
            c45131yY.A01(c51502PvA005.A01());
        }
        if (iAwf != 2 || !z) {
            AbstractC90174Ip.A0L(c44101wk, (iAwf == 0 || iAwf == 1) ? C0RG.A01 : C0RG.A0C, interfaceC22249AiT.AmZ(), !z6);
        }
        if (c44101wk.A0V() != null && (c89744Gn = ((C168607uV) c44101wk.A0V()).A0A) != null) {
            C168697ug c168697ug = new C168697ug();
            c168697ug.A00 = interfaceC22249AiT;
            c89744Gn.A00(c168697ug);
        }
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C168667uc();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C168607uV c168607uV = (C168607uV) super.A0k(z);
        C1GB c1gb = c168607uV.A03;
        c168607uV.A03 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c168607uV.A04;
        c168607uV.A04 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c168607uV.A05;
        c168607uV.A05 = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        if (!z) {
            ((AbstractC874845h) c168607uV).A03 = new C168667uc();
        }
        return c168607uV;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C168607uV c168607uV = (C168607uV) abstractC874845h;
                if (this.A0N == c168607uV.A0N) {
                    C143636nW c143636nW = this.A0H;
                    C143636nW c143636nW2 = c168607uV.A0H;
                    if (c143636nW != null) {
                        if (c143636nW.equals(c143636nW2)) {
                        }
                    } else if (c143636nW2 != null) {
                        return false;
                    }
                    if (this.A0O == c168607uV.A0O) {
                        FbUserSession fbUserSession = this.A02;
                        FbUserSession fbUserSession2 = c168607uV.A02;
                        if (fbUserSession != null) {
                            if (!fbUserSession.equals(fbUserSession2)) {
                                return false;
                            }
                        } else if (fbUserSession2 != null) {
                            return false;
                        }
                        C1GB c1gb = this.A03;
                        C1GB c1gb2 = c168607uV.A03;
                        if (c1gb != null) {
                            if (!C82753sd.A05(c1gb, c1gb2, z)) {
                                return false;
                            }
                        } else if (c1gb2 != null) {
                            return false;
                        }
                        String str = this.A0M;
                        String str2 = c168607uV.A0M;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        if (this.A0P == c168607uV.A0P) {
                            C144736pJ c144736pJ = this.A0L;
                            C144736pJ c144736pJ2 = c168607uV.A0L;
                            if (c144736pJ != null) {
                                if (!c144736pJ.equals(c144736pJ2)) {
                                    return false;
                                }
                            } else if (c144736pJ2 != null) {
                                return false;
                            }
                            C1GB c1gb3 = this.A04;
                            C1GB c1gb4 = c168607uV.A04;
                            if (c1gb3 != null) {
                                if (!C82753sd.A05(c1gb3, c1gb4, z)) {
                                    return false;
                                }
                            } else if (c1gb4 != null) {
                                return false;
                            }
                            C1GB c1gb5 = this.A05;
                            C1GB c1gb6 = c168607uV.A05;
                            if (c1gb5 != null) {
                                if (!C82753sd.A05(c1gb5, c1gb6, z)) {
                                    return false;
                                }
                            } else if (c1gb6 != null) {
                                return false;
                            }
                            InterfaceC22138AgO interfaceC22138AgO = this.A0F;
                            InterfaceC22138AgO interfaceC22138AgO2 = c168607uV.A0F;
                            if (interfaceC22138AgO != null) {
                                if (!interfaceC22138AgO.equals(interfaceC22138AgO2)) {
                                    return false;
                                }
                            } else if (interfaceC22138AgO2 != null) {
                                return false;
                            }
                            InterfaceC22147AgX interfaceC22147AgX = this.A0G;
                            InterfaceC22147AgX interfaceC22147AgX2 = c168607uV.A0G;
                            if (interfaceC22147AgX != null) {
                                if (!interfaceC22147AgX.equals(interfaceC22147AgX2)) {
                                    return false;
                                }
                            } else if (interfaceC22147AgX2 != null) {
                                return false;
                            }
                            InterfaceC22249AiT interfaceC22249AiT = this.A0I;
                            InterfaceC22249AiT interfaceC22249AiT2 = c168607uV.A0I;
                            if (interfaceC22249AiT != null) {
                                if (!interfaceC22249AiT.equals(interfaceC22249AiT2)) {
                                    return false;
                                }
                            } else if (interfaceC22249AiT2 != null) {
                                return false;
                            }
                            if (this.A00 == c168607uV.A00) {
                                C168337u4 c168337u4 = this.A0J;
                                C168337u4 c168337u42 = c168607uV.A0J;
                                if (c168337u4 != null) {
                                    if (!c168337u4.equals(c168337u42)) {
                                        return false;
                                    }
                                } else if (c168337u42 != null) {
                                    return false;
                                }
                                if (this.A0Q == c168607uV.A0Q && this.A01 == c168607uV.A01 && this.A0R == c168607uV.A0R && this.A0S == c168607uV.A0S && this.A0T == c168607uV.A0T && this.A0U == c168607uV.A0U) {
                                    C147666uc c147666uc = this.A0K;
                                    C147666uc c147666uc2 = c168607uV.A0K;
                                    if (c147666uc != null) {
                                        if (!c147666uc.equals(c147666uc2)) {
                                            return false;
                                        }
                                    } else if (c147666uc2 != null) {
                                        return false;
                                    }
                                    C6BA c6ba = this.A0E;
                                    C6BA c6ba2 = c168607uV.A0E;
                                    if (c6ba != null) {
                                        if (!c6ba.equals(c6ba2)) {
                                            return false;
                                        }
                                    } else if (c6ba2 != null) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
