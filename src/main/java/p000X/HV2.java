package p000X;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import androidx.appcompat.widget.SearchView;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.orca.R$color.C01872;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class HV2 implements View.OnFocusChangeListener {

    /* renamed from: $t */
    public final int f2126$t;
    public final Object A00;

    public HV2(Object obj, int i) {
        this.f2126$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x008b  */
    @Override // android.view.View.OnFocusChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFocusChange(View view, boolean z) {
        int i;
        boolean z2;
        switch (this.f2126$t) {
            case 0:
                SearchView searchView = (SearchView) this.A00;
                View.OnFocusChangeListener onFocusChangeListener = searchView.mOnQueryTextFocusChangeListener;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    break;
                }
                break;
            case 1:
                EVq eVq = (EVq) this.A00;
                if (!z) {
                    EVq.A04(eVq);
                    break;
                } else {
                    eVq.A02.showSoftInput(eVq.A03.findFocus(), 2);
                    break;
                }
            case 2:
                C24750yX.A0F(view);
                InputMethodManager inputMethodManager = (InputMethodManager) this.A00;
                if (!z) {
                    AbstractC22359AkK.A1A(view, inputMethodManager);
                    break;
                } else {
                    view.requestFocus();
                    inputMethodManager.showSoftInput(view, 0);
                    break;
                }
            case 3:
                if (z) {
                    AbstractC36438HSt.A1E((EditText) view);
                    C38805IaK c38805IaK = (C38805IaK) this.A00;
                    LayerEditText layerEditText = c38805IaK.A0C;
                    C1079354x c1079354x = c38805IaK.A07;
                    if (view != layerEditText) {
                        int i2 = view != c38805IaK.A0A ? 1 : 0;
                        HashMap mapA0w = AnonymousClass001.A0w();
                        mapA0w.put("reason", "tap_poll_option");
                        mapA0w.put(AbstractC76793hO.A00(609), String.valueOf(i2));
                        C1079354x.A00(c1079354x, "edit_poll_option", mapA0w);
                        break;
                    } else {
                        AnonymousClass001.A0w().put("reason", c38805IaK.A0I ? "select_poll_sticker" : "tap_poll_question");
                        c38805IaK.A0I = false;
                        AbstractC1072652a.A02(view);
                        break;
                    }
                }
                break;
            case 4:
                InterfaceC44610KzU interfaceC44610KzU = (InterfaceC44610KzU) this.A00;
                if (interfaceC44610KzU != null) {
                    if (view == null) {
                        C24750yX.A0F(view);
                    }
                    interfaceC44610KzU.C6T(view, z);
                    break;
                }
                break;
            case 5:
                View view2 = ((C37333Hnw) this.A00).A04;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i3 = layoutParams.height;
                if (z) {
                    layoutParams.height = i3 * 3;
                    i = C01872._name_removed__res_0x7f1801b0;
                } else {
                    layoutParams.height = i3 / 3;
                    i = C01872._name_removed__res_0x7f180078;
                }
                view2.setBackgroundResource(i);
                view2.setLayoutParams(layoutParams);
                break;
            case 6:
                boolean zIsEmpty = TextUtils.isEmpty(((EditText) view).getText());
                C39324Imy c39324Imy = (C39324Imy) this.A00;
                if (!zIsEmpty) {
                    z2 = z;
                }
                C39324Imy.A00(c39324Imy, z2);
                break;
            case 7:
                C39325Imz c39325Imz = (C39325Imz) this.A00;
                ((JSG) c39325Imz).A02.A1B.setActivated(z);
                if (!z) {
                    C39325Imz.A02(c39325Imz, false);
                    c39325Imz.A0B = false;
                    break;
                }
                break;
            default:
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.A00;
                if (!z) {
                    Editable text = autoCompleteTextView.getText();
                    C24750yX.A0C(text);
                    autoCompleteTextView.setText(AbstractC18130li.A0A(text));
                    break;
                } else {
                    autoCompleteTextView.showDropDown();
                    break;
                }
        }
    }
}
