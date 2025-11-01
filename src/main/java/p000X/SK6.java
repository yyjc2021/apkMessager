package p000X;

import com.facebook.msys.cql.dataclasses.ReadOnlyMessageMetadataDataclassAdapter;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public final class SK6 extends ECS {
    public ReadOnlyMessageMetadataDataclassAdapter A00;

    public InterfaceC113135Si A00(final int i) {
        ReadOnlyMessageMetadataDataclassAdapter readOnlyMessageMetadataDataclassAdapter = this.A00;
        if (readOnlyMessageMetadataDataclassAdapter == null) {
            readOnlyMessageMetadataDataclassAdapter = new ReadOnlyMessageMetadataDataclassAdapter();
            this.A00 = readOnlyMessageMetadataDataclassAdapter;
        }
        return (InterfaceC113135Si) readOnlyMessageMetadataDataclassAdapter.getNullableAdaptedObject(i, new Function0() { // from class: X.Tyg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SK6 sk6 = this.A01;
                return sk6.mResultSet.getString(i, 177);
            }
        });
    }
}
