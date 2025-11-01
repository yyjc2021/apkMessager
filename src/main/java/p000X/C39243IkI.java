package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;

/* renamed from: X.IkI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39243IkI extends HTS implements InterfaceC44321Kug, CallerContextable, InterfaceC44118KrO {
    public static final CallerContext A04 = CallerContext.A06(C39243IkI.class);
    public static final String __redex_internal_original_name = "PaymentsSectionImageTextFieldView";
    public FbDraweeView A00;
    public ImageBlockLayout A01;
    public BetterTextView A02;
    public TextWithEntitiesView A03;

    @Override // p000X.InterfaceC44321Kug
    public void Cy8(C58462jc c58462jc) {
        int iA0H;
        AnonymousClass066.A04("IMAGE_TEXT_FIELD".equals(c58462jc.A1L()));
        if (c58462jc.A0q() != null) {
            this.A01.setBackgroundResource(C01903.section_image_text_view_background);
            iA0H = AbstractC36435HSq.A0H(getContext());
        } else {
            iA0H = 0;
        }
        AbstractC165617oR.A11(this, iA0H);
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(getContext());
        TreeJNI treeJNIA0L = c58462jc.A0L(1854819208, I2N.class, -516810980);
        TextWithEntitiesView textWithEntitiesView = this.A03;
        if (treeJNIA0L == null) {
            textWithEntitiesView.setVisibility(8);
        } else {
            textWithEntitiesView.setVisibility(0);
            TextWithEntitiesView textWithEntitiesView2 = this.A03;
            textWithEntitiesView2.A02(fbUserSessionA0N, (GraphQLTextWithEntities) AbstractC41082Jbr.A01(treeJNIA0L, GraphQLTextWithEntities.class, -618821372), textWithEntitiesView2.getTextSize());
        }
        String strA0q = c58462jc.A0q();
        BetterTextView betterTextView = this.A02;
        if (strA0q == null) {
            betterTextView.setVisibility(8);
        } else {
            betterTextView.setVisibility(0);
            this.A02.setText(strA0q);
        }
        String strA0t = c58462jc.A0t(-877823864);
        ImageBlockLayout imageBlockLayout = this.A01;
        if (strA0t == null) {
            imageBlockLayout.A0P = false;
            View view = imageBlockLayout.A0L;
            if (view != null) {
                view.setVisibility(8);
                return;
            } else {
                imageBlockLayout.requestLayout();
                imageBlockLayout.invalidate();
                return;
            }
        }
        imageBlockLayout.A0P = true;
        View view2 = imageBlockLayout.A0L;
        if (view2 == null) {
            imageBlockLayout.requestLayout();
            imageBlockLayout.invalidate();
        } else {
            view2.setVisibility(0);
        }
        this.A00.A08(C0C4.A04(strA0t), A04);
    }
}
