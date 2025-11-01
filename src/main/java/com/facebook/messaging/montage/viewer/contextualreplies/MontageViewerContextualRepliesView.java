package com.facebook.messaging.montage.viewer.contextualreplies;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC41631rz;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass050;
import p000X.AnonymousClass209;
import p000X.C18Q;
import p000X.C191018yz;
import p000X.C191038z1;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41681s6;
import p000X.EJS;
import p000X.HTD;
import p000X.InterfaceC22198AhW;
import p000X.InterfaceC77103i2;

/* loaded from: classes5.dex */
public final class MontageViewerContextualRepliesView extends CustomLinearLayout {
    public InterfaceC22198AhW A00;
    public final C273418w A01;
    public final C273418w A02;
    public final TextPaint A03;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerContextualRepliesView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public final ImmutableList A0F(List list) throws Resources.NotFoundException {
        ImmutableList immutableListBuild;
        if (list.isEmpty()) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            Resources resourcesA08 = AbstractC165607oQ.A08(this);
            int iA07 = ((HTD) C273418w.A0D(this.A02)).A07() - (resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f190014) * 2);
            int dimensionPixelSize = resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f190031);
            int dimensionPixelSize2 = (resourcesA08.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b) + resourcesA08.getDimensionPixelSize(2132344832)) * 2;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                EJS ejs = (EJS) it.next();
                int iMeasureText = (int) (dimensionPixelSize2 + this.A03.measureText(((InterfaceC77103i2) this.A01.A00.get()).BjF(dimensionPixelSize, ejs.A01).toString()));
                if (iA07 > iMeasureText) {
                    iA07 -= iMeasureText;
                    builderA0x.add((Object) ejs);
                    i++;
                    if (i == 3) {
                        break;
                    }
                }
            }
            immutableListBuild = builderA0x.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public final void A0G(InterfaceC22198AhW interfaceC22198AhW, List list) throws Resources.NotFoundException {
        C24750yX.A0G(list, 0);
        this.A00 = interfaceC22198AhW;
        removeAllViews();
        Context context = getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        ImmutableList immutableListA0F = A0F(list);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e038d, (ViewGroup) this, false);
        C24750yX.A0C(viewInflate);
        LithoView lithoView = (LithoView) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b05a1);
        C41681s6 c41681s6 = lithoView.A0A;
        AnonymousClass209 anonymousClass209 = new AnonymousClass209(c41681s6);
        anonymousClass209.A08 = AnonymousClass050.A00(null, AnonymousClass050.defaultInstance, null, null, null, null, null, null, null, null, null, -33, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
        lithoView.A12(anonymousClass209.A00());
        C191038z1 c191038z1 = new C191038z1(c41681s6, new C191018yz());
        C191018yz c191018yz = c191038z1.A01;
        c191018yz.A00 = fbUserSessionA0G;
        BitSet bitSet = c191038z1.A02;
        bitSet.set(1);
        c191018yz.A02 = immutableListA0F;
        bitSet.set(0);
        c191018yz.A01 = this.A00;
        bitSet.set(2);
        AbstractC88894Cm.A03(bitSet, c191038z1.A03);
        C18Q.A0O(c191038z1);
        lithoView.A11(c191018yz);
        AbstractC41631rz.A01(lithoView, new Runnable() { // from class: X.8z0
            public static final String __redex_internal_original_name = "MontageViewerContextualRepliesView$getContextReplyViewInLitho$1";

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC22198AhW interfaceC22198AhW2 = this.A00.A00;
                if (interfaceC22198AhW2 != null) {
                    interfaceC22198AhW2.CBL();
                }
            }
        });
        addView(viewInflate);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerContextualRepliesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A02 = C273518x.A00(67301);
        this.A01 = C273518x.A00(66287);
        setOrientation(0);
        setGravity(17);
        TextPaint textPaint = new TextPaint();
        this.A03 = textPaint;
        textPaint.setTextSize(TypedValue.applyDimension(0, r2.getDimensionPixelSize(C01882._name_removed__res_0x7f190031), getResources().getDisplayMetrics()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerContextualRepliesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerContextualRepliesView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
