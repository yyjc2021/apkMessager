package p000X;

import com.facebook.fury.context.AcediaReqContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextsPlugin;
import com.facebook.fury.props.ReadableProps;
import java.util.Iterator;

/* renamed from: X.0Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08730Gt implements AcediaReqContext {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final ReqContextsPlugin A06;
    public final ReadableProps A07;
    public final ReadableProps A08;
    public final String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AcediaReqContext) {
                ReqContext reqContext = (ReqContext) obj;
                if (this.A04 != reqContext.getCurrentTid() || this.A00 != reqContext.getCurrentSeqId()) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.fury.context.ReqContext, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A06.deactivate(this);
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean getBoolean(int i, boolean z, int i2) {
        ReadableProps readableProps;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    boolean z2 = this.A08.getBoolean(i, z);
                    if (z2 != z) {
                        return z2;
                    }
                    readableProps = this.A07;
                } else {
                    if (i2 != 3) {
                        return z;
                    }
                    boolean z3 = this.A07.getBoolean(i, z);
                    if (z3 != z) {
                        return z3;
                    }
                }
            }
            readableProps = this.A08;
        }
        return readableProps.getBoolean(i, z);
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getCurrentSeqId() {
        return this.A00;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getCurrentTid() {
        return this.A04;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public int getFlags() {
        return this.A01;
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getInt(int i, int i2, int i3) {
        ReadableProps readableProps;
        if (i3 == 0) {
            readableProps = this.A07;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = this.A08.getInt(i, i2);
                    if (i4 != i2) {
                        return i4;
                    }
                    readableProps = this.A07;
                } else {
                    if (i3 != 3) {
                        return i2;
                    }
                    int i5 = this.A07.getInt(i, i2);
                    if (i5 != i2) {
                        return i5;
                    }
                }
            }
            readableProps = this.A08;
        }
        return readableProps.getInt(i, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r1 == r5) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
    
        if (r1 == r5) goto L15;
     */
    @Override // com.facebook.fury.context.ReqContext
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getLong(int i, long j, int i2) {
        ReadableProps readableProps;
        long j2;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    j2 = this.A08.getLong(i, j);
                } else {
                    if (i2 != 3) {
                        return j;
                    }
                    j2 = this.A07.getLong(i, j);
                }
                return j2;
            }
            readableProps = this.A08;
        }
        return readableProps.getLong(i, j);
    }

    @Override // com.facebook.fury.context.ReqContext
    public Object getObject(int i, int i2) {
        ReadableProps readableProps;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Object object = this.A08.getObject(i);
                    if (object != null) {
                        return object;
                    }
                    readableProps = this.A07;
                } else {
                    if (i2 != 3) {
                        return null;
                    }
                    Object object2 = this.A07.getObject(i);
                    if (object2 != null) {
                        return object2;
                    }
                }
            }
            readableProps = this.A08;
        }
        return readableProps.getObject(i);
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getParentSeqId() {
        return this.A02;
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getParentTid() {
        return this.A05;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public ReadableProps getReqChainProps() {
        return this.A07;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public ReadableProps getReqContextProps() {
        return this.A08;
    }

    @Override // com.facebook.fury.context.ReqContext
    public String getString(int i, int i2) {
        ReadableProps readableProps;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    String string = this.A08.getString(i);
                    if (string != null) {
                        return string;
                    }
                    readableProps = this.A07;
                } else {
                    if (i2 != 3) {
                        return null;
                    }
                    String string2 = this.A07.getString(i);
                    if (string2 != null) {
                        return string2;
                    }
                }
            }
            readableProps = this.A08;
        }
        return readableProps.getString(i);
    }

    @Override // com.facebook.fury.context.ReqContext
    public String getTag() {
        return this.A09;
    }

    @Override // com.facebook.fury.context.ReqContext
    public int getType() {
        return this.A03;
    }

    @Override // com.facebook.fury.context.ReqContext
    public Iterator globalProps() {
        return this.A07.props();
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean hasParent() {
        return this.A05 != -1;
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean hasSameProps(ReqContext reqContext) {
        if (!(reqContext instanceof C08730Gt)) {
            return false;
        }
        C08730Gt c08730Gt = (C08730Gt) reqContext;
        return this.A07.equals(c08730Gt.A07) && this.A08.equals(c08730Gt.A08);
    }

    public int hashCode() {
        return AnonymousClass002.A00(this.A04) + this.A00;
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean isFlagOn(int i) {
        return (i & this.A01) != 0;
    }

    @Override // com.facebook.fury.context.AcediaReqContext
    public boolean isPlaceholder() {
        return false;
    }

    @Override // com.facebook.fury.context.ReqContext
    public Iterator localProps() {
        return this.A08.props();
    }

    public C08730Gt(ReqContextsPlugin reqContextsPlugin, ReadableProps readableProps, ReadableProps readableProps2, String str, int i, int i2, int i3, int i4, long j, long j2) {
        this.A09 = str;
        this.A05 = j;
        this.A02 = i;
        this.A04 = j2;
        this.A00 = i2;
        this.A01 = i3;
        this.A07 = readableProps;
        this.A08 = readableProps2;
        this.A03 = i4;
        this.A06 = reqContextsPlugin;
    }
}
