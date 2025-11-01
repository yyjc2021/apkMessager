package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.DnL */
/* loaded from: classes6.dex */
public final class C29112DnL extends C0RQ implements Function0 {
    public final /* synthetic */ float $cardLength;
    public final /* synthetic */ C2JG $isImageFailed;
    public final /* synthetic */ C2JG $isImageLoaded;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C25059Bpo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29112DnL(C479229a c479229a, C2JG c2jg, C2JG c2jg2, C25059Bpo c25059Bpo, float f) {
        super(0);
        this.this$0 = c25059Bpo;
        this.$this_render = c479229a;
        this.$cardLength = f;
        this.$isImageLoaded = c2jg;
        this.$isImageFailed = c2jg2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C25059Bpo c25059Bpo = this.this$0;
        long j = C25059Bpo.A07;
        String str = c25059Bpo.A02.A02.A03;
        int iA02 = AbstractC165617oR.A02(this.$this_render, AbstractC165617oR.A07((int) this.$cardLength));
        C41681s6 c41681s6 = this.$this_render.A06;
        MigColorScheme migColorScheme = this.this$0.A03;
        C2JG c2jg = this.$isImageLoaded;
        C2JG c2jg2 = this.$isImageFailed;
        return AbstractC27707D0s.A00(c41681s6, migColorScheme, str, new C22490AmU(c2jg, c2jg2, 38), new C22490AmU(c2jg2, c2jg, 39), iA02, false);
    }
}
