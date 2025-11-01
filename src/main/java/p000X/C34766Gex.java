package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.bugreporter.plugins.messagesendfailed.retrycontextmenu.MessageSendFailedBugReporterContextMenuImplementation;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.SingletonImmutableSet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gex */
/* loaded from: classes7.dex */
public final class C34766Gex implements HQU {
    public int A00;
    public Context A01;
    public LifecycleOwner A02;
    public FbUserSession A03;
    public C4H2 A04;
    public InterfaceC187048r6 A05;
    public Message A06;
    public ThreadSummary A07;
    public C1YE A08;
    public C6U0 A09;
    public Capabilities A0A;
    public C33901cz A0B;
    public MessageSendFailedBugReporterContextMenuImplementation A0C;
    public Object A0D;
    public int[] A0E;

    /* JADX WARN: Removed duplicated region for block: B:92:0x00a5 A[Catch: Exception -> 0x00b1, all -> 0x00b7, TRY_ENTER, TryCatch #4 {Exception -> 0x00b1, blocks: (B:64:0x0012, B:66:0x0016, B:68:0x001c, B:82:0x0051, B:85:0x006d, B:87:0x007c, B:89:0x009e, B:93:0x00a7, B:98:0x00b0, B:92:0x00a5, B:69:0x0021, B:71:0x0027, B:73:0x002b, B:74:0x0030, B:80:0x0049, B:77:0x0036, B:79:0x0046, B:97:0x00ad), top: B:114:0x0012, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.bugreporter.messagesendfailed.retrycontextmenu.MessageSendFailedBugReporterContextMenuImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A04;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.bugreporter.plugins.messagesendfailed.BugreporterMessagesendfailedKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = FR1.A00;
                        if (i2 != i || (bool = FR1.A01) == null) {
                            if (FR1.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.bugreporter.messagesendfailed.BugreporterMessagesendfailedKillSwitch");
                                try {
                                    try {
                                        FR1.A01 = true;
                                        FR1.A00 = i;
                                        c1ye.A01();
                                    } catch (Throwable th) {
                                        c1ye.A01();
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = FR1.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A03;
                        C24750yX.A0G(fbUserSession, 1);
                        if (C18N.A1X(C1CO.A08(), 2342157103730401358L)) {
                            try {
                                C272118f.A01(67424);
                                if (C18N.A1X(C1CO.A08(), 36315885522331993L)) {
                                    obj = C1Y5.A03;
                                } else {
                                    C24750yX.A0G(context, 2);
                                    MessageSendFailedBugReporterContextMenuImplementation messageSendFailedBugReporterContextMenuImplementation = new MessageSendFailedBugReporterContextMenuImplementation();
                                    messageSendFailedBugReporterContextMenuImplementation.A01 = fbUserSession;
                                    messageSendFailedBugReporterContextMenuImplementation.A00 = context;
                                    messageSendFailedBugReporterContextMenuImplementation.A03 = C273318u.A00(147680);
                                    messageSendFailedBugReporterContextMenuImplementation.A02 = C273518x.A00(131190);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0C = messageSendFailedBugReporterContextMenuImplementation;
                                    obj = C1Y5.A02;
                                }
                                this.A0D = obj;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Exception e2) {
                    this.A0D = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    @Override // p000X.HQU
    public MenuDialogItem AK5(Parcelable parcelable, int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadview.contextmenu.ContextMenuPluginInterfaceSpec", "createDialogItem");
        if (i == 13) {
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.bugreporter.messagesendfailed.retrycontextmenu.MessageSendFailedBugReporterContextMenuImplementation", "createDialogItem");
                    try {
                        try {
                            GSX gsxA02 = GSX.A02(13);
                            gsxA02.A03 = 2132025949;
                            return GSX.A00(gsxA02, "send_report");
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 5, instructions: 5 */
    @Override // p000X.HQU
    public String Aci(int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadview.contextmenu.ContextMenuPluginInterfaceSpec", "getBugReportOperationString");
        if (i == 13) {
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.bugreporter.messagesendfailed.retrycontextmenu.MessageSendFailedBugReporterContextMenuImplementation", "getBugReportOperationString");
                    C18P.A18(c1ye);
                    return "CLick on Menu Item: Send report";
                }
            } finally {
                c1ye.A00();
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    @Override // p000X.HQU
    public int[] B1e() {
        int[] iArr = this.A0E;
        if (iArr == null) {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            iArr = new int[i2];
            if (A00()) {
                iArr[0] = 13;
            }
            this.A0E = iArr;
        }
        return iArr;
    }

    @Override // p000X.HQU
    public boolean Buy(Context context, View view, C0X0 c0x0, MenuDialogItem menuDialogItem, ThreadSummary threadSummary, InterfaceC141096ir interfaceC141096ir, InterfaceC165037nE interfaceC165037nE, int i) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.threadview.contextmenu.ContextMenuPluginInterfaceSpec", "onClick");
        if (i == 13) {
            try {
                if (A00()) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.bugreporter.messagesendfailed.retrycontextmenu.MessageSendFailedBugReporterContextMenuImplementation", "onClick");
                    try {
                        try {
                            MessageSendFailedBugReporterContextMenuImplementation messageSendFailedBugReporterContextMenuImplementation = this.A0C;
                            Message message = this.A06;
                            C6U0 c6u0 = this.A09;
                            int iA04 = AbstractC93754aD.A04(message, c6u0, 1);
                            c6u0.A00.A09();
                            C52W c52w = (C52W) C273418w.A0D(messageSendFailedBugReporterContextMenuImplementation.A02);
                            N3P n3p = new N3P();
                            n3p.A00(context);
                            n3p.A01(FN1.A0L);
                            C273418w.A0G(messageSendFailedBugReporterContextMenuImplementation.A03);
                            FbUserSession fbUserSession = messageSendFailedBugReporterContextMenuImplementation.A01;
                            Context context2 = messageSendFailedBugReporterContextMenuImplementation.A00;
                            C24750yX.A0G(fbUserSession, 1);
                            C24750yX.A0G(context2, iA04);
                            C34605GcH c34605GcH = new C34605GcH();
                            c34605GcH.A01 = fbUserSession;
                            c34605GcH.A00 = context2;
                            c34605GcH.A03 = message;
                            c34605GcH.A02 = C273318u.A01(context2, 100396);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            n3p.A0A = new SingletonImmutableSet(c34605GcH);
                            c52w.A0C(new NE8(n3p));
                            return true;
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        C18P.A18(c1ye);
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        c1ye.A00();
        return false;
    }
}
