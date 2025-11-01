package com.facebook.common.fury;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.fury.reliability.sapienz.SapienzStacktraceFlowCollector;
import com.facebook.fury.context.AcediaReqContexts;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextLifecycleCallbacks;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.fury.context.ReqContextsPlugin;
import com.facebook.fury.props.ReadableProps;
import com.facebook.fury.props.ReqPropsProvider;
import com.facebook.fury.props.WritableProps;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC12590aM;
import p000X.AbstractC23620vY;
import p000X.AbstractC272018e;
import p000X.AbstractC29461Jl;
import p000X.AbstractC29641Kf;
import p000X.AbstractC29661Kh;
import p000X.AbstractC29681Kj;
import p000X.AbstractC29701Kl;
import p000X.AbstractC29731Ko;
import p000X.AbstractC29761Kr;
import p000X.C01V;
import p000X.C03H;
import p000X.C0Jt;
import p000X.C0LN;
import p000X.C0w0;
import p000X.C0w1;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1H2;
import p000X.C1H3;
import p000X.C1H5;
import p000X.C1JF;
import p000X.C29611Kc;
import p000X.C29741Kp;
import p000X.C3Q7;
import p000X.C45q;
import p000X.InterfaceC875845v;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public abstract class Fury {
    public static final C0LN A00;
    public static final AtomicBoolean A01;
    public static volatile long A02;
    public static volatile boolean A03;
    public static volatile boolean A04;
    public static volatile boolean A05;
    public static volatile boolean A06;

    static {
        C1H2 c1h2 = new C1H2();
        A00 = c1h2;
        ReqContextTypeResolver.sProvider = c1h2;
        A01 = new AtomicBoolean();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012a  */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.1Ke] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.1Kg] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.1Ki] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1Kk] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.1Km] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.1Kn] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (A01.compareAndSet(false, true)) {
            A06 = z;
            if (A06) {
                A02 = 1L;
                C03H.A06 = new C1H3();
                C03H.A05 = new C1H5();
                if (A05) {
                    AcediaReqContexts acediaReqContexts = new AcediaReqContexts(C03H.A00);
                    ReqContextsPlugin reqContextsPlugin = (ReqContextsPlugin) C03H.A01.getAndSet(acediaReqContexts);
                    if (reqContextsPlugin != acediaReqContexts) {
                        reqContextsPlugin.reset();
                    }
                } else {
                    if (("true".equalsIgnoreCase(AbstractC12590aM.A02("fb.running_fury_stacktraces")) ? C0w0.FINE : C0w0.NONE) != C0w0.NONE) {
                    }
                }
                C1JF c1jf = new C1JF(A02);
                long j = Systrace.A00;
                AbstractC23620vY.A01(c1jf);
                InterfaceC875845v c29611Kc = ("true".equalsIgnoreCase(AbstractC12590aM.A02("fb.running_fury_stacktraces")) ? C0w0.FINE : C0w0.NONE) == C0w0.NONE ? new C29611Kc() : new SapienzStacktraceFlowCollector(context);
                if (!z2) {
                    ArrayList arrayList = new ArrayList();
                    if (A03 && (A04 || z3)) {
                        arrayList.add(C3Q7.A00);
                    }
                    final ReqPropsProvider[] reqPropsProviderArr = (ReqPropsProvider[]) arrayList.toArray(new ReqPropsProvider[0]);
                    C03H.A07 = new ReqPropsProvider(reqPropsProviderArr) { // from class: X.1Kd
                        public final ReqPropsProvider[] A00;

                        {
                            this.A00 = reqPropsProviderArr;
                        }

                        @Override // com.facebook.fury.props.ReqPropsProvider
                        public boolean canEnhanceCurrentScope(ReqContext reqContext, int i, int i2) {
                            int i3 = 0;
                            while (true) {
                                ReqPropsProvider[] reqPropsProviderArr2 = this.A00;
                                if (i3 >= reqPropsProviderArr2.length) {
                                    return false;
                                }
                                if (reqPropsProviderArr2[i3].canEnhanceCurrentScope(reqContext, i, i2)) {
                                    return true;
                                }
                                i3++;
                            }
                        }

                        @Override // com.facebook.fury.props.ReqPropsProvider
                        public void copyProps(ReadableProps readableProps, WritableProps writableProps) {
                            int i = 0;
                            while (true) {
                                ReqPropsProvider[] reqPropsProviderArr2 = this.A00;
                                if (i >= reqPropsProviderArr2.length) {
                                    return;
                                }
                                reqPropsProviderArr2[i].copyProps(readableProps, writableProps);
                                i++;
                            }
                        }

                        @Override // com.facebook.fury.props.ReqPropsProvider
                        public void fillReqChainProps(WritableProps writableProps, int i, int i2) {
                            int i3 = 0;
                            while (true) {
                                ReqPropsProvider[] reqPropsProviderArr2 = this.A00;
                                if (i3 >= reqPropsProviderArr2.length) {
                                    return;
                                }
                                reqPropsProviderArr2[i3].fillReqChainProps(writableProps, i, i2);
                                i3++;
                            }
                        }

                        @Override // com.facebook.fury.props.ReqPropsProvider
                        public void fillReqContextProps(WritableProps writableProps, ReqContext reqContext, int i, int i2) {
                            int i3 = 0;
                            while (true) {
                                ReqPropsProvider[] reqPropsProviderArr2 = this.A00;
                                if (i3 >= reqPropsProviderArr2.length) {
                                    return;
                                }
                                reqPropsProviderArr2[i3].fillReqContextProps(writableProps, reqContext, i, i2);
                                i3++;
                            }
                        }

                        @Override // com.facebook.fury.props.ReqPropsProvider
                        public boolean shouldFillReqChainProps(int i, int i2) {
                            int i3 = 0;
                            while (true) {
                                ReqPropsProvider[] reqPropsProviderArr2 = this.A00;
                                if (i3 >= reqPropsProviderArr2.length) {
                                    return false;
                                }
                                if (reqPropsProviderArr2[i3].shouldFillReqChainProps(i, i2)) {
                                    return true;
                                }
                                i3++;
                            }
                        }

                        @Override // com.facebook.fury.props.ReqPropsProvider
                        public boolean shouldFillReqContextProps(ReqContext reqContext, int i, int i2) {
                            int i3 = 0;
                            while (true) {
                                ReqPropsProvider[] reqPropsProviderArr2 = this.A00;
                                if (i3 >= reqPropsProviderArr2.length) {
                                    return false;
                                }
                                if (reqPropsProviderArr2[i3].shouldFillReqContextProps(reqContext, i, i2)) {
                                    return true;
                                }
                                i3++;
                            }
                        }
                    };
                }
                C01V c01v = C01V.A01;
                final ReqContextLifecycleCallbacks[] reqContextLifecycleCallbacksArr = {c1jf, c01v, c29611Kc};
                ReqContextLifecycleCallbacks reqContextLifecycleCallbacks = new ReqContextLifecycleCallbacks(reqContextLifecycleCallbacksArr) { // from class: X.05v
                    public final ReqContextLifecycleCallbacks[] A00;

                    @Override // p000X.C0Jt
                    public C0w0 BKm() {
                        C0w0 c0w0 = C0w0.NONE;
                        for (ReqContextLifecycleCallbacks reqContextLifecycleCallbacks2 : this.A00) {
                            int iOrdinal = reqContextLifecycleCallbacks2.BKm().ordinal();
                            if (iOrdinal == 0) {
                                return C0w0.FINE;
                            }
                            if (iOrdinal == 1) {
                                c0w0 = C0w0.COARSE;
                            }
                        }
                        return c0w0;
                    }

                    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
                    public void onActivate(ReqContext reqContext) {
                        ReqContextLifecycleCallbacks[] reqContextLifecycleCallbacksArr2 = this.A00;
                        int length = reqContextLifecycleCallbacksArr2.length;
                        for (int i = 0; i < length; i++) {
                            if (reqContextLifecycleCallbacksArr2[i].BKm() != C0w0.NONE) {
                                reqContextLifecycleCallbacksArr2[i].onActivate(reqContext);
                            }
                        }
                    }

                    @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
                    public void onDeactivate(ReqContext reqContext) {
                        ReqContextLifecycleCallbacks[] reqContextLifecycleCallbacksArr2 = this.A00;
                        int length = reqContextLifecycleCallbacksArr2.length;
                        for (int i = 0; i < length; i++) {
                            if (reqContextLifecycleCallbacksArr2[i].BKm() != C0w0.NONE) {
                                reqContextLifecycleCallbacksArr2[i].onDeactivate(reqContext);
                            }
                        }
                    }

                    {
                        this.A00 = reqContextLifecycleCallbacksArr;
                    }
                };
                if (C03H.A04 == null) {
                    C03H.A04 = reqContextLifecycleCallbacks;
                } else {
                    final ReqContextLifecycleCallbacks[] reqContextLifecycleCallbacksArr2 = {C03H.A04, reqContextLifecycleCallbacks};
                    C03H.A04 = new ReqContextLifecycleCallbacks(reqContextLifecycleCallbacksArr2) { // from class: X.05v
                        public final ReqContextLifecycleCallbacks[] A00;

                        @Override // p000X.C0Jt
                        public C0w0 BKm() {
                            C0w0 c0w0 = C0w0.NONE;
                            for (ReqContextLifecycleCallbacks reqContextLifecycleCallbacks2 : this.A00) {
                                int iOrdinal = reqContextLifecycleCallbacks2.BKm().ordinal();
                                if (iOrdinal == 0) {
                                    return C0w0.FINE;
                                }
                                if (iOrdinal == 1) {
                                    c0w0 = C0w0.COARSE;
                                }
                            }
                            return c0w0;
                        }

                        @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
                        public void onActivate(ReqContext reqContext) {
                            ReqContextLifecycleCallbacks[] reqContextLifecycleCallbacksArr22 = this.A00;
                            int length = reqContextLifecycleCallbacksArr22.length;
                            for (int i = 0; i < length; i++) {
                                if (reqContextLifecycleCallbacksArr22[i].BKm() != C0w0.NONE) {
                                    reqContextLifecycleCallbacksArr22[i].onActivate(reqContext);
                                }
                            }
                        }

                        @Override // com.facebook.fury.context.ReqContextLifecycleCallbacks
                        public void onDeactivate(ReqContext reqContext) {
                            ReqContextLifecycleCallbacks[] reqContextLifecycleCallbacksArr22 = this.A00;
                            int length = reqContextLifecycleCallbacksArr22.length;
                            for (int i = 0; i < length; i++) {
                                if (reqContextLifecycleCallbacksArr22[i].BKm() != C0w0.NONE) {
                                    reqContextLifecycleCallbacksArr22[i].onDeactivate(reqContext);
                                }
                            }
                        }

                        {
                            this.A00 = reqContextLifecycleCallbacksArr2;
                        }
                    };
                }
                if (!c29611Kc.BWZ()) {
                    C03H.A03 = c29611Kc;
                }
                ArrayList arrayList2 = new ArrayList();
                boolean z7 = A04;
                boolean z8 = A03;
                if (!z7) {
                    if (z8 && z3) {
                        arrayList2.add(C3Q7.A00);
                    }
                    if (z5) {
                        arrayList2.add(c1jf);
                    }
                    if (z4) {
                        arrayList2.add(c01v);
                    }
                    if (z6) {
                    }
                    final C0Jt[] c0JtArr = (C0Jt[]) arrayList2.toArray(new C0Jt[0]);
                    C0Jt c0Jt = new C0Jt(c0JtArr) { // from class: X.05x
                        public final C0Jt[] A00;

                        @Override // p000X.C0Jt
                        public C0w0 BKm() {
                            C0w0 c0w0 = C0w0.NONE;
                            for (C0Jt c0Jt2 : this.A00) {
                                int iOrdinal = c0Jt2.BKm().ordinal();
                                if (iOrdinal == 0) {
                                    return C0w0.FINE;
                                }
                                if (iOrdinal == 1) {
                                    c0w0 = C0w0.COARSE;
                                }
                            }
                            return c0w0;
                        }

                        {
                            this.A00 = c0JtArr;
                        }
                    };
                    if (C0w1.A00 != null) {
                        C0w1.A00 = c0Jt;
                    } else {
                        final C0Jt[] c0JtArr2 = {C0w1.A00, c0Jt};
                        C0w1.A00 = new C0Jt(c0JtArr2) { // from class: X.05x
                            public final C0Jt[] A00;

                            @Override // p000X.C0Jt
                            public C0w0 BKm() {
                                C0w0 c0w0 = C0w0.NONE;
                                for (C0Jt c0Jt2 : this.A00) {
                                    int iOrdinal = c0Jt2.BKm().ordinal();
                                    if (iOrdinal == 0) {
                                        return C0w0.FINE;
                                    }
                                    if (iOrdinal == 1) {
                                        c0w0 = C0w0.COARSE;
                                    }
                                }
                                return c0w0;
                            }

                            {
                                this.A00 = c0JtArr2;
                            }
                        };
                    }
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                    FbUserSession fbUserSession = C19p.A07;
                    final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                    AbstractC29641Kf.A00 = new Object() { // from class: X.1Ke
                    };
                    final int i = ReqContextTypeResolver.sProvider == null ? 0 : 1;
                    AbstractC29661Kh.A00 = new C45q(fbUserSessionA06, i) { // from class: X.1Kg
                        public final FbUserSession A00;

                        {
                            super(i);
                            this.A00 = fbUserSessionA06;
                        }
                    };
                    AbstractC29681Kj.A00 = new Object() { // from class: X.1Ki
                    };
                    AbstractC29701Kl.A00 = new Object(fbUserSessionA06) { // from class: X.1Kk
                        public final FbUserSession A00;

                        {
                            this.A00 = fbUserSessionA06;
                        }
                    };
                    AbstractC29461Jl.A05 = new Object() { // from class: X.1Km
                    };
                    AbstractC29731Ko.A00 = new Object(fbUserSessionA06) { // from class: X.1Kn
                        public final FbUserSession A00;

                        {
                            this.A00 = fbUserSessionA06;
                        }
                    };
                    AbstractC29761Kr.A07 = new C29741Kp();
                }
                if (z8) {
                    arrayList2.add(C3Q7.A00);
                }
                arrayList2.add(c1jf);
                arrayList2.add(c01v);
                arrayList2.add(c29611Kc);
                final C0Jt[] c0JtArr3 = (C0Jt[]) arrayList2.toArray(new C0Jt[0]);
                C0Jt c0Jt2 = new C0Jt(c0JtArr3) { // from class: X.05x
                    public final C0Jt[] A00;

                    @Override // p000X.C0Jt
                    public C0w0 BKm() {
                        C0w0 c0w0 = C0w0.NONE;
                        for (C0Jt c0Jt22 : this.A00) {
                            int iOrdinal = c0Jt22.BKm().ordinal();
                            if (iOrdinal == 0) {
                                return C0w0.FINE;
                            }
                            if (iOrdinal == 1) {
                                c0w0 = C0w0.COARSE;
                            }
                        }
                        return c0w0;
                    }

                    {
                        this.A00 = c0JtArr3;
                    }
                };
                if (C0w1.A00 != null) {
                }
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A08(context, null, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                final FbUserSession fbUserSessionA062 = C1BN.A06(interfaceC90234Iy2);
                AbstractC29641Kf.A00 = new Object() { // from class: X.1Ke
                };
                if (ReqContextTypeResolver.sProvider == null) {
                }
                AbstractC29661Kh.A00 = new C45q(fbUserSessionA062, i) { // from class: X.1Kg
                    public final FbUserSession A00;

                    {
                        super(i);
                        this.A00 = fbUserSessionA062;
                    }
                };
                AbstractC29681Kj.A00 = new Object() { // from class: X.1Ki
                };
                AbstractC29701Kl.A00 = new Object(fbUserSessionA062) { // from class: X.1Kk
                    public final FbUserSession A00;

                    {
                        this.A00 = fbUserSessionA062;
                    }
                };
                AbstractC29461Jl.A05 = new Object() { // from class: X.1Km
                };
                AbstractC29731Ko.A00 = new Object(fbUserSessionA062) { // from class: X.1Kn
                    public final FbUserSession A00;

                    {
                        this.A00 = fbUserSessionA062;
                    }
                };
                AbstractC29761Kr.A07 = new C29741Kp();
            }
        }
    }
}
