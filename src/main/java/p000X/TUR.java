package p000X;

import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.p002ui.contentcapture.AndroidContentCaptureManager;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final class TUR {
    public static final TUR A00 = new TUR();

    public static final void A00(LongSparseArray longSparseArray, AndroidContentCaptureManager androidContentCaptureManager) {
        TranslationResponseValue value;
        CharSequence text;
        C57129Sey c57129Sey;
        C58572TUr c58572TUr;
        TGV tgvA00;
        Function1 function1;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jKeyAt);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (c57129Sey = (C57129Sey) androidContentCaptureManager.A07().A02((int) jKeyAt)) != null && (c58572TUr = c57129Sey.A00) != null && (tgvA00 = AbstractC58467THl.A00(c58572TUr.A05, AbstractC58316T9g.A0P)) != null && (function1 = (Function1) tgvA00.A01) != null) {
                function1.invoke(new C59557TsM(text.toString(), C17700kr.A00));
            }
        }
    }

    public static final void A02(AndroidContentCaptureManager androidContentCaptureManager, Consumer consumer, long[] jArr) {
        C58572TUr c58572TUr;
        String strA00;
        for (long j : jArr) {
            C57129Sey c57129Sey = (C57129Sey) androidContentCaptureManager.A07().A02((int) j);
            if (c57129Sey != null && (c58572TUr = c57129Sey.A00) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(androidContentCaptureManager.A04.getAutofillId(), c58572TUr.A02);
                List list = (List) AbstractC58467THl.A01(c58572TUr.A05, T9h.A0X);
                if (list != null && (strA00 = AbstractC57432SnB.A00("\n", list)) != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new C59557TsM(strA00, C17700kr.A00)));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public final void A03(final LongSparseArray longSparseArray, final AndroidContentCaptureManager androidContentCaptureManager) {
        if (Build.VERSION.SDK_INT >= 31) {
            if (AbstractC165637oT.A1W(Looper.getMainLooper())) {
                A00(longSparseArray, androidContentCaptureManager);
            } else {
                androidContentCaptureManager.A04.post(new Runnable() { // from class: X.TuO
                    public static final String __redex_internal_original_name = "AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        TUR.A00(longSparseArray, androidContentCaptureManager);
                    }
                });
            }
        }
    }
}
