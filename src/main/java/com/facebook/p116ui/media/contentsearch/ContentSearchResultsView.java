package com.facebook.p116ui.media.contentsearch;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.listview.EmptyListViewItem;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC07540Bh;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC882949k;
import p000X.C23197Ayp;
import p000X.C28231Dh;
import p000X.C36749Hce;
import p000X.C37529HsO;
import p000X.C37545Hse;
import p000X.C37561Hsu;
import p000X.C40683JOa;
import p000X.C40684JOb;
import p000X.C40685JOc;
import p000X.C40865JVr;
import p000X.C41576Jjs;
import p000X.C41595JkB;
import p000X.EnumC39902Iwl;
import p000X.J5L;
import p000X.JK5;
import p000X.JOZ;

/* loaded from: classes8.dex */
public class ContentSearchResultsView extends CustomFrameLayout {
    public int A00;
    public Resources A01;
    public FbLinearLayout A02;
    public JOZ A03;
    public C40683JOa A04;
    public C41595JkB A05;
    public C40684JOb A06;
    public C37529HsO A07;
    public EnumC39902Iwl A08;
    public J5L A09;
    public EmptyListViewItem A0A;
    public BetterRecyclerView A0B;
    public boolean A0C;
    public int A0D;
    public int A0E;
    public AbstractC882949k A0F;

    public ContentSearchResultsView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.A06 = null;
        this.A0D = 0;
        this.A0E = 2;
        this.A00 = -1;
        A00(context, attributeSet);
    }

    private void A00(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        TypedArray typedArrayObtainStyledAttributes;
        this.A07 = (C37529HsO) AbstractC272018e.A05(115591);
        this.A09 = (J5L) C28231Dh.A01(context, 115590);
        this.A01 = getResources();
        if (attributeSet != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0L);
            try {
                ImmutableList immutableList = JK5.A00;
                this.A0D = typedArrayObtainStyledAttributes.getInt(1, 0);
                this.A0E = typedArrayObtainStyledAttributes.getInt(5, 2);
                this.A07.A00 = this.A0D;
                this.A00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
                typedArrayObtainStyledAttributes.recycle();
            } finally {
            }
        }
        if (this.A0D == 1) {
            A0T(C01932._name_removed__res_0x7f1e0251);
            this.A0F = new StaggeredGridLayoutManager(this.A0E, 1);
        } else {
            AbstractC272018e.A05(115587);
            boolean zA00 = C41576Jjs.A00();
            int i = C01932._name_removed__res_0x7f1e0152;
            if (zA00) {
                i = C01932._name_removed__res_0x7f1e0151;
            }
            A0T(i);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
            this.A0F = linearLayoutManager;
            linearLayoutManager.A1y(0);
        }
        this.A0B = (BetterRecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b130d);
        this.A0A = (EmptyListViewItem) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07a6);
        this.A02 = (FbLinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b061e);
        this.A0B.A1G(this.A0F);
        this.A0B.A19(this.A07);
        int i2 = this.A00;
        if (i2 != -1) {
            this.A00 = i2;
            View viewA02 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0598);
            ViewGroup.LayoutParams layoutParams = viewA02.getLayoutParams();
            layoutParams.height = this.A00;
            viewA02.setLayoutParams(layoutParams);
        }
        C37529HsO c37529HsO = this.A07;
        c37529HsO.A09 = new C40865JVr(this);
        c37529HsO.A0A = new C40685JOc(this);
        this.A0B.A1J(new C36749Hce(this, 8));
        int iA09 = AbstractC36436HSr.A09(this.A01);
        int dimensionPixelSize3 = this.A01.getDimensionPixelSize(2132344837);
        int dimensionPixelOffset = this.A01.getDimensionPixelOffset(2132344837);
        if (attributeSet != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0L);
            try {
                dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize3);
                dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelOffset);
                dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
                iA09 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelOffset);
            } finally {
            }
        } else {
            dimensionPixelSize = dimensionPixelOffset;
            dimensionPixelSize2 = 0;
        }
        setPadding(dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2, 0);
        this.A0B.A1E(this.A0D == 1 ? new C23197Ayp(iA09, 1, this) : new C37545Hse(this, dimensionPixelSize3, iA09, 1));
        this.A0B.A16.add(new C37561Hsu(this));
        String string = this.A01.getString(2132020799);
        this.A0A.A0F(string);
        this.A0A.setContentDescription(string);
    }

    public ContentSearchResultsView(Context context) throws Resources.NotFoundException {
        super(context);
        this.A06 = null;
        this.A0D = 0;
        this.A0E = 2;
        this.A00 = -1;
        A00(context, null);
    }

    public ContentSearchResultsView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.A06 = null;
        this.A0D = 0;
        this.A0E = 2;
        this.A00 = -1;
        A00(context, attributeSet);
    }
}
