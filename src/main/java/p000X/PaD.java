package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class PaD extends AbstractC22836AsU {
    public R7L A00;

    private final R7L A05(C118825ig c118825ig) {
        R7L r7l = this.A00;
        if (r7l != null) {
            return r7l;
        }
        Context context = c118825ig.A00;
        if (context == null) {
            throw AnonymousClass001.A0O();
        }
        R5U r5uA00 = P35.A00(context, new QMV("Bloks"));
        r5uA00.A01(new C51664OxH(r5uA00), InterfaceC56150Rwp.A04);
        r5uA00.A01(new C51678OxX(r5uA00), L6K.A00);
        r5uA00.A01(new C51672OxP(r5uA00, false), InterfaceC56151Rwq.A00);
        r5uA00.A01(new C51671OxO(r5uA00), InterfaceC56147Rwm.A00);
        r5uA00.A01(new C51667OxK(r5uA00), L6J.A01);
        r5uA00.A01(new C51776P2h(r5uA00), InterfaceC56152Rwr.A00);
        P34 p34 = new P34();
        ((AbstractC54465R6y) p34).A00 = r5uA00;
        C174988Ev c174988Ev = new C174988Ev();
        c174988Ev.A00 = r5uA00;
        p34.A00 = c174988Ev;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5uA00.A02(p34);
        R7L r7l2 = new R7L(r5uA00);
        r7l2.A08(921600);
        r7l2.A0D(false);
        R7L.A00(r7l2).D2K(false);
        this.A00 = r7l2;
        return r7l2;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        return AbstractC22364AkP.A0D(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    @Override // p000X.AbstractC22836AsU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        int i;
        ViewGroup viewGroup = (ViewGroup) view;
        AbstractC93764aE.A13(viewGroup, c118825ig, htz);
        R7L r7lA05 = A05(c118825ig);
        String strA0E = htz.A0E();
        if (strA0E != null) {
            i = strA0E.equals("front") ? 1 : 0;
        }
        C24750yX.A0F(r7lA05);
        r7lA05.A07(i);
        viewGroup.addView(r7lA05.A04());
        r7lA05.resume();
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        ViewGroup viewGroup = (ViewGroup) view;
        C24750yX.A0I(viewGroup, c118825ig);
        viewGroup.removeAllViews();
        R7L r7lA05 = A05(c118825ig);
        C24750yX.A0F(r7lA05);
        r7lA05.pause();
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return AbstractC22364AkP.A0D(context);
    }
}
