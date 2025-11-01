package com.facebook.rendercore;

import android.graphics.Rect;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import p000X.AbstractC89014Dc;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2IB;
import p000X.C49942Hy;
import p000X.InterfaceC874245b;

/* loaded from: classes2.dex */
public final class RenderTreeNode {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Rect A03;
    public final Rect A04;
    public final InterfaceC874245b A05;
    public final RenderTreeNode A06;
    public final AbstractC89014Dc A07;
    public final Object A08;
    public final C0K4 A09;

    public RenderTreeNode(Rect rect, Rect rect2, InterfaceC874245b interfaceC874245b, RenderTreeNode renderTreeNode, AbstractC89014Dc abstractC89014Dc, Object obj, int i) {
        this.A06 = renderTreeNode;
        this.A07 = abstractC89014Dc;
        this.A08 = obj;
        this.A03 = rect;
        this.A04 = rect2;
        this.A02 = i;
        this.A05 = interfaceC874245b;
        this.A00 = (renderTreeNode != null ? renderTreeNode.A00 : 0) + rect.left;
        this.A01 = (renderTreeNode != null ? renderTreeNode.A01 : 0) + rect.top;
        this.A09 = AnonymousClass016.A00(C0RG.A0C, C49942Hy.A00);
    }

    public final int A00() {
        return ((List) this.A09.getValue()).size();
    }

    public final String A01(C2IB c2ib) {
        AbstractC89014Dc abstractC89014Dc = this.A07;
        long jA0M = abstractC89014Dc.A0M();
        String strA09 = abstractC89014Dc.A09();
        int iA02 = c2ib != null ? c2ib.A02(jA0M) : -1;
        String shortString = this.A03.toShortString();
        C24750yX.A0C(shortString);
        int size = ((List) this.A09.getValue()).size();
        RenderTreeNode renderTreeNode = this.A06;
        return C18N.A0x(Locale.US, "Id=%d; renderUnit='%s'; indexInTree=%d; posInParent=%d; bounds=%s; absPosition=[%d, %d]; childCount=%d; parentId=%d;", Arrays.copyOf(new Object[]{Long.valueOf(jA0M), strA09, Integer.valueOf(iA02), Integer.valueOf(this.A02), shortString, Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(size), Long.valueOf(renderTreeNode != null ? renderTreeNode.A07.A0M() : -1L)}, 9));
    }

    public final void A02(Rect rect) {
        int i = this.A00;
        rect.left = i;
        int i2 = this.A01;
        rect.top = i2;
        Rect rect2 = this.A03;
        rect.right = i + rect2.width();
        rect.bottom = i2 + rect2.height();
    }
}
