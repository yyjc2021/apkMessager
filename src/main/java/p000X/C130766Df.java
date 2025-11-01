package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import com.facebook.msys.cql.dataclasses.XmaContentRefDataclassAdapter;
import com.facebook.msys.cql.dataclasses.XmaDataclassAdapter;

/* renamed from: X.6Df */
/* loaded from: classes4.dex */
public final class C130766Df extends ECS implements C6DJ {
    public ReadOnlyMessageMetadataDataclassAdapter A00;
    public XmaContentRefDataclassAdapter A01;
    public XmaDataclassAdapter A02;

    @Override // p000X.C6DJ
    public int AZp(int i) {
        return this.mResultSet.getInteger(i, 10);
    }

    @Override // p000X.C6DJ
    public String AjB() {
        return this.mResultSet.getString(0, 98);
    }

    @Override // p000X.C6DJ
    public InterfaceC114275Yq BPU() {
        XmaDataclassAdapter xmaDataclassAdapter = this.A02;
        if (xmaDataclassAdapter == null) {
            xmaDataclassAdapter = new XmaDataclassAdapter();
            this.A02 = xmaDataclassAdapter;
        }
        return (InterfaceC114275Yq) xmaDataclassAdapter.getNullableAdaptedObject(0, new C63842us(this, 9));
    }

    @Override // p000X.C6DJ
    public Integer BPX() {
        return this.mResultSet.getNullableInteger(0, 39);
    }
}
