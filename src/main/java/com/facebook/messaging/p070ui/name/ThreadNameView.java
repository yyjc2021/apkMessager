package com.facebook.messaging.p070ui.name;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p000X.AbstractC272018e;
import p000X.AbstractC43441vY;
import p000X.C125465vQ;
import p000X.C24750yX;
import p000X.C53062Yh;
import p000X.HVJ;
import p000X.InterfaceC44353KvG;

/* loaded from: classes5.dex */
public final class ThreadNameView extends HVJ {
    public C125465vQ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadNameView(Context context) {
        super(context, null, 0);
        C24750yX.A0G(context, 1);
        A00(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(AttributeSet attributeSet) {
        int i;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC43441vY.A2T);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        int integer = typedArrayObtainStyledAttributes.getInteger(4, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (integer != 0) {
            i = integer != 1 ? 66391 : 66767;
        }
        this.A00 = (C125465vQ) AbstractC272018e.A05(i);
    }

    @Override // p000X.HVJ
    public /* bridge */ /* synthetic */ InterfaceC44353KvG A05() {
        return this.A00;
    }

    @Override // p000X.HVJ
    public /* bridge */ /* synthetic */ CharSequence A06(Object obj) {
        C53062Yh c53062Yh = (C53062Yh) obj;
        C125465vQ c125465vQ = this.A00;
        if (c125465vQ == null || c53062Yh == null) {
            return null;
        }
        return c125465vQ.A01(c53062Yh, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadNameView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00(attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadNameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
        A00(attributeSet);
    }
}
