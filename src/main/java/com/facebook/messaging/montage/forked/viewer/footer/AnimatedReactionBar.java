package com.facebook.messaging.montage.forked.viewer.footer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Space;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165637oT;
import p000X.AbstractC81593qX;
import p000X.C23023Avc;
import p000X.C24750yX;
import p000X.RunnableC28618Ddt;

/* loaded from: classes6.dex */
public final class AnimatedReactionBar extends CustomLinearLayout {
    public static final int A00 = AbstractC81593qX.A02(4.0f);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedReactionBar(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0F(ImmutableList immutableList) {
        if (immutableList.isEmpty()) {
            setVisibility(8);
            return;
        }
        removeAllViews();
        setVisibility(0);
        Context context = getContext();
        AbstractC165637oT.A12(context);
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            View view = new View(context);
            addView(view);
            view.getLayoutParams().width = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
            view.getLayoutParams().height = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
            C23023Avc c23023Avc = (C23023Avc) immutableList.get(i);
            view.setBackground(c23023Avc);
            if (i != immutableList.size() - 1) {
                View space = new Space(context);
                addView(space);
                space.getLayoutParams().width = A00;
                space.getLayoutParams().height = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
            }
            postDelayed(new RunnableC28618Ddt(c23023Avc), (i * 200) + 500);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedReactionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
    }
}
