package p000X;

import com.facebook.fury.props.ReqChainProps;
import java.util.Iterator;

/* renamed from: X.0Gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08710Gr implements ReqChainProps {
    public static final ReqChainProps A00 = new C08710Gr();

    public int hashCode() {
        return 0;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public boolean isEmpty() {
        return true;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public Iterator props() {
        return C23700vl.A00;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public int size() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj instanceof C08710Gr;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public boolean getBoolean(int i, boolean z) {
        return z;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public int getInt(int i, int i2) {
        return i2;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public long getLong(int i, long j) {
        return j;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public Object getObject(int i) {
        return null;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public String getString(int i) {
        return null;
    }
}
