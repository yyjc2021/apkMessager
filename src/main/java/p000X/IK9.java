package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.orca.R$drawable.C01892;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IK9 extends C1H4 {
    public C42776KKx A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Context contextA00;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43510Kgd.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43511Kge.A00);
        C2JG c2jgA003 = C2JB.A00(c479229a, C43512Kgf.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, C43509Kgc.A00);
        C43748KkW c43748KkWA00 = C43748KkW.A00(c2jgA004, 7);
        C43748KkW c43748KkWA002 = C43748KkW.A00(c2jgA004, 8);
        EnumC39726Itv enumC39726Itv = EnumC39726Itv.A02;
        AbstractC40091J0f abstractC40091J0f = ((JYY) C2J4.A00(c479229a, HUP.A00(enumC39726Itv, c479229a, 19), new Object[]{enumC39726Itv})).A00;
        C42776KKx c42776KKx = this.A00;
        Boolean bool = c42776KKx.A00;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        String str = c42776KKx.A02;
        if (!zBooleanValue || (contextA00 = AbstractC460220k.A00(AbstractC480329m.A00(c479229a))) == null) {
            contextA00 = AbstractC480329m.A00(c479229a);
        }
        C41870Jqq c41870Jqq = (C41870Jqq) C2J4.A00(c479229a, C43748KkW.A00(this, 5), new Object[0]);
        List list = (List) C2J4.A00(c479229a, HUP.A00(c41870Jqq, this, 26), new Object[0]);
        boolean zA1U = AnonymousClass001.A1U(C2J4.A00(c479229a, C43748KkW.A00(list, 6), new Object[0]));
        Object objA00 = C2J4.A00(c479229a, HUP.A00(contextA00, c2jgA002, 24), new Object[0]);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C22687Apn(38, c2jgA002, this, contextA00, objA00));
        Function0 function0A002 = AbstractC76923hg.A00(c479229a, HUP.A00(c2jgA002, objA00, 25));
        C41968Jsf c41968Jsf = (C41968Jsf) C2J4.A00(c479229a, new HVK(4, contextA00, c41870Jqq, null, c2jgA00, c479229a, c2jgA003, c2jgA002), new Object[0]);
        C273418w c273418w = AbstractC48598NBo.A00;
        Drawable drawableA00 = AbstractC41132Jch.A00(c479229a, new C22457Alx(C01892.caa_central_images_messenger, 46, c479229a), AnonymousClass001.A1Z(C01892.caa_central_images_messenger));
        C42644KFn c42644KFnA01 = AbstractC41085Jbu.A01(c479229a, new C43399Kel(contextA00, c479229a, this, c41870Jqq, c41968Jsf, c43748KkWA002, c43748KkWA00, zA1U));
        if (AbstractC165627oS.A1Y(c2jgA00) || AbstractC165627oS.A1Y(c2jgA002)) {
            return AbstractC22352AkD.A0P();
        }
        C03R[] c03rArrA1b = AbstractC22356AkH.A1b(C41870Jqq.class, c41870Jqq, C18N.A17(C41968Jsf.class, c41968Jsf));
        C29Y c29y = C29X.A02;
        return AbstractC22352AkD.A0V(new C81573qV(AbstractC22361AkM.A0I(null), new C44010Kp5(contextA00, drawableA00, c2jgA003, c2jgA004, c42644KFnA01, abstractC40091J0f, this, c41870Jqq, c41968Jsf, str, list, c43748KkWA002, c43748KkWA00, function0A00, function0A002, zBooleanValue, zA1U)), c03rArrA1b, null);
    }
}
