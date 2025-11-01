package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.Iterator;

/* renamed from: X.03K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C03K implements ReqContext {
    public static final ReqContext A00 = new C03K();

    @Override // com.facebook.fury.context.ReqContext, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getCurrentSeqId() {
        return -1;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getCurrentTid() {
        return -1L;
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getParentSeqId() {
        return -1;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getParentTid() {
        return -1L;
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

    @Override // com.facebook.fury.context.ReqContext
    public Iterator localProps() {
        return C08720Gs.A00.props();
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean getBoolean(int i, boolean z, int i2) {
        return z;
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getInt(int i, int i2, int i3) {
        return i2;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getLong(int i, long j, int i2) {
        return j;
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
