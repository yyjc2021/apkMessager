package p000X;

import com.facebook.mantle.messenger.manager.MessengerRecommendationProvider;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.quickpromotion.filterextensions.impl.PostLoadInitializer;

/* renamed from: X.8q3 */
/* loaded from: classes5.dex */
public final class C186468q3 extends C0M7 {

    /* renamed from: $t */
    public final int f427$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186468q3(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f427$t = i;
        this.A05 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C186468q3) && ((C186468q3) obj).f427$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f427$t;
        this.A04 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((MessengerRecommendationProvider) this.A05).BFq(null, this);
            case 1:
                return StickerSuggestionsController.A00((StickerSuggestionsController) this.A05, null, this);
            case 2:
                return ((StickerSuggestionsController) this.A05).A02(null, null, null, null, this);
            case 3:
                return ((DefaultMutationEngineQueue) this.A05).A03(this);
            default:
                return PostLoadInitializer.A01((PostLoadInitializer) this.A05, null, this);
        }
    }
}
