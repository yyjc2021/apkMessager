package com.facebook.video.plugins;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.facebook.orca.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165647oU;
import p000X.AbstractC39178Ihz;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public class FullscreenSeekBarPlugin extends AbstractC39178Ihz {
    public ViewGroup A00;
    public ViewStub A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenSeekBarPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id._name_removed__res_0x7f0b0581);
        ViewStub viewStub = (ViewStub) findViewById(R.id._name_removed__res_0x7f0b091a);
        if (viewGroup == null || viewStub == null) {
            viewStub = null;
            this.A00 = null;
        } else {
            this.A00 = viewGroup;
        }
        this.A01 = viewStub;
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "FullscreenSeekBarPlugin";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FullscreenSeekBarPlugin(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ FullscreenSeekBarPlugin(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FullscreenSeekBarPlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
