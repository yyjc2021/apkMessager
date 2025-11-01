package p000X;

import android.app.NotificationChannel;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2r0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61712r0 extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f102$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C61712r0(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f102$t = i;
        this.A01 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f102$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            default:
                i = 5;
                break;
        }
        return new C61712r0(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C61712r0) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA00;
        switch (this.f102$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C2OB c2ob = (C2OB) this.A01;
                C49K c49k = c2ob.A00.A01;
                if (c49k.BaW()) {
                    AbstractC42901uW.A03(null, c2ob.A01);
                } else {
                    c49k.A78(new C2OC(c2ob));
                }
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    C43021uj c43021uj = (C43021uj) this.A01;
                    C0WF c0wf = c43021uj.A0R;
                    C22434AlY c22434AlY = new C22434AlY(c43021uj, null, 35);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c22434AlY, c0wf);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 2:
                C0AY c0ay2 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 10000L) == c0ay2) {
                        return c0ay2;
                    }
                }
                C34871er c34871er = (C34871er) this.A01;
                CallerContext callerContext = C34871er.A1R;
                C35521g8 c35521g8 = c34871er.A0O;
                if (c35521g8 == null) {
                    throw C18N.A0j();
                }
                c35521g8.A07.observe(c34871er, new ECN(new C22370AkW(c34871er, 42), 3));
                return C0Es.A00;
            case 3:
                C0AY c0ay3 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    C40271pN c40271pN = (C40271pN) this.A01;
                    C0WC c0wc = ((C470825f) c40271pN.A0A.getValue()).A09;
                    ECU ecu = new ECU(c40271pN, 1);
                    this.A00 = 1;
                    if (c0wc.collect(ecu, this) == c0ay3) {
                        return c0ay3;
                    }
                }
                throw new C20440pp();
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                try {
                    C40341pU c40341pU = (C40341pU) this.A01;
                    List<NotificationChannel> notificationChannels = C40341pU.A03(c40341pU).getNotificationChannels();
                    C24750yX.A0F(notificationChannels);
                    c40341pU.A0A.set(notificationChannels);
                    c40341pU.A09.set(((InterfaceC17960lN) c40341pU.A03.A00.get()).now());
                } catch (Exception e) {
                    C18960nH.A0I("MessengerNotificationChannelManager", "Failed to refresh notification channels cache in background", e);
                }
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    final C461921i c461921i = (C461921i) this.A01;
                    List list = C461921i.A09;
                    C0WC c0wc2 = ((C50962Nh) c461921i.A05.A00.get()).A00;
                    InterfaceC17470kT interfaceC17470kT = new InterfaceC17470kT() { // from class: X.2Ni
                        /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
                        /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
                        /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
                        /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
                        @Override // p000X.InterfaceC17470kT
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
                            Iterator it;
                            Object next;
                            C51012Nm c51012Nm;
                            List list2 = (List) obj2;
                            if ((list2 instanceof Collection) && list2.isEmpty()) {
                                ArrayList arrayList = new ArrayList();
                                while (r3.hasNext()) {
                                }
                                it = arrayList.iterator();
                                if (it.hasNext()) {
                                }
                                c51012Nm = (C51012Nm) next;
                                if (c51012Nm != null) {
                                }
                            } else {
                                Iterator it2 = list2.iterator();
                                while (it2.hasNext()) {
                                    if (((C51012Nm) it2.next()).A04 == C21j.A04) {
                                        C461921i c461921i2 = c461921i;
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        for (Object obj3 : list2) {
                                            if (((C51012Nm) obj3).A04 != C21j.A05) {
                                                arrayListA0t.add(obj3);
                                            }
                                        }
                                        C51012Nm[] c51012NmArr = (C51012Nm[]) arrayListA0t.toArray(new C51012Nm[0]);
                                        C461921i.A00(c461921i2, (C51012Nm[]) Arrays.copyOf(c51012NmArr, c51012NmArr.length));
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj4 : list2) {
                                    if (((C51012Nm) obj4).A04 == C21j.A03) {
                                        arrayList2.add(obj4);
                                    }
                                }
                                it = arrayList2.iterator();
                                if (it.hasNext()) {
                                    next = null;
                                } else {
                                    next = it.next();
                                    if (it.hasNext()) {
                                        long j = ((C51012Nm) next).A00;
                                        do {
                                            Object next2 = it.next();
                                            long j2 = ((C51012Nm) next2).A00;
                                            if (j < j2) {
                                                next = next2;
                                                j = j2;
                                            }
                                        } while (it.hasNext());
                                    }
                                }
                                c51012Nm = (C51012Nm) next;
                                if (c51012Nm != null) {
                                    C461921i c461921i3 = c461921i;
                                    List list3 = C461921i.A09;
                                    ((C182778iv) c461921i3.A07.getValue()).A00(c51012Nm.A01);
                                    ((C209309xK) C273418w.A0D(c461921i3.A04)).A00(c461921i3.A01, c51012Nm);
                                }
                            }
                            C461921i c461921i4 = c461921i;
                            List list4 = C461921i.A09;
                            if (((MobileConfigUnsafeContext) C461821h.A00((C461821h) c461921i4.A03.A00.get())).Ac4(36317461773365792L)) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj5 : list2) {
                                    if (((C51012Nm) obj5).A04 == C21j.A05) {
                                        arrayList3.add(obj5);
                                    }
                                }
                                Iterator it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    C461921i.A00(c461921i4, (C51012Nm) it3.next());
                                }
                            }
                            return C0Es.A00;
                        }
                    };
                    this.A00 = 1;
                    objA00 = c0wc2.collect(new C187218rP(interfaceC17470kT, c461921i, 5), this);
                    if (objA00 != c0ay) {
                        objA00 = C0Es.A00;
                    }
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
        }
    }
}
