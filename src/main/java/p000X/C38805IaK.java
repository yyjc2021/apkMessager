package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPoll;
import com.facebook.messaging.montage.model.cards.MontageFeedbackPollOption;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.photos.editing.InteractivePollStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.IaK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38805IaK extends AbstractC42001JtZ {
    public static final C865641e A0J = C865641e.A02(30.0d, 5.0d);
    public View.OnFocusChangeListener A00;
    public View A01;
    public View A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public TextView.OnEditorActionListener A05;
    public FbUserSession A06;
    public C1079354x A07;
    public InteractivePollStickerLayer A08;
    public InterfaceC44302KuN A09;
    public LayerEditText A0A;
    public LayerEditText A0B;
    public LayerEditText A0C;
    public JNZ A0D;
    public C40854JVg A0E;
    public C51X A0F;
    public C113475Ty A0G;
    public boolean A0H;
    public boolean A0I;

    public static RectF A00(View view) {
        return AbstractC36435HSq.A0b(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
    }

    public static String A01(LayerEditText layerEditText) {
        return AbstractC29281Ij.A0A(AbstractC22356AkH.A0p(layerEditText)) ? layerEditText.getHint() == null ? "" : layerEditText.getHint().toString() : AbstractC22356AkH.A0p(layerEditText);
    }

    public static void A02(EditText editText, C38805IaK c38805IaK) {
        AbstractC36441HSw.A0S(editText, true);
        editText.requestFocus();
        Object objA0q = AbstractC36438HSt.A0q(c38805IaK.A04);
        Preconditions.checkNotNull(objA0q);
        ((InputMethodManager) objA0q).showSoftInput(editText, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(C38805IaK c38805IaK) {
        InteractivePollStickerLayer interactivePollStickerLayer;
        boolean z;
        MontageFeedbackPoll montageFeedbackPoll;
        View viewA0F = AbstractC36439HSu.A0F(c38805IaK.A02);
        if (viewA0F == null) {
            interactivePollStickerLayer = c38805IaK.A08;
            montageFeedbackPoll = null;
        } else {
            View view = c38805IaK.A02;
            float x = view.getX() + AbstractC36435HSq.A0M(view);
            float y = view.getY() + (view.getHeight() / 2);
            float fA02 = x - (AbstractC36440HSv.A02(view, c38805IaK) / 2.0f);
            View view2 = c38805IaK.A01;
            float x2 = fA02 + (view2.getX() * c38805IaK.A09());
            float fA03 = (y - (AbstractC36440HSv.A03(view, c38805IaK) / 2.0f)) + (view2.getY() * c38805IaK.A0A());
            PointF pointFA06 = AbstractC42001JtZ.A06(AbstractC36435HSq.A0X((AbstractC36440HSv.A02(view2, c38805IaK) / 2.0f) + x2, (AbstractC36440HSv.A03(view2, c38805IaK) / 2.0f) + fA03), view, c38805IaK, x2, fA03);
            RectF rectFA00 = c38805IaK.A0E.A00();
            float fA04 = (AbstractC36435HSq.A04(viewA0F) - rectFA00.width()) / 2.0f;
            float fA01 = AbstractC36440HSv.A01(rectFA00, viewA0F);
            double dWidth = (pointFA06.x - fA04) / rectFA00.width();
            double dHeight = (pointFA06.y - fA01) / rectFA00.height();
            View view3 = c38805IaK.A01;
            MontageStickerOverlayBounds montageStickerOverlayBounds = new MontageStickerOverlayBounds(dWidth, dHeight, AbstractC36440HSv.A02(view3, c38805IaK) / rectFA00.width(), AbstractC36440HSv.A03(view3, c38805IaK) / rectFA00.height(), c38805IaK.A08());
            interactivePollStickerLayer = c38805IaK.A08;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            String strValueOf = String.valueOf(c38805IaK.A0F.A02());
            String strA01 = A01(c38805IaK.A0C);
            arrayListA0t.add(new MontageFeedbackPollOption(null, A01(c38805IaK.A0A), 0, 0, 0));
            arrayListA0t.add(new MontageFeedbackPollOption(null, A01(c38805IaK.A0B), 0, 0, 0));
            if (AbstractC29281Ij.A0A(c38805IaK.A0C.getText()) && AbstractC29281Ij.A0A(c38805IaK.A0A.getText())) {
                z = false;
                if (!AbstractC29281Ij.A0A(c38805IaK.A0B.getText())) {
                }
                String strA0k = AbstractC10760Rg.A0k("(", AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, Double.valueOf(montageStickerOverlayBounds.A00), Double.valueOf(montageStickerOverlayBounds.A01), Double.valueOf(montageStickerOverlayBounds.A04), Double.valueOf(montageStickerOverlayBounds.A02)), ")");
                float fA09 = c38805IaK.A09();
                MontageFeedbackPoll.LoggingData loggingData = new MontageFeedbackPoll.LoggingData();
                loggingData.A02 = z;
                loggingData.A01 = strA0k;
                loggingData.A00 = fA09;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageFeedbackPoll = new MontageFeedbackPoll(loggingData, montageStickerOverlayBounds, C18N.A0d(arrayListA0t), strValueOf, "two_option_combined", strA01, null, 0, false, false);
            } else {
                z = true;
                String strA0k2 = AbstractC10760Rg.A0k("(", AbstractC29281Ij.A06(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, Double.valueOf(montageStickerOverlayBounds.A00), Double.valueOf(montageStickerOverlayBounds.A01), Double.valueOf(montageStickerOverlayBounds.A04), Double.valueOf(montageStickerOverlayBounds.A02)), ")");
                float fA092 = c38805IaK.A09();
                MontageFeedbackPoll.LoggingData loggingData2 = new MontageFeedbackPoll.LoggingData();
                loggingData2.A02 = z;
                loggingData2.A01 = strA0k2;
                loggingData2.A00 = fA092;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                montageFeedbackPoll = new MontageFeedbackPoll(loggingData2, montageStickerOverlayBounds, C18N.A0d(arrayListA0t), strValueOf, "two_option_combined", strA01, null, 0, false, false);
            }
        }
        interactivePollStickerLayer.A00 = montageFeedbackPoll;
    }

    @Override // p000X.AbstractC42001JtZ
    public float A09() {
        return AbstractC36435HSq.A00(1.0f, super.A09(), (float) this.A0G.A09.A00);
    }

    @Override // p000X.AbstractC42001JtZ
    public float A0A() {
        return AbstractC36435HSq.A00(1.0f, super.A0A(), (float) this.A0G.A09.A00);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        if (!this.A0H) {
            super.A0J(obj);
        }
        A03(this);
    }

    public void A0K(boolean z) {
        Window window;
        C40911JXo c40911JXo;
        if (this.A0H != z) {
            this.A0H = z;
            ((InteractiveStickerLayer) this.A08).A00 = z;
            this.A0G.A07(AbstractC36438HSt.A00(z ? 1 : 0));
            LinearLayout linearLayout = this.A04;
            ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(linearLayout);
            boolean z2 = this.A0H;
            FrameLayout frameLayout = this.A03;
            if (z2) {
                if (frameLayout.getParent() == null) {
                    Preconditions.checkNotNull(viewGroupA0j);
                    viewGroupA0j.addView(frameLayout);
                }
                Preconditions.checkNotNull(viewGroupA0j);
                viewGroupA0j.invalidate();
                viewGroupA0j.requestLayout();
                viewGroupA0j.bringChildToFront(this.A02);
                this.A0C.setHint(2132024256);
            } else {
                if (frameLayout.getParent() != null) {
                    AbstractC36435HSq.A0j(frameLayout).removeView(frameLayout);
                }
                LayerEditText layerEditText = this.A0C;
                AbstractC36441HSw.A0S(layerEditText, false);
                layerEditText.clearFocus();
                LayerEditText layerEditText2 = this.A0A;
                AbstractC36441HSw.A0S(layerEditText2, false);
                layerEditText2.clearFocus();
                LayerEditText layerEditText3 = this.A0B;
                AbstractC36441HSw.A0S(layerEditText3, false);
                layerEditText3.clearFocus();
                Context context = linearLayout.getContext();
                Object systemService = context.getSystemService("input_method");
                Preconditions.checkNotNull(systemService);
                AbstractC22359AkK.A1A(linearLayout, (InputMethodManager) systemService);
                if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null) {
                    window.addFlags(1024);
                }
                layerEditText.setHint("");
            }
            A03(this);
            JNZ jnz = this.A0D;
            if (jnz == null || !z || (c40911JXo = jnz.A00.A0Q) == null) {
                return;
            }
            C42041JuR.A0H(c40911JXo.A01, EnumC39851Ivw.A0M);
        }
    }
}
