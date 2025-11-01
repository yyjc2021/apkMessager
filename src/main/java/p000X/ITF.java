package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListPopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class ITF extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C39070Ifg A02;

    public ITF() {
        super("SurveyDropdownQuestionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36441HSw.A0f(c45111yWA00);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -2036377512) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        C39070Ifg c39070Ifg = (C39070Ifg) c89744Gn.A03[0];
        View view = ((C4b5) obj).A00;
        C89744Gn c89744Gn2 = ((ITF) c4aq).A01;
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22352AkD.A0U(new Object[0], 1), ECE.A00(726));
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) c39070Ifg.A02);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator<E> it = immutableListCopyOf.iterator();
        while (it.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(it);
            arrayListA0t.add(js4A11.A01);
            AnonymousClass001.A1J(arrayListA0t2, js4A11.A00);
        }
        Context context = c41681s6.A0C;
        ListPopupWindow listPopupWindow = new ListPopupWindow(context);
        listPopupWindow.setAnchorView(view);
        listPopupWindow.setModal(true);
        listPopupWindow.setPromptPosition(0);
        listPopupWindow.setAdapter(new ArrayAdapter(context, C01932._name_removed__res_0x7f1e06ca, arrayListA0t));
        listPopupWindow.setOnItemClickListener(new K1K(listPopupWindow, c41681s6, c89744Gn2, c39070Ifg, arrayListA0t2));
        listPopupWindow.setOnDismissListener(new C34527Gaz(c41681s6, 5));
        listPopupWindow.show();
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C38713IWc c38713IWc = (C38713IWc) AbstractC165617oR.A0K(c41681s6);
        C39070Ifg c39070Ifg = this.A02;
        int i = c38713IWc.A00;
        boolean z = c38713IWc.A01;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        c26uA01.A21(anonymousClass277, 2132344837);
        c26uA01.A21(AnonymousClass277.RIGHT, 2132344837);
        c26uA01.A1N(C01882._name_removed__res_0x7f19002c);
        c26uA01.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f190002);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0g(40.0f);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_BETWEEN);
        String string = AbstractC165607oQ.A09(c41681s6).getString(2132031372);
        C4GG c4ggA0p = AbstractC36437HSs.A0p(c39070Ifg.A02);
        while (c4ggA0p.hasNext()) {
            JS4 js4A11 = AbstractC36435HSq.A11(c4ggA0p);
            if (js4A11.A00 == i) {
                string = js4A11.A01;
            }
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A1N(2132344837);
        c26uA012.A21(anonymousClass277, 2132344837);
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, string, 0);
        c2imA0h.A2t(C01882._name_removed__res_0x7f190017);
        EnumC41571rt enumC41571rt = EnumC41571rt.A1X;
        c2imA0h.A2p(enumC41571rt.attr);
        c26uA012.A2O(c2imA0h);
        anonymousClass273A01.A2P(c26uA012.A00);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2S(C01892.msgr_ic_down_chevron);
        c2ggA05.A2Q(enumC41571rt.attr);
        c2ggA05.A0Z(0.0f);
        c2ggA05.A0j(z ? 0.0f : 180.0f);
        anonymousClass273A01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        anonymousClass273A01.A14(EnumC41571rt.A2U.attr);
        anonymousClass273A01.A16(C01903.fig_white_background_with_pressed_state);
        anonymousClass273A01.A28("android.widget.Spinner");
        anonymousClass273A01.A1a(c41681s6.A0G(ITF.class, "SurveyDropdownQuestionComponent", new Object[]{c39070Ifg}, -2036377512));
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38713IWc();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38713IWc c38713IWc = (C38713IWc) abstractC64162vT;
        Integer numValueOf = Integer.valueOf(C39070Ifg.A00(this.A02));
        if (numValueOf != null) {
            c38713IWc.A00 = numValueOf.intValue();
        }
        c38713IWc.A01 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, Integer.valueOf(C01932._name_removed__res_0x7f1e06ca), this.A02, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
