package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes7.dex */
public final class GnI implements HNG {

    /* renamed from: $t */
    public final int f1879$t;
    public final Object A00;

    public GnI(Object obj, int i) {
        this.f1879$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x008d  */
    @Override // p000X.HNG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bwj(ImmutableList immutableList) {
        Long l;
        InterfaceC43091uq interfaceC43091uq;
        C33895Fxk c33895Fxk;
        Integer numA0e;
        C32163F3b c32163F3b;
        C33897Fxm c33897Fxm;
        switch (this.f1879$t) {
            case 2:
                C32163F3b c32163F3b2 = (C32163F3b) this.A00;
                ((F3Z) c32163F3b2).A02 = C18O.A1U(immutableList.size(), 10);
                Integer num = c32163F3b2.A04;
                c32163F3b2.A04 = Integer.valueOf((num != null ? num.intValue() : 0) + immutableList.size());
                c33895Fxk = c32163F3b2.A03;
                c32163F3b = c32163F3b2;
                if (c33895Fxk != null) {
                    C32162F3a c32162F3a = c33895Fxk.A00;
                    C32163F3b c32163F3b3 = c32162F3a.A06;
                    boolean z = true;
                    if (c32163F3b3 != null && ((F3Z) c32163F3b3).A01 && !((F3Z) c32162F3a.A04).A02 && !((F3Z) c32163F3b3).A02) {
                        z = false;
                    }
                    c32162F3a.A0A = z;
                    if (immutableList.isEmpty() && c32162F3a.A06 == null) {
                        ThreadSummary threadSummary = c32162F3a.A02;
                        String strA0n = AbstractC93744aC.A0n(threadSummary.A0i);
                        if (!threadSummary.A2M) {
                            C41331rM.A07(c32162F3a.A00, new Gn9(c32162F3a), C18O.A0c(strA0n));
                        }
                    } else {
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A10(((AbstractC34230GDr) c32162F3a).A00, immutableList));
                        ((AbstractC34230GDr) c32162F3a).A00 = immutableListCopyOf;
                        c32162F3a.A0B = false;
                        C33897Fxm c33897Fxm2 = c32162F3a.A07;
                        C24750yX.A0G(immutableListCopyOf, 0);
                        EWE ewe = c33897Fxm2.A00;
                        List list = ewe.A0M;
                        list.clear();
                        list.addAll(immutableListCopyOf);
                        EWE.A03(ewe);
                    }
                    C273418w.A0G(c32162F3a.A01);
                    if (C18N.A1X(AbstractC93734aB.A0o(c32162F3a.A00, 0), 72343123464103504L)) {
                        c32162F3a.A0B = false;
                    }
                }
                c33897Fxm = ((F3Z) c32163F3b).A00;
                if (c33897Fxm == null) {
                    ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) AbstractC12100Xa.A10(((AbstractC34230GDr) c32163F3b).A00, immutableList));
                    ((AbstractC34230GDr) c32163F3b).A00 = immutableListCopyOf2;
                    ((F3Z) c32163F3b).A03 = false;
                    ((F3Z) c32163F3b).A03 = false;
                    C24750yX.A0G(immutableListCopyOf2, 0);
                    EWE ewe2 = c33897Fxm.A00;
                    List list2 = ewe2.A0M;
                    list2.clear();
                    list2.addAll(immutableListCopyOf2);
                    EWE.A03(ewe2);
                    break;
                }
                break;
            case 3:
                C35418Gri c35418Gri = (C35418Gri) this.A00;
                c35418Gri.A01 = C18O.A1U(immutableList.size(), 10);
                if (!immutableList.isEmpty()) {
                    boolean z2 = c35418Gri.A04;
                    long jLongValue = Long.MAX_VALUE;
                    MessageSearchMessageModel messageSearchMessageModel = (MessageSearchMessageModel) AbstractC12100Xa.A0W(immutableList);
                    if (z2) {
                        if (messageSearchMessageModel != null) {
                            l = messageSearchMessageModel.A06;
                            if (l != null) {
                                jLongValue = l.longValue();
                            }
                        }
                        c35418Gri.A00 = jLongValue;
                        interfaceC43091uq = c35418Gri.A03;
                    } else {
                        if (messageSearchMessageModel != null) {
                            l = messageSearchMessageModel.A05;
                            if (l != null) {
                            }
                        }
                        c35418Gri.A00 = jLongValue;
                        interfaceC43091uq = c35418Gri.A03;
                    }
                    interfaceC43091uq.DGA(immutableList);
                    break;
                }
                break;
            case 4:
                C35419Grj c35419Grj = (C35419Grj) this.A00;
                int iIntValue = 0;
                c35419Grj.A01 = C18O.A1U(immutableList.size(), 10);
                String str = c35419Grj.A00;
                if (str != null && (numA0e = AbstractC18180ln.A0e(str)) != null) {
                    iIntValue = numA0e.intValue();
                }
                c35419Grj.A00 = String.valueOf(iIntValue + immutableList.size());
                interfaceC43091uq = c35419Grj.A03;
                interfaceC43091uq.DGA(immutableList);
                break;
            default:
                C32164F3c c32164F3c = (C32164F3c) this.A00;
                ((F3Z) c32164F3c).A02 = C18O.A1U(immutableList.size(), 10);
                immutableList.size();
                if (!immutableList.isEmpty()) {
                    boolean z3 = c32164F3c.A07;
                    Long l2 = null;
                    MessageSearchMessageModel messageSearchMessageModel2 = (MessageSearchMessageModel) AbstractC12100Xa.A0W(immutableList);
                    if (z3) {
                        if (messageSearchMessageModel2 != null) {
                            l2 = messageSearchMessageModel2.A06;
                        }
                    } else if (messageSearchMessageModel2 != null) {
                        l2 = messageSearchMessageModel2.A05;
                    }
                    c32164F3c.A04 = l2;
                }
                c33895Fxk = c32164F3c.A03;
                c32163F3b = c32164F3c;
                if (c33895Fxk != null) {
                }
                c33897Fxm = ((F3Z) c32163F3b).A00;
                if (c33897Fxm == null) {
                }
                break;
        }
    }
}
