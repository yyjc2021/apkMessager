package com.facebook.messaging.presence;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterTextView;
import java.util.Map;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.EnumC39818IvP;

/* loaded from: classes8.dex */
public class PresenceIndicatorView extends CustomLinearLayout {
    public int A00;
    public final Map A01;
    public final ImageView A02;
    public final BetterTextView A03;

    public PresenceIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = AnonymousClass001.A0w();
        setOrientation(0);
        setGravity(17);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1x);
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            C18N.A1N(EnumC39818IvP.ONLINE, this.A01, C01892.orca_online_icon_chat_head_title);
            C18N.A1N(EnumC39818IvP.PUSHABLE, this.A01, C01892.orca_mobile_icon_chat_head_title);
        }
        BetterTextView betterTextView = new BetterTextView(context, null, R.attr._name_removed__res_0x7f040ae4);
        this.A03 = betterTextView;
        betterTextView.setVisibility(8);
        ImageView imageView = new ImageView(context, null, typedArrayObtainStyledAttributes.getResourceId(2, R.attr._name_removed__res_0x7f040ae3));
        this.A02 = imageView;
        if (typedArrayObtainStyledAttributes.getInteger(0, 0) == 1) {
            addView(betterTextView);
            addView(imageView);
        } else {
            addView(imageView);
            addView(betterTextView);
        }
        int color = typedArrayObtainStyledAttributes.getColor(3, -1);
        setTextColor(color == -1 ? getContext().getColor(C01872._name_removed__res_0x7f1800eb) : color);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getTextColor() {
        return this.A00;
    }

    public void setTextColor(int i) {
        this.A00 = i;
        this.A03.setTextColor(i);
    }

    public PresenceIndicatorView(Context context) {
        this(context, null);
    }
}
