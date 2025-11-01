package p000X;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import java.util.ArrayList;

/* renamed from: X.JVt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40867JVt {
    public final /* synthetic */ SplitFieldCodeInputView A00;

    public C40867JVt(SplitFieldCodeInputView splitFieldCodeInputView) {
        this.A00 = splitFieldCodeInputView;
    }

    public void A00() {
        View view;
        SplitFieldCodeInputView splitFieldCodeInputView = this.A00;
        int i = splitFieldCodeInputView.A00;
        if (i != 0) {
            ArrayList arrayList = splitFieldCodeInputView.A0A;
            TextView textView = (TextView) arrayList.get(i);
            if (i != 7 || AbstractC29281Ij.A0A(((EditText) arrayList.get(i)).getText())) {
                if (AbstractC29281Ij.A0A(textView.getText())) {
                    textView.setFocusableInTouchMode(false);
                    textView = (TextView) splitFieldCodeInputView.A0A.get(splitFieldCodeInputView.A00 - 1);
                }
                view = (View) splitFieldCodeInputView.A0A.get(splitFieldCodeInputView.A00 - 1);
                splitFieldCodeInputView.A00--;
            } else {
                view = (View) splitFieldCodeInputView.A0A.get(splitFieldCodeInputView.A00);
            }
            textView.setText("");
            textView.setFocusableInTouchMode(false);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }
}
