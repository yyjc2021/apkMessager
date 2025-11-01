package p000X;

import com.facebook.fury.props.ReqContextProps;
import java.util.Iterator;

/* renamed from: X.0Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08720Gs implements ReqContextProps {
    public static final ReqContextProps A00 = new C08720Gs();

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
        return obj instanceof C08720Gs;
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
