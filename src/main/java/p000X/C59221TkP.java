package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.TkP, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59221TkP implements InterfaceC36431HSl, Serializable, Cloneable {
    public String clientRequestId;
    public Boolean inForegroundApp;
    public Boolean inForegroundDevice;
    public Integer keepAliveTimeout;
    public Long requestId;
    public List subscribeGenericTopics;
    public List subscribeTopics;
    public List unsubscribeGenericTopics;
    public List unsubscribeTopics;
    public static final C58942lE A01 = ECF.A0z("inForegroundApp", (byte) 2, 1);
    public static final C58942lE A02 = new C58942lE("inForegroundDevice", (byte) 2, 2);
    public static final C58942lE A03 = ECF.A0z("keepAliveTimeout", (byte) 8, 3);
    public static final C58942lE A06 = ECF.A0z("subscribeTopics", (byte) 15, 4);
    public static final C58942lE A05 = ECH.A0Y("subscribeGenericTopics", (byte) 15);
    public static final C58942lE A08 = ECH.A0Z("unsubscribeTopics", (byte) 15);
    public static final C58942lE A07 = ECH.A0a("unsubscribeGenericTopics", (byte) 15);
    public static final C58942lE A04 = ECF.A0z("requestId", (byte) 10, 8);
    public static final C58942lE A00 = ECF.A0z("clientRequestId", (byte) 11, 9);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        if (this.inForegroundApp != null) {
            abstractC30253EFc.A0y(A01);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.inForegroundApp);
        }
        if (this.inForegroundDevice != null) {
            abstractC30253EFc.A0y(A02);
            AbstractC30253EFc.A0H(abstractC30253EFc, this.inForegroundDevice);
        }
        if (this.keepAliveTimeout != null) {
            abstractC30253EFc.A0y(A03);
            AbstractC30253EFc.A0J(abstractC30253EFc, this.keepAliveTimeout);
        }
        if (this.subscribeTopics != null) {
            abstractC30253EFc.A0y(A06);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.subscribeTopics, (byte) 8);
            Iterator it = this.subscribeTopics.iterator();
            while (it.hasNext()) {
                abstractC30253EFc.A0w(C18P.A08(it));
            }
        }
        if (this.subscribeGenericTopics != null) {
            abstractC30253EFc.A0y(A05);
            AbstractC30253EFc.A0X(abstractC30253EFc, this.subscribeGenericTopics);
            Iterator it2 = this.subscribeGenericTopics.iterator();
            while (it2.hasNext()) {
                ((C59191Tjt) it2.next()).DM3(abstractC30253EFc);
            }
        }
        if (this.unsubscribeTopics != null) {
            abstractC30253EFc.A0y(A08);
            AbstractC30253EFc.A0Y(abstractC30253EFc, this.unsubscribeTopics, (byte) 8);
            Iterator it3 = this.unsubscribeTopics.iterator();
            while (it3.hasNext()) {
                abstractC30253EFc.A0w(C18P.A08(it3));
            }
        }
        if (this.unsubscribeGenericTopics != null) {
            abstractC30253EFc.A0y(A07);
            AbstractC30253EFc.A0W(abstractC30253EFc, this.unsubscribeGenericTopics);
            Iterator it4 = this.unsubscribeGenericTopics.iterator();
            while (it4.hasNext()) {
                AbstractC30253EFc.A0S(abstractC30253EFc, it4);
            }
        }
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.requestId);
        }
        if (this.clientRequestId != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.clientRequestId);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C59221TkP) {
                    C59221TkP c59221TkP = (C59221TkP) obj;
                    Boolean bool = this.inForegroundApp;
                    boolean zA1S = AnonymousClass001.A1S(bool);
                    Boolean bool2 = c59221TkP.inForegroundApp;
                    if (GTE.A07(bool, bool2, zA1S, AnonymousClass001.A1S(bool2))) {
                        Boolean bool3 = this.inForegroundDevice;
                        boolean zA1S2 = AnonymousClass001.A1S(bool3);
                        Boolean bool4 = c59221TkP.inForegroundDevice;
                        if (GTE.A07(bool3, bool4, zA1S2, AnonymousClass001.A1S(bool4))) {
                            Integer num = this.keepAliveTimeout;
                            boolean zA1S3 = AnonymousClass001.A1S(num);
                            Integer num2 = c59221TkP.keepAliveTimeout;
                            if (GTE.A0A(num, num2, zA1S3, AnonymousClass001.A1S(num2))) {
                                List list = this.subscribeTopics;
                                boolean zA1S4 = AnonymousClass001.A1S(list);
                                List list2 = c59221TkP.subscribeTopics;
                                if (GTE.A0E(list, list2, zA1S4, AnonymousClass001.A1S(list2))) {
                                    List list3 = this.subscribeGenericTopics;
                                    boolean zA1S5 = AnonymousClass001.A1S(list3);
                                    List list4 = c59221TkP.subscribeGenericTopics;
                                    if (GTE.A0E(list3, list4, zA1S5, AnonymousClass001.A1S(list4))) {
                                        List list5 = this.unsubscribeTopics;
                                        boolean zA1S6 = AnonymousClass001.A1S(list5);
                                        List list6 = c59221TkP.unsubscribeTopics;
                                        if (GTE.A0E(list5, list6, zA1S6, AnonymousClass001.A1S(list6))) {
                                            List list7 = this.unsubscribeGenericTopics;
                                            boolean zA1S7 = AnonymousClass001.A1S(list7);
                                            List list8 = c59221TkP.unsubscribeGenericTopics;
                                            if (GTE.A0E(list7, list8, zA1S7, AnonymousClass001.A1S(list8))) {
                                                Long l = this.requestId;
                                                boolean zA1S8 = AnonymousClass001.A1S(l);
                                                Long l2 = c59221TkP.requestId;
                                                if (GTE.A0B(l, l2, zA1S8, AnonymousClass001.A1S(l2))) {
                                                    String str = this.clientRequestId;
                                                    boolean zA1S9 = AnonymousClass001.A1S(str);
                                                    String str2 = c59221TkP.clientRequestId;
                                                    if (!GTE.A0D(str, str2, zA1S9, AnonymousClass001.A1S(str2))) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.inForegroundApp, this.inForegroundDevice, this.keepAliveTimeout, this.subscribeTopics, this.subscribeGenericTopics, this.unsubscribeTopics, this.unsubscribeGenericTopics, this.requestId, this.clientRequestId});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
