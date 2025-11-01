package com.facebook.messaging.montage.viewer.avatarquickreplies;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.text.BetterTextView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.C17700kr;
import p000X.C24750yX;
import p000X.C25150BrH;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27828D8k;
import p000X.C29582Duz;
import p000X.C29959E3a;

/* loaded from: classes6.dex */
public final class MontageViewerAvatarQuickRepliesView extends FbFrameLayout {
    public final C273418w A00;
    public final LithoView A01;
    public final LithoView A02;
    public final Function1 A03;
    public final BetterTextView A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerAvatarQuickRepliesView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerAvatarQuickRepliesView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerAvatarQuickRepliesView(Context context, AttributeSet attributeSet, int i) {
        LithoView lithoView;
        LithoView lithoView2;
        C25150BrH c25150BrH;
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = C273318u.A01(context, 66204);
        this.A03 = new C29959E3a(this, 13);
        View.inflate(context, C01932._name_removed__res_0x7f1e04cb, this);
        TextView textView = (TextView) findViewById(R.id._name_removed__res_0x7f0b01d1);
        this.A01 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b01d2);
        this.A02 = AbstractC22352AkD.A0R(this, R.id._name_removed__res_0x7f0b01d3);
        BetterTextView betterTextView = (BetterTextView) findViewById(R.id._name_removed__res_0x7f0b01d4);
        this.A04 = betterTextView;
        textView.setTextColor(AbstractC165627oS.A0o(this.A00).BOd());
        List listSubList = C17700kr.A00;
        C24750yX.A0G(listSubList, 0);
        List listA0p = AbstractC12100Xa.A0p(listSubList, 6);
        if (listA0p.isEmpty()) {
            lithoView2 = this.A01;
            c25150BrH = new C25150BrH(listSubList, this.A03);
        } else if (listA0p.size() <= 2) {
            lithoView2 = this.A01;
            c25150BrH = new C25150BrH(listA0p, this.A03);
        } else {
            int size = listA0p.size() / 2;
            this.A01.A11(new C25150BrH(listA0p.subList(0, size), this.A03));
            lithoView = this.A02;
            listSubList = listA0p.subList(size, listA0p.size());
            lithoView.A11(new C25150BrH(listSubList, this.A03));
            betterTextView.setTextColor(AbstractC165627oS.A0o(this.A00).BOb());
            C27828D8k.A00.A01(context, betterTextView, "mux_label_automigration_stories", C29582Duz.A00, AbstractC165627oS.A0o(this.A00).BOd());
        }
        lithoView2.A11(c25150BrH);
        lithoView = this.A02;
        lithoView.A11(new C25150BrH(listSubList, this.A03));
        betterTextView.setTextColor(AbstractC165627oS.A0o(this.A00).BOb());
        C27828D8k.A00.A01(context, betterTextView, "mux_label_automigration_stories", C29582Duz.A00, AbstractC165627oS.A0o(this.A00).BOd());
    }

    public /* synthetic */ MontageViewerAvatarQuickRepliesView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? 0 : i);
    }
}
