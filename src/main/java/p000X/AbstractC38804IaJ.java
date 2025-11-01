package p000X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.graphservice.tree.TreeBuilderJNI;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.messaging.montage.model.cards.MontageTagSticker;
import com.facebook.messaging.photos.editing.InteractiveAddYoursStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMentionStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveMusicStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.facebook.orca.R$color.C01872;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.style.layers.Property;
import redex.C$StoreFenceHelper;

/* renamed from: X.IaJ */
/* loaded from: classes8.dex */
public abstract class AbstractC38804IaJ extends AbstractC42001JtZ {
    public static final C865641e A04 = C865641e.A02(30.0d, 5.0d);
    public final View A00;
    public final InterfaceC44451Kwt A01;
    public final C113475Ty A02;
    public final FrameLayout A03;

    public AbstractC38804IaJ(View view, InteractiveStickerLayer interactiveStickerLayer, InterfaceC44451Kwt interfaceC44451Kwt, C113465Tw c113465Tw) {
        super(view, interactiveStickerLayer, c113465Tw);
        this.A00 = view;
        this.A01 = interfaceC44451Kwt;
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(A04);
        c113475Ty.A0A(new C39036If8(this));
        this.A02 = c113475Ty;
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(view.getContext());
        this.A03 = frameLayoutA08;
        AbstractC22356AkH.A15(frameLayoutA08, -1);
        AbstractC36440HSv.A0x(frameLayoutA08, frameLayoutA08.getContext().getColor(C01872._name_removed__res_0x7f180052));
    }

    private float A0K() {
        if (this instanceof C38786IZo) {
            return AbstractC36435HSq.A05(((C38786IZo) this).A00);
        }
        if (this instanceof C38788IZq) {
            return AbstractC36435HSq.A05(((C38788IZq) this).A00);
        }
        LinearLayout linearLayout = ((C38787IZp) this).A00;
        if (linearLayout == null) {
            return 0.0f;
        }
        return AbstractC36435HSq.A05(linearLayout);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private PointF A0L() {
        float fA00;
        View viewA0M = A0M();
        float x = viewA0M.getX() + AbstractC36435HSq.A0M(viewA0M);
        float y = viewA0M.getY() + (viewA0M.getHeight() / 2);
        float fA02 = x - (AbstractC36440HSv.A02(viewA0M, this) / 2.0f);
        float fA03 = y - (AbstractC36440HSv.A03(viewA0M, this) / 2.0f);
        if (this instanceof C38786IZo) {
            fA00 = 0.0f;
        } else if (this instanceof C38788IZq) {
            C38788IZq c38788IZq = (C38788IZq) this;
            fA00 = AbstractC36436HSr.A00(AbstractC36435HSq.A05(c38788IZq.A00), AbstractC36435HSq.A05(c38788IZq.A00));
        } else {
            C38787IZp c38787IZp = (C38787IZp) this;
            LinearLayout linearLayout = c38787IZp.A00;
            if (linearLayout != null) {
                fA00 = AbstractC36436HSr.A00(AbstractC36435HSq.A05(linearLayout), c38787IZp.A0K());
            }
        }
        float fA0A = fA03 + (fA00 * A0A());
        return AbstractC42001JtZ.A06(AbstractC36435HSq.A0X((AbstractC36440HSv.A02(viewA0M, this) / 2.0f) + fA02, ((A0K() * A0A()) / 2.0f) + fA0A), viewA0M, this, fA02, fA0A);
    }

    @Override // p000X.AbstractC42001JtZ
    public float A09() {
        return AbstractC36435HSq.A00(1.0f, super.A09(), (float) this.A02.A09.A00);
    }

    @Override // p000X.AbstractC42001JtZ
    public float A0A() {
        return AbstractC36435HSq.A00(1.0f, super.A0A(), (float) this.A02.A09.A00);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        if (!A0P()) {
            super.A0J(obj);
        }
        A0N();
    }

    public View A0M() {
        if (this instanceof C38786IZo) {
            return ((C38786IZo) this).A00;
        }
        if (this instanceof C38788IZq) {
            return ((C38788IZq) this).A00;
        }
        C38787IZp c38787IZp = (C38787IZp) this;
        LinearLayout linearLayout = c38787IZp.A00;
        return linearLayout == null ? new View(((AbstractC38804IaJ) c38787IZp).A00.getContext()) : linearLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0217  */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.G0Y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0N() {
        InteractiveAddYoursStickerLayer interactiveAddYoursStickerLayer;
        LinearLayout linearLayout;
        ?? r3;
        String typeName;
        TreeBuilderJNI treeBuilderJNIA00;
        InteractiveMentionStickerLayer interactiveMentionStickerLayer;
        MontageTagSticker montageTagSticker;
        if (this instanceof C38786IZo) {
            C38786IZo c38786IZo = (C38786IZo) this;
            View viewA0F = AbstractC36439HSu.A0F(((AbstractC38804IaJ) c38786IZo).A00);
            if (viewA0F != null) {
                RectF rectFA00 = c38786IZo.A05.A00();
                float fA04 = (AbstractC36435HSq.A04(viewA0F) - rectFA00.width()) / 2.0f;
                float fA01 = AbstractC36440HSv.A01(rectFA00, viewA0F);
                MontageMusicSticker montageMusicStickerA0B = c38786IZo.A04.A0B();
                TLM tlm = montageMusicStickerA0B == null ? new TLM() : new TLM(montageMusicStickerA0B);
                InteractiveMusicStickerLayer interactiveMusicStickerLayer = c38786IZo.A04;
                tlm.A03 = new MontageStickerOverlayBounds((c38786IZo.A0L().x - fA04) / rectFA00.width(), (c38786IZo.A0L().y - fA01) / rectFA00.height(), AbstractC36440HSv.A02(c38786IZo.A00, c38786IZo) / rectFA00.width(), AbstractC36440HSv.A03(c38786IZo.A00, c38786IZo) / rectFA00.height(), c38786IZo.A08());
                MontageMusicSticker montageMusicSticker = new MontageMusicSticker(tlm);
                MusicData musicData = montageMusicSticker.A05;
                if (musicData != null) {
                    interactiveMusicStickerLayer.A00.A00(montageMusicSticker, musicData);
                    return;
                }
                return;
            }
            return;
        }
        if (this instanceof C38788IZq) {
            C38788IZq c38788IZq = (C38788IZq) this;
            View viewA0F2 = AbstractC36439HSu.A0F(c38788IZq.A00);
            if (viewA0F2 == null || c38788IZq.A06 == null) {
                interactiveMentionStickerLayer = c38788IZq.A02;
                montageTagSticker = null;
            } else {
                PointF pointFA0L = c38788IZq.A0L();
                RectF rectFA002 = c38788IZq.A05.A00();
                float fA042 = (AbstractC36435HSq.A04(viewA0F2) - rectFA002.width()) / 2.0f;
                float fA012 = AbstractC36440HSv.A01(rectFA002, viewA0F2);
                MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder montageStickerOverlayBoundsBuilder = new MontageStickerOverlayBounds.MontageStickerOverlayBoundsBuilder();
                montageStickerOverlayBoundsBuilder.A00 = (pointFA0L.x - fA042) / rectFA002.width();
                montageStickerOverlayBoundsBuilder.A01 = (pointFA0L.y - fA012) / rectFA002.height();
                montageStickerOverlayBoundsBuilder.A04 = AbstractC36440HSv.A02(c38788IZq.A00, c38788IZq) / rectFA002.width();
                montageStickerOverlayBoundsBuilder.A02 = AbstractC36440HSv.A03(c38788IZq.A00, c38788IZq) / rectFA002.height();
                montageStickerOverlayBoundsBuilder.A03 = c38788IZq.A08();
                MontageStickerOverlayBounds montageStickerOverlayBoundsA00 = montageStickerOverlayBoundsBuilder.A00();
                interactiveMentionStickerLayer = c38788IZq.A02;
                GAt gAt = new GAt();
                gAt.A00(montageStickerOverlayBoundsA00);
                String str = c38788IZq.A06.A17;
                gAt.A02 = str;
                C2N6.A07(str, "tagId");
                gAt.A03 = "PEOPLE";
                montageTagSticker = new MontageTagSticker(gAt);
            }
            interactiveMentionStickerLayer.A00 = montageTagSticker;
            return;
        }
        C38787IZp c38787IZp = (C38787IZp) this;
        View viewA0F3 = AbstractC36439HSu.A0F(((AbstractC38804IaJ) c38787IZp).A00);
        MontageAddYoursSticker montageAddYoursSticker = null;
        if (viewA0F3 == null || (linearLayout = c38787IZp.A00) == null || c38787IZp.A09.A05.isEmpty()) {
            interactiveAddYoursStickerLayer = c38787IZp.A06;
        } else {
            PointF pointFA0L2 = c38787IZp.A0L();
            RectF rectFA003 = c38787IZp.A08.A00();
            float fA043 = (AbstractC36435HSq.A04(viewA0F3) - rectFA003.width()) / 2.0f;
            float fA013 = AbstractC36440HSv.A01(rectFA003, viewA0F3);
            MontageAddYoursSticker montageAddYoursSticker2 = c38787IZp.A05;
            if (montageAddYoursSticker2 == null) {
                G0Y g0y = new G0Y();
                treeBuilderJNIA00 = EJK.A00(ECE.A00(StringTreeSet.OFFSET_BASE_ENCODING));
                r3 = g0y;
            } else {
                Object obj = new Object();
                r3.A01 = montageAddYoursSticker2.A01;
                EJK ejk = montageAddYoursSticker2.A00;
                r3.A00 = ejk;
                Object obj2 = HTY.A01;
                if (ejk != null && (typeName = ejk.getTypeName()) != null && (ejk instanceof Tree) && ejk.isValidGraphServicesJNIModel()) {
                    treeBuilderJNIA00 = (TreeBuilderJNI) C58482jf.A00().newTreeBuilder(typeName, C64Z.class, 431007235, ejk);
                    r3 = obj;
                }
                interactiveAddYoursStickerLayer = c38787IZp.A06;
            }
            if (treeBuilderJNIA00 != null) {
                treeBuilderJNIA00.setString("prompt_text", c38787IZp.A09.A05);
                C64Z c64zA00 = C58462jc.A00();
                c64zA00.A06("x", (pointFA0L2.x - fA043) / rectFA003.width());
                c64zA00.A06("y", (pointFA0L2.y - fA013) / rectFA003.height());
                c64zA00.A06(Property.ICON_TEXT_FIT_WIDTH, AbstractC36440HSv.A02(linearLayout, c38787IZp) / rectFA003.width());
                c64zA00.A06(Property.ICON_TEXT_FIT_HEIGHT, (c38787IZp.A0K() * c38787IZp.A0A()) / rectFA003.height());
                c64zA00.A06("rotation", c38787IZp.A08());
                treeBuilderJNIA00.setTree(ECE.A00(35), (Tree) c64zA00.A01());
                interactiveAddYoursStickerLayer = c38787IZp.A06;
                EJK ejk2 = (EJK) treeBuilderJNIA00.getResult(EJK.class, 431007235);
                r3.A00 = ejk2;
                montageAddYoursSticker = new MontageAddYoursSticker();
                montageAddYoursSticker.A01 = r3.A01;
                montageAddYoursSticker.A00 = ejk2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        interactiveAddYoursStickerLayer.A00 = montageAddYoursSticker;
    }

    public void A0O(FbUserSession fbUserSession) {
        this.A02.A07(AbstractC36438HSt.A00(A0P() ? 1 : 0));
        ViewParent parent = this.A00.getParent();
        boolean zA0P = A0P();
        FrameLayout frameLayout = this.A03;
        if (!zA0P) {
            if (frameLayout.getParent() != null) {
                AbstractC36435HSq.A0j(frameLayout).removeView(frameLayout);
            }
        } else if (frameLayout.getParent() == null) {
            Preconditions.checkNotNull(parent);
            ((ViewGroup) parent).addView(frameLayout);
        }
    }

    public boolean A0P() {
        return this instanceof C38786IZo ? ((InteractiveStickerLayer) ((C38786IZo) this).A04).A00 : this instanceof C38788IZq ? ((C38788IZq) this).A08.equals(C0RG.A00) : ((C38787IZp) this).A0A;
    }
}
