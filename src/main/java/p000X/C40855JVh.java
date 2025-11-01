package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JVh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C40855JVh {
    public final /* synthetic */ TextStylesLayout A00;

    public /* synthetic */ C40855JVh(TextStylesLayout textStylesLayout) {
        this.A00 = textStylesLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(List list) {
        C28051Cd c28051Cd;
        TextStylesLayout textStylesLayout = this.A00;
        if (list.isEmpty()) {
            textStylesLayout.A02.setVisibility(8);
            return;
        }
        C40619JLn c40619JLn = textStylesLayout.A03;
        if (c40619JLn == null) {
            c28051Cd = C57782iL.A0c;
        } else {
            JVU jvu = c40619JLn.A00.A0S;
            if ((jvu == null ? null : jvu.A00()) == C6HZ.A06) {
                c28051Cd = C57782iL.A0C;
            }
        }
        int iA0P = AbstractC36435HSq.A0P(list, C18N.A0Q(textStylesLayout.A0C).Atr(c28051Cd, 0));
        textStylesLayout.A0H((J60) ((C03R) list.get(iA0P)).first);
        LithoView lithoView = textStylesLayout.A02;
        Integer numValueOf = Integer.valueOf(iA0P);
        C40663JNf c40663JNf = new C40663JNf(textStylesLayout);
        ILW ilw = new ILW();
        ilw.A02 = list;
        ilw.A01 = numValueOf;
        ilw.A00 = c40663JNf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(ilw);
    }
}
