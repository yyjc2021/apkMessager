package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.facebook.facecast.display.debugoverlay.FacecastDebugCategoryView;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomLinearLayout;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class M2I extends CustomLinearLayout implements InterfaceC50404ORd {
    public Paint A00;
    public LayoutInflater A01;
    public WindowManager.LayoutParams A02;
    public WindowManager A03;
    public NFR A04;
    public LinkedHashMap A05;

    public static final void A00(M2I m2i, CharSequence charSequence, CharSequence charSequence2, String str) {
        LinkedHashMap linkedHashMap = m2i.A05;
        FacecastDebugCategoryView facecastDebugCategoryView = (FacecastDebugCategoryView) linkedHashMap.get(charSequence);
        if (facecastDebugCategoryView == null) {
            View viewA0C = ECF.A0C(m2i.A01, m2i, C01932._name_removed__res_0x7f1e01ea);
            C24750yX.A0K(viewA0C, "null cannot be cast to non-null type com.facebook.facecast.display.debugoverlay.FacecastDebugCategoryView");
            facecastDebugCategoryView = (FacecastDebugCategoryView) viewA0C;
            facecastDebugCategoryView.A03.setText(charSequence);
            facecastDebugCategoryView.A00 = m2i;
            m2i.addView(facecastDebugCategoryView);
            linkedHashMap.put(charSequence.toString(), facecastDebugCategoryView);
        }
        Map map = facecastDebugCategoryView.A04;
        C48018MsB c48018MsB = (C48018MsB) map.get(str);
        if (c48018MsB == null) {
            View viewInflate = facecastDebugCategoryView.A02.inflate(C01932._name_removed__res_0x7f1e01ec, (ViewGroup) facecastDebugCategoryView, false);
            C24750yX.A0K(viewInflate, AbstractC165597oP.A00(26));
            FbTextView fbTextView = (FbTextView) viewInflate;
            Drawable background = fbTextView.getBackground();
            if (background == null) {
                throw AnonymousClass001.A0O();
            }
            background.mutate().setAlpha(242);
            facecastDebugCategoryView.addView(fbTextView);
            c48018MsB = new C48018MsB(facecastDebugCategoryView, fbTextView);
            map.put(str, c48018MsB);
        }
        if ("no_video_id".equals(str)) {
            c48018MsB.A00.setText(charSequence2);
        } else {
            c48018MsB.A00.setText(TextUtils.concat("id ", str, "\n", charSequence2));
        }
        Handler handler = facecastDebugCategoryView.A01;
        Runnable runnable = c48018MsB.A01;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    @Override // com.facebook.widget.CustomLinearLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        Paint paint = this.A00;
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        canvas.drawRect(strokeWidth, strokeWidth, canvas.getWidth() - strokeWidth, canvas.getHeight() - strokeWidth, paint);
    }

    public final Point getPosition() {
        WindowManager.LayoutParams layoutParams = this.A02;
        return new Point(layoutParams.x, layoutParams.y);
    }

    public final void setPosition(int i, int i2) {
        Display defaultDisplay;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = this.A03;
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return;
        }
        defaultDisplay.getMetrics(displayMetrics);
        WindowManager.LayoutParams layoutParams = this.A02;
        layoutParams.x = AbstractC066207a.A02(i, 0, displayMetrics.widthPixels - getWidth());
        layoutParams.y = AbstractC066207a.A02(i2, 0, displayMetrics.heightPixels - getHeight());
        WindowManager windowManager2 = this.A03;
        if (windowManager2 != null) {
            windowManager2.updateViewLayout(this, layoutParams);
        }
    }
}
