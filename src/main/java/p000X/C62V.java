package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.62V */
/* loaded from: classes4.dex */
public final class C62V extends C0RQ implements Function0 {
    public final /* synthetic */ int $emojiIndexValue;
    public final /* synthetic */ C479229a $this_render;
    public final /* synthetic */ C62S this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62V(C479229a c479229a, C62S c62s, int i) {
        super(0);
        this.this$0 = c62s;
        this.$emojiIndexValue = i;
        this.$this_render = c479229a;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        List list = this.this$0.A00;
        if (list == null || list.isEmpty() || this.this$0.A00.size() < 3) {
            return null;
        }
        InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) C272118f.A01(66287);
        List list2 = this.this$0.A00;
        String strA0w = C18N.A0w(list2, this.$emojiIndexValue % list2.size());
        C479229a c479229a = this.$this_render;
        return interfaceC77103i2.Alc(strA0w, C2H6.A00(AbstractC480329m.A01(c479229a), Double.doubleToRawLongBits(18.0d)));
    }
}
