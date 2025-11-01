package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextExtensions;
import com.facebook.fury.context.ReqContextLifecycleCallbacks;
import com.facebook.fury.context.ReqContextLog;
import com.facebook.fury.context.ReqContextsCallbacks;
import com.facebook.fury.context.ReqContextsPlugin;
import com.facebook.fury.context.StackExt;
import com.facebook.fury.context.ThreadIdProvider;
import com.facebook.fury.props.ReqContextProps;
import com.facebook.fury.props.ReqPropsProvider;
import com.facebook.privacy.acs.falco.FalcoACSProvider;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.03H */
/* loaded from: classes.dex */
public final class C03H implements ReqContextsCallbacks {
    public static final ReqContextsCallbacks A00;
    public static final AtomicReference A01;
    public static final ThreadIdProvider A02;
    public static volatile ReqContextExtensions A03;
    public static volatile ReqContextLifecycleCallbacks A04;
    public static volatile ReqContextLog A05;
    public static volatile ThreadIdProvider A06;
    public static volatile ReqPropsProvider A07;

    public static ReqContext A01(ReqContext reqContext, String str, int i) {
        ReqPropsProvider reqPropsProvider;
        ReqContext reqContext2 = reqContext;
        String str2 = "ReqContext";
        if (reqContext != null) {
            str2 = FalcoACSProvider.TAG;
            if (str != null) {
                ReqContextsPlugin reqContextsPlugin = (ReqContextsPlugin) A01.get();
                if (reqContext instanceof C058303e) {
                    reqContext2 = ((C058303e) reqContext2).A00;
                }
                if (!reqContextsPlugin.accepts(reqContext2)) {
                    return A04(reqContext2.getTag(), i);
                }
                C0w0 c0w0A00 = C0w1.A00();
                if (c0w0A00 == C0w0.NONE) {
                    return C03K.A00;
                }
                ReqContext reqContextA00 = A00();
                return (reqContextA00 == null || c0w0A00 == C0w0.FINE || !reqContext2.hasSameProps(reqContextA00) || !((reqPropsProvider = A07) == null || (reqPropsProvider.canEnhanceCurrentScope(reqContextA00, 1, i) ^ true))) ? reqContextsPlugin.continueReqContext(reqContext2, str, 1, i, c0w0A00) : new C058303e(reqContextA00);
            }
        }
        A06(str2);
        throw C0RU.createAndThrow();
    }

    public static ReqContext A02(ReqContext reqContext, String str, int i) {
        ReqPropsProvider reqPropsProvider;
        ReqContext reqContext2 = reqContext;
        if (str == null) {
            A06(FalcoACSProvider.TAG);
            throw C0RU.createAndThrow();
        }
        ReqContextsPlugin reqContextsPlugin = (ReqContextsPlugin) A01.get();
        if (reqContext instanceof C058303e) {
            reqContext2 = ((C058303e) reqContext2).A00;
        }
        if (!reqContextsPlugin.accepts(reqContext2)) {
            ReqContextLog reqContextLog = A05;
            if (reqContextLog != null) {
                reqContextLog.mo6d("ReqContexts", "continueFromIndirect() replaced by create()");
            }
            return A04(reqContext2.getTag(), i);
        }
        C0w0 c0w0A00 = C0w1.A00();
        if (c0w0A00 == C0w0.NONE) {
            return C03K.A00;
        }
        ReqContext reqContextA00 = A00();
        return (reqContextA00 == null || c0w0A00 == C0w0.FINE || !reqContext2.hasSameProps(reqContextA00) || !((reqPropsProvider = A07) == null || (reqPropsProvider.canEnhanceCurrentScope(reqContextA00, 1, i) ^ true))) ? reqContextsPlugin.continueReqContext(reqContext2, str, 0, i, c0w0A00) : new C058303e(reqContextA00);
    }

    static {
        C03H c03h = new C03H();
        A00 = c03h;
        A01 = new AtomicReference(new ReqContextsPlugin(c03h) { // from class: X.03I
            public final ReqContextsCallbacks A00;
            public final ThreadLocal A01 = new ThreadLocal();
            public final AtomicInteger A02 = new AtomicInteger();

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x0063 A[PHI: r7
              0x0063: PHI (r7v2 X.0vv) = (r7v1 X.0vv), (r7v4 X.0vv) binds: [B:39:0x0060, B:30:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Type inference failed for: r7v0, types: [com.facebook.fury.props.ReqChainProps] */
            /* JADX WARN: Type inference failed for: r7v5, types: [com.facebook.fury.props.ReqChainProps] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private C058403f A00(C058403f c058403f, String str, int i, int i2) {
                C23780vv c23780vv;
                C23780vv c23780vv2;
                ReqContextProps reqContextProps;
                long currentTid;
                int currentSeqId;
                ReqContextsCallbacks reqContextsCallbacks = this.A00;
                long currentThreadId = reqContextsCallbacks.getCurrentThreadId();
                int andIncrement = this.A02.getAndIncrement();
                ReqPropsProvider reqPropsProviderProvideReqPropsProvider = reqContextsCallbacks.provideReqPropsProvider();
                if (c058403f != null) {
                    c23780vv = c058403f.A07;
                } else {
                    if (reqPropsProviderProvideReqPropsProvider != null && reqPropsProviderProvideReqPropsProvider.shouldFillReqChainProps(i, i2)) {
                        c23780vv = new C23780vv();
                        reqPropsProviderProvideReqPropsProvider.fillReqChainProps(c23780vv, i, i2);
                        if (reqPropsProviderProvideReqPropsProvider.shouldFillReqContextProps(c058403f, i, i2)) {
                            reqContextProps = C08720Gs.A00;
                            c23780vv2 = c23780vv;
                        } else {
                            C23790vw c23790vw = new C23790vw();
                            reqPropsProviderProvideReqPropsProvider.fillReqContextProps(c23790vw, c058403f, i, i2);
                            reqContextProps = c23790vw;
                            c23780vv2 = c23780vv;
                        }
                        if (c058403f != null) {
                            currentTid = -1;
                            currentSeqId = -1;
                        } else {
                            currentTid = c058403f.getCurrentTid();
                            currentSeqId = c058403f.getCurrentSeqId();
                        }
                        C058403f c058403f2 = new C058403f();
                        c058403f2.A09 = str;
                        c058403f2.A05 = currentTid;
                        c058403f2.A02 = currentSeqId;
                        c058403f2.A04 = currentThreadId;
                        c058403f2.A00 = andIncrement;
                        c058403f2.A01 = i;
                        c058403f2.A07 = c23780vv2;
                        c058403f2.A08 = reqContextProps;
                        c058403f2.A03 = i2;
                        c058403f2.A06 = this;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c058403f2;
                    }
                    c23780vv = C08710Gr.A00;
                }
                if (reqPropsProviderProvideReqPropsProvider != null) {
                    if (reqPropsProviderProvideReqPropsProvider.shouldFillReqContextProps(c058403f, i, i2)) {
                    }
                }
                if (c058403f != null) {
                }
                C058403f c058403f22 = new C058403f();
                c058403f22.A09 = str;
                c058403f22.A05 = currentTid;
                c058403f22.A02 = currentSeqId;
                c058403f22.A04 = currentThreadId;
                c058403f22.A00 = andIncrement;
                c058403f22.A01 = i;
                c058403f22.A07 = c23780vv2;
                c058403f22.A08 = reqContextProps;
                c058403f22.A03 = i2;
                c058403f22.A06 = this;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c058403f22;
            }

            private void A01(C058403f c058403f) {
                ThreadLocal threadLocal = this.A01;
                StackExt stackExt = (StackExt) threadLocal.get();
                if (stackExt == null) {
                    stackExt = new StackExt() { // from class: X.0vu
                        public Object[] A01 = new Object[8];
                        public int A00 = 0;

                        @Override // com.facebook.fury.context.StackExt
                        public int currentCapacity() {
                            return this.A01.length;
                        }

                        @Override // com.facebook.fury.context.StackExt
                        public boolean isEmpty() {
                            return this.A00 == 0;
                        }

                        @Override // com.facebook.fury.context.StackExt
                        public void push(Object obj) {
                            Object[] objArrCopyOf = this.A01;
                            int length = objArrCopyOf.length;
                            int i = this.A00;
                            if (i >= length) {
                                int i2 = length >> 1;
                                if (length < 64) {
                                    i2 = length;
                                }
                                int i3 = length + i2;
                                if (i3 < 0) {
                                    throw AnonymousClass001.A0P(AbstractC10760Rg.A0i("Stack reached max capacity of ", "!", i));
                                }
                                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                                this.A01 = objArrCopyOf;
                            }
                            int i4 = this.A00;
                            this.A00 = i4 + 1;
                            objArrCopyOf[i4] = obj;
                        }

                        @Override // com.facebook.fury.context.StackExt
                        public int size() {
                            return this.A00;
                        }

                        @Override // com.facebook.fury.context.StackExt
                        public Object peek() {
                            if (isEmpty()) {
                                throw AnonymousClass001.A14();
                            }
                            return this.A01[this.A00 - 1];
                        }

                        @Override // com.facebook.fury.context.StackExt
                        public Object pop() {
                            if (isEmpty()) {
                                throw AnonymousClass001.A14();
                            }
                            Object[] objArr = this.A01;
                            int i = this.A00 - 1;
                            Object obj = objArr[i];
                            objArr[i] = null;
                            this.A00 = i;
                            return obj;
                        }
                    };
                    threadLocal.set(stackExt);
                }
                stackExt.push(c058403f);
                ReqContextLifecycleCallbacks reqContextLifecycleCallbacksProvideLifecycleCallbacks = this.A00.provideLifecycleCallbacks();
                if (reqContextLifecycleCallbacksProvideLifecycleCallbacks != null) {
                    reqContextLifecycleCallbacksProvideLifecycleCallbacks.onActivate(c058403f);
                }
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public /* bridge */ /* synthetic */ ReqContext continueReqContext(ReqContext reqContext, String str, int i, int i2, C0w0 c0w0) {
                C058403f c058403fA00 = A00((C058403f) reqContext, str, i, i2);
                A01(c058403fA00);
                return c058403fA00;
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public /* bridge */ /* synthetic */ ReqContext create(String str, int i, C0w0 c0w0) {
                C058403f c058403f;
                StackExt stackExt = (StackExt) this.A01.get();
                if (stackExt == null || stackExt.isEmpty() || (c058403f = (C058403f) stackExt.peek()) == null) {
                    c058403f = null;
                }
                C058403f c058403fA00 = A00(c058403f, str, 3, i);
                A01(c058403fA00);
                return c058403fA00;
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public /* bridge */ /* synthetic */ void deactivate(ReqContext reqContext) {
                ThreadLocal threadLocal = this.A01;
                StackExt stackExt = (StackExt) threadLocal.get();
                if (stackExt == null || stackExt.isEmpty() || stackExt.peek() != reqContext) {
                    return;
                }
                stackExt.pop();
                if (stackExt.isEmpty() && stackExt.currentCapacity() > 64) {
                    threadLocal.set(null);
                }
                ReqContextLifecycleCallbacks reqContextLifecycleCallbacksProvideLifecycleCallbacks = this.A00.provideLifecycleCallbacks();
                if (reqContextLifecycleCallbacksProvideLifecycleCallbacks != null) {
                    reqContextLifecycleCallbacksProvideLifecycleCallbacks.onDeactivate(reqContext);
                }
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public /* bridge */ /* synthetic */ void fail(ReqContext reqContext, Throwable th) {
                ReqContextExtensions reqContextExtensionsProvideReqContextExtensions = this.A00.provideReqContextExtensions();
                if (reqContextExtensionsProvideReqContextExtensions != null) {
                    reqContextExtensionsProvideReqContextExtensions.onReqContextFailure(reqContext, th);
                }
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public /* bridge */ /* synthetic */ ReqContext getActive() {
                StackExt stackExt = (StackExt) this.A01.get();
                if (stackExt == null || stackExt.isEmpty()) {
                    return null;
                }
                return (C058403f) stackExt.peek();
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public void reset() {
            }

            public C03I(ReqContextsCallbacks c03h2) {
                this.A00 = c03h2;
            }

            @Override // com.facebook.fury.context.ReqContextsPlugin
            public boolean accepts(ReqContext reqContext) {
                return reqContext instanceof C058403f;
            }
        });
        C03J c03j = new ThreadIdProvider() { // from class: X.03J
            @Override // com.facebook.fury.context.ThreadIdProvider
            public long getCurrentThreadId() {
                return Thread.currentThread().getId();
            }
        };
        A02 = c03j;
        A06 = c03j;
    }

    public static ReqContext A00() {
        return ((ReqContextsPlugin) A01.get()).getActive();
    }

    public static ReqContext A03(String str, int i) {
        if (str == null) {
            A06(FalcoACSProvider.TAG);
            throw C0RU.createAndThrow();
        }
        ReqContext reqContextA04 = A04(str, i);
        reqContextA04.close();
        return reqContextA04;
    }

    public static ReqContext A04(String str, int i) {
        ReqPropsProvider reqPropsProvider;
        if (str == null) {
            A06(FalcoACSProvider.TAG);
            throw C0RU.createAndThrow();
        }
        C0w0 c0w0A00 = C0w1.A00();
        if (c0w0A00 == C0w0.NONE) {
            return C03K.A00;
        }
        ReqContext reqContextA00 = A00();
        return (reqContextA00 == null || C0w1.A00() == C0w0.FINE || !((reqPropsProvider = A07) == null || (reqPropsProvider.canEnhanceCurrentScope(reqContextA00, 3, i) ^ true))) ? ((ReqContextsPlugin) A01.get()).create(str, i, c0w0A00) : new C058303e(reqContextA00);
    }

    public static void A05(ReqContext reqContext, Throwable th) {
        if (reqContext == null) {
            A06("ReqContext");
            throw C0RU.createAndThrow();
        }
        ReqContextsPlugin reqContextsPlugin = (ReqContextsPlugin) A01.get();
        if (reqContext instanceof C058303e) {
            reqContext = ((C058303e) reqContext).A00;
        }
        if (reqContextsPlugin.accepts(reqContext)) {
            reqContextsPlugin.fail(reqContext, th);
            return;
        }
        ReqContextLog reqContextLog = A05;
        if (reqContextLog != null) {
            reqContextLog.mo7w("ReqContexts", "fail() skipped");
        }
    }

    @Override // com.facebook.fury.context.ReqContextsCallbacks
    public long getCurrentThreadId() {
        return A06.getCurrentThreadId();
    }

    @Override // com.facebook.fury.context.ReqContextsCallbacks
    public ReqContextLifecycleCallbacks provideLifecycleCallbacks() {
        return A04;
    }

    @Override // com.facebook.fury.context.ReqContextsCallbacks
    public ReqContextExtensions provideReqContextExtensions() {
        return A03;
    }

    @Override // com.facebook.fury.context.ReqContextsCallbacks
    public ReqPropsProvider provideReqPropsProvider() {
        return A07;
    }

    public static void A06(String str) {
        throw new IllegalArgumentException(String.format("%s cannot be null.", str));
    }

    @Override // com.facebook.fury.context.ReqContextsCallbacks
    public int getTrackingPolicy() {
        return C0w1.A00().mValue;
    }
}
