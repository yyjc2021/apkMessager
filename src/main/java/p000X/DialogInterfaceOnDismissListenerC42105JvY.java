package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.facebook.litho.LithoView;

/* renamed from: X.JvY */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnDismissListenerC42105JvY implements DialogInterface.OnDismissListener {
    public InterfaceC44250KtX A01;
    public Dialog A00 = null;
    public final NCG A02 = (NCG) C272118f.A01(115087);

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(Context context, EnumC46640MIw enumC46640MIw, InterfaceC44250KtX interfaceC44250KtX) {
        DialogC37896Hzm dialogC37896Hzm;
        if (enumC46640MIw.ordinal() != 2) {
            DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(context);
            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
            C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6A0L, null);
            C1071951t c1071951tA05 = C1071851s.A05(c41681s6A0L, 0);
            c1071951tA05.A0p(16.0f);
            c1071951tA05.A0a(16.0f);
            c1071951tA05.A0D();
            anonymousClass273A01.A2P(c1071951tA05.A01);
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6A0L, null);
            C2IM c2imA05 = C2IK.A05(c41681s6A0L, 0);
            c2imA05.A34(context.getString(2132023201));
            c2imA05.A2j(14.0f);
            c2imA05.A1s(AnonymousClass277.LEFT, 12.0f);
            C41611rx c41611rx = C41601rw.A02;
            c2imA05.A2o(c41611rx.A02(context));
            c2imA05.A39(false);
            AbstractC36436HSr.A1Q(anonymousClass273A012, c2imA05);
            anonymousClass273A01.A2O(anonymousClass273A012);
            anonymousClass273A01.A2V();
            anonymousClass273A01.A11(42.0f);
            anonymousClass273A01.A0i(100.0f);
            AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
            LithoView lithoViewA0h = AbstractC36438HSt.A0h(c26uA01.A00, c41681s6A0L);
            AbstractC165617oR.A11(lithoViewA0h, c41611rx.A00(context));
            dialogC39082Ift.setContentView(lithoViewA0h);
            dialogC39082Ift.A09(K61.A00);
            dialogC39082Ift.getWindow().setSoftInputMode(16);
            dialogC39082Ift.getWindow().setStatusBarColor(c41611rx.A03(context, EnumC41571rt.A0X));
            dialogC37896Hzm = dialogC39082Ift;
        } else {
            DialogC37896Hzm dialogC37896Hzm2 = new DialogC37896Hzm(context);
            dialogC37896Hzm2.A05(true);
            dialogC37896Hzm2.A04(context.getString(2132023201));
            dialogC37896Hzm = dialogC37896Hzm2;
        }
        this.A00 = dialogC37896Hzm;
        this.A01 = interfaceC44250KtX;
        this.A01 = interfaceC44250KtX;
        dialogC37896Hzm.setOnDismissListener(this);
        this.A00.show();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.A00 = null;
        InterfaceC44250KtX interfaceC44250KtX = this.A01;
        if (interfaceC44250KtX != null) {
            interfaceC44250KtX.BQC();
            this.A01 = null;
        }
    }
}
