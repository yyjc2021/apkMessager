package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.5mi */
/* loaded from: classes4.dex */
public final class C120795mi extends C0RQ implements Function2 {
    public final /* synthetic */ C2JG $currentSelectedTab;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ List $initialTabComponents;
    public final /* synthetic */ Function1 $onTabSelected;
    public final /* synthetic */ int $resolvedInitialSelectedTab;
    public final /* synthetic */ int $tabCount;
    public final /* synthetic */ C120755me $tabRenderer;
    public final /* synthetic */ C120745md this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C120795mi(FbUserSession fbUserSession, C2JG c2jg, C120745md c120745md, C120755me c120755me, List list, Function1 function1, int i, int i2) {
        super(2);
        this.$initialTabComponents = list;
        this.this$0 = c120745md;
        this.$tabRenderer = c120755me;
        this.$fbUserSession = fbUserSession;
        this.$resolvedInitialSelectedTab = i;
        this.$currentSelectedTab = c2jg;
        this.$tabCount = i2;
        this.$onTabSelected = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC44603KzN interfaceC44603KzNACS;
        C479229a c479229a = (C479229a) obj;
        long j = ((C49502Gb) obj2).A00;
        C24750yX.A0G(c479229a, 0);
        Integer numA00 = AbstractC120805mj.A00(c479229a.A06, this.this$0.A03, this.$tabRenderer, this.$initialTabComponents, C49502Gb.A01(j));
        FbUserSession fbUserSession = this.$fbUserSession;
        int i = this.$resolvedInitialSelectedTab;
        int iIntValue = ((Number) this.$currentSelectedTab.A00()).intValue();
        C120745md c120745md = this.this$0;
        List list = c120745md.A05;
        List list2 = this.$initialTabComponents;
        C120755me c120755me = this.$tabRenderer;
        int i2 = this.$tabCount;
        EnumC44251wz enumC44251wz = c120745md.A00;
        int iIntValue2 = numA00.intValue();
        if (iIntValue2 != 0) {
            C2SW c2sw = new C2SW();
            c2sw.A01 = 0;
            if (iIntValue2 != 1) {
                C2SX c2sx = new C2SX();
                C44261x0 c44261x0 = new C44261x0(C44241wy.A0F);
                c44261x0.A01(enumC44251wz);
                c44261x0.A08 = true;
                c2sx.A00 = c44261x0.A00();
                c2sw.A07 = c2sx.A00();
            } else {
                c2sw.A02 = Integer.MIN_VALUE;
            }
            interfaceC44603KzNACS = c2sw.ACS();
        } else {
            C59F c59f = new C59F();
            c59f.A01 = i2;
            c59f.A02 = 1;
            interfaceC44603KzNACS = c59f.ACS();
        }
        int iA00 = C2H6.A00(c479229a.BAl(), Double.doubleToRawLongBits(AbstractC120815mk.A00(numA00, this.$tabCount)));
        int iA002 = C2H6.A00(c479229a.BAl(), Double.doubleToRawLongBits(AbstractC120815mk.A00));
        C120745md c120745md2 = this.this$0;
        return new C120825ml(fbUserSession, interfaceC44603KzNACS, c120745md2.A02, c120755me, list, list2, this.$onTabSelected, i, iIntValue, iA00, iA002, c120745md2.A06);
    }
}
