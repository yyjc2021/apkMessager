package p000X;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;

/* renamed from: X.0LF, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0LF {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Class A03;

    public Object A00(View view) {
        boolean zIsScreenReaderFocusable;
        if (Build.VERSION.SDK_INT < this.A01) {
            Object tag = view.getTag(this.A02);
            if (this.A03.isInstance(tag)) {
                return tag;
            }
            return null;
        }
        switch (((C17R) this).f31$t) {
            case 0:
                zIsScreenReaderFocusable = view.isScreenReaderFocusable();
                break;
            case 1:
                return view.getAccessibilityPaneTitle();
            case 2:
                return AbstractC11570Uv.A01(view);
            default:
                zIsScreenReaderFocusable = view.isAccessibilityHeading();
                break;
        }
        return Boolean.valueOf(zIsScreenReaderFocusable);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(View view, Object obj) {
        if (Build.VERSION.SDK_INT >= this.A01) {
            switch (((C17R) this).f31$t) {
                case 0:
                    view.setScreenReaderFocusable(((Boolean) obj).booleanValue());
                    break;
                case 1:
                    view.setAccessibilityPaneTitle((CharSequence) obj);
                    break;
                case 2:
                    AbstractC11570Uv.A02(view, (CharSequence) obj);
                    break;
                default:
                    view.setAccessibilityHeading(((Boolean) obj).booleanValue());
                    break;
            }
            return;
        }
        Object objA00 = A00(view);
        switch (((C17R) this).f31$t) {
            case 1:
            case 2:
                if (!(!TextUtils.equals((CharSequence) objA00, (CharSequence) obj))) {
                    return;
                }
                break;
            default:
                Boolean bool = (Boolean) objA00;
                Boolean bool2 = (Boolean) obj;
                if (bool != null) {
                    boolean z = bool.booleanValue();
                    if (bool2 != null) {
                        boolean z2 = bool2.booleanValue();
                        if (z == z2) {
                            return;
                        }
                    }
                }
                break;
        }
        C0U5 c0u5A01 = C0AH.A01(view);
        if (c0u5A01 == null) {
            c0u5A01 = new C0U5();
        }
        C0AH.A0B(view, c0u5A01);
        view.setTag(this.A02, obj);
        C0AH.A08(view, this.A00);
    }

    public C0LF(Class cls, int i, int i2, int i3) {
        this.A02 = i;
        this.A03 = cls;
        this.A00 = i2;
        this.A01 = i3;
    }
}
