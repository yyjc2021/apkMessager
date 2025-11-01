package p000X;

import com.facebook.messenger.msystrace.metadataprovider.advancedcrypto.AdvancedCryptoTransportQPLMetadataProvider;
import com.facebook.messenger.msystrace.metadataprovider.advancedcrypto.AdvancedCryptoTransportQPLMetadataSnapshot;
import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* renamed from: X.5Vn */
/* loaded from: classes4.dex */
public final class CallableC113815Vn extends AbstractC882549g implements Callable {
    public C0M4 A00;
    public InterfaceC76673fl A01;

    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return ((C1U3) this.A00.get()).A01(this);
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        Future future = (Future) obj;
        Future future2 = (Future) obj2;
        if (future != null && future2 != null) {
            try {
                AdvancedCryptoTransportQPLMetadataSnapshot advancedCryptoTransportQPLMetadataSnapshot = (AdvancedCryptoTransportQPLMetadataSnapshot) future.get();
                AdvancedCryptoTransportQPLMetadataSnapshot advancedCryptoTransportQPLMetadataSnapshot2 = (AdvancedCryptoTransportQPLMetadataSnapshot) future2.get();
                if (advancedCryptoTransportQPLMetadataSnapshot != null && advancedCryptoTransportQPLMetadataSnapshot2 != null) {
                    for (Map.Entry entry : AdvancedCryptoTransportQPLMetadataProvider.generateAnnotationMap(advancedCryptoTransportQPLMetadataSnapshot, advancedCryptoTransportQPLMetadataSnapshot2).entrySet()) {
                        quickEventImpl.B04().A06((String) entry.getKey(), entry.getValue());
                    }
                }
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "act_info";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 34;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return Future.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A00;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return AdvancedCryptoTransportQPLMetadataProvider.snapshot();
    }
}
