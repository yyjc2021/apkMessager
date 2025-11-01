package p000X;

import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Kou, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43999Kou extends C0RQ implements Function2 {
    public final /* synthetic */ boolean $isHighContrastGlimmer;
    public final /* synthetic */ C41601rw $myTheme;
    public final /* synthetic */ boolean $shouldUseGlimmerTailLoad;
    public final /* synthetic */ boolean $shouldUseSetGlimmerTailLoad;
    public final /* synthetic */ C38590IRg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43999Kou(C41601rw c41601rw, C38590IRg c38590IRg, boolean z, boolean z2, boolean z3) {
        super(2);
        this.this$0 = c38590IRg;
        this.$myTheme = c41601rw;
        this.$isHighContrastGlimmer = z;
        this.$shouldUseGlimmerTailLoad = z2;
        this.$shouldUseSetGlimmerTailLoad = z3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C37105Hic c37105Hic = (C37105Hic) obj2;
        C24750yX.A0G(c37105Hic, 1);
        C38590IRg c38590IRg = this.this$0;
        D50 d50 = c38590IRg.A02;
        EnumC25909CJh enumC25909CJh = c38590IRg.A03;
        C41601rw c41601rw = this.$myTheme;
        int i = c38590IRg.A00;
        boolean z = this.$isHighContrastGlimmer;
        boolean z2 = this.$shouldUseGlimmerTailLoad;
        boolean z3 = this.$shouldUseSetGlimmerTailLoad;
        long jA0B = C18N.A0B(C41868Jqo.A00(), 72621604850238232L);
        C24750yX.A0G(d50, 0);
        C24750yX.A0H(enumC25909CJh, 1, c41601rw);
        Systrace.A07(new RunnableC43175KaJ(c41601rw, d50, c37105Hic, enumC25909CJh, new C41797Jnk(), AbstractC22352AkD.A0x(), i, jA0B, z3, z2, z), "glimmer_drawable_prepareAnimator");
        c37105Hic.start();
        return new C2K7(new C50366OOc(c37105Hic, 25));
    }
}
