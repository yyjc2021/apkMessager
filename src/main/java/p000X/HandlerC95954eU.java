package p000X;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* renamed from: X.4eU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC95954eU extends Handler {
    public C1UG A00;
    public C3LM A01;
    public Queue A02;
    public Stack A03;
    public final InterfaceC878847n A04;
    public final Integer A05;
    public final Object A06;
    public final Object A07;
    public final Object A08;
    public final /* synthetic */ C4eM A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC95954eU(Looper looper, InterfaceC878847n interfaceC878847n, C4eM c4eM, Integer num) {
        super(looper);
        this.A09 = c4eM;
        this.A07 = new Object();
        this.A08 = new Object();
        this.A06 = new Object();
        this.A04 = interfaceC878847n;
        this.A05 = num;
    }

    private C96064ef A00() {
        C4eM c4eM = this.A09;
        C96064ef c96064ef = c4eM.A00;
        if (c96064ef != null) {
            return c96064ef;
        }
        C96064ef c96064efA00 = c4eM.A05.A00();
        c4eM.A00 = c96064efA00;
        return c96064efA00;
    }

    private C96064ef A01() throws IOException {
        SamplingPolicyConfig samplingPolicyConfig;
        C4eM c4eM = this.A09;
        if (c4eM.A01 == null) {
            C95874eJ c95874eJ = c4eM.A05;
            InterfaceC89474Fi interfaceC89474Fi = c95874eJ.A03;
            int iBEj = interfaceC89474Fi.BEj();
            int iAqy = interfaceC89474Fi.Aqy();
            int iAca = interfaceC89474Fi.Aca();
            C94954cU c94954cU = c95874eJ.A04;
            AnonymousClass067 anonymousClass067 = c95874eJ.A06;
            C98914jk c98914jk = new C98914jk(c95874eJ.A02, c94954cU, anonymousClass067, iBEj, iAqy, iAca);
            Context context = c95874eJ.A00;
            C94964cV c94964cV = c95874eJ.A05;
            InterfaceC88444Ad interfaceC88444Ad = c95874eJ.A01;
            C48985NeW c48985NeW = new C48985NeW();
            c48985NeW.A00 = context;
            c48985NeW.A04 = c94964cV;
            c48985NeW.A01 = interfaceC88444Ad;
            try {
                C30081Mc c30081McA00 = C30081Mc.A00(context);
                c48985NeW.A05 = (InterfaceC89934Hl) C30081Mc.A01(c30081McA00, c94964cV.A06.getName(), c30081McA00.A05);
                Class cls = c94964cV.A04;
                C4JX c4jx = null;
                if (cls == null) {
                    samplingPolicyConfig = null;
                } else {
                    C30081Mc c30081McA002 = C30081Mc.A00(context);
                    samplingPolicyConfig = (SamplingPolicyConfig) C30081Mc.A02(c30081McA002, cls.getName(), c30081McA002.A03);
                }
                c48985NeW.A07 = samplingPolicyConfig;
                Class cls2 = c94964cV.A02;
                if (cls2 != null) {
                    C30081Mc c30081McA003 = C30081Mc.A00(context);
                    c4jx = (C4JX) C30081Mc.A02(c30081McA003, cls2.getName(), c30081McA003.A02);
                }
                c48985NeW.A06 = c4jx;
                c48985NeW.A02 = C30081Mc.A00(context).A04(c94964cV.A07.getName());
                c48985NeW.A03 = new C40F(context, anonymousClass067, samplingPolicyConfig, c94964cV.A09);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C96064ef c96064ef = new C96064ef();
                c96064ef.A00 = c98914jk;
                c96064ef.A01 = c48985NeW;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4eM.A01 = c96064ef;
                c98914jk.A07(this.A00);
            } catch (IllegalAccessException e) {
                throw C94964cV.A00(c48985NeW.A04, e);
            } catch (InstantiationException e2) {
                throw C94964cV.A00(c48985NeW.A04, e2);
            } catch (NoSuchMethodException e3) {
                throw C94964cV.A00(c48985NeW.A04, e3);
            } catch (InvocationTargetException e4) {
                throw C94964cV.A00(c48985NeW.A04, e4);
            }
        }
        return c4eM.A01;
    }

    private void A02(Message message, boolean z) throws Throwable {
        C1UH[] c1uhArr;
        InterfaceC878847n interfaceC878847n;
        int i = message.what;
        if (i != 1) {
            if (i == 3) {
                A04((C1UG) message.obj);
                return;
            }
            try {
                if (i == 4) {
                    String str = (String) message.obj;
                    AbstractC12320Yq.A01("doUserLogout");
                    A00().A01.Bmo(str);
                    C96064ef c96064ef = this.A09.A01;
                    if (c96064ef != null) {
                        c96064ef.A01.Bmo(str);
                    }
                } else {
                    if (i == 7) {
                        ((ConditionVariable) message.obj).open();
                        return;
                    }
                    if (i == 8) {
                        return;
                    }
                    if (i != 9) {
                        throw AbstractC10760Rg.A03("Unknown what=", i);
                    }
                    AbstractC12320Yq.A01("doUpload");
                    A00().A01.DFy();
                    C96064ef c96064ef2 = this.A09.A01;
                    if (c96064ef2 != null) {
                        c96064ef2.A01.DFy();
                    }
                }
                AbstractC12330Yr.A00();
            } catch (Throwable th) {
                th = th;
                AbstractC12330Yr.A00();
                throw th;
            }
        }
        if (z && (interfaceC878847n = this.A04) != null) {
            AbstractC12320Yq.A01("doWaitForWriteBlockRelease");
            interfaceC878847n.AC7(this.A05);
            AbstractC12330Yr.A00();
        }
        int i2 = message.arg1;
        Object obj = message.obj;
        if (i2 != 2) {
            A03((C1UH) obj);
            return;
        }
        C3LM c3lm = (C3LM) obj;
        AbstractC12320Yq.A01("doWrites");
        try {
            synchronized (this.A07) {
                try {
                    c3lm.A03 = true;
                    if (this.A01 == c3lm) {
                        this.A01 = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            AbstractC12320Yq.A01("writeToDisk");
            try {
                try {
                    try {
                        C96064ef c96064efA00 = A00();
                        c1uhArr = c3lm.A04;
                        int i3 = c3lm.A01;
                        int i4 = 0;
                        while (i3 > 0) {
                            AbstractC64442vy abstractC64442vy = c96064efA00.A00;
                            int iA01 = abstractC64442vy.A01(i3);
                            abstractC64442vy.A08(c1uhArr, i4, iA01);
                            C96064ef.A00(c96064efA00);
                            i4 += iA01;
                            i3 -= iA01;
                        }
                        AnonymousClass471 anonymousClass471 = this.A09.A03;
                        if (anonymousClass471 != null) {
                            anonymousClass471.C3j(c3lm.A01);
                        }
                    } catch (IOException e) {
                        throw AnonymousClass001.A0U(e);
                    }
                } catch (C98904jj | C160127ey | IOException unused) {
                    C96064ef c96064efA01 = A01();
                    c1uhArr = c3lm.A04;
                    int i5 = c3lm.A01;
                    int i6 = 0;
                    while (i5 > 0) {
                        AbstractC64442vy abstractC64442vy2 = c96064efA01.A00;
                        int iA012 = abstractC64442vy2.A01(i5);
                        abstractC64442vy2.A08(c1uhArr, i6, iA012);
                        C96064ef.A00(c96064efA01);
                        i6 += iA012;
                        i5 -= iA012;
                    }
                    AnonymousClass471 anonymousClass4712 = this.A09.A03;
                    if (anonymousClass4712 != null) {
                        anonymousClass4712.C3j(c3lm.A01);
                    }
                }
                AbstractC12330Yr.A00();
                for (int i7 = 0; i7 < c3lm.A01; i7++) {
                    C1UH c1uh = c1uhArr[i7];
                    if (c1uh != null) {
                        A07(c1uh.A07);
                    }
                }
                c3lm.A01();
                AbstractC12330Yr.A00();
            } catch (Throwable th3) {
                AnonymousClass471 anonymousClass4713 = this.A09.A03;
                if (anonymousClass4713 != null) {
                    anonymousClass4713.C3j(c3lm.A01);
                }
                AbstractC12330Yr.A00();
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            c3lm.A01();
            AbstractC12330Yr.A00();
            throw th;
        }
    }

    private void A03(C1UH c1uh) {
        C06T c06t;
        AnonymousClass471 anonymousClass471;
        AbstractC12320Yq.A01("doWrite");
        try {
            AbstractC12320Yq.A01("writeToDisk");
            try {
                try {
                    C4eM c4eM = this.A09;
                    C96064ef c96064efA00 = c4eM.A00;
                    if (c96064efA00 == null) {
                        c96064efA00 = A00();
                    }
                    c96064efA00.A00.A06(c1uh);
                    C96064ef.A00(c96064efA00);
                    String str = c1uh.A09;
                    String str2 = c1uh.A0A;
                    c06t = c1uh.A07;
                    A06(this, c06t, "event.persisted", str, str2);
                    AbstractC12330Yr.A00();
                    anonymousClass471 = c4eM.A03;
                } catch (Throwable th) {
                    AbstractC12330Yr.A00();
                    AnonymousClass471 anonymousClass4712 = this.A09.A03;
                    if (anonymousClass4712 != null) {
                        anonymousClass4712.C3j(1);
                    }
                    throw th;
                }
            } catch (C98904jj | C160127ey | IOException unused) {
                String str3 = c1uh.A09;
                String str4 = c1uh.A0A;
                c06t = c1uh.A07;
                A06(this, c06t, "event.not_processed.persist.failed", str3, str4);
                try {
                    C96064ef c96064efA01 = A01();
                    c96064efA01.A00.A06(c1uh);
                    C96064ef.A00(c96064efA01);
                    A06(this, c06t, "event.persisted.in_memory", str3, str4);
                    AbstractC12330Yr.A00();
                    anonymousClass471 = this.A09.A03;
                    if (anonymousClass471 != null) {
                    }
                } catch (IOException e) {
                    throw AnonymousClass001.A0U(e);
                }
            }
            if (anonymousClass471 != null) {
                anonymousClass471.C3j(1);
            }
            A07(c06t);
            c06t.A02();
            AbstractC12330Yr.A00();
        } catch (Throwable th2) {
            c1uh.A07.A02();
            AbstractC12330Yr.A00();
            throw th2;
        }
    }

    private void A04(C1UG c1ug) {
        AbstractC12320Yq.A01("doStartNewSession");
        try {
            if (c1ug == null) {
                C0OO.A01(c1ug, "A new batch session should never be null");
                throw C0RU.createAndThrow();
            }
            this.A00 = c1ug;
            C4eM c4eM = this.A09;
            C96064ef c96064efA00 = c4eM.A00;
            if (c96064efA00 == null) {
                c96064efA00 = A00();
            }
            c96064efA00.A00.A07(this.A00);
            C96064ef c96064ef = c4eM.A01;
            if (c96064ef != null) {
                c96064ef.A00.A07(this.A00);
            }
            boolean zA08 = A08();
            LinkedList linkedList = new LinkedList();
            synchronized (this.A08) {
                try {
                    Queue queue = this.A02;
                    if (queue != null) {
                        linkedList.addAll(queue);
                        this.A02.clear();
                        this.A02 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            while (!linkedList.isEmpty()) {
                Message message = (Message) linkedList.poll();
                if (message != null) {
                    A02(message, !zA08);
                    message.recycle();
                    zA08 = true;
                }
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }

    public static void A05(HandlerC95954eU handlerC95954eU) {
        if (handlerC95954eU.A09.A04.Alj()) {
            synchronized (handlerC95954eU.A07) {
                handlerC95954eU.A01 = null;
            }
        }
    }

    public static void A06(HandlerC95954eU handlerC95954eU, C06T c06t, String str, String str2, String str3) {
        InterfaceC88444Ad interfaceC88444Ad = handlerC95954eU.A09.A02;
        if (interfaceC88444Ad.BY7()) {
            interfaceC88444Ad.AW1().Bf1(str, str2, str3, new C63842us(c06t, 4));
        }
    }

    private void A07(C06T c06t) {
        AnonymousClass471 anonymousClass471 = this.A09.A03;
        if (anonymousClass471 != null) {
            AbstractC12320Yq.A01("eventListener");
            try {
                C3D6.A00(anonymousClass471, new C99034jw(), c06t);
            } finally {
                AbstractC12330Yr.A00();
            }
        }
    }

    private boolean A08() {
        C1UH c1uh;
        boolean z = false;
        if (!this.A09.A04.Alh()) {
            return false;
        }
        while (true) {
            synchronized (this.A06) {
                Stack stack = this.A03;
                if (stack == null || stack.isEmpty()) {
                    break;
                }
                c1uh = (C1UH) this.A03.pop();
            }
            AbstractC12320Yq.A01("handleAsapMessage");
            if (!z) {
                try {
                    InterfaceC878847n interfaceC878847n = this.A04;
                    if (interfaceC878847n != null) {
                        AbstractC12320Yq.A01("doWaitForWriteBlockRelease");
                        interfaceC878847n.AC7(this.A05);
                        AbstractC12330Yr.A00();
                    }
                    z = true;
                } finally {
                    AbstractC12330Yr.A00();
                }
            }
            A03(c1uh);
        }
        return z;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        boolean zA08;
        if (this.A00 != null) {
            zA08 = A08();
        } else {
            if (message.what != 3) {
                synchronized (this.A08) {
                    Queue linkedList = this.A02;
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        this.A02 = linkedList;
                    }
                    linkedList.add(Message.obtain(message));
                }
                return;
            }
            zA08 = false;
        }
        AbstractC12320Yq.A01("handleMessage");
        try {
            A02(message, !zA08);
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
