package p000X;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.facebook.cameracore.mediapipeline.services.uicontrol.fb4a.RawTextInputView;
import com.facebook.messaging.photos.editing.LayerEditText;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function3;

/* renamed from: X.K1f */
/* loaded from: classes8.dex */
public final class C42274K1f implements TextView.OnEditorActionListener {

    /* renamed from: $t */
    public final int f2337$t;
    public final Object A00;

    @NeverInline
    public C42274K1f(Object obj, int i) {
        this.f2337$t = i;
        this.A00 = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.f2337$t) {
            case 0:
                ((SearchView) this.A00).onSubmitQuery();
                return true;
            case 1:
                return AnonymousClass001.A1U(((Function3) this.A00).invoke(textView, Integer.valueOf(i), keyEvent));
            case 2:
                if (i != 6) {
                    return false;
                }
                ((RawTextInputView) this.A00).A07();
                return false;
            case 3:
                if (i == 6) {
                    ((C38805IaK) this.A00).A0K(false);
                    return true;
                }
                if (i != 5) {
                    return false;
                }
                C38805IaK c38805IaK = (C38805IaK) this.A00;
                LayerEditText layerEditText = c38805IaK.A0C;
                LayerEditText layerEditText2 = c38805IaK.A0A;
                if (textView != layerEditText) {
                    if (textView != layerEditText2) {
                        return false;
                    }
                    layerEditText2 = c38805IaK.A0B;
                }
                C38805IaK.A02(layerEditText2, c38805IaK);
                return false;
            case 4:
                if (i != 6) {
                    return false;
                }
                C38806IaL.A04((C38806IaL) this.A00, false, false);
                return false;
            case 5:
                return ((C22893AtQ) this.A00).A02.onEditorAction(textView, i, keyEvent);
            case 6:
                ((C36894Hf4) this.A00).A03();
                return false;
            case 7:
                IQS iqs = (IQS) this.A00;
                iqs.A08.invoke(new KMK(iqs.A03.A00, iqs.A01.A01()));
                return true;
            default:
                AbstractC22352AkD.A1R(this.A00);
                return true;
        }
    }
}
