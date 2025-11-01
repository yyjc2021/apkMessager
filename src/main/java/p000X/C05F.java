package p000X;

import com.facebook.fury.context.AcediaReqContexts;
import com.facebook.fury.props.ReadableProps;
import java.util.Iterator;

/* renamed from: X.05F, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05F implements ReadableProps {
    public final int A00;
    public final /* synthetic */ AcediaReqContexts A01;

    public C05F(AcediaReqContexts acediaReqContexts, int i) {
        this.A01 = acediaReqContexts;
        this.A00 = i;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public boolean getBoolean(int i, boolean z) {
        return this.A01.nativeGetBooleanProp(i, z, this.A00);
    }

    @Override // com.facebook.fury.props.ReadableProps
    public int getInt(int i, int i2) {
        return this.A01.nativeGetIntProp(i, i2, this.A00);
    }

    @Override // com.facebook.fury.props.ReadableProps
    public long getLong(int i, long j) {
        return this.A01.nativeGetLongProp(i, j, this.A00);
    }

    @Override // com.facebook.fury.props.ReadableProps
    public String getString(int i) {
        return this.A01.nativeGetStringProp(i, this.A00);
    }

    @Override // com.facebook.fury.props.ReadableProps
    public boolean isEmpty() {
        return this.A01.nativeGetPropCount(this.A00) <= 0;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public Iterator props() {
        return C23700vl.A00;
    }

    @Override // com.facebook.fury.props.ReadableProps
    public int size() {
        return this.A01.nativeGetPropCount(this.A00);
    }

    @Override // com.facebook.fury.props.ReadableProps
    public Object getObject(int i) {
        return null;
    }
}
