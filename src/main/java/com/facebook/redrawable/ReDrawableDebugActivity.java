package com.facebook.redrawable;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.recyclerview.BetterGridLayoutManager;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.util.List;
import p000X.AbstractC19000nL;
import p000X.AnonymousClass001;
import p000X.C1GS;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C37513Hs8;
import p000X.C40162J3b;
import p000X.C42131JyC;
import p000X.C4K7;
import p000X.K1O;
import p000X.K4Z;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class ReDrawableDebugActivity extends FbFragmentActivity {
    public LayoutInflater A00;
    public EditText A02;
    public BetterRecyclerView A03;
    public final C1GS A09 = (C1GS) C272118f.A01(65760);
    public final K4Z A05 = (K4Z) C272118f.A01(115091);
    public final List A06 = AnonymousClass001.A0t();
    public final List A07 = AnonymousClass001.A0t();
    public boolean A01 = false;
    public final TextWatcher A08 = new C42131JyC(this, 13);
    public final C4K7 A04 = new C37513Hs8(this);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        super.A31(bundle);
        this.A00 = (LayoutInflater) C28231Dh.A01(this, 131212);
        setContentView(C01932._name_removed__res_0x7f1e06c1);
        List list = this.A06;
        list.clear();
        try {
            Field[] declaredFields = Class.forName("com.facebook.R$drawable").getDeclaredFields();
            int length = declaredFields.length;
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = declaredFields[i].getInt(null);
            }
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = iArr[i2];
                String resourceEntryName = getResources().getResourceEntryName(i3);
                C40162J3b c40162J3b = new C40162J3b();
                c40162J3b.A00 = i3;
                c40162J3b.A01 = resourceEntryName;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(c40162J3b);
            }
            this.A07.addAll(list);
        } catch (Exception e) {
            AbstractC19000nL.A04("ReDrawableDebugActivity", "Failed to get drawable fields via reflection", e);
        }
        EditText editText = (EditText) findViewById(R.id._name_removed__res_0x7f0b0885);
        this.A02 = editText;
        editText.addTextChangedListener(this.A08);
        BetterRecyclerView betterRecyclerView = (BetterRecyclerView) findViewById(R.id._name_removed__res_0x7f0b12cd);
        this.A03 = betterRecyclerView;
        betterRecyclerView.A1G(new BetterGridLayoutManager(this, 3));
        this.A03.A19(this.A04);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b1725);
        Preconditions.checkNotNull(viewFindViewById);
        ((CompoundButton) viewFindViewById).setOnCheckedChangeListener(new K1O(this, 3));
    }
}
