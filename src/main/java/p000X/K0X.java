package p000X;

import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.photos.editing.LayerEditText;

/* loaded from: classes8.dex */
public final class K0X implements View.OnTouchListener {
    public final /* synthetic */ C38805IaK A00;

    public K0X(C38805IaK c38805IaK) {
        this.A00 = c38805IaK;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C38805IaK c38805IaK = this.A00;
        if (c38805IaK.A0H) {
            PointF pointFA0P = AbstractC36438HSt.A0P(motionEvent);
            LayerEditText layerEditText = c38805IaK.A0C;
            RectF rectFA00 = C38805IaK.A00(layerEditText);
            LayerEditText layerEditText2 = c38805IaK.A0A;
            RectF rectFA002 = C38805IaK.A00(layerEditText2);
            rectFA002.offset(0.0f, rectFA00.height());
            LayerEditText layerEditText3 = c38805IaK.A0B;
            RectF rectFA003 = C38805IaK.A00(layerEditText3);
            rectFA003.offset(0.0f, rectFA00.height());
            if (!rectFA00.contains(pointFA0P.x, pointFA0P.y)) {
                if (rectFA002.contains(pointFA0P.x, pointFA0P.y)) {
                    layerEditText = layerEditText2;
                } else if (rectFA003.contains(pointFA0P.x, pointFA0P.y)) {
                    layerEditText = layerEditText3;
                }
            }
            C38805IaK.A02(layerEditText, c38805IaK);
            return true;
        }
        return false;
    }
}
