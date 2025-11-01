package com.facebook.messaging.rtc.incall.impl.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import com.facebook.widget.tiles.BlurThreadTileView;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C187138rF;
import p000X.C18N;
import p000X.C18P;
import p000X.C21220ADb;
import p000X.C24750yX;
import p000X.C8r3;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;

/* loaded from: classes5.dex */
public class CallBackgroundView extends BlurThreadTileView implements InterfaceC21975AdY {
    public final C0K4 A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        this.A00 = C187138rF.A00(C0RG.A0C, this, 45);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C21220ADb c21220ADb = (C21220ADb) interfaceC21880Abz;
        C24750yX.A0G(c21220ADb, 0);
        A0V(c21220ADb.A01);
        A0U(c21220ADb.A00);
    }

    @Override // com.facebook.widget.tiles.BlurThreadTileView, com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1242596039);
        super.onAttachedToWindow();
        ((C8r3) C18N.A0q(this.A00)).A0Z(this);
        C0DX.A0C(312765822, iA06);
    }

    @Override // com.facebook.widget.tiles.BlurThreadTileView, com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1209263950);
        ((C8r3) C18N.A0q(this.A00)).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(737588876, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        this.A00 = C187138rF.A00(C0RG.A0C, this, 45);
    }
}
