package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.richmedia.expression.SendFileComposerExpressionImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public final class AAB implements C4ZT {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public AbstractC90674Kz A04;
    public InterfaceC161447h8 A05;
    public InterfaceC161457h9 A06;
    public EBB A07;
    public C1YE A08;
    public Capabilities A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public String[] A0E;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A04() ? 1 : 0);
            int i3 = A1N;
            if (A03()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A01()) {
                i5 = i4 + 1;
            }
            this.A00 = i5;
            i2 = i5;
        }
        return i2;
    }

    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            String strA00 = AbstractC93724aA.A00(1030);
            c1ye.A02("messaging.appointments.biimbooking.expression.AppointmentComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204849nm.A00 != i || (bool = AbstractC204849nm.A01) == null) ? AbstractC204849nm.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A0A = C1Y5.A02;
                    } else {
                        this.A0A = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.nativepagereply.orders.expression.OrdersComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.orders.BiiMOrdersKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (C97V.A00 != i || (bool = C97V.A01) == null) ? C97V.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A0B = C1Y5.A02;
                    } else {
                        this.A0B = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00a7 A[Catch: Exception -> 0x00ac, all -> 0x00b2, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ac, blocks: (B:55:0x0012, B:57:0x0016, B:59:0x001c, B:67:0x0036, B:69:0x0045, B:71:0x0049, B:73:0x0050, B:76:0x005b, B:78:0x0061, B:80:0x007a, B:81:0x00a0, B:83:0x00a6, B:84:0x00a7, B:60:0x0021, B:62:0x0027, B:64:0x002b, B:65:0x0030), top: B:96:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        ThreadSummary threadSummary;
        Capabilities capabilities;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.nativepagereply.richmedia.expression.SendFileComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.richmedia.BiiMSendFileKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180708ej.A00 != i || (bool = AbstractC180708ej.A01) == null) ? AbstractC180708ej.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        InterfaceC161457h9 interfaceC161457h9 = this.A06;
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0H(interfaceC161457h9, 1, fbUserSession);
                        C180208df c180208df = ((C136696ax) interfaceC161457h9).A00.A0I;
                        if (c180208df == null || (threadSummary = c180208df.A02) == null || (capabilities = threadSummary.A13) == null || !capabilities.A00(222)) {
                            this.A0C = C1Y5.A03;
                        } else {
                            C272118f.A01(66068);
                            if (C2AO.A02()) {
                                C273418w.A0G(SendFileComposerExpressionImplementation.A00);
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1635));
                                if (c62112rgA0A.isSampled()) {
                                    C62112rg.A06(c62112rgA0A, AbstractC93724aA.A00(StringTreeSet.OFFSET_BASE_ENCODING));
                                    C9BG c9bg = new C9BG();
                                    c9bg.A07("entrypoint", "composer");
                                    c62112rgA0A.A7h(c9bg, "event_data");
                                    c62112rgA0A.A6X("page_id", C27704D0o.A00(fbUserSession));
                                    c62112rgA0A.Beo();
                                }
                                this.A0C = C1Y5.A02;
                            }
                        }
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.nativepagereply.savedreplies.expression.SavedRepliesComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.nativepagereply.plugins.savedreplies.NativepagereplySavedrepliesKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180108dR.A00 != i || (bool = AbstractC180108dR.A01) == null) ? AbstractC180108dR.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        this.A0D = C1Y5.A02;
                    } else {
                        this.A0D = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    @Override // p000X.C4ZT
    public ArrayList As3() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.composer.expression.ComposerExpressionInterfaceSpec", "getIcon");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.savedreplies.expression.SavedRepliesComposerExpressionImplementation", "getIcon");
                try {
                    try {
                        arrayListA0u.add(EnumC34131dQ.A52);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.richmedia.expression.SendFileComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A2j);
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.orders.expression.OrdersComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A2k);
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.appointments.biimbooking.expression.AppointmentComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A1T);
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C4ZT
    public String[] B1f() {
        String[] strArr = this.A0E;
        if (strArr != null) {
            return strArr;
        }
        String[] strArr2 = new String[A00()];
        int i = 0;
        if (A04()) {
            strArr2[0] = AbstractC76793hO.A00(52);
            i = 1;
        }
        if (A03()) {
            strArr2[i] = "SEND_FILE";
            i++;
        }
        if (A02()) {
            strArr2[i] = "ORDERS";
            i++;
        }
        if (A01()) {
            strArr2[i] = AbstractC50862Ofx.A00(23);
        }
        this.A0E = strArr2;
        return strArr2;
    }

    @Override // p000X.C4ZT
    public ArrayList BHf() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.composer.expression.ComposerExpressionInterfaceSpec", "getTabName");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.savedreplies.expression.SavedRepliesComposerExpressionImplementation", "getTabName");
                try {
                    try {
                        Context context = this.A01;
                        C24750yX.A0G(context, 0);
                        AbstractC165627oS.A1A(context, arrayListA0u, 2132023465);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.richmedia.expression.SendFileComposerExpressionImplementation", "getTabName");
                Context context2 = this.A01;
                C24750yX.A0G(context2, 0);
                AbstractC165627oS.A1A(context2, arrayListA0u, 2132019183);
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.orders.expression.OrdersComposerExpressionImplementation", "getTabName");
                Context context3 = this.A01;
                C24750yX.A0G(context3, 0);
                AbstractC165627oS.A1A(context3, arrayListA0u, 2132019172);
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.appointments.biimbooking.expression.AppointmentComposerExpressionImplementation", "getTabName");
                Context context4 = this.A01;
                C24750yX.A0G(context4, 0);
                AbstractC165627oS.A1A(context4, arrayListA0u, 2132019125);
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C4ZT
    public void CZA(String str) {
        long j;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.composer.expression.ComposerExpressionInterfaceSpec", "onTabSelected");
        try {
            if (str.equals(AbstractC76793hO.A00(52)) && A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.savedreplies.expression.SavedRepliesComposerExpressionImplementation", "onTabSelected");
                try {
                    try {
                        EBB ebb = this.A07;
                        C24750yX.A0G(ebb, 0);
                        ebb.BjR("saved_reply_v2");
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Throwable th) {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            } else {
                try {
                    try {
                        if (str.equals("SEND_FILE") && A03()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.richmedia.expression.SendFileComposerExpressionImplementation", "onTabSelected");
                            EBB ebb2 = this.A07;
                            FbUserSession fbUserSession = this.A02;
                            C18P.A1J(ebb2, fbUserSession);
                            C273418w.A0G(SendFileComposerExpressionImplementation.A00);
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1634));
                            if (c62112rgA0A.isSampled()) {
                                C62112rg.A06(c62112rgA0A, AbstractC93724aA.A00(StringTreeSet.OFFSET_BASE_ENCODING));
                                C9BF c9bf = new C9BF();
                                c9bf.A07("entrypoint", "composer");
                                c62112rgA0A.A7h(c9bf, "event_data");
                                c62112rgA0A.A6X("page_id", C27704D0o.A00(fbUserSession));
                                c62112rgA0A.Beo();
                            }
                            ebb2.BjR("send_file");
                        } else if (str.equals("ORDERS") && A02()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.orders.expression.OrdersComposerExpressionImplementation", "onTabSelected");
                            EBB ebb3 = this.A07;
                            InterfaceC161457h9 interfaceC161457h9 = this.A06;
                            C24750yX.A0J(ebb3, interfaceC161457h9);
                            C180208df c180208df = ((C136696ax) interfaceC161457h9).A00.A0I;
                            if (c180208df != null && (threadKey2 = c180208df.A01) != null) {
                                C26957CmL c26957CmL = (C26957CmL) AbstractC272018e.A05(82278);
                                long j3 = threadKey2.A05;
                                long j4 = threadKey2.A02;
                                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(c26957CmL.A00), C18M.A00(1031));
                                if (c62112rgA0A2.isSampled()) {
                                    AbstractC93744aC.A1A(c62112rgA0A2, j3);
                                    c62112rgA0A2.A6X("consumer_id", Long.valueOf(j4));
                                    c62112rgA0A2.Beo();
                                }
                            }
                            ebb3.BjR("orders;");
                        } else if (str.equals(AbstractC50862Ofx.A00(23)) && A01()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.appointments.biimbooking.expression.AppointmentComposerExpressionImplementation", "onTabSelected");
                            EBB ebb4 = this.A07;
                            InterfaceC161457h9 interfaceC161457h92 = this.A06;
                            C24750yX.A0J(ebb4, interfaceC161457h92);
                            C180208df c180208df2 = ((C136696ax) interfaceC161457h92).A00.A0I;
                            if (c180208df2 != null && (threadKey = c180208df2.A01) != null) {
                                C205519oz c205519oz = (C205519oz) AbstractC272018e.A05(67329);
                                String strValueOf = String.valueOf(threadKey.A05);
                                String strA15 = AbstractC93734aB.A15(threadKey);
                                C62112rg c62112rgA0A3 = C18O.A0A(C273418w.A03(c205519oz.A00), "services_booking_mobile_client_event");
                                if (c62112rgA0A3.isSampled()) {
                                    AbstractC165647oU.A11(c62112rgA0A3, strValueOf, strA15);
                                    c62112rgA0A3.A7f("event", "booking_admin_biim_appointment_tab_click");
                                    c62112rgA0A3.Beo();
                                }
                            }
                            ebb4.BjR("appointment");
                        }
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
