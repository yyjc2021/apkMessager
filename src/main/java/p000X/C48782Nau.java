package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import com.facebook.common.locale.Country;
import java.util.Locale;

/* renamed from: X.Nau */
/* loaded from: classes9.dex */
public final class C48782Nau implements TextWatcher {
    public boolean A00;
    public final /* synthetic */ LT1 A01;

    public C48782Nau(LT1 lt1) {
        this.A01 = lt1;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterTextChanged(Editable editable) {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        editable.replace(0, editable.length(), editable.toString().toUpperCase(Locale.US));
        this.A00 = false;
        LT1 lt1 = this.A01;
        if (lt1.A0L.BYP(new C49759Nxn(AbstractC22356AkH.A0p(lt1.A0J.A02)))) {
            if (editable.length() == (Country.A01.equals(lt1.A0L.A00) ? 2 : Integer.MAX_VALUE)) {
                lt1.A0K.A03(lt1.A0G);
            } else {
                int length = editable.length();
                int i = Country.A01.equals(lt1.A0L.A00) ? 2 : Integer.MAX_VALUE;
                LSu lSu = lt1.A0A;
                if (length < i) {
                    lSu.A1Y(false);
                } else {
                    lSu.A1Y(true);
                }
            }
        }
        LTG.A03(lt1.A0C.A00, lt1.A1Z());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
