package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.KbD */
/* loaded from: classes8.dex */
public final class C43226KbD implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2469$t;
    public final Object A00;

    public C43226KbD(Context context, int i) {
        this.f2469$t = i;
        switch (i) {
            case 0:
            case 1:
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 22:
            case 26:
                this.A00 = context;
                break;
            default:
                this.A00 = context;
                break;
        }
    }

    public static C056602h A00(Object obj, int i) {
        return new C056602h(new C43226KbD(obj, i));
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f2469$t) {
            case 0:
                return AbstractC272018e.A07((Context) this.A00, 114914);
            case 1:
                return AbstractC272018e.A07((Context) this.A00, 114912);
            case 2:
                return AbstractC22353AkE.A0t(this.A00);
            case 3:
                return AbstractC165627oS.A12((Context) AbstractC93744aC.A0f((C1Ae) this.A00, 66026), 101205);
            case 4:
                return ECF.A1B();
            case 5:
                return AbstractC36437HSs.A0z((View) this.A00, 66271);
            case 6:
                return AbstractC165627oS.A12((Context) this.A00, 66562);
            case 7:
                return AbstractC272018e.A05(98322);
            case 8:
                return AbstractC272018e.A05(65776);
            case 9:
            case 12:
                return C273318u.A05((Context) this.A00, 132809);
            case 10:
            case 11:
                return AbstractC165627oS.A12((Context) this.A00, 132802);
            case 13:
            case 14:
            default:
                return AbstractC165627oS.A12((Context) this.A00, 115275);
            case 15:
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                gradientDrawableA0c.setShape(0);
                Context context = ((C41898JrJ) this.A00).A06;
                AbstractC36436HSr.A0x(context, gradientDrawableA0c, EnumC41571rt.A13, C41601rw.A02);
                gradientDrawableA0c.setCornerRadius(AbstractC165627oS.A02(context));
                gradientDrawableA0c.setStroke(AbstractC36438HSt.A09(context), 0);
                return gradientDrawableA0c;
            case 16:
                Paint paintA0U = AbstractC36435HSq.A0U();
                Context context2 = ((C41898JrJ) this.A00).A06;
                paintA0U.setTextSize(context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190058));
                paintA0U.setColor(-1);
                paintA0U.setTypeface(C43911wQ.A00(context2, paintA0U.getTypeface(), C0RG.A00, C0RG.A0C));
                paintA0U.setAntiAlias(true);
                paintA0U.setTextAlign(Paint.Align.CENTER);
                return paintA0U;
            case 17:
                C0M4 c0m4 = ((C41898JrJ) this.A00).A08;
                return Float.valueOf(AbstractC36436HSr.A00(((Paint) c0m4.get()).descent(), ((Paint) c0m4.get()).ascent()) - ((Paint) c0m4.get()).descent());
            case 18:
                GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
                gradientDrawableA0c2.setShape(1);
                Context context3 = ((C41898JrJ) this.A00).A06;
                gradientDrawableA0c2.setColor(context3.getColor(C01872._name_removed__res_0x7f180092));
                gradientDrawableA0c2.setStroke(context3.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190129) * 2, 0);
                return gradientDrawableA0c2;
            case 19:
                return ((J5E) this.A00).A00.getString(2132033851);
            case 20:
                return ((J5E) this.A00).A00.getString(2132033852);
            case 21:
                InterfaceC76673fl interfaceC76673fl = ((JQS) this.A00).A00;
                return C1C7.A03(interfaceC76673fl, ECI.A0F(interfaceC76673fl), 65744);
            case 22:
                Context context4 = (Context) this.A00;
                C24750yX.A0F(context4);
                return AbstractC165627oS.A12(context4, 132816);
            case 23:
                return C28231Dh.A01(ECF.A0A(((C40826JUd) this.A00).A08), 100793);
            case 24:
                return C28231Dh.A01(ECF.A0A(((C41800Jnn) this.A00).A09), 100793);
            case 25:
                Context context5 = (Context) this.A00;
                CallerContext callerContext = C37529HsO.A0a;
                return C28231Dh.A01(context5, 115590);
            case 26:
                return AbstractC165627oS.A12((Context) this.A00, 147526);
            case 27:
                return C28231Dh.A01(AbstractC93734aB.A0B((View) this.A00), 147526);
            case 28:
                return AbstractC272018e.A05(16675);
        }
    }

    public C43226KbD(Object obj, int i) {
        this.f2469$t = i;
        this.A00 = obj;
    }
}
