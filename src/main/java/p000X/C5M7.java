package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.appcompat.widget.AppCompatImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.lottie.FbLottieAnimationView$SavedState;
import com.facebook.orca.R;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* renamed from: X.5M7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5M7 extends AppCompatImageView {
    public static final InterfaceC161917ht A0D = new InterfaceC161917ht() { // from class: X.5M9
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
    public C5MN A05;
    public String A06;
    public boolean A07;
    public final C5MC A08;
    public final Set A09;
    public final Set A0A;
    public final InterfaceC161917ht A0B;
    public final InterfaceC161917ht A0C;

    public C5M7(Context context) {
        String string;
        super(context);
        this.A0B = new InterfaceC161917ht(this) { // from class: X.5MA
            public final WeakReference A00;

            {
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.InterfaceC161917ht
            public /* bridge */ /* synthetic */ void onResult(Object obj) {
                C111875Me c111875Me = (C111875Me) obj;
                C5M7 c5m7 = (C5M7) this.A00.get();
                if (c5m7 != null) {
                    c5m7.A03(c111875Me);
                }
            }
        };
        this.A0C = new InterfaceC161917ht(this) { // from class: X.5MB
            public final WeakReference A00;

            {
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.InterfaceC161917ht
            public /* bridge */ /* synthetic */ void onResult(Object obj) {
                C5M7 c5m7 = (C5M7) this.A00.get();
                if (c5m7 != null) {
                    int i = c5m7.A00;
                    if (i != 0) {
                        c5m7.setImageResource(i);
                    }
                    InterfaceC161917ht interfaceC161917ht = c5m7.A01;
                    if (interfaceC161917ht == null) {
                        interfaceC161917ht = C5M7.A0D;
                    }
                    interfaceC161917ht.onResult(obj);
                }
            }
        };
        this.A00 = 0;
        this.A08 = new C5MC();
        this.A07 = false;
        this.A02 = false;
        this.A03 = true;
        this.A0A = new HashSet();
        this.A09 = new HashSet();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, C5MH.A00, R.attr._name_removed__res_0x7f040935, 0);
        this.A03 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(9);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(19);
        if (zHasValue) {
            if (zHasValue2) {
                throw AnonymousClass001.A0L("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(14, 0);
            if (resourceId != 0) {
                A04(null, null, null, resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(9);
            if (string2 != null) {
                A02(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(19)) != null) {
            A05(string);
        }
        this.A00 = typedArrayObtainStyledAttributes.getResourceId(8, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(1, false)) {
            this.A02 = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(12, false)) {
            this.A08.A0U.setRepeatCount(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            int i = typedArrayObtainStyledAttributes.getInt(17, 1);
            this.A0A.add(C5MP.SET_REPEAT_MODE);
            this.A08.A0U.setRepeatMode(i);
        }
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            int i2 = typedArrayObtainStyledAttributes.getInt(16, -1);
            this.A0A.add(C5MP.SET_REPEAT_COUNT);
            this.A08.A0U.setRepeatCount(i2);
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
            this.A0A.add(C5MP.SET_PROGRESS);
        }
        c5mc4.A09(f);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            c5mc4.A0B(new C127275z8("**"), new C50936OhI(new C37050Hhj(AbstractC08530Ft.A02(context2, typedArrayObtainStyledAttributes.getResourceId(5, -1)).getDefaultColor(), PorterDuff.Mode.SRC_ATOP)), InterfaceC127285z9.A01);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            int i3 = typedArrayObtainStyledAttributes.getInt(15, 0);
            c5mc4.A0I = C0RG.A00(3)[i3 >= C0RG.A00(3).length ? 0 : i3];
            C5MC.A03(c5mc4);
        }
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            int i4 = typedArrayObtainStyledAttributes.getInt(0, 0);
            c5mc4.A0G = C0RG.A00(3)[i4 >= C0RG.A00(3).length ? 0 : i4];
        }
        c5mc4.A0O = typedArrayObtainStyledAttributes.getBoolean(10, false);
        if (typedArrayObtainStyledAttributes.hasValue(20)) {
            c5mc4.A0U.A09 = typedArrayObtainStyledAttributes.getBoolean(20, false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void A00() {
        C5MN c5mn = this.A05;
        if (c5mn != null) {
            InterfaceC161917ht interfaceC161917ht = this.A0B;
            synchronized (c5mn) {
                c5mn.A02.remove(interfaceC161917ht);
            }
            C5MN c5mn2 = this.A05;
            InterfaceC161917ht interfaceC161917ht2 = this.A0C;
            synchronized (c5mn2) {
                c5mn2.A01.remove(interfaceC161917ht2);
            }
        }
    }

    public static void A01(C5M7 c5m7, C5MN c5mn) {
        C5NP c5np = c5mn.A03;
        C5MC c5mc = c5m7.A08;
        if (c5np != null && c5mc == c5m7.getDrawable() && c5mc.A0D == c5np.A00) {
            return;
        }
        c5m7.A0A.add(C5MP.SET_ANIMATION);
        c5mc.A05();
        c5m7.A00();
        c5mn.A03(c5m7.A0B);
        c5mn.A02(c5m7.A0C);
        c5m7.A05 = c5mn;
    }

    private void A02(final String str) {
        C5MN c5mn;
        this.A06 = str;
        this.A04 = 0;
        Context context = getContext();
        AbstractC93744aC.A17(context);
        if (isInEditMode()) {
            Executor executor = C5MN.A04;
            c5mn = new C5MN(new Callable() { // from class: X.Dil
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C5M7 c5m7 = this.A00;
                    String str2 = str;
                    return C5ML.A00(c5m7.getContext(), str2, c5m7.A03 ? AbstractC10760Rg.A0Z("asset_", str2) : null);
                }
            }, true);
        } else if (this.A03) {
            String strA0Z = AbstractC10760Rg.A0Z("asset_", str);
            c5mn = C5ML.A05(null, strA0Z, new CallableC55030RXs(context.getApplicationContext(), str, strA0Z, 1));
        } else {
            c5mn = new C5MN(new CallableC55030RXs(context.getApplicationContext(), str, null, 1), false);
        }
        A01(this, c5mn);
    }

    public void A03(C111875Me c111875Me) {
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
        for (C5MQ c5mq : this.A09) {
            C5MJ c5mj = c5mq.A00;
            String str = c5mq.A01;
            String str2 = c5mq.A02;
            if (c5mj != null) {
                c5mj.A03(str, str2);
                c5mj.A02(str, str2);
            }
        }
    }

    public void A04(final C5MJ c5mj, final String str, final String str2, final int i) {
        C5MN c5mn;
        this.A04 = i;
        Context context = getContext();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (isInEditMode()) {
            Executor executor = C5MN.A04;
            c5mn = new C5MN(new Callable() { // from class: X.Din
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C5M7 c5m7 = this.A01;
                    int i2 = i;
                    String str3 = str;
                    String str4 = str2;
                    if (!c5m7.A03) {
                        return C5ML.A01(c5m7.getContext(), null, str3, str4, i2);
                    }
                    Context context2 = c5m7.getContext();
                    return C5ML.A01(context2, C5ML.A07(context2, i2), null, null, i2);
                }
            }, true);
        } else if (this.A03) {
            final String strA07 = C5ML.A07(context, i);
            final WeakReference weakReference = new WeakReference(context);
            final Context applicationContext = context.getApplicationContext();
            c5mn = C5ML.A05(null, strA07, new Callable() { // from class: X.5MK
                @Override // java.util.concurrent.Callable
                public final Object call() throws Resources.NotFoundException, IOException {
                    WeakReference weakReference2 = weakReference;
                    Context context2 = applicationContext;
                    int i2 = i;
                    String str3 = strA07;
                    String str4 = str;
                    String str5 = str2;
                    C5MJ c5mj2 = c5mj;
                    Context context3 = (Context) weakReference2.get();
                    if (context3 != null) {
                        context2 = context3;
                    }
                    C5NP c5npA01 = C5ML.A01(context2, str3, str4, str5, i2);
                    if (c5mj2 != null) {
                        c5mj2.A04(str4, str5);
                    }
                    return c5npA01;
                }
            });
        } else {
            final String str3 = null;
            final WeakReference weakReference2 = new WeakReference(context);
            final Context applicationContext2 = context.getApplicationContext();
            c5mn = new C5MN(new Callable() { // from class: X.5MK
                @Override // java.util.concurrent.Callable
                public final Object call() throws Resources.NotFoundException, IOException {
                    WeakReference weakReference22 = weakReference2;
                    Context context2 = applicationContext2;
                    int i2 = i;
                    String str32 = str3;
                    String str4 = str;
                    String str5 = str2;
                    C5MJ c5mj2 = c5mj;
                    Context context3 = (Context) weakReference22.get();
                    if (context3 != null) {
                        context2 = context3;
                    }
                    C5NP c5npA01 = C5ML.A01(context2, str32, str4, str5, i2);
                    if (c5mj2 != null) {
                        c5mj2.A04(str4, str5);
                    }
                    return c5npA01;
                }
            }, false);
        }
        A01(this, c5mn);
        C5MQ c5mq = new C5MQ(c5mj, str, str2);
        Drawable drawable = getDrawable();
        C5MC c5mc = this.A08;
        if (drawable == c5mc && c5mc.A0D != null) {
            C5MJ c5mj2 = c5mq.A00;
            String str4 = c5mq.A01;
            String str5 = c5mq.A02;
            if (c5mj2 != null) {
                c5mj2.A03(str4, str5);
                c5mj2.A02(str4, str5);
            }
        }
        this.A09.add(c5mq);
    }

    public void A05(String str) {
        C5MN c5mn;
        boolean z = this.A03;
        Context context = getContext();
        if (z) {
            String strA0Z = AbstractC10760Rg.A0Z("url_", str);
            c5mn = C5ML.A05(null, strA0Z, new CallableC55030RXs(context, str, strA0Z, 0));
        } else {
            c5mn = new C5MN(new CallableC55030RXs(context, str, null, 0), false);
        }
        A01(this, c5mn);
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
        int iA06 = C0DX.A06(678454756);
        super.onAttachedToWindow();
        if (!isInEditMode() && this.A02) {
            this.A08.A07();
        }
        C0DX.A0C(-1186412322, iA06);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof FbLottieAnimationView$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        FbLottieAnimationView$SavedState fbLottieAnimationView$SavedState = (FbLottieAnimationView$SavedState) parcelable;
        super.onRestoreInstanceState(fbLottieAnimationView$SavedState.getSuperState());
        this.A06 = fbLottieAnimationView$SavedState.A04;
        Set set = this.A0A;
        C5MP c5mp = C5MP.SET_ANIMATION;
        if (!set.contains(c5mp) && !TextUtils.isEmpty(this.A06)) {
            A02(this.A06);
        }
        this.A04 = fbLottieAnimationView$SavedState.A01;
        if (!set.contains(c5mp) && (i = this.A04) != 0) {
            A04(null, null, null, i);
        }
        if (!set.contains(C5MP.SET_PROGRESS)) {
            this.A08.A09(fbLottieAnimationView$SavedState.A00);
        }
        C5MP c5mp2 = C5MP.PLAY_OPTION;
        if (!set.contains(c5mp2) && fbLottieAnimationView$SavedState.A06) {
            set.add(c5mp2);
            this.A08.A07();
        }
        if (!set.contains(C5MP.SET_IMAGE_ASSETS)) {
            this.A08.A0K = fbLottieAnimationView$SavedState.A05;
        }
        C5MP c5mp3 = C5MP.SET_REPEAT_MODE;
        if (!set.contains(c5mp3)) {
            int i2 = fbLottieAnimationView$SavedState.A03;
            set.add(c5mp3);
            this.A08.A0U.setRepeatMode(i2);
        }
        C5MP c5mp4 = C5MP.SET_REPEAT_COUNT;
        if (set.contains(c5mp4)) {
            return;
        }
        int i3 = fbLottieAnimationView$SavedState.A02;
        set.add(c5mp4);
        this.A08.A0U.setRepeatCount(i3);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        FbLottieAnimationView$SavedState fbLottieAnimationView$SavedState = new FbLottieAnimationView$SavedState(super.onSaveInstanceState());
        fbLottieAnimationView$SavedState.A04 = this.A06;
        fbLottieAnimationView$SavedState.A01 = this.A04;
        C5MC c5mc = this.A08;
        C5ME c5me = c5mc.A0U;
        fbLottieAnimationView$SavedState.A00 = c5me.A02();
        fbLottieAnimationView$SavedState.A05 = c5mc.A0K;
        fbLottieAnimationView$SavedState.A03 = c5me.getRepeatMode();
        fbLottieAnimationView$SavedState.A02 = c5me.getRepeatCount();
        return fbLottieAnimationView$SavedState;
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
        this.A0A.add(C5MP.SET_PROGRESS);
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
}
