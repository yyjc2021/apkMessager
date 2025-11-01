package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.rsys.callmanager.gen.CallApi;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Al2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22402Al2 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f882$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22402Al2(Object obj, Object obj2, String str, int i) {
        super(2);
        this.f882$t = i;
        this.A00 = obj;
        this.A02 = str;
        this.A01 = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        CallApi callApiAZD;
        C81673qg c81673qg;
        C41681s6 c41681s6AgU;
        String str;
        Resources resources;
        InterfaceC881248q interfaceC881248q;
        switch (this.f882$t) {
            case 0:
                if (C8R2.A0B(AbstractC165637oT.A0i((HTN) this.A00))) {
                    InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(this.A02);
                    if (interfaceC186928qq != null && (callApiAZD = interfaceC186928qq.AZD()) != null) {
                        callApiAZD.end(1, "other_in_app_call_connected", true);
                        callApiAZD.removeWhenEnded();
                    }
                }
                return C0Es.A00;
            case 1:
                ((Number) obj).intValue();
                ((Number) obj2).intValue();
                c81673qg = C81673qg.A00;
                C2H4 c2h4 = (C2H4) this.A00;
                c41681s6AgU = c2h4.A00;
                str = this.A02;
                resources = c41681s6AgU.A0C.getResources();
                interfaceC881248q = c2h4;
                break;
            case 2:
                AbstractC22352AkD.A1P(obj);
                AbstractC22352AkD.A1P(obj2);
                c81673qg = C81673qg.A00;
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A00;
                c41681s6AgU = interfaceC881248q2.AgU();
                str = this.A02;
                resources = AbstractC165607oQ.A09(c41681s6AgU);
                interfaceC881248q = interfaceC881248q2;
                break;
            default:
                ViewGroup viewGroup = (ViewGroup) obj2;
                C24750yX.A0G(viewGroup, 1);
                Float f = ((C25273Bta) this.A01).A00;
                if (f != null) {
                    float fFloatValue = f.floatValue();
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(fFloatValue);
                    gradientDrawable.setColor(0);
                    viewGroup.setBackground(gradientDrawable);
                    viewGroup.setClipToOutline(true);
                }
                String str2 = this.A02;
                Context context = ((C479229a) this.A00).A06.A0C;
                if (!str2.equals("IMPLEMENTATION")) {
                    throw C18O.A0T("No implementation bound to key: %s", new Object[]{str2});
                }
                C24750yX.A0G(context, 0);
                View view = new View(context);
                view.setTag(str2);
                viewGroup.addView(view);
                return new C2K7(new C43376KeO(view, viewGroup, str2, 26));
        }
        return Float.valueOf(c81673qg.A00(c41681s6AgU, str, resources.getDimension(C81543qS.A05(interfaceC881248q))));
    }
}
