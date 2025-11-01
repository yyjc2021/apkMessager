package p000X;

import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29107DnG extends C0RQ implements Function0 {
    public final /* synthetic */ C273418w $eventLogger$delegate;
    public final /* synthetic */ C45441zC $rotate;
    public final /* synthetic */ float $rotation;
    public final /* synthetic */ C25020BpB this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29107DnG(C273418w c273418w, C45441zC c45441zC, C25020BpB c25020BpB, float f) {
        super(0);
        this.$rotate = c45441zC;
        this.$rotation = f;
        this.this$0 = c25020BpB;
        this.$eventLogger$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        AbstractC22354AkF.A1M(this.$rotate, this.$rotation);
        KA5 ka5A02 = C27842D9h.A00.A02(C27842D9h.A01(new AccelerateDecelerateInterpolator(), this.$rotate, null, this.$rotation + 6.0f, 250L), 250L);
        ka5A02.start();
        String str = ((EIG) this.this$0.A03).A01.A0G;
        if (str != null) {
            D8M d8m = (D8M) C273418w.A0D(this.$eventLogger$delegate);
            C25020BpB c25020BpB = this.this$0;
            MessengerStoryViewerLoggerData messengerStoryViewerLoggerData = new MessengerStoryViewerLoggerData(c25020BpB.A02, C18O.A0c(str), null, null, AbstractC22355AkG.A06(c25020BpB.A00), false);
            C34351GJl.A00(null, C2KN.A05, C2KO.A04, C2KS.A02, null, D8M.A01(d8m), messengerStoryViewerLoggerData);
        }
        return AbstractC22352AkD.A0K(new C22387Akn(ka5A02, 13));
    }
}
