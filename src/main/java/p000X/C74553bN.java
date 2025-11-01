package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.Log;
import android.view.View;
import com.google.common.base.Throwables;

/* renamed from: X.3bN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C74553bN extends RuntimeException {
    public static String A00(Context context) {
        boolean z = context instanceof ContextWrapper;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (z) {
            sbA0k.append("ContextWrapper: ");
            sbA0k.append(context);
            sbA0k.append(" (resources: ");
            AnonymousClass001.A1H(sbA0k, context.getResources());
            sbA0k.append(", theme: ");
            AnonymousClass001.A1H(sbA0k, context.getTheme());
            return AbstractC10760Rg.A0k(AnonymousClass001.A0e(")", sbA0k), " with base -> ", A00(((ContextWrapper) context).getBaseContext()));
        }
        sbA0k.append("Context: ");
        sbA0k.append(context);
        sbA0k.append(" (resources: ");
        AnonymousClass001.A1H(sbA0k, context.getResources());
        sbA0k.append(", theme: ");
        AnonymousClass001.A1H(sbA0k, context.getTheme());
        return AnonymousClass001.A0e(")", sbA0k);
    }

    public static void A01(View view, Throwable th, int i) {
        String string;
        Throwables.throwIfInstanceOf(th, C74553bN.class);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Resources resources = view.getResources();
        sbA0k.append("\nView Hierarchy:");
        View view2 = view;
        do {
            AbstractC69053Ed.A00(resources, view2, sbA0k, i);
            if (!(view2.getParent() instanceof View)) {
                break;
            } else {
                view2 = (View) view2.getParent();
            }
        } while (view2 != null);
        AbstractC056702i.A00();
        sbA0k.append("\nContext:\n");
        sbA0k.append(A00(view.getContext()));
        sbA0k.append("\nLast logged resource keys:\n");
        long[] jArr = C3F0.A00;
        synchronized (jArr) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            for (int i2 = 0; i2 < 25; i2++) {
                sbA0k2.append(Long.toHexString(jArr[i2]));
                sbA0k2.append("\n");
                if ((i2 + 1) % 25 == 0) {
                    sbA0k2.append("--- index ---\n");
                }
            }
            string = sbA0k2.toString();
        }
        sbA0k.append(string);
        String stackTraceString = Log.getStackTraceString(th);
        if (stackTraceString.contains("Failed to resolve attribute at index")) {
            sbA0k.append("\n  TESTING NOTE:  If you receive this error in a test, you might not have a theme set on the activity.  This can be set in the testing manifest or by adding a call to setTheme(R.style.your_theme) when creating the activity");
        }
        C74553bN c74553bN = new C74553bN(C18P.A0n("\n  Original Throwable: ", stackTraceString, sbA0k));
        c74553bN.initCause(th);
        throw c74553bN;
    }
}
