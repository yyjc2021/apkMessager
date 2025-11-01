package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class HVK extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2129$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HVK(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(0);
        this.f2129$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A06 = obj5;
        this.A05 = obj6;
        this.A04 = obj7;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f2129$t) {
            case 0:
                C273418w c273418w = (C273418w) this.A02;
                JXy jXy = (JXy) C273418w.A0D(c273418w);
                IR9 ir9 = (IR9) this.A06;
                Integer numA05 = IR9.A05(ir9);
                ThreadKey threadKey = ir9.A08;
                boolean zA15 = threadKey.A15();
                jXy.A02(zA15, numA05);
                C41790Jnc c41790Jnc = (C41790Jnc) this.A03;
                c41790Jnc.A03(C0RG.A00, IR9.A05(ir9), null, zA15);
                C40988JaI c40988JaI = (C40988JaI) this.A00;
                C41792Jnf c41792Jnf = (C41792Jnf) this.A04;
                if (IR9.A05(ir9).intValue() != 1) {
                    c41792Jnf.A04(threadKey.A1T());
                } else {
                    c40988JaI.A05(threadKey.A1T());
                }
                C42300K2f c42300K2f = new C42300K2f(this.A01, 4);
                C41998JtT c41998JtT = (C41998JtT) this.A05;
                C42300K2f c42300K2f2 = new C42300K2f(c41998JtT, 5);
                c41998JtT.A04.observeForever(c42300K2f);
                c41998JtT.A05.observeForever(new C42300K2f(ir9, 3));
                c41998JtT.A06();
                LiveData liveData = ir9.A05;
                if (liveData != null) {
                    liveData.observeForever(c42300K2f2);
                }
                return AbstractC22352AkD.A0K(new HXQ(3, c42300K2f, c273418w, c40988JaI, c41790Jnc, ir9, c41998JtT, c41792Jnf, c42300K2f2));
            case 1:
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                C140626hx c140626hx = (C140626hx) this.A06;
                InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
                C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
                MigColorScheme migColorScheme = c149256xQ.BJF().A0E;
                C24750yX.A0C(migColorScheme);
                C7t9 c7t9 = (C7t9) this.A04;
                InterfaceC147926v3 interfaceC147926v3AyX = c140626hx.AyX();
                boolean zBDt = c140626hx.BDt();
                C46F c46f = (C46F) this.A03;
                InterfaceC90084Ig interfaceC90084IgAr1 = c149256xQ.Ar1();
                C1727885c c1727885c = new C1727885c(AbstractC93734aB.A1E(new C0K4[]{((MobileConfigUnsafeContext) c140626hx.A06()).Ac4(36310632781513682L) ? new C149536xs(HVQ.A00) : null, new C149536xs(new C187258rT(c140626hx, 7))}));
                C1727985d c1727985d = new C1727985d();
                return new C188078te(fbUserSession, migColorScheme, (InterfaceC22044Aeg) this.A02, C18N.A1X(C1CO.A03(), 72340525009212817L) ? (InterfaceC22180Ah9) C273418w.A0D(c149256xQ.A03) : null, c46f, (InterfaceC22045Aeh) this.A00, c7t9, interfaceC22348Ak9Af7, interfaceC90084IgAr1, c1727885c, interfaceC147926v3AyX, c1727985d, c149256xQ.A0C, (C08Q) this.A05, zBDt);
            case 2:
                ((Function0) this.A00).invoke();
                C45441zC c45441zC = (C45441zC) this.A05;
                Float fValueOf = Float.valueOf(1.0f);
                c45441zC.A00(fValueOf);
                ((C45441zC) this.A06).A00(fValueOf);
                C45441zC c45441zC2 = (C45441zC) this.A02;
                Float fValueOf2 = Float.valueOf(0.0f);
                c45441zC2.A00(fValueOf2);
                ((C45441zC) this.A01).A00(fValueOf);
                ((C45441zC) this.A03).A00(fValueOf2);
                ((C45441zC) this.A04).A00(fValueOf2);
                break;
            case 3:
                C25188Brt c25188Brt = (C25188Brt) this.A06;
                C479229a c479229a = (C479229a) this.A05;
                return C25188Brt.A05(c25188Brt.A00, c479229a.A06, (C45441zC) this.A03, (C45441zC) this.A00, (C1075453g) this.A02, (C1075453g) this.A01, c479229a, c25188Brt);
            case 4:
                C2JG c2jg = (C2JG) this.A05;
                C2JG c2jg2 = (C2JG) this.A03;
                HU8 hu8 = new HU8(c2jg, c2jg2, (C2JG) this.A04, 34);
                C41681s6 c41681s6 = ((C479229a) this.A06).A06;
                Object objA0M = c41681s6.A0M(C40301J8w.class);
                if (objA0M == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C40301J8w c40301J8w = (C40301J8w) objA0M;
                Object objA0M2 = c41681s6.A0M(KKJ.class);
                if (objA0M2 != null) {
                    return new C41968Jsf((C41870Jqq) this.A02, c40301J8w, C43748KkW.A00(c2jg, 3), C43748KkW.A00(hu8, 4), new C22428AlS(36, objA0M2, this.A01, hu8, c2jg2));
                }
                throw AnonymousClass001.A0P("Required value was null.");
            case 5:
                AbstractC41947JsH.A01((Context) this.A01, (AnonymousClass473) this.A02, (ImagineCanvasParams) this.A00, (InterfaceC44183KsR) this.A03, (Function0) this.A04, (Function1) this.A06, (Function1) this.A05);
                break;
            case 6:
                AbstractC41947JsH.A02((Context) this.A01, (AnonymousClass473) this.A02, (ImagineCanvasParams) this.A00, (InterfaceC44183KsR) this.A03, (Function0) this.A04, (Function1) this.A06, (Function1) this.A05);
                break;
            default:
                Function1 function1 = ((IRQ) this.A06).A09;
                C2JG c2jg3 = (C2JG) this.A03;
                function1.invoke(c2jg3.A00());
                c2jg3.A03(AbstractC22360AkL.A0l(c2jg3.A00()));
                break;
        }
        return C0Es.A00;
    }
}
