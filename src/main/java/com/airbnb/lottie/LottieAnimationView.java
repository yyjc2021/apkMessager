package com.airbnb.lottie;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.orca.R;
import java.util.Set;
import java.util.concurrent.Executor;
import p000X.AbstractC08530Ft;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165617oR;
import p000X.AbstractC36437HSs;
import p000X.AbstractC54061QnR;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C111875Me;
import p000X.C127275z8;
import p000X.C127645zr;
import p000X.C37050Hhj;
import p000X.C48760NRu;
import p000X.C50936OhI;
import p000X.C53985QkQ;
import p000X.C5MC;
import p000X.C5ME;
import p000X.C5MH;
import p000X.C5MJ;
import p000X.C5MQ;
import p000X.C5NP;
import p000X.C7RT;
import p000X.CallableC43210Kas;
import p000X.CallableC55027RXp;
import p000X.CallableC55037RXz;
import p000X.EnumC39813IvK;
import p000X.InterfaceC127285z9;
import p000X.InterfaceC161917ht;
import p000X.K3B;
import p000X.K3C;
import p000X.Kb4;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class LottieAnimationView extends AppCompatImageView {
    public static final InterfaceC161917ht A0D = new InterfaceC161917ht() { // from class: X.7bn
        @Override // p000X.InterfaceC161917ht
        public final void onResult(Object obj) {
            Throwable th = (Throwable) obj;
            if (!AbstractC111935Mk.A05(th)) {
                throw new IllegalStateException("Unable to parse composition", th);
            }
            QSc.A01("Unable to load composition.", th);
        }
    };
    public int A00;
    public InterfaceC161917ht A01;
    public boolean A02;
    public boolean A03;
    public int A04;
    public C53985QkQ A05;
    public String A06;
    public boolean A07;
    public final C5MC A08;
    public final Set A09;
    public final InterfaceC161917ht A0A;
    public final InterfaceC161917ht A0B;
    public final Set A0C;

    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new C48760NRu(44);
        public float A00;
        public int A01;
        public int A02;
        public int A03;
        public String A04;
        public String A05;
        public boolean A06;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.A04);
            parcel.writeFloat(this.A00);
            parcel.writeInt(this.A06 ? 1 : 0);
            parcel.writeString(this.A05);
            parcel.writeInt(this.A03);
            parcel.writeInt(this.A02);
        }
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        K3C k3c = new K3C();
        k3c.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = k3c;
        K3B k3b = new K3B();
        k3b.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = k3b;
        this.A00 = 0;
        this.A08 = new C5MC();
        this.A07 = false;
        this.A02 = false;
        this.A03 = true;
        this.A09 = AnonymousClass001.A0x();
        this.A0C = AnonymousClass001.A0x();
        A01(attributeSet, i);
    }

    private void A00() {
        C53985QkQ c53985QkQ = this.A05;
        if (c53985QkQ != null) {
            InterfaceC161917ht interfaceC161917ht = this.A0A;
            synchronized (c53985QkQ) {
                c53985QkQ.A02.remove(interfaceC161917ht);
            }
            C53985QkQ c53985QkQ2 = this.A05;
            InterfaceC161917ht interfaceC161917ht2 = this.A0B;
            synchronized (c53985QkQ2) {
                c53985QkQ2.A01.remove(interfaceC161917ht2);
            }
        }
    }

    private void A01(AttributeSet attributeSet, int i) {
        String string;
        Context context = getContext();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5MH.A00, i, 0);
        this.A03 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(9);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(19);
        if (zHasValue) {
            if (zHasValue2) {
                throw AnonymousClass001.A0L(AbstractC93724aA.A00(1296));
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(14, 0);
            if (resourceId != 0) {
                A06(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(9);
            if (string2 != null) {
                A03(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(19)) != null) {
            A09(string);
        }
        this.A00 = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.A02 = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(12, false)) {
            this.A08.A0U.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(17, 1);
            this.A09.add(EnumC39813IvK.SET_REPEAT_MODE);
            this.A08.A0U.setRepeatMode(i2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            A07(typedArrayObtainStyledAttributes.getInt(16, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(18)) {
            this.A08.A0U.A04 = typedArrayObtainStyledAttributes.getFloat(18, 1.0f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(4)) {
            boolean z = typedArrayObtainStyledAttributes.getBoolean(4, true);
            C5MC c5mc = this.A08;
            if (z != c5mc.A0M) {
                c5mc.A0M = z;
                C127645zr c127645zr = c5mc.A0F;
                if (c127645zr != null) {
                    c127645zr.A01 = z;
                }
                c5mc.invalidateSelf();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, false);
            C5MC c5mc2 = this.A08;
            if (z2 != c5mc2.A0L) {
                c5mc2.A0L = z2;
                c5mc2.invalidateSelf();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            String string3 = typedArrayObtainStyledAttributes.getString(6);
            C5MC c5mc3 = this.A08;
            c5mc3.A0J = string3;
            C7RT c7rtA00 = C5MC.A00(c5mc3);
            if (c7rtA00 != null) {
                c7rtA00.A02 = string3;
            }
        }
        String string4 = typedArrayObtainStyledAttributes.getString(11);
        C5MC c5mc4 = this.A08;
        c5mc4.A0K = string4;
        boolean zHasValue4 = typedArrayObtainStyledAttributes.hasValue(13);
        float f = typedArrayObtainStyledAttributes.getFloat(13, 0.0f);
        if (zHasValue4) {
            this.A09.add(EnumC39813IvK.SET_PROGRESS);
        }
        c5mc4.A09(f);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        if (c5mc4.A0N != z3) {
            c5mc4.A0N = z3;
            if (c5mc4.A0D != null) {
                C5MC.A02(c5mc4);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            c5mc4.A0B(new C127275z8("**"), new C50936OhI(new C37050Hhj(AbstractC08530Ft.A02(context, typedArrayObtainStyledAttributes.getResourceId(5, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)), InterfaceC127285z9.A01);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            int i3 = typedArrayObtainStyledAttributes.getInt(15, 0);
            if (i3 >= C0RG.A00(3).length) {
                i3 = 0;
            }
            c5mc4.A0I = C0RG.A00(3)[i3];
            C5MC.A03(c5mc4);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            int i4 = typedArrayObtainStyledAttributes.getInt(0, 0);
            if (i4 >= C0RG.A00(3).length) {
                i4 = 0;
            }
            c5mc4.A0G = C0RG.A00(3)[i4];
        }
        c5mc4.A0O = typedArrayObtainStyledAttributes.getBoolean(10, false);
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            c5mc4.A0U.A09 = typedArrayObtainStyledAttributes.getBoolean(20, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        c5mc4.A0Q = AbstractC36437HSs.A1b(Settings.Global.getFloat(context.getContentResolver(), AbstractC93724aA.A00(29), 1.0f) != 0.0f);
    }

    public static void A02(LottieAnimationView lottieAnimationView, C53985QkQ c53985QkQ) {
        C5NP c5np = c53985QkQ.A03;
        C5MC c5mc = lottieAnimationView.A08;
        if (c5np != null && c5mc == lottieAnimationView.getDrawable() && c5mc.A0D == c5np.A00) {
            return;
        }
        lottieAnimationView.A09.add(EnumC39813IvK.SET_ANIMATION);
        c5mc.A05();
        lottieAnimationView.A00();
        c53985QkQ.A03(lottieAnimationView.A0A);
        c53985QkQ.A02(lottieAnimationView.A0B);
        lottieAnimationView.A05 = c53985QkQ;
    }

    private void A03(String str) {
        C53985QkQ c53985QkQ;
        this.A06 = str;
        this.A04 = 0;
        if (isInEditMode()) {
            Executor executor = C53985QkQ.A04;
            c53985QkQ = new C53985QkQ(new CallableC43210Kas(str, this, 0), true);
        } else {
            boolean z = this.A03;
            Context context = getContext();
            if (z) {
                String strA0Z = AbstractC10760Rg.A0Z("asset_", str);
                c53985QkQ = AbstractC54061QnR.A05(null, strA0Z, new Kb4(context.getApplicationContext(), str, strA0Z, 0));
            } else {
                c53985QkQ = new C53985QkQ(new Kb4(context.getApplicationContext(), str, (String) null, 0), false);
            }
        }
        A02(this, c53985QkQ);
    }

    public void A04() {
        this.A02 = false;
        this.A09.add(EnumC39813IvK.PLAY_OPTION);
        C5MC c5mc = this.A08;
        c5mc.A0V.clear();
        c5mc.A0U.cancel();
        if (c5mc.isVisible()) {
            return;
        }
        c5mc.A0H = C0RG.A00;
    }

    public void A05() {
        this.A09.add(EnumC39813IvK.PLAY_OPTION);
        this.A08.A07();
    }

    public void A06(int i) {
        C53985QkQ c53985QkQ;
        this.A04 = i;
        this.A06 = null;
        if (isInEditMode()) {
            Executor executor = C53985QkQ.A04;
            c53985QkQ = new C53985QkQ(new CallableC55027RXp(i, 0, this), true);
        } else {
            boolean z = this.A03;
            Context context = getContext();
            if (z) {
                String strA0h = AbstractC10760Rg.A0h("rawRes", (AbstractC165617oR.A0A(context).uiMode & 48) == 32 ? AbstractC93724aA.A00(286) : "_day_", i);
                c53985QkQ = AbstractC54061QnR.A05(null, strA0h, new CallableC55037RXz(AbstractC93734aB.A1C(context), context.getApplicationContext(), strA0h, i, 2));
            } else {
                c53985QkQ = new C53985QkQ(new CallableC55037RXz(AbstractC93734aB.A1C(context), context.getApplicationContext(), null, i, 2), false);
            }
        }
        A02(this, c53985QkQ);
    }

    public void A07(int i) {
        this.A09.add(EnumC39813IvK.SET_REPEAT_COUNT);
        this.A08.A0U.setRepeatCount(i);
    }

    public void A08(C111875Me c111875Me) {
        C5MC c5mc = this.A08;
        c5mc.setCallback(this);
        this.A07 = true;
        boolean zA0C = c5mc.A0C(c111875Me);
        if (this.A02) {
            c5mc.A07();
        }
        this.A07 = false;
        if (getDrawable() == c5mc) {
            if (!zA0C) {
                return;
            }
        } else if (!zA0C) {
            C5ME c5me = c5mc.A0U;
            boolean z = c5me == null ? false : c5me.A08;
            setImageDrawable(null);
            setImageDrawable(c5mc);
            if (z) {
                c5mc.A08();
            }
        }
        onVisibilityChanged(this, getVisibility());
        requestLayout();
        for (C5MQ c5mq : this.A0C) {
            C5MJ c5mj = c5mq.A00;
            String str = c5mq.A01;
            String str2 = c5mq.A02;
            if (c5mj != null) {
                c5mj.A03(str, str2);
                c5mj.A02(str, str2);
            }
        }
    }

    public void A09(String str) {
        C53985QkQ c53985QkQ;
        boolean z = this.A03;
        Context context = getContext();
        if (z) {
            String strA0Z = AbstractC10760Rg.A0Z("url_", str);
            c53985QkQ = AbstractC54061QnR.A05(null, strA0Z, new Kb4(context, str, strA0Z, 1));
        } else {
            c53985QkQ = new C53985QkQ(new Kb4(context, str, (String) null, 1), false);
        }
        A02(this, c53985QkQ);
    }

    public float getProgress() {
        return this.A08.A0U.A02();
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if (drawable instanceof C5MC) {
            if ((((C5MC) drawable).A0R ? C0RG.A0C : C0RG.A01) == C0RG.A0C) {
                this.A08.invalidateSelf();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C5MC c5mc = this.A08;
        if (drawable2 == c5mc) {
            super.invalidateDrawable(c5mc);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1997867980);
        super.onAttachedToWindow();
        if (!isInEditMode() && this.A02) {
            this.A08.A07();
        }
        C0DX.A0C(461278712, iA06);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.A06 = savedState.A04;
        Set set = this.A09;
        EnumC39813IvK enumC39813IvK = EnumC39813IvK.SET_ANIMATION;
        if (!set.contains(enumC39813IvK) && !TextUtils.isEmpty(this.A06)) {
            A03(this.A06);
        }
        this.A04 = savedState.A01;
        if (!set.contains(enumC39813IvK) && (i = this.A04) != 0) {
            A06(i);
        }
        if (!set.contains(EnumC39813IvK.SET_PROGRESS)) {
            this.A08.A09(savedState.A00);
        }
        if (!set.contains(EnumC39813IvK.PLAY_OPTION) && savedState.A06) {
            A05();
        }
        if (!set.contains(EnumC39813IvK.SET_IMAGE_ASSETS)) {
            this.A08.A0K = savedState.A05;
        }
        EnumC39813IvK enumC39813IvK2 = EnumC39813IvK.SET_REPEAT_MODE;
        if (!set.contains(enumC39813IvK2)) {
            int i2 = savedState.A03;
            set.add(enumC39813IvK2);
            this.A08.A0U.setRepeatMode(i2);
        }
        if (set.contains(EnumC39813IvK.SET_REPEAT_COUNT)) {
            return;
        }
        A07(savedState.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.A04 = this.A06;
        savedState.A01 = this.A04;
        C5MC c5mc = this.A08;
        C5ME c5me = c5mc.A0U;
        savedState.A00 = c5me.A02();
        if (c5mc.isVisible()) {
            z = c5me.A08;
        } else {
            Integer num = c5mc.A0H;
            if (num != C0RG.A01) {
                z = false;
                if (num == C0RG.A0C) {
                    z = true;
                }
            }
        }
        savedState.A06 = z;
        savedState.A05 = c5mc.A0K;
        savedState.A03 = c5me.getRepeatMode();
        savedState.A02 = c5me.getRepeatCount();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.A04 = 0;
        this.A06 = null;
        A00();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.A04 = 0;
        this.A06 = null;
        A00();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.A04 = 0;
        this.A06 = null;
        A00();
        super.setImageResource(i);
    }

    public void setProgress(float f) {
        this.A09.add(EnumC39813IvK.SET_PROGRESS);
        this.A08.A09(f);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        C5ME c5me;
        C5ME c5me2;
        if (!this.A07) {
            C5MC c5mc = this.A08;
            if (drawable == c5mc && (c5me2 = c5mc.A0U) != null && c5me2.A08) {
                this.A02 = false;
            } else if ((drawable instanceof C5MC) && (c5me = (c5mc = (C5MC) drawable).A0U) != null && c5me.A08) {
            }
            c5mc.A06();
        }
        super.unscheduleDrawable(drawable);
    }

    public LottieAnimationView(Context context) {
        super(context, null);
        K3C k3c = new K3C();
        k3c.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = k3c;
        K3B k3b = new K3B();
        k3b.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = k3b;
        this.A00 = 0;
        this.A08 = new C5MC();
        this.A07 = false;
        this.A02 = false;
        this.A03 = true;
        this.A09 = AnonymousClass001.A0x();
        this.A0C = AnonymousClass001.A0x();
        A01(null, R.attr._name_removed__res_0x7f040935);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        K3C k3c = new K3C();
        k3c.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = k3c;
        K3B k3b = new K3B();
        k3b.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = k3b;
        this.A00 = 0;
        this.A08 = new C5MC();
        this.A07 = false;
        this.A02 = false;
        this.A03 = true;
        this.A09 = AnonymousClass001.A0x();
        this.A0C = AnonymousClass001.A0x();
        A01(attributeSet, R.attr._name_removed__res_0x7f040935);
    }
}
