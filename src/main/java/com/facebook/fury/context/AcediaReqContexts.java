package com.facebook.fury.context;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.props.ReadableProps;
import com.facebook.fury.props.ReqChainProps;
import com.facebook.fury.props.ReqContextProps;
import com.facebook.fury.props.ReqPropsProvider;
import com.facebook.fury.props.WritableProps;
import com.facebook.jni.HybridData;
import java.util.Iterator;
import java.util.LinkedList;
import p000X.C05C;
import p000X.C05F;
import p000X.C05G;
import p000X.C08710Gr;
import p000X.C08720Gs;
import p000X.C08730Gt;
import p000X.C0w0;
import p000X.C20050pB;
import p000X.C23610vX;
import p000X.C23650vd;
import p000X.C23780vv;
import p000X.C23790vw;

/* loaded from: classes.dex */
public class AcediaReqContexts implements ReqContextsPlugin, WritableProps {
    public static final int NOT_SET = -1;
    public final ReqContextsCallbacks mCallbacks;
    public final HybridData mHybridData;
    public final ThreadLocal mActiveContexts = new ThreadLocal();
    public final C05C mSequenceIdGenerator = new C05C();
    public final C05F mGlobalPropsReader = new C05F(this, 0);
    public final C05F mLocalPropsReader = new C05F(this, 1);
    public final C05G mFromReqContextReader = new ReqContext() { // from class: X.05G
        public C05G() {
        }

        @Override // com.facebook.fury.context.ReqContext, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // com.facebook.fury.context.ReqContext
        public boolean getBoolean(int i, boolean z, int i2) {
            return this.A00.nativeFromReqContextBooleanProp(i, z, i2);
        }

        @Override // com.facebook.fury.context.ReqContext
        public int getCurrentSeqId() {
            return this.A00.nativeFromReqContextCurrentSeqId();
        }

        @Override // com.facebook.fury.context.ReqContext
        public long getCurrentTid() {
            return this.A00.nativeFromReqContextCurrentTid();
        }

        @Override // com.facebook.fury.context.ReqContext
        public int getInt(int i, int i2, int i3) {
            return this.A00.nativeFromReqContextIntProp(i, i2, i3);
        }

        @Override // com.facebook.fury.context.ReqContext
        public long getLong(int i, long j, int i2) {
            return this.A00.nativeFromReqContextLongProp(i, j, i2);
        }

        @Override // com.facebook.fury.context.ReqContext
        public int getParentSeqId() {
            return this.A00.nativeFromReqContextParentSeqId();
        }

        @Override // com.facebook.fury.context.ReqContext
        public long getParentTid() {
            return this.A00.nativeFromReqContextParentTid();
        }

        @Override // com.facebook.fury.context.ReqContext
        public String getString(int i, int i2) {
            return this.A00.nativeFromReqContextStringProp(i, i2);
        }

        @Override // com.facebook.fury.context.ReqContext
        public String getTag() {
            return this.A00.nativeFromReqContextGetTag();
        }

        @Override // com.facebook.fury.context.ReqContext
        public int getType() {
            return this.A00.nativeFromReqContextType();
        }

        @Override // com.facebook.fury.context.ReqContext
        public Iterator globalProps() {
            return C23700vl.A00;
        }

        @Override // com.facebook.fury.context.ReqContext
        public boolean hasParent() {
            return this.A00.nativeFromReqContextHasParent();
        }

        @Override // com.facebook.fury.context.ReqContext
        public boolean isFlagOn(int i) {
            return this.A00.nativeFromReqContextFlagOn(i);
        }

        @Override // com.facebook.fury.context.ReqContext
        public Iterator localProps() {
            return C23700vl.A00;
        }

        @Override // com.facebook.fury.context.ReqContext
        public Object getObject(int i, int i2) {
            return null;
        }

        @Override // com.facebook.fury.context.ReqContext
        public boolean hasSameProps(ReqContext reqContext) {
            return false;
        }
    };

    private boolean canEnhanceCurrentScope(int i, int i2) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider;
        AcediaReqContext activeInternal = getActiveInternal(true);
        return activeInternal == null || ((reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider()) != null && reqPropsProviderProvideReqPropsProvider.canEnhanceCurrentScope(activeInternal, i, i2));
    }

    private C08730Gt createReqContextNode(AcediaReqContext acediaReqContext, String str, int i, int i2) {
        long currentTid;
        int currentSeqId;
        long currentThreadId = this.mCallbacks.getCurrentThreadId();
        int iA00 = this.mSequenceIdGenerator.A00();
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider();
        ReadableProps readablePropsCreateChainProps = acediaReqContext == null ? createChainProps(reqPropsProviderProvideReqPropsProvider, i, i2) : acediaReqContext.getReqChainProps();
        ReqContextProps reqContextPropsCreateContextProps = createContextProps(reqPropsProviderProvideReqPropsProvider, acediaReqContext, i, i2);
        if (acediaReqContext == null) {
            currentTid = -1;
            currentSeqId = -1;
        } else {
            currentTid = acediaReqContext.getCurrentTid();
            currentSeqId = acediaReqContext.getCurrentSeqId();
        }
        return new C08730Gt(this, readablePropsCreateChainProps, reqContextPropsCreateContextProps, str, currentSeqId, iA00, i, i2, currentTid, currentThreadId);
    }

    private int getFlags() {
        AcediaReqContext activeInternal = getActiveInternal(false);
        if (activeInternal == null || activeInternal.isPlaceholder()) {
            return -1;
        }
        return activeInternal.getFlags();
    }

    private int getParentSeqId() {
        AcediaReqContext activeInternal = getActiveInternal(false);
        if (activeInternal == null || activeInternal.isPlaceholder()) {
            return -1;
        }
        return activeInternal.getParentSeqId();
    }

    private long getParentTid() {
        AcediaReqContext activeInternal = getActiveInternal(false);
        if (activeInternal == null || activeInternal.isPlaceholder()) {
            return -1L;
        }
        return activeInternal.getParentTid();
    }

    private String getTag() {
        AcediaReqContext activeInternal = getActiveInternal(false);
        return (activeInternal == null || activeInternal.isPlaceholder()) ? "" : activeInternal.getTag();
    }

    private int getType() {
        AcediaReqContext activeInternal = getActiveInternal(false);
        if (activeInternal == null || activeInternal.isPlaceholder()) {
            return -1;
        }
        return activeInternal.getType();
    }

    public static native HybridData initHybrid(AcediaReqContexts acediaReqContexts, ReqContextsCallbacks reqContextsCallbacks);

    private C08730Gt materializePlaceholder() {
        String strNativeGetTag = nativeGetTag();
        long jNativeGetParentTid = nativeGetParentTid();
        int iNativeGetParentSeqId = nativeGetParentSeqId();
        long currentThreadId = this.mCallbacks.getCurrentThreadId();
        Number number = (Number) this.mSequenceIdGenerator.get();
        return new C08730Gt(this, materializeProps(this.mGlobalPropsReader), materializeProps(this.mLocalPropsReader), strNativeGetTag, iNativeGetParentSeqId, number == null ? -1 : number.intValue(), nativeGetFlags(), nativeGetType(), jNativeGetParentTid, currentThreadId);
    }

    public native boolean nativeFromReqContextBooleanProp(int i, boolean z, int i2);

    public native int nativeFromReqContextCurrentSeqId();

    public native long nativeFromReqContextCurrentTid();

    public native boolean nativeFromReqContextFlagOn(int i);

    public native String nativeFromReqContextGetTag();

    public native boolean nativeFromReqContextHasParent();

    public native int nativeFromReqContextIntProp(int i, int i2, int i3);

    public native long nativeFromReqContextLongProp(int i, long j, int i2);

    public native int nativeFromReqContextParentSeqId();

    public native long nativeFromReqContextParentTid();

    public native String nativeFromReqContextStringProp(int i, int i2);

    public native int nativeFromReqContextType();

    public native boolean nativeGetBooleanProp(int i, boolean z, int i2);

    private native int nativeGetFlags();

    public native int nativeGetIntProp(int i, int i2, int i3);

    public native long nativeGetLongProp(int i, long j, int i2);

    private native int nativeGetParentSeqId();

    private native long nativeGetParentTid();

    public native int nativeGetPropCount(int i);

    public native String nativeGetStringProp(int i, int i2);

    private native String nativeGetTag();

    private native int nativeGetType();

    private native void nativePopReqContext();

    private native void nativePushPlaceholder();

    private native void nativePutBooleanProp(int i, boolean z);

    private native void nativePutIntProp(int i, int i2);

    private native void nativePutLongProp(int i, long j);

    private native void nativePutStringProp(int i, String str);

    private native void nativeReset();

    private boolean shouldFillReqContextProps(int i, int i2) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider;
        AcediaReqContext activeInternal = getActiveInternal(true);
        return activeInternal == null || ((reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider()) != null && reqPropsProviderProvideReqPropsProvider.shouldFillReqContextProps(activeInternal, i, i2));
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public AcediaReqContext create(String str, int i, C0w0 c0w0) {
        AcediaReqContext activeInternal = getActiveInternal(true);
        if (activeInternal != null) {
            return continueReqContext(activeInternal, str, 3, i, c0w0);
        }
        C08730Gt c08730GtCreateReqContextNode = createReqContextNode(null, str, 3, i);
        onActivate(c08730GtCreateReqContextNode);
        return c08730GtCreateReqContextNode;
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public void deactivate(AcediaReqContext acediaReqContext) {
        if (acediaReqContext.equals(getActiveInternal(false))) {
            nativePopReqContext();
            onDeactivate();
        }
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public AcediaReqContext getActive() {
        return getActiveInternal(true);
    }

    static {
        C20050pB.loadLibrary("fury");
    }

    private void copyProps(int i) {
        AcediaReqContext activeInternal;
        ReadableProps reqChainProps;
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider();
        if (reqPropsProviderProvideReqPropsProvider == null || (activeInternal = getActiveInternal(false)) == null) {
            return;
        }
        if (i == 0) {
            reqChainProps = activeInternal.getReqChainProps();
        } else if (i != 1) {
            return;
        } else {
            reqChainProps = activeInternal.getReqContextProps();
        }
        reqPropsProviderProvideReqPropsProvider.copyProps(reqChainProps, this);
    }

    public static ReqChainProps createChainProps(ReqPropsProvider reqPropsProvider, int i, int i2) {
        if (reqPropsProvider == null || !reqPropsProvider.shouldFillReqChainProps(i, i2)) {
            return C08710Gr.A00;
        }
        C23780vv c23780vv = new C23780vv();
        reqPropsProvider.fillReqChainProps(c23780vv, i, i2);
        return c23780vv;
    }

    public static ReqContextProps createContextProps(ReqPropsProvider reqPropsProvider, ReqContext reqContext, int i, int i2) {
        if (reqPropsProvider == null || !reqPropsProvider.shouldFillReqContextProps(reqContext, i, i2)) {
            return C08720Gs.A00;
        }
        C23790vw c23790vw = new C23790vw();
        reqPropsProvider.fillReqContextProps(c23790vw, reqContext, i, i2);
        return c23790vw;
    }

    private void fillReqChainProps(int i, int i2) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider();
        if (reqPropsProviderProvideReqPropsProvider != null) {
            reqPropsProviderProvideReqPropsProvider.fillReqChainProps(this, i, i2);
        }
    }

    private void fillReqContextProps(int i, int i2) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider();
        if (reqPropsProviderProvideReqPropsProvider != null) {
            reqPropsProviderProvideReqPropsProvider.fillReqContextProps(this, this.mFromReqContextReader, i, i2);
        }
    }

    private AcediaReqContext getActiveInternal(boolean z) {
        AcediaReqContext acediaReqContext;
        LinkedList linkedList = (LinkedList) this.mActiveContexts.get();
        if (linkedList == null || (acediaReqContext = (AcediaReqContext) linkedList.peekFirst()) == null) {
            return null;
        }
        if (!z || !acediaReqContext.isPlaceholder()) {
            return acediaReqContext;
        }
        C08730Gt c08730GtMaterializePlaceholder = materializePlaceholder();
        linkedList.pollFirst();
        linkedList.push(c08730GtMaterializePlaceholder);
        return c08730GtMaterializePlaceholder;
    }

    private LinkedList getOrCreateReqContextsStack() {
        LinkedList linkedList = (LinkedList) this.mActiveContexts.get();
        if (linkedList != null) {
            return linkedList;
        }
        LinkedList linkedList2 = new LinkedList();
        this.mActiveContexts.set(linkedList2);
        return linkedList2;
    }

    private ReadableProps materializeProps(C05F c05f) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider();
        if (reqPropsProviderProvideReqPropsProvider == null || c05f.isEmpty()) {
            return C08720Gs.A00;
        }
        C23650vd c23650vd = new C23650vd();
        reqPropsProviderProvideReqPropsProvider.copyProps(c05f, c23650vd);
        return c23650vd;
    }

    private void onDeactivate() {
        AcediaReqContext acediaReqContext;
        ReqContextLifecycleCallbacks reqContextLifecycleCallbacksProvideLifecycleCallbacks;
        LinkedList linkedList = (LinkedList) this.mActiveContexts.get();
        if (linkedList == null || (acediaReqContext = (AcediaReqContext) linkedList.pollFirst()) == null || acediaReqContext.isPlaceholder() || (reqContextLifecycleCallbacksProvideLifecycleCallbacks = this.mCallbacks.provideLifecycleCallbacks()) == null) {
            return;
        }
        reqContextLifecycleCallbacksProvideLifecycleCallbacks.onDeactivate(acediaReqContext);
    }

    private void pushPlaceHolder() {
        this.mSequenceIdGenerator.A00();
        onActivate(C23610vX.A00);
    }

    private boolean shouldActivateSameContext(AcediaReqContext acediaReqContext, int i, int i2, C0w0 c0w0) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider;
        return (c0w0 != C0w0.COARSE || (reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider()) == null || reqPropsProviderProvideReqPropsProvider.canEnhanceCurrentScope(acediaReqContext, i, i2)) ? false : true;
    }

    private boolean shouldFillReqChainProps(int i, int i2) {
        ReqPropsProvider reqPropsProviderProvideReqPropsProvider = this.mCallbacks.provideReqPropsProvider();
        return reqPropsProviderProvideReqPropsProvider != null && reqPropsProviderProvideReqPropsProvider.shouldFillReqChainProps(i, i2);
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public AcediaReqContext continueReqContext(AcediaReqContext acediaReqContext, String str, int i, int i2, C0w0 c0w0) {
        if (c0w0 == C0w0.COARSE && shouldActivateSameContext(acediaReqContext, i, i2, c0w0)) {
            this.mSequenceIdGenerator.A00();
        } else {
            acediaReqContext = createReqContextNode(acediaReqContext, str, i, i2);
        }
        onActivate(acediaReqContext);
        return acediaReqContext;
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public void fail(AcediaReqContext acediaReqContext, Throwable th) {
        ReqContextExtensions reqContextExtensionsProvideReqContextExtensions = this.mCallbacks.provideReqContextExtensions();
        if (reqContextExtensionsProvideReqContextExtensions != null) {
            reqContextExtensionsProvideReqContextExtensions.onReqContextFailure(acediaReqContext, th);
        }
    }

    public AcediaReqContexts(ReqContextsCallbacks reqContextsCallbacks) {
        this.mCallbacks = reqContextsCallbacks;
        this.mHybridData = initHybrid(this, reqContextsCallbacks);
    }

    private void onActivate(AcediaReqContext acediaReqContext) {
        AcediaReqContext activeInternal;
        getOrCreateReqContextsStack().push(acediaReqContext);
        if (!acediaReqContext.isPlaceholder()) {
            nativePushPlaceholder();
        }
        ReqContextLifecycleCallbacks reqContextLifecycleCallbacksProvideLifecycleCallbacks = this.mCallbacks.provideLifecycleCallbacks();
        if (reqContextLifecycleCallbacksProvideLifecycleCallbacks != null) {
            C0w0 c0w0BKm = reqContextLifecycleCallbacksProvideLifecycleCallbacks.BKm();
            if ((acediaReqContext.isPlaceholder() && c0w0BKm == C0w0.NONE) || (activeInternal = getActiveInternal(true)) == null) {
                return;
            }
            reqContextLifecycleCallbacksProvideLifecycleCallbacks.onActivate(activeInternal);
        }
    }

    private void popReqContext() {
        onDeactivate();
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public boolean accepts(ReqContext reqContext) {
        return reqContext instanceof AcediaReqContext;
    }

    @Override // com.facebook.fury.props.WritableProps
    public void putBoolean(int i, boolean z) {
        nativePutBooleanProp(i, z);
    }

    @Override // com.facebook.fury.props.WritableProps
    public void putInt(int i, int i2) {
        nativePutIntProp(i, i2);
    }

    @Override // com.facebook.fury.props.WritableProps
    public void putLong(int i, long j) {
        nativePutLongProp(i, j);
    }

    @Override // com.facebook.fury.props.WritableProps
    public void putObject(int i, Object obj) {
    }

    @Override // com.facebook.fury.props.WritableProps
    public void putString(int i, String str) {
        nativePutStringProp(i, str);
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public void reset() {
        nativeReset();
    }

    @Override // com.facebook.fury.context.ReqContextsPlugin
    public /* bridge */ /* synthetic */ ReqContext getActive() {
        return getActiveInternal(true);
    }
}
