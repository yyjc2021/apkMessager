package com.facebook.messaging.montage.viewer.reaction;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.user.tiles.UserTileView;
import p000X.AbstractC36439HSu;
import p000X.C0DX;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C64U;
import p000X.C64W;
import p000X.C7n7;
import p000X.HTG;

/* loaded from: classes8.dex */
public final class MontageReactionBadgeUserTileView extends UserTileView implements CallerContextable {
    public static final CallerContext A03 = CallerContext.A06(MontageReactionBadgeUserTileView.class);
    public int A00;
    public int A01;
    public final C64U A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageReactionBadgeUserTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        C64U c64uA00 = HTG.A00(this);
        this.A02 = c64uA00;
        AbstractC36439HSu.A1N(c64uA00, this);
    }

    @Override // com.facebook.user.tiles.UserTileView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-938452420);
        super.onAttachedToWindow();
        C64W.A00(this.A02);
        C0DX.A0C(712520384, iA06);
    }

    @Override // com.facebook.user.tiles.UserTileView, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1169523382);
        super.onDetachedFromWindow();
        C64W.A01(this.A02);
        C0DX.A0C(78922484, iA06);
    }

    @Override // com.facebook.user.tiles.UserTileView, android.view.View
    public void onDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        Object obj = this.A02.A05;
        C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        ((Drawable) obj).draw(canvas);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        C64W.A00(this.A02);
    }

    @Override // com.facebook.user.tiles.UserTileView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.A00;
        int i6 = i + i5;
        int i7 = i2 + i5;
        Object obj = this.A02.A05;
        C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        int i8 = this.A01;
        ((Drawable) obj).setBounds(i6, i7, i6 + i8, i8 + i7);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        C64W.A01(this.A02);
    }

    @Override // com.facebook.user.tiles.UserTileView, android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        if (!super.verifyDrawable(drawable)) {
            C7n7 c7n7 = this.A02.A05;
            C24750yX.A0K(c7n7, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
            if (drawable != c7n7) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageReactionBadgeUserTileView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        C64U c64uA00 = HTG.A00(this);
        this.A02 = c64uA00;
        AbstractC36439HSu.A1N(c64uA00, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageReactionBadgeUserTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        C64U c64uA00 = HTG.A00(this);
        this.A02 = c64uA00;
        AbstractC36439HSu.A1N(c64uA00, this);
    }
}
