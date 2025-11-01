package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22391Akr implements C48Y {

    /* renamed from: $t */
    public final int f871$t;
    public final Object A00;

    @NeverInline
    public C22391Akr(Object obj, int i) {
        this.f871$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        C0WC c0wc;
        Object c463522c;
        Object next;
        Boolean bool;
        switch (this.f871$t) {
            case 0:
                CP8 cp8 = (CP8) obj;
                if (cp8 instanceof C93844aN) {
                    Object obj2 = ((C93844aN) cp8).A00;
                    c0wc = ((C21y) this.A00).A0G;
                    c463522c = new C463522c(obj2);
                } else {
                    C18960nH.A0E("EncryptedBackupStatusRepository", "failed to read opt out status");
                    c0wc = ((C21y) this.A00).A0G;
                    c463522c = C28106DMc.A00;
                }
                c0wc.D60(c463522c);
                break;
            case 1:
                CP8 cp82 = (CP8) obj;
                C469124m c469124m = (C469124m) this.A00;
                CSU csu = null;
                c469124m.A02 = null;
                if (cp82 instanceof C93844aN) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    List<CZH> list = ((C26063CQg) ((C93844aN) cp82).A00).A00;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((CZH) next).A00 == CLS.A06) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    CZH czh = (CZH) next;
                    if (czh != null) {
                        String str = czh.A03;
                        csu = null;
                        if (str != null) {
                            List listA0w = C18O.A0w(str, ":", 0);
                            if (listA0w.size() == 2) {
                                String strA0w = C18N.A0w(listA0w, 0);
                                String strA0w2 = C18N.A0w(listA0w, 1);
                                C24750yX.A0G(strA0w, 1);
                                C24750yX.A0G(strA0w2, 2);
                                csu = new CSU();
                                csu.A00 = strA0w;
                                csu.A01 = strA0w2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                        }
                    }
                    c469124m.A00 = csu;
                    for (CZH czh2 : list) {
                        Set set = CLS.A01;
                        CLS cls = czh2.A00;
                        if (set.contains(cls)) {
                            hashSetA0x.add(cls);
                        }
                        if (cls == CLS.A08) {
                            c469124m.A02 = czh2.A05;
                            c469124m.A01 = czh2.A01;
                        }
                    }
                    C29970E3l c29970E3l = new C29970E3l(33, hashSetA0x, c469124m);
                    if (AbstractC22357AkI.A0V(c469124m.A06).A0C()) {
                        C5LH c5lh = (C5LH) C273418w.A0D(c469124m.A08);
                        C22I c22iA00 = C22I.A00();
                        C22C c22c = c5lh.A00;
                        C22388Ako c22388AkoA00 = C22388Ako.A00(c22iA00, 8);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22388AkoA00);
                        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, new C56232Ryg(c22c, mailboxFutureImplA06, 12));
                        C27992DHo.A00(c22iA00, c29970E3l, c469124m, 21);
                        break;
                    } else {
                        c29970E3l.invoke(C18N.A0g());
                        break;
                    }
                } else {
                    AbstractC22357AkI.A0G(c469124m.A07).A01(c469124m.A04, C2t.A00);
                    break;
                }
            default:
                Optional optional = (Optional) obj;
                if (optional == null || (bool = (Boolean) optional.orNull()) == null || !bool.booleanValue()) {
                    C22H c22h = (C22H) this.A00;
                    C18960nH.A0E("TableDropFlagManager", "detected table drop - set Table drop flag");
                    AbstractC22354AkF.A1X(C273418w.A0A(c22h.A00), AbstractC93754aD.A0a(c22h.A02, C1DM.A6b), true);
                    C18960nH.A0E("TableDropFlagManager", "reset the onboard flag");
                    AbstractC22356AkH.A0U(c22h.A01).A0H();
                    break;
                }
                break;
        }
    }
}
