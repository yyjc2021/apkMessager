package com.facebook.browser.lite.chrome.widgets.menu.lite;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import com.facebook.orca.R$color.C01872;
import p000X.AbstractC44811L6q;
import p000X.AbstractC47077Mbv;
import p000X.C41601rw;
import p000X.EnumC41571rt;
import p000X.NLh;
import p000X.OTE;
import p000X.ViewOnClickListenerC48817NbU;

/* loaded from: classes9.dex */
public class LEMenuItemTopItemView extends LinearLayout {
    public LEMenuItemTopItemView(Context context) {
        super(context);
    }

    public static void A00(ImageButton imageButton, NLh nLh, OTE ote, LEMenuItemTopItemView lEMenuItemTopItemView, C41601rw c41601rw) {
        imageButton.setEnabled(nLh.A05);
        boolean z = nLh.A05;
        Context context = lEMenuItemTopItemView.getContext();
        if (z) {
            if (AbstractC47077Mbv.A00(context)) {
                imageButton.setColorFilter(c41601rw.A00(EnumC41571rt.A1U));
            }
            ViewOnClickListenerC48817NbU.A00(imageButton, ote, lEMenuItemTopItemView, nLh, 4);
        } else {
            AbstractC44811L6q.A0s(context, imageButton, C01872._name_removed__res_0x7f1800df);
            if (AbstractC47077Mbv.A00(context)) {
                imageButton.setColorFilter(c41601rw.A00(EnumC41571rt.A0c));
            }
        }
    }

    public LEMenuItemTopItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LEMenuItemTopItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
