package p000X;

import android.view.View;
import android.view.translation.ViewTranslationCallback;
import androidx.compose.p002ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.p002ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class TY6 implements ViewTranslationCallback {
    public static final TY6 A00 = new TY6();

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onClearTranslation(View view) {
        TGV tgvA00;
        Function0 function0;
        C24750yX.A0K(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        AndroidContentCaptureManager androidContentCaptureManager = ((AndroidComposeView) view).A04;
        androidContentCaptureManager.A07 = C0RG.A00;
        THB thbA07 = androidContentCaptureManager.A07();
        Object[] objArr = thbA07.A04;
        long[] jArr = thbA07.A03;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        C59567Tsa c59567Tsa = ((C57129Sey) AbstractC56224RyX.A0g(objArr, i, i2)).A00.A05;
                        if (AbstractC58467THl.A01(c59567Tsa, T9h.A0J) != null && (tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A00)) != null && (function0 = (Function0) tgvA00.A01) != null) {
                            function0.invoke();
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onHideTranslation(View view) {
        TGV tgvA00;
        Function1 function1;
        C24750yX.A0K(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        AndroidContentCaptureManager androidContentCaptureManager = ((AndroidComposeView) view).A04;
        androidContentCaptureManager.A07 = C0RG.A00;
        THB thbA07 = androidContentCaptureManager.A07();
        Object[] objArr = thbA07.A04;
        long[] jArr = thbA07.A03;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        C59567Tsa c59567Tsa = ((C57129Sey) AbstractC56224RyX.A0g(objArr, i, i2)).A00.A05;
                        if (AbstractC22359AkK.A1Y(AbstractC58467THl.A01(c59567Tsa, T9h.A0J)) && (tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0Q)) != null && (function1 = (Function1) tgvA00.A01) != null) {
                            function1.invoke(false);
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    @Override // android.view.translation.ViewTranslationCallback
    public boolean onShowTranslation(View view) {
        TGV tgvA00;
        Function1 function1;
        C24750yX.A0K(view, "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView");
        AndroidContentCaptureManager androidContentCaptureManager = ((AndroidComposeView) view).A04;
        androidContentCaptureManager.A07 = C0RG.A01;
        THB thbA07 = androidContentCaptureManager.A07();
        Object[] objArr = thbA07.A04;
        long[] jArr = thbA07.A03;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        C59567Tsa c59567Tsa = ((C57129Sey) AbstractC56224RyX.A0g(objArr, i, i2)).A00.A05;
                        if (C18O.A1Y(AbstractC58467THl.A01(c59567Tsa, T9h.A0J), false) && (tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0Q)) != null && (function1 = (Function1) tgvA00.A01) != null) {
                            function1.invoke(AnonymousClass001.A0K());
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
