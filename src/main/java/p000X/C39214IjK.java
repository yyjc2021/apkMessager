package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.modelutil.BaseModel;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.guidedaction.GuidedActionItem;
import com.facebook.litho.LithoView;
import com.facebook.orca.R$color.C01872;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: X.IjK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39214IjK extends CustomLinearLayout {
    public ColorStateList A00;
    public View.OnClickListener A01;
    public ProgressBar A02;
    public RelativeLayout A03;
    public TextView A04;
    public TextView A05;
    public GlyphView A06;
    public C40894JWx A07;
    public GuidedActionItem A08;
    public JL5 A09;
    public JL6 A0A;
    public InterfaceC44098Kr4 A0B;
    public LithoView A0C;

    public static void A00(FbUserSession fbUserSession, C39214IjK c39214IjK, Integer num) {
        GuidedActionItem guidedActionItem = c39214IjK.A08;
        guidedActionItem.A01 = num;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            c39214IjK.A06.A00(c39214IjK.getContext().getColor(C01872._name_removed__res_0x7f18015b));
            TextView textView = c39214IjK.A05;
            textView.setTextColor(c39214IjK.A00);
            c39214IjK.A03.setEnabled(true);
            c39214IjK.A02.setVisibility(8);
            c39214IjK.A03.setVisibility(0);
            textView.setText(c39214IjK.A08.A05);
            c39214IjK.A04.setText(c39214IjK.A08.A04);
        } else if (iIntValue != 1) {
            if (iIntValue == 3 || iIntValue == 4) {
                c39214IjK.A03.setEnabled(false);
                c39214IjK.A02.setVisibility(0);
                c39214IjK.A03.setVisibility(8);
            } else if (iIntValue == 5) {
                c39214IjK.A03.setEnabled(false);
                c39214IjK.A02.setVisibility(8);
                c39214IjK.A03.setVisibility(0);
                c39214IjK.A06.A00(c39214IjK.getContext().getColor(C01872._name_removed__res_0x7f18015a));
                TextView textView2 = c39214IjK.A05;
                textView2.setText(c39214IjK.A08.A03);
                TextView textView3 = c39214IjK.A04;
                textView3.setText(c39214IjK.A08.A02);
                textView2.setTextColor(textView3.getTextColors());
            }
        } else if (!T9K.A01.contains(guidedActionItem.A00)) {
            c39214IjK.A03.setEnabled(false);
            c39214IjK.A02.setVisibility(8);
            c39214IjK.A03.setVisibility(0);
            AbstractC36436HSr.A14(c39214IjK.getResources(), c39214IjK.A05, 2132023444);
            c39214IjK.A04.setText(c39214IjK.A08.A04);
            LithoView lithoView = c39214IjK.A0C;
            Preconditions.checkNotNull(lithoView);
            lithoView.setVisibility(0);
        }
        InterfaceC44098Kr4 interfaceC44098Kr4 = c39214IjK.A0B;
        Preconditions.checkNotNull(interfaceC44098Kr4);
        GuidedActionItem guidedActionItem2 = c39214IjK.A08;
        C37332Hnu c37332Hnu = (C37332Hnu) interfaceC44098Kr4;
        Integer num2 = guidedActionItem2.A01;
        Integer num3 = C0RG.A0C;
        if (num2 == num3) {
            guidedActionItem2.A01 = C0RG.A00;
            c37332Hnu.A08.A07 = guidedActionItem2.A06;
            c37332Hnu.A09.A06(EnumC39839Ivk.FETCH_FRX_NT_PROMPT);
        } else if (num2 == C0RG.A01) {
            if (guidedActionItem2.A00 == SXZ.A0B) {
                c37332Hnu.A09.A06(EnumC39839Ivk.FETCH_REPORT_CONFIRMATION_PROMPT);
            }
            c37332Hnu.A04.post(new KV7(c39214IjK, c37332Hnu));
        } else {
            String str = guidedActionItem2.A09;
            ImmutableMap immutableMap = T9K.A00;
            if ("NegativeFeedbackRedirectAction".equals(str) && num2 == C0RG.A0j) {
                c37332Hnu.A08.A05 = "redirect_action";
                c37332Hnu.A09.A04();
            } else {
                SXZ sxz = guidedActionItem2.A00;
                if (sxz == SXZ.A0A && num2 == C0RG.A0j) {
                    c37332Hnu.A08.A0B = true;
                } else if (sxz == SXZ.A0B && num2 == C0RG.A0j) {
                    C41017Jao.A00("is_reported", true);
                }
            }
        }
        if (num == C0RG.A0N) {
            GuidedActionItem guidedActionItem3 = c39214IjK.A08;
            String str2 = guidedActionItem3.A09;
            ImmutableMap immutableMap2 = T9K.A00;
            boolean zEquals = "NegativeFeedbackRedirectAction".equals(str2);
            C40894JWx c40894JWx = c39214IjK.A07;
            if (!zEquals) {
                c40894JWx.A01(c39214IjK.getContext(), fbUserSession, guidedActionItem3, c39214IjK);
                return;
            }
            String str3 = guidedActionItem3.A0A;
            if (AbstractC29281Ij.A0A(str3)) {
                C40894JWx.A00(fbUserSession, c39214IjK);
                return;
            }
            Bundle bundleA0G = null;
            c40894JWx.A01((Context) c40894JWx.A03.get(), fbUserSession, guidedActionItem3, null);
            try {
                String strDecode = URLDecoder.decode(str3, "UTF-8");
                if (fbUserSession != ((C19p) c40894JWx.A02.get()).A02()) {
                    bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable(C18M.A00(7), C1CL.A02(fbUserSession));
                }
                ((GSD) c40894JWx.A01.get()).A03(c39214IjK.getContext(), bundleA0G, strDecode);
                c39214IjK.A0F(fbUserSession);
                return;
            } catch (UnsupportedEncodingException unused) {
                C40894JWx.A00(fbUserSession, c39214IjK);
                return;
            }
        }
        if (num != C0RG.A0Y) {
            if (num == num3) {
                c39214IjK.A07.A01(c39214IjK.getContext(), fbUserSession, c39214IjK.A08, null);
                return;
            }
            return;
        }
        C40894JWx c40894JWx2 = c39214IjK.A07;
        GuidedActionItem guidedActionItem4 = c39214IjK.A08;
        Object obj = BaseModel.A00;
        SCQ scq = new SCQ(null, -1409337219);
        scq.A1t(guidedActionItem4.A00, -501377101);
        String str4 = guidedActionItem4.A08;
        scq.A1W(3355, str4);
        BaseModelWithTree baseModelWithTree = (BaseModelWithTree) scq.A1S(AbstractC56223RyW.A00(84), C56522SCd.class, -1409337219);
        String strA0T = baseModelWithTree.A0T(3355);
        Preconditions.checkNotNull(strA0T);
        SXZ sxz2 = (SXZ) baseModelWithTree.A0P(SXZ.A0N, -501377101);
        Preconditions.checkNotNull(sxz2);
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA0T, "negative_feedback_action_id");
        I2I i2i = new I2I();
        GraphQlQueryParamSet.A00(c06tA0Q, ((C84783ws) i2i).A00, "input");
        C99824lL c99824lL = new C99824lL(i2i);
        if (str4 != null) {
            TreeBuilderJNI treeBuilderJNI = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder("Story", C64Z.class, -784233624);
            treeBuilderJNI.setString("id", str4);
            treeBuilderJNI.setString(AbstractC56223RyW.A00(173), "HIDDEN");
            treeBuilderJNI.setString(AbstractC56223RyW.A00(172), sxz2.name());
            c99824lL.A09((HT4) treeBuilderJNI.getResult(C58462jc.class, -784233624));
        }
        c40894JWx2.A03.get();
        ListenableFuture listenableFutureA04 = C1O9.A02(fbUserSession).A04(c99824lL);
        C1E6.A0C(c40894JWx2.A00, new HXI(0, fbUserSession, c39214IjK, c40894JWx2), listenableFutureA04);
    }

    public void A0F(FbUserSession fbUserSession) {
        if (this.A08.A01 == C0RG.A0Y) {
            Preconditions.checkNotNull(null);
            throw C0RU.createAndThrow();
        }
        A00(fbUserSession, this, C0RG.A0j);
    }
}
