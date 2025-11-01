package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.msys.cql.dataclasses.ThreadMetadataAdapter;

/* renamed from: X.5Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C112335Oa extends ECS implements InterfaceC162797jO {
    public ThreadMetadataAdapter A00;

    @Override // p000X.InterfaceC162797jO
    public ThreadMetadata B03() {
        ThreadMetadataAdapter threadMetadataAdapter = this.A00;
        if (threadMetadataAdapter == null) {
            threadMetadataAdapter = new ThreadMetadataAdapter();
            this.A00 = threadMetadataAdapter;
        }
        return (ThreadMetadata) threadMetadataAdapter.getNullableAdaptedObject(0, new C63842us(this, 10));
    }
}
