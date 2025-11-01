package p000X;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextsPlugin;
import com.facebook.fury.props.ReadableProps;
import com.facebook.fury.props.ReqChainProps;
import com.facebook.fury.props.ReqContextProps;
import java.util.Iterator;

/* renamed from: X.03f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C058403f implements ReqContext {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public long A04;
    public long A05;
    public ReqContextsPlugin A06;
    public ReqChainProps A07;
    public ReqContextProps A08;
    public String A09;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C058403f c058403f = (C058403f) obj;
                if (this.A04 != c058403f.A04 || this.A00 != c058403f.A00) {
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
        boolean z2;
        ReadableProps readableProps2;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    z2 = this.A08.getBoolean(i, z);
                    if (z2 == z) {
                        readableProps2 = this.A07;
                        return readableProps2.getBoolean(i, z);
                    }
                    return z2;
                }
                if (i2 != 3) {
                    return z;
                }
                z2 = this.A07.getBoolean(i, z);
                if (z2 == z) {
                    readableProps2 = this.A08;
                    return readableProps2.getBoolean(i, z);
                }
                return z2;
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

    @Override // com.facebook.fury.context.ReqContext
    public int getInt(int i, int i2, int i3) {
        ReadableProps readableProps;
        int i4;
        ReadableProps readableProps2;
        if (i3 == 0) {
            readableProps = this.A07;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    i4 = this.A08.getInt(i, i2);
                    if (i4 == i2) {
                        readableProps2 = this.A07;
                        return readableProps2.getInt(i, i2);
                    }
                    return i4;
                }
                if (i3 != 3) {
                    return i2;
                }
                i4 = this.A07.getInt(i, i2);
                if (i4 == i2) {
                    readableProps2 = this.A08;
                    return readableProps2.getInt(i, i2);
                }
                return i4;
            }
            readableProps = this.A08;
        }
        return readableProps.getInt(i, i2);
    }

    @Override // com.facebook.fury.context.ReqContext
    public long getLong(int i, long j, int i2) {
        ReadableProps readableProps;
        long j2;
        ReadableProps readableProps2;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    j2 = this.A08.getLong(i, j);
                    if (j2 == j) {
                        readableProps2 = this.A07;
                        return readableProps2.getLong(i, j);
                    }
                    return j2;
                }
                if (i2 != 3) {
                    return j;
                }
                j2 = this.A07.getLong(i, j);
                if (j2 == j) {
                    readableProps2 = this.A08;
                    return readableProps2.getLong(i, j);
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
        ReadableProps readableProps2;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    Object object = this.A08.getObject(i);
                    if (object != null) {
                        return object;
                    }
                    readableProps2 = this.A07;
                } else {
                    if (i2 != 3) {
                        return null;
                    }
                    Object object2 = this.A07.getObject(i);
                    if (object2 != null) {
                        return object2;
                    }
                    readableProps2 = this.A08;
                }
                return readableProps2.getObject(i);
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

    @Override // com.facebook.fury.context.ReqContext
    public String getString(int i, int i2) {
        ReadableProps readableProps;
        ReadableProps readableProps2;
        if (i2 == 0) {
            readableProps = this.A07;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    String string = this.A08.getString(i);
                    if (string != null) {
                        return string;
                    }
                    readableProps2 = this.A07;
                } else {
                    if (i2 != 3) {
                        return null;
                    }
                    String string2 = this.A07.getString(i);
                    if (string2 != null) {
                        return string2;
                    }
                    readableProps2 = this.A08;
                }
                return readableProps2.getString(i);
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
        if (!(reqContext instanceof C058403f)) {
            return false;
        }
        C058403f c058403f = (C058403f) reqContext;
        return this.A07.equals(c058403f.A07) && this.A08.equals(c058403f.A08);
    }

    public int hashCode() {
        return AnonymousClass002.A00(this.A04) + this.A00;
    }

    @Override // com.facebook.fury.context.ReqContext
    public boolean isFlagOn(int i) {
        return (i & this.A01) != 0;
    }

    @Override // com.facebook.fury.context.ReqContext
    public Iterator localProps() {
        return this.A08.props();
    }
}
