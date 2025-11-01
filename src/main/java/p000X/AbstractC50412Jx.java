package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Locale;

/* renamed from: X.2Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC50412Jx {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[Catch: all -> 0x00a6, TryCatch #0 {all -> 0x00a6, blocks: (B:8:0x0011, B:10:0x0015, B:12:0x001d, B:14:0x0021, B:16:0x002e, B:18:0x0034, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x005b, B:30:0x0061, B:31:0x0065, B:20:0x003a, B:32:0x0077, B:35:0x007d, B:36:0x0089, B:40:0x009b, B:41:0x00a5), top: B:46:0x0011, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Rect rect, InterfaceC88734Bq interfaceC88734Bq, Object obj, int i, int i2, int i3, int i4, boolean z) {
        boolean z2;
        if (interfaceC88734Bq == null || !interfaceC88734Bq.Bc3()) {
            z2 = false;
        } else {
            z2 = true;
            interfaceC88734Bq.ABK("applyBoundsToMountContent");
        }
        try {
            if (obj instanceof View) {
                View view = (View) obj;
                int i5 = i3 - i;
                int i6 = i4 - i2;
                if (rect != null && !(view instanceof AbstractC65272xU)) {
                    view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
                }
                if (z || view.getMeasuredHeight() != i6 || view.getMeasuredWidth() != i5) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(i5, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(i6, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                    if (!z) {
                        if (view.getLeft() != i || view.getTop() != i2 || view.getRight() != i3 || view.getBottom() != i4) {
                            try {
                                view.layout(i, i2, i3, i4);
                            } catch (NullPointerException unused) {
                                String str = Build.BRAND;
                                C24750yX.A0D(str);
                                Locale locale = Locale.US;
                                C24750yX.A0D(locale);
                                C24750yX.A0C(str.toLowerCase(locale));
                            }
                        }
                    }
                }
            } else {
                if (!(obj instanceof Drawable)) {
                    throw C18P.A0d(obj, "Unsupported mounted content ", AnonymousClass001.A0k());
                }
                if (rect != null) {
                    i += rect.left;
                    i2 += rect.top;
                    i3 -= rect.right;
                    i4 -= rect.bottom;
                }
                Drawable drawable = (Drawable) obj;
                C24750yX.A0C(drawable.getBounds());
                drawable.setBounds(i, i2, i3, i4);
            }
        } finally {
            if (z2) {
                interfaceC88734Bq.ART();
            }
        }
    }
}
