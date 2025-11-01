package com.facebook.messaging.montage.viewer.seensheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.recyclerview.BetterLinearLayoutManager;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC22355AkG;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30347EJe;
import p000X.C30370EKc;
import p000X.C4GG;
import p000X.ECK;
import p000X.EKW;
import p000X.HTL;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class MontageViewerSeenHeadsView extends CustomLinearLayout {
    public C30347EJe A00;
    public final RecyclerView A01;
    public final HTL A02;
    public final C273418w A03;
    public final C273418w A04;
    public final EKW A05;
    public final View.OnClickListener A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageViewerSeenHeadsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = C273518x.A00(101200);
        this.A02 = AbstractC22355AkG.A0H(245);
        this.A03 = C273518x.A00(98519);
        A0E(C01932._name_removed__res_0x7f1e04e8);
        C30370EKc c30370EKc = (C30370EKc) C273418w.A0D(this.A04);
        C273418w.A0G(this.A03);
        EKW ekw = new EKW(c30370EKc);
        this.A05 = ekw;
        RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1416);
        this.A01 = recyclerView;
        recyclerView.A19(ekw);
        recyclerView.A1G(new BetterLinearLayoutManager(context, 0));
        ViewOnClickListenerC34510Gai viewOnClickListenerC34510GaiA00 = ViewOnClickListenerC34510Gai.A00(this, 94);
        this.A06 = viewOnClickListenerC34510GaiA00;
        setOnClickListener(viewOnClickListenerC34510GaiA00);
    }

    public static final List A00(ImmutableList immutableList) {
        if (immutableList == null) {
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            return listEmptyList;
        }
        ArrayList arrayListA0u = AnonymousClass001.A0u(immutableList.size());
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            UserKey userKey = ((MontageUser) c4ggA0e.next()).A01;
            C24750yX.A0C(userKey);
            arrayListA0u.add(userKey);
        }
        return arrayListA0u;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setOnClickListener(z ? this.A06 : null);
        setClickable(z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSeenHeadsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageViewerSeenHeadsView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageViewerSeenHeadsView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
