package p000X;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Stack;
import redex.C$StoreFenceHelper;

/* renamed from: X.4cb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class HandlerC95024cb extends Handler {
    public C1UG A00;
    public C3LO A01;
    public Stack A02;
    public final InterfaceC878847n A03;
    public final Object A04;
    public final Object A05;
    public final /* synthetic */ C95014ca A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC95024cb(Looper looper, InterfaceC878847n interfaceC878847n, C95014ca c95014ca) {
        super(looper);
        this.A06 = c95014ca;
        this.A05 = new Object();
        this.A04 = new Object();
        this.A03 = interfaceC878847n;
    }

    private C95504dc A00() {
        C95014ca c95014ca = this.A06;
        C95504dc c95504dc = c95014ca.A01;
        if (c95504dc != null) {
            return c95504dc;
        }
        C95004cZ c95004cZ = c95014ca.A08;
        Context context = c95004cZ.A02;
        C40X c40xA00 = C40X.A00(!C95094ck.A00(context).A01());
        File file = new File(AbstractC14970eT.A00(context, 1543572765), "micro_batch");
        file.mkdirs();
        C77973jm c77973jm = c95004cZ.A09;
        if (c77973jm != null) {
            File file2 = C30P.A00;
            InterfaceC89474Fi interfaceC89474Fi = c77973jm.A01;
            interfaceC89474Fi.BEj();
            interfaceC89474Fi.Aqy();
            new C1MZ(null, null, null, null, null);
            new HashSet();
            ByteBuffer.allocate(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            throw AnonymousClass001.A0R("provideSessionId");
        }
        InterfaceC89474Fi interfaceC89474Fi2 = c95004cZ.A05;
        int iBEj = interfaceC89474Fi2.BEj();
        int iAqy = interfaceC89474Fi2.Aqy();
        int iAca = interfaceC89474Fi2.Aca();
        C94954cU c94954cU = c95004cZ.A06;
        AnonymousClass067 anonymousClass067 = c95004cZ.A0A;
        String strA00 = AbstractC056202d.A00();
        if (strA00 == null) {
            strA00 = XplatRemoteAsset.UNKNOWN;
        }
        C95354dM c95354dM = new C95354dM(c95004cZ.A04, c94954cU, c40xA00, anonymousClass067, new File(file, strA00), iBEj, iAqy, iAca, c95004cZ.A00);
        C94964cV c94964cV = c95004cZ.A08;
        C4J7 c4j7 = c95004cZ.A07;
        AnonymousClass405 anonymousClass405 = new AnonymousClass405(c94964cV, file, c4j7.Bkk());
        Class cls = c95004cZ.A0B;
        boolean z = c95004cZ.A0C;
        C95504dc c95504dc2 = new C95504dc(c95354dM, c4j7, new C95394dR(context, c95004cZ.A03, anonymousClass405, cls, c4j7.Cjb(), c95004cZ.A01, z, c4j7.DJy()));
        c95014ca.A01 = c95504dc2;
        return c95504dc2;
    }

    private C95504dc A01() throws IOException {
        SamplingPolicyConfig samplingPolicyConfig;
        C95014ca c95014ca = this.A06;
        if (c95014ca.A02 == null) {
            C95004cZ c95004cZ = c95014ca.A08;
            InterfaceC89474Fi interfaceC89474Fi = c95004cZ.A05;
            int iBEj = interfaceC89474Fi.BEj();
            int iAqy = interfaceC89474Fi.Aqy();
            int iAca = interfaceC89474Fi.Aca();
            C94954cU c94954cU = c95004cZ.A06;
            AnonymousClass067 anonymousClass067 = c95004cZ.A0A;
            C98914jk c98914jk = new C98914jk(c95004cZ.A04, c94954cU, anonymousClass067, iBEj, iAqy, iAca);
            Context context = c95004cZ.A02;
            C94964cV c94964cV = c95004cZ.A08;
            C4J7 c4j7 = c95004cZ.A07;
            InterfaceC88444Ad interfaceC88444Ad = c95004cZ.A03;
            C98934jm c98934jm = new C98934jm();
            c98934jm.A01 = context;
            c98934jm.A05 = c94964cV;
            c98934jm.A00 = 60000L;
            c98934jm.A02 = interfaceC88444Ad;
            try {
                C30081Mc c30081McA00 = C30081Mc.A00(context);
                c98934jm.A06 = (InterfaceC89934Hl) C30081Mc.A01(c30081McA00, c94964cV.A06.getName(), c30081McA00.A05);
                Class cls = c94964cV.A04;
                C4JX c4jx = null;
                if (cls == null) {
                    samplingPolicyConfig = null;
                } else {
                    C30081Mc c30081McA002 = C30081Mc.A00(context);
                    samplingPolicyConfig = (SamplingPolicyConfig) C30081Mc.A02(c30081McA002, cls.getName(), c30081McA002.A03);
                }
                c98934jm.A08 = samplingPolicyConfig;
                Class cls2 = c94964cV.A02;
                if (cls2 != null) {
                    C30081Mc c30081McA003 = C30081Mc.A00(context);
                    c4jx = (C4JX) C30081Mc.A02(c30081McA003, cls2.getName(), c30081McA003.A02);
                }
                c98934jm.A07 = c4jx;
                c98934jm.A03 = C30081Mc.A00(context).A04(c94964cV.A07.getName());
                c98934jm.A04 = new C40F(context, anonymousClass067, samplingPolicyConfig, c94964cV.A09);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C95504dc c95504dc = new C95504dc(c98914jk, c4j7, c98934jm);
                c95014ca.A02 = c95504dc;
                c95504dc.A00.A07(this.A00);
            } catch (IllegalAccessException e) {
                throw C94964cV.A00(c98934jm.A05, e);
            } catch (InstantiationException e2) {
                throw C94964cV.A00(c98934jm.A05, e2);
            } catch (NoSuchMethodException e3) {
                throw C94964cV.A00(c98934jm.A05, e3);
            } catch (InvocationTargetException e4) {
                throw C94964cV.A00(c98934jm.A05, e4);
            }
        }
        return c95014ca.A02;
    }

    private void A02(C1UH c1uh, boolean z) {
        C06T c06t;
        if (!z) {
            long j = c1uh.A00;
            InterfaceC878847n interfaceC878847n = this.A03;
            if (interfaceC878847n != null) {
                AbstractC12320Yq.A01("doWaitForWriteBlockRelease");
                interfaceC878847n.AC7(j == -2 ? C0RG.A00 : C0RG.A01);
                AbstractC12330Yr.A00();
            }
        }
        C95014ca c95014ca = this.A06;
        C98874jg c98874jgA00 = c95014ca.A0A.A00(c1uh.A00);
        c1uh.A02 = c98874jgA00.A01;
        c1uh.A01 = c98874jgA00.A00;
        AbstractC12320Yq.A01("doWrite");
        try {
            AbstractC12320Yq.A01("writeToDisk");
            try {
                try {
                    C1MK c1mk = c95014ca.A00;
                    if (c1mk != null) {
                        c1mk.BTg();
                        c1mk.CjC(c1uh);
                    } else {
                        C95504dc c95504dcA00 = A00();
                        AbstractC64442vy abstractC64442vy = c95504dcA00.A00;
                        abstractC64442vy.A06(c1uh);
                        InterfaceC164767mj interfaceC164767mj = c95504dcA00.A01;
                        interfaceC164767mj.D0W(abstractC64442vy.A04());
                        interfaceC164767mj.Bln(c1uh);
                        C95504dc.A00(c95504dcA00);
                    }
                    String str = c1uh.A09;
                    String str2 = c1uh.A0A;
                    c06t = c1uh.A07;
                    A04(this, c06t, "event.persisted", str, str2);
                } catch (C98904jj | C160127ey | IOException unused) {
                    String str3 = c1uh.A09;
                    String str4 = c1uh.A0A;
                    c06t = c1uh.A07;
                    A04(this, c06t, "event.not_processed.persist.failed", str3, str4);
                    try {
                        C1MK c1mk2 = c95014ca.A00;
                        if (c1mk2 != null) {
                            c1mk2.BTg();
                            c1mk2.CjC(c1uh);
                        } else {
                            C95504dc c95504dcA01 = A01();
                            AbstractC64442vy abstractC64442vy2 = c95504dcA01.A00;
                            abstractC64442vy2.A06(c1uh);
                            InterfaceC164767mj interfaceC164767mj2 = c95504dcA01.A01;
                            interfaceC164767mj2.D0W(abstractC64442vy2.A04());
                            interfaceC164767mj2.Bln(c1uh);
                            C95504dc.A00(c95504dcA01);
                        }
                        A04(this, c06t, "event.persisted.in_memory", str3, str4);
                    } catch (IOException e) {
                        throw AnonymousClass001.A0U(e);
                    }
                }
                AbstractC12330Yr.A00();
                A05(c06t, c1uh.A00);
                c06t.A02();
            } finally {
                AbstractC12330Yr.A00();
            }
        } catch (Throwable th) {
            c1uh.A07.A02();
            throw th;
        }
    }

    public static void A03(HandlerC95024cb handlerC95024cb) {
        if (handlerC95024cb.A06.A06.Alj()) {
            synchronized (handlerC95024cb.A05) {
                handlerC95024cb.A01 = null;
            }
        }
    }

    public static void A04(HandlerC95024cb handlerC95024cb, C06T c06t, String str, String str2, String str3) {
        InterfaceC88444Ad interfaceC88444Ad = handlerC95024cb.A06.A03;
        if (interfaceC88444Ad.BY7()) {
            interfaceC88444Ad.AW1().Bf1(str, str2, str3, new C63842us(c06t, 5));
        }
    }

    private void A05(C06T c06t, long j) {
        AnonymousClass471 anonymousClass471 = (j == -2 || j == -4) ? this.A06.A04 : this.A06.A05;
        if (anonymousClass471 != null) {
            AbstractC12320Yq.A01("eventListener");
            try {
                C3D6.A00(anonymousClass471, new C99034jw(), c06t);
            } finally {
                AbstractC12330Yr.A00();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x01be, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01bf, code lost:
    
        p000X.AbstractC12330Yr.A00();
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01c2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        p000X.AbstractC12320Yq.A01("handleAsapMessage");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
    
        A02(r1, r4);
     */
    /* JADX WARN: Finally extract failed */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) {
        C95014ca c95014ca = this.A06;
        boolean z = false;
        if (c95014ca.A06.Alh()) {
            while (true) {
                synchronized (this.A04) {
                    Stack stack = this.A02;
                    if (stack == null || stack.isEmpty()) {
                        break;
                    } else {
                        C1UH c1uh = (C1UH) this.A02.pop();
                    }
                }
                AbstractC12330Yr.A00();
                z = true;
            }
        }
        AbstractC12320Yq.A01("handleMessage");
        int i = message.what;
        if (i != 1) {
            try {
                if (i == 3) {
                    C1UG c1ug = (C1UG) message.obj;
                    AbstractC12320Yq.A01("doStartNewSession");
                    this.A00 = c1ug;
                    C1MK c1mk = c95014ca.A00;
                    if (c1mk != null) {
                        c1mk.BTg();
                        c1mk.DCT(c1ug);
                    } else {
                        A00().A00.A07(c1ug);
                    }
                    C95504dc c95504dc = c95014ca.A02;
                    if (c95504dc != null) {
                        c95504dc.A00.A07(this.A00);
                    }
                } else if (i == 4) {
                    C1PK c1pk = (C1PK) message.obj;
                    AbstractC12320Yq.A01("doUserLogout");
                    String str = c1pk != null ? c1pk.A02 : null;
                    C1MK c1mk2 = c95014ca.A00;
                    if (c1mk2 != null) {
                        c1mk2.BTg();
                        c1mk2.Bmn(c1pk);
                    } else {
                        A00().A01.Bmo(str);
                    }
                    C95504dc c95504dc2 = c95014ca.A02;
                    if (c95504dc2 != null) {
                        c95504dc2.A01.Bmo(str);
                    }
                } else if (i == 7) {
                    ((ConditionVariable) message.obj).open();
                } else if (i != 8) {
                    if (i != 9) {
                        throw AbstractC10760Rg.A03("Unknown what=", i);
                    }
                    AbstractC12320Yq.A01("doUpload");
                    C1MK c1mk3 = c95014ca.A00;
                    if (c1mk3 != null) {
                        c1mk3.BTg();
                        c1mk3.DFy();
                    } else {
                        A00().A01.DFy();
                    }
                    C95504dc c95504dc3 = c95014ca.A02;
                    if (c95504dc3 != null) {
                        c95504dc3.A01.DFy();
                    }
                }
                AbstractC12330Yr.A00();
            } catch (Throwable th) {
                AbstractC12330Yr.A00();
                throw th;
            }
        } else {
            int i2 = message.arg1;
            Object obj = message.obj;
            if (i2 != 2) {
                A02((C1UH) obj, z);
            } else {
                C3LO c3lo = (C3LO) obj;
                if (!z) {
                    long j = c3lo.A05 ? -2L : -1L;
                    InterfaceC878847n interfaceC878847n = this.A03;
                    if (interfaceC878847n != null) {
                        AbstractC12320Yq.A01("doWaitForWriteBlockRelease");
                        interfaceC878847n.AC7(j == -2 ? C0RG.A00 : C0RG.A01);
                        AbstractC12330Yr.A00();
                    }
                }
                AbstractC12320Yq.A01("doWrites");
                try {
                    synchronized (this.A05) {
                        try {
                            c3lo.A06 = true;
                            if (this.A01 == c3lo) {
                                this.A01 = null;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    try {
                        AbstractC12320Yq.A01("writeToDisk");
                        try {
                            try {
                                C1MK c1mk4 = c95014ca.A00;
                                if (c1mk4 != null) {
                                    c1mk4.BTg();
                                    c1mk4.APE(c3lo.A08, c3lo.A01);
                                    c1mk4.APE(c3lo.A07, c3lo.A02);
                                } else {
                                    C95504dc c95504dcA00 = A00();
                                    c95504dcA00.A01(c3lo.A08, c3lo.A01);
                                    c95504dcA00.A01(c3lo.A07, c3lo.A02);
                                }
                            } catch (IOException e) {
                                throw AnonymousClass001.A0U(e);
                            }
                        } catch (C98904jj | C160127ey | IOException unused) {
                            C95504dc c95504dcA01 = A01();
                            c95504dcA01.A01(c3lo.A08, c3lo.A01);
                            c95504dcA01.A01(c3lo.A07, c3lo.A02);
                        }
                        AbstractC12330Yr.A00();
                        for (int i3 = 0; i3 < c3lo.A01; i3++) {
                            C1UH c1uh2 = c3lo.A08[i3];
                            if (c1uh2 != null) {
                                A05(c1uh2.A07, c1uh2.A00);
                            }
                        }
                        for (int i4 = 0; i4 < c3lo.A02; i4++) {
                            C1UH c1uh3 = c3lo.A07[i4];
                            if (c1uh3 != null) {
                                A05(c1uh3.A07, c1uh3.A00);
                            }
                        }
                        c3lo.A01();
                        AbstractC12330Yr.A00();
                    } catch (Throwable th3) {
                        AbstractC12330Yr.A00();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    c3lo.A01();
                    AbstractC12330Yr.A00();
                    throw th4;
                }
            }
        }
        AbstractC12330Yr.A00();
    }
}
