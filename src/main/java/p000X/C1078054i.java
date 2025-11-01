package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.54i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1078054i implements InterfaceC162197iL {
    public static Function2 A02;
    public static boolean A03;
    public int A00;
    public Drawable A01;

    @NeverInline
    public C1078054i(int i) {
        this.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final Drawable A00(Resources resources) throws Resources.NotFoundException {
        Drawable drawable = this.A01;
        if (drawable == null) {
            drawable = resources.getDrawable(this.A00);
            this.A01 = drawable;
        }
        if (drawable != null) {
            return drawable;
        }
        throw AnonymousClass001.A0P("Failed to create drawable");
    }

    @NeverInline
    public final void A01(Resources resources) {
        if (A03 && this.A01 == null) {
            this.A01 = resources.getDrawable(this.A00);
        }
        Function2 function2 = A02;
        if (function2 != null) {
            function2.invoke(resources, Integer.valueOf(this.A00));
        }
    }

    @Override // p000X.InterfaceC162197iL
    public String Aei() {
        return "DrawableResImageSource";
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.source.DrawableResImageSource");
                if (this.A00 == ((C1078054i) obj).A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC10760Rg.A0R("DrawableResImageSource(resId=", ')', this.A00);
    }
}
