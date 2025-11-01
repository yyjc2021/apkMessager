package androidx.compose.foundation.gestures;

import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36440HSv;
import p000X.AbstractC42681u7;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C10700Qz;
import p000X.C18N;
import p000X.C58590TYn;
import p000X.C58591TYo;
import p000X.EnumC56735STs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60047U5h;
import p000X.U7K;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", m489f = "Scrollable.kt", i = {}, m490l = {837}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ScrollingLogic$doFlingAnimation$2 extends C0NU implements Function2 {
    public final /* synthetic */ long $available;
    public final /* synthetic */ C10700Qz $result;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ ScrollingLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, InterfaceC09350Kg interfaceC09350Kg, C10700Qz c10700Qz, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = scrollingLogic;
        this.$result = c10700Qz;
        this.$available = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.this$0, interfaceC09350Kg, this.$result, this.$available);
        scrollingLogic$doFlingAnimation$2.L$0 = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ScrollingLogic$doFlingAnimation$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        ScrollingLogic scrollingLogic;
        C10700Qz c10700Qz;
        long j;
        ScrollingLogic scrollingLogic2;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            U7K u7k = (U7K) this.L$0;
            scrollingLogic = this.this$0;
            C58590TYn c58590TYn = new C58590TYn(u7k, scrollingLogic);
            c10700Qz = this.$result;
            long j2 = this.$available;
            InterfaceC60047U5h interfaceC60047U5h = scrollingLogic.A02;
            j = c10700Qz.element;
            float fA00 = scrollingLogic.A04 == EnumC56735STs.A02 ? AbstractC36440HSv.A00(j2) : AbstractC56224RyX.A03(j2);
            if (scrollingLogic.A0C) {
                fA00 *= -1.0f;
            }
            this.L$0 = scrollingLogic;
            this.L$1 = scrollingLogic;
            this.L$2 = c10700Qz;
            this.J$0 = j;
            this.label = 1;
            C58591TYo c58591TYo = (C58591TYo) interfaceC60047U5h;
            c58591TYo.A00 = 0;
            obj = AbstractC42681u7.A00(this, c58591TYo.A02, new DefaultFlingBehavior$performFling$2(c58591TYo, c58590TYn, null, fA00));
            if (obj == c0ay) {
                return c0ay;
            }
            scrollingLogic2 = scrollingLogic;
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            j = this.J$0;
            c10700Qz = (C10700Qz) this.L$2;
            scrollingLogic = (ScrollingLogic) this.L$1;
            scrollingLogic2 = (ScrollingLogic) this.L$0;
            C0AX.A01(obj);
        }
        float fA002 = C18N.A00(obj);
        if (scrollingLogic2.A0C) {
            fA002 *= -1.0f;
        }
        c10700Qz.element = scrollingLogic.A04 == EnumC56735STs.A02 ? AbstractC56225RyY.A0O(fA002, AbstractC56224RyX.A04(KeyPairVersion.UINT32MAX, j)) : AbstractC56225RyY.A0O(AbstractC36440HSv.A00(j), fA002);
        return C0Es.A00;
    }
}
