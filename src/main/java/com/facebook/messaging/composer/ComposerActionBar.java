package com.facebook.messaging.composer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewStub;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import p000X.C06A;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C867141t;

/* loaded from: classes3.dex */
public class ComposerActionBar extends CustomLinearLayout {
    public int A00;
    public int A01;
    public int A02;
    public C0M4 A03;
    public C867141t A04;
    public ImmutableList A05;
    public String A06;
    public ViewStub[] A07;
    public ComposerActionButton[] A08;
    public C0M4 A09;
    public final Map A0A;

    public ComposerActionBar(Context context) {
        super(context);
        this.A05 = ImmutableList.m410of();
        this.A0A = new C06A(0);
        this.A06 = "text";
        A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00() {
        this.A03 = new C271818c(16710);
        this.A09 = new C271918d(32889);
        new C271918d(67202).get();
        this.A00 = 4;
        this.A07 = new ViewStub[4];
        this.A08 = new ComposerActionButton[4];
        A0E(C01932._name_removed__res_0x7f1e0571);
        this.A07[0] = findViewById(R.id._name_removed__res_0x7f0b052c);
        this.A07[1] = findViewById(R.id._name_removed__res_0x7f0b052d);
        this.A07[2] = findViewById(R.id._name_removed__res_0x7f0b052e);
        this.A07[3] = findViewById(R.id._name_removed__res_0x7f0b052f);
    }

    public static void A01(ComposerActionBar composerActionBar) {
        C0M4 c0m4 = composerActionBar.A09;
        if (c0m4 == null) {
            Preconditions.checkNotNull(c0m4);
            throw C0RU.createAndThrow();
        }
        c0m4.get();
        int i = "text".equals(composerActionBar.A06) ? composerActionBar.A01 : composerActionBar.A02;
        for (Map.Entry entry : composerActionBar.A0A.entrySet()) {
            ComposerActionButton composerActionButton = (ComposerActionButton) entry.getValue();
            composerActionButton.A00(i, composerActionBar.A01);
            composerActionButton.setSelected(((String) entry.getKey()).equals(composerActionBar.A06));
        }
    }

    public ComposerActionBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A05 = ImmutableList.m410of();
        this.A0A = new C06A(0);
        this.A06 = "text";
        A00();
    }

    public ComposerActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A05 = ImmutableList.m410of();
        this.A0A = new C06A(0);
        this.A06 = "text";
        A00();
    }
}
