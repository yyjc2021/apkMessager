package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.PopupWindow;
import java.util.List;

/* renamed from: X.InY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39351InY extends AbstractC22836AsU {
    public final Handler A00;

    public C39351InY(C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
        this.A00 = AnonymousClass001.A09();
    }

    @Override // p000X.AbstractC22836AsU
    public View A0O(Context context) {
        return new View(context);
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, final C118825ig c118825ig, final HTZ htz, final Object obj) {
        final C40113J1c c40113J1c = (C40113J1c) HYL.A06(htz, c118825ig);
        if (c40113J1c == null) {
            throw AnonymousClass001.A0T("Popup container defines a controller but none was found");
        }
        this.A00.post(new Runnable() { // from class: X.KaZ
            public static final String __redex_internal_original_name = "BKBloksComponentsCdsInternalPopupBinderUtil$1$$ExternalSyntheticLambda0";

            public static View A00(C118825ig c118825ig2, HTZ htz2) {
                for (HTZ htz3 : htz2.A0J()) {
                    View viewA05 = htz3.A05(c118825ig2);
                    if (viewA05 != null || (viewA05 = A00(c118825ig2, htz3)) != null) {
                        return viewA05;
                    }
                }
                return null;
            }

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                String str2;
                C118825ig c118825ig2 = c118825ig;
                HTZ htz2 = htz;
                C40113J1c c40113J1c2 = c40113J1c;
                Object obj2 = obj;
                String strA00 = JBN.A00(htz2);
                HTZ htzA00 = AbstractC36967HgH.A00(HYL.A04(c118825ig2), new C36941Hfr(strA00));
                if (htzA00 != null) {
                    View viewA05 = htzA00.A05(c118825ig2);
                    if (viewA05 != null || (viewA05 = A00(c118825ig2, htzA00)) != null) {
                        PopupWindow popupWindow = c40113J1c2.A00;
                        List listAwH = htz2.AwH(32);
                        if (listAwH.size() >= 1) {
                            int[] iArr = (int[]) obj2;
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(viewA05.getWidth(), View.MeasureSpec.getMode(iArr[0]));
                            Context context = c118825ig2.A00;
                            J0P[] j0pArrA00 = AbstractC36654Hb3.A00(c118825ig2);
                            C36653Hb2 c36653Hb2 = C36667HbG.A04;
                            C49632Go c49632GoA01 = c36653Hb2.A01(context, null, c118825ig2, j0pArrA00, -1);
                            InterfaceC89304El interfaceC89304El = (InterfaceC89304El) listAwH.get(0);
                            int i = iArr[1];
                            C24750yX.A0G(interfaceC89304El, 1);
                            C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                            C2IB c2ib = c36653Hb2.A03(c49632GoA01, interfaceC89304El, null, AbstractC49552Gg.A00(iMakeMeasureSpec, i)).A01;
                            View contentView = popupWindow.getContentView();
                            C0OO.A00(contentView);
                            ((AbstractC36581HZq) contentView).D40(c2ib);
                            float fAp7 = htz2.Ap7(36, 0.0f);
                            float fAp72 = htz2.Ap7(38, 0.0f);
                            int iRound = Math.round(AbstractC36836He5.A00(context, fAp7));
                            int iRound2 = Math.round(AbstractC36836He5.A00(context, fAp72));
                            if (AbstractC36591Ha2.A00(context)) {
                                iRound = (-c2ib.A01()) - iRound;
                            }
                            popupWindow.showAsDropDown(viewA05, iRound, iRound2);
                            return;
                        }
                        str = "BKBloksComponentsCdsInternalPopupBinderUtil";
                        str2 = "Popup must have a child element.";
                    }
                    AbstractC36971HgL.A02(str, str2);
                }
                AbstractC36971HgL.A02("BKBloksComponentsCdsInternalPopupBinderUtil", String.format("Could not find component with anchor view id: %s", strA00));
                str = "BKBloksComponentsCdsInternalPopupBinderUtil";
                str2 = "Popup cannot find text input view to anchor to";
                AbstractC36971HgL.A02(str, str2);
            }
        });
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        C40113J1c c40113J1c = (C40113J1c) HYL.A06(htz, c118825ig);
        if (c40113J1c == null) {
            throw AnonymousClass001.A0T("Popup container defines a controller but none was found");
        }
        this.A00.removeCallbacksAndMessages(null);
        PopupWindow popupWindow = c40113J1c.A00;
        View contentView = popupWindow.getContentView();
        C0OO.A00(contentView);
        ((AbstractC36581HZq) contentView).D40(null);
        popupWindow.dismiss();
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return new View(context);
    }
}
