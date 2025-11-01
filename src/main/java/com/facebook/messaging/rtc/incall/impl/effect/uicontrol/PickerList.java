package com.facebook.messaging.rtc.incall.impl.effect.uicontrol;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p000X.AbstractC061004r;
import p000X.AnonymousClass016;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C187138rF;
import p000X.C24750yX;
import p000X.C51537Ov1;
import p000X.C8r3;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.QF8;
import p000X.R5L;

/* loaded from: classes10.dex */
public final class PickerList extends RecyclerView implements InterfaceC21975AdY {
    public C51537Ov1 A00;
    public final C0K4 A01;
    public final QF8 A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerList(Context context) {
        super(context, null);
        C24750yX.A0G(context, 1);
        this.A01 = AnonymousClass016.A01(new C187138rF(this, 12));
        QF8 qf8 = new QF8(this);
        this.A02 = qf8;
        C51537Ov1.A00(qf8, this);
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        C51537Ov1 c51537Ov1;
        R5L r5l = (R5L) interfaceC21880Abz;
        C24750yX.A0G(r5l, 0);
        setVisibility(r5l.A03 ? 0 : 8);
        PickerConfiguration pickerConfiguration = r5l.A00;
        if (pickerConfiguration != null && (c51537Ov1 = this.A00) != null) {
            PickerConfiguration.ItemConfiguration[] itemConfigurationArr = pickerConfiguration.mItems;
            C24750yX.A0C(itemConfigurationArr);
            List listA0D = AbstractC061004r.A0D(itemConfigurationArr);
            ArrayList arrayList = c51537Ov1.A01;
            arrayList.clear();
            arrayList.addAll(ImmutableList.copyOf((Collection) listA0D));
            c51537Ov1.A07();
        }
        Integer num = r5l.A01;
        if (num != null) {
            int iIntValue = num.intValue();
            C51537Ov1 c51537Ov12 = this.A00;
            if (c51537Ov12 == null || iIntValue >= c51537Ov12.A01.size()) {
                return;
            }
            Integer num2 = c51537Ov12.A00;
            c51537Ov12.A00 = Integer.valueOf(iIntValue);
            c51537Ov12.A08(iIntValue);
            if (num2 != null) {
                c51537Ov12.A08(num2.intValue());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(635103030);
        super.onAttachedToWindow();
        ((C8r3) this.A01.getValue()).A0Z(this);
        C0DX.A0C(-539116901, iA06);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-15854073);
        ((C8r3) this.A01.getValue()).A0X();
        super.onDetachedFromWindow();
        C0DX.A0C(-1856156248, iA06);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0H(context, 1, attributeSet);
        this.A01 = AnonymousClass016.A01(new C187138rF(this, 12));
        QF8 qf8 = new QF8(this);
        this.A02 = qf8;
        C51537Ov1.A00(qf8, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerList(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0H(context, 1, attributeSet);
        this.A01 = AnonymousClass016.A01(new C187138rF(this, 12));
        QF8 qf8 = new QF8(this);
        this.A02 = qf8;
        C51537Ov1.A00(qf8, this);
    }
}
