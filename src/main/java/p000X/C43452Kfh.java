package p000X;

import android.os.Looper;
import com.facebook.litho.ComponentTree;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kfh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43452Kfh extends C0RQ implements Function0 {
    public static final C43452Kfh A00 = new C43452Kfh();

    public C43452Kfh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (!AnonymousClass050.enableCollectionLayoutHandlerProvider) {
            return new InterfaceC44258Ktf() { // from class: X.3RE
                @Override // p000X.InterfaceC44258Ktf
                public InterfaceC873444p BBV() {
                    Looper looperA00 = ComponentTree.A00();
                    C24750yX.A0G(looperA00, 1);
                    return new HandlerC44511xU(looperA00);
                }
            };
        }
        KA7 ka7 = new KA7(AnonymousClass050.collectionLayoutHandlerPoolSize, AnonymousClass050.collectionLayoutHandlerPriority);
        ka7.A00(AnonymousClass050.collectionLayoutHandlerPoolActiveSize);
        return ka7;
    }
}
