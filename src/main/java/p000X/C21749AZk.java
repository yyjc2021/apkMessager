package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.aibot.logging.events.OnAIButtonRailTap;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AZk */
/* loaded from: classes5.dex */
public final class C21749AZk extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f847$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C21749AZk(Object obj, Object obj2, Object obj3, Object obj4, String str, String str2, int i) {
        super(1);
        this.f847$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A03 = obj4;
        this.A05 = str;
        this.A04 = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f847$t != 0) {
            C209489xe c209489xe = (C209489xe) obj;
            C24750yX.A0G(c209489xe, 0);
            InterfaceC22127AgD interfaceC22127AgD = c209489xe.A05;
            C41681s6 c41681s6 = (C41681s6) this.A00;
            C6BA c6ba = (C6BA) this.A02;
            InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) this.A01;
            interfaceC22127AgD.CEn(c41681s6, c6ba, c209489xe, interfaceC21908AcS);
            InterfaceC875945w interfaceC875945w = ((C167017ra) this.A03).A04;
            String strName = c209489xe.A06.name();
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            String str = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
            C24750yX.A0C(str);
            String strA05 = C6EI.A05(interfaceC164647mX);
            if (strA05 == null) {
                strA05 = ConstantsKt.CAMERA_ID_FRONT;
            }
            String str2 = this.A05;
            String str3 = this.A04;
            C24750yX.A0G(strName, 1);
            OnAIButtonRailTap onAIButtonRailTap = new OnAIButtonRailTap();
            onAIButtonRailTap.A00 = strName;
            onAIButtonRailTap.A04 = str;
            onAIButtonRailTap.A01 = strA05;
            onAIButtonRailTap.A03 = str2;
            onAIButtonRailTap.A02 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945w.Cjl(onAIButtonRailTap);
        } else {
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            String str4 = this.A04;
            String str5 = this.A05;
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "call_confirm_call_prompt_xma_click");
            if (c62112rgA0A.isSampled()) {
                try {
                    AbstractC93744aC.A1A(c62112rgA0A, Long.parseLong(str4));
                    c62112rgA0A.A6X("user_id", C18O.A0c(str5));
                    c62112rgA0A.Beo();
                } catch (NumberFormatException e) {
                    C18960nH.A0N("BizRtcCallCTAUtil", "logCallConfirmClickEvent failed with exception! pageId:%s userId:%s Exception:%s", str4, str5, e.getMessage());
                }
            }
            C21082A5y.A01((Context) this.A00, fbUserSession, (ThreadKey) this.A02, "page_call_prompt_xma");
        }
        return C0Es.A00;
    }
}
