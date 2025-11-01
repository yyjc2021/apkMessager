package p000X;

import com.facebook.fury.context.AcediaReqContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.props.ReadableProps;
import java.util.Iterator;

/* renamed from: X.0vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23610vX implements AcediaReqContext {
    public static final C23610vX A00 = new C23610vX();

    @Override // com.facebook.fury.context.ReqContext, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getCurrentSeqId() {
        return 0;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getCurrentTid() {
        return 0L;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public int getFlags() {
        return 0;
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getParentSeqId() {
        return 0;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getParentTid() {
        return 0L;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public ReadableProps getReqChainProps() {
        return C08710Gr.A00;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public ReadableProps getReqContextProps() {
        return C08720Gs.A00;
    }

    @Override // com.facebook.fury.context.ReqContext
    public String getTag() {
        return "";
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getType() {
        return 0;
    }

    @Override // com.facebook.fury.context.ReqContext
    public Iterator globalProps() {
        return C08710Gr.A00.props();
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean hasParent() {
        return false;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public boolean isPlaceholder() {
        return true;
    }

    @Override // com.facebook.fury.context.ReqContext
    public Iterator localProps() {
        return C08720Gs.A00.props();
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean getBoolean(int i, boolean z, int i2) {
        return false;
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getInt(int i, int i2, int i3) {
        return 0;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getLong(int i, long j, int i2) {
        return 0L;
    }

    @Override // com.facebook.fury.context.ReqContext
    public Object getObject(int i, int i2) {
        return null;
    }

    @Override // com.facebook.fury.context.ReqContext
    public String getString(int i, int i2) {
        return null;
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean hasSameProps(ReqContext reqContext) {
        return false;
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean isFlagOn(int i) {
        return false;
    }
}
