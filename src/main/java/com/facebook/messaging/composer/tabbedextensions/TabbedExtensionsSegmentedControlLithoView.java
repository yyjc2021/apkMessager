package com.facebook.messaging.composer.tabbedextensions;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC165647oU;
import p000X.AbstractC22352AkD;
import p000X.AbstractC26538CfM;
import p000X.AnonymousClass001;
import p000X.BZY;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1C4;
import p000X.C24750yX;
import p000X.C25498Bxa;
import p000X.C27116Cp8;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C41681s6;
import p000X.C41V;
import p000X.C57162hE;
import p000X.C84443wC;
import p000X.DST;
import p000X.EnumC120715ma;
import p000X.EnumC34131dQ;

/* loaded from: classes6.dex */
public final class TabbedExtensionsSegmentedControlLithoView extends LithoView {
    public int A00;
    public C41V A01;
    public ThreadViewColorScheme A02;
    public String A03;
    public List A04;
    public List A05;
    public List A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C27116Cp8 A09;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TabbedExtensionsSegmentedControlLithoView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    public static final void A05(TabbedExtensionsSegmentedControlLithoView tabbedExtensionsSegmentedControlLithoView) {
        String str = tabbedExtensionsSegmentedControlLithoView.A03;
        if (str != null) {
            List list = tabbedExtensionsSegmentedControlLithoView.A04;
            C24750yX.A0G(list, 0);
            int iIndexOf = list.indexOf(str);
            if (iIndexOf >= 0) {
                tabbedExtensionsSegmentedControlLithoView.A00 = iIndexOf;
            }
        }
        if (tabbedExtensionsSegmentedControlLithoView.A04.size() <= tabbedExtensionsSegmentedControlLithoView.A00) {
            tabbedExtensionsSegmentedControlLithoView.A00 = 0;
        }
        MigColorScheme migColorScheme = tabbedExtensionsSegmentedControlLithoView.A02.A0E;
        C24750yX.A0C(migColorScheme);
        AbstractC165617oR.A11(tabbedExtensionsSegmentedControlLithoView, migColorScheme.Ap2());
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        C41681s6 c41681s6 = ((LithoView) tabbedExtensionsSegmentedControlLithoView).A0A;
        ImmutableList.Builder builder = ImmutableList.builder();
        int iMin = Math.min(tabbedExtensionsSegmentedControlLithoView.A05.size(), tabbedExtensionsSegmentedControlLithoView.A06.size());
        if (tabbedExtensionsSegmentedControlLithoView.A06.size() != tabbedExtensionsSegmentedControlLithoView.A05.size()) {
            C18960nH.A0E("TabbedExtensionsSegmentedControlLithoView", "number of titles and icons should be the same!");
        }
        for (int i = 0; i < iMin; i++) {
            AbstractC26538CfM.A00((EnumC34131dQ) tabbedExtensionsSegmentedControlLithoView.A05.get(i), builder, (CharSequence) tabbedExtensionsSegmentedControlLithoView.A06.get(i));
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        int i2 = tabbedExtensionsSegmentedControlLithoView.A00;
        if (i2 < 0 || i2 >= immutableListA01.size()) {
            tabbedExtensionsSegmentedControlLithoView.A00 = 0;
            if (immutableListA01.size() <= 0) {
                C18960nH.A0N("TabbedExtensionsSegmentedControlLithoView", "mSelectedTab is %d while tab size is %d!", AnonymousClass001.A1a(Integer.valueOf(tabbedExtensionsSegmentedControlLithoView.A00), immutableListA01.size()));
            }
        }
        BZY bzyA05 = C25498Bxa.A05(c41681s6);
        bzyA05.A2Q(immutableListA01);
        int i3 = tabbedExtensionsSegmentedControlLithoView.A00;
        C25498Bxa c25498Bxa = bzyA05.A01;
        c25498Bxa.A00 = i3;
        bzyA05.A2P(migColorScheme);
        bzyA05.A0M();
        c25498Bxa.A04 = EnumC120715ma.A03;
        bzyA05.A1m(c57162hEA0Q);
        bzyA05.A15(migColorScheme.Ab7());
        bzyA05.A01.A05 = new DST(tabbedExtensionsSegmentedControlLithoView, 2);
        C25498Bxa c25498BxaA2N = bzyA05.A2N();
        C24750yX.A0C(c25498BxaA2N);
        tabbedExtensionsSegmentedControlLithoView.A10(c25498BxaA2N);
        ComponentTree componentTree = ((LithoView) tabbedExtensionsSegmentedControlLithoView).A00;
        if (componentTree != null) {
            C25498Bxa.A06(componentTree.A0V, c57162hEA0Q, tabbedExtensionsSegmentedControlLithoView.A00);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabbedExtensionsSegmentedControlLithoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = C18N.A0c();
        this.A06 = C18N.A0c();
        this.A05 = C18N.A0c();
        C273418w c273418wA00 = C273518x.A00(68315);
        this.A07 = c273418wA00;
        this.A08 = C273518x.A00(68226);
        this.A00 = -1;
        this.A09 = new C27116Cp8(context, this);
        this.A02 = ((C84443wC) C273418w.A0D(c273418wA00)).A01();
        AbstractC165637oT.A12(getContext());
        A05(this);
    }

    public /* synthetic */ TabbedExtensionsSegmentedControlLithoView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i));
    }
}
