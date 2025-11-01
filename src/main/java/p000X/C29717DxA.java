package p000X;

import android.content.Context;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxA */
/* loaded from: classes6.dex */
public final class C29717DxA extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1535$t;
    public final Object A00;
    public final String A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29717DxA(Object obj, String str, String str2, int i) {
        super(1);
        this.f1535$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x011a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        C41626Jkh c41626Jkh;
        Function0 function0;
        switch (this.f1535$t) {
            case 0:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                C47901MqB c47901MqB = ((C45170LUm) this.A00).A00;
                String str2 = this.A02;
                String str3 = this.A01;
                C18O.A1K(str2, 0, str3);
                C47901MqB.A00(c47901MqB);
                C62112rg c62112rgA0A = C18O.A0A(c47901MqB.A00, "client_fetch_paypallogin_success");
                if (c62112rgA0A.isSampled()) {
                    B2J b2j = new B2J();
                    Long lA0g = AbstractC18180ln.A0g(str3);
                    if (lA0g != null) {
                        b2j.A06("ad_id", lA0g);
                    }
                    b2j.A07(AnonymousClass000.A00(131), str2);
                    AbstractC93734aB.A1L(c62112rgA0A, c47901MqB.A01);
                    AbstractC22363AkO.A15(EnumC56835SXy.A0M, b2j, c62112rgA0A);
                    c62112rgA0A.A7f("error_message", str);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 1:
                M32 m32 = ((LVA) this.A00).A05;
                if (m32 != null) {
                    m32.handleMessage(this.A01, this.A02);
                }
                return C0Es.A00;
            case 2:
                String str4 = this.A02;
                INJ inj = (INJ) this.A00;
                if (C24750yX.areEqual(str4, inj.A03)) {
                    z = C24750yX.areEqual(this.A01, inj.A06);
                }
                return Boolean.valueOf(z);
            case 3:
                CZN czn = (CZN) this.A00;
                String str5 = this.A01;
                String str6 = this.A02;
                C07 c07 = (C07) czn;
                C24750yX.A0I(str5, str6);
                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(((D9J) c07.A0B.getValue()).A00), "messenger_ai_home_topic_click");
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A7f("topic_name", str5);
                    c62112rgA0A2.A7f("topic_id", str6);
                    c62112rgA0A2.Beo();
                }
                C22367AkT c22367AkT = c07.A08;
                if (c22367AkT != null) {
                    Context context = c07.A00;
                    InterfaceC875145m interfaceC875145m = c07.A03;
                    AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
                    c22367AkT.A0G(context, null, aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, interfaceC875145m, str6, str5, null);
                }
                return C0Es.A00;
            case 4:
                C25 c25 = (C25) obj;
                C24750yX.A0G(c25, 0);
                AbstractC93744aC.A0O(((D92) this.A00).A01).flowAnnotate(c25.A00, this.A01, this.A02);
                return C0Es.A00;
            case 5:
            default:
                c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = this.A01;
                c41626Jkh.A00 = EnumC39807IvE.A02;
                c41626Jkh.A02 = this.A02;
                function0 = ((C41743Jmo) this.A00).A01;
                break;
            case 6:
                c41626Jkh = (C41626Jkh) obj;
                C24750yX.A0G(c41626Jkh, 0);
                c41626Jkh.A03 = this.A01;
                c41626Jkh.A00 = EnumC39807IvE.A02;
                c41626Jkh.A02 = this.A02;
                function0 = ((C41741Jmm) this.A00).A01;
                break;
        }
        c41626Jkh.A06 = function0;
        return C0Es.A00;
    }
}
