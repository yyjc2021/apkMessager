package p000X;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.DatePicker;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.payments.p2p.model.verification.ScreenData;
import com.facebook.payments.p2p.model.verification.UserInput;
import com.google.common.base.Preconditions;
import java.util.Calendar;
import redex.C$StoreFenceHelper;

/* renamed from: X.NcD */
/* loaded from: classes9.dex */
public final class C48856NcD implements InterfaceC44204Ksm {

    /* renamed from: $t */
    public final int f2849$t;
    public final Object A00;

    public C48856NcD(Object obj, int i) {
        this.f2849$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44204Ksm
    public boolean onMenuItemClick(MenuItem menuItem) {
        DatePicker datePicker;
        int i;
        int i2;
        int i3;
        DatePicker.OnDateChangedListener nc0;
        LT3 lt3;
        String strA0p;
        UserInput userInput;
        int i4 = this.f2849$t;
        int itemId = menuItem.getItemId();
        switch (i4) {
            case 0:
                if (itemId != R.id._name_removed__res_0x7f0b0067) {
                    return false;
                }
                LSn lSn = (LSn) this.A00;
                lt3 = (LT3) lSn.mParentFragment;
                String strA0p2 = AbstractC22356AkH.A0p(lSn.A00);
                C24750yX.A0G(strA0p2, 0);
                String strA15 = AbstractC44812L6r.A15(strA0p2, "[^\\d+]");
                strA0p = null;
                userInput = new UserInput();
                userInput.mFirstName = null;
                userInput.mLastName = null;
                userInput.mCardFirstSix = strA15;
                userInput.mDobYear = null;
                userInput.mDobMonth = null;
                userInput.mDobDay = null;
                userInput.mSsnLastFour = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                break;
            case 1:
                if (itemId != R.id._name_removed__res_0x7f0b0067) {
                    return false;
                }
                LSl lSl = (LSl) this.A00;
                Fragment fragment = lSl.mParentFragment;
                String strA0p3 = AbstractC22356AkH.A0p(lSl.A00);
                C24750yX.A0G(strA0p3, 0);
                String strA152 = AbstractC44812L6r.A15(strA0p3, "[^\\d+]");
                Preconditions.checkNotNull(fragment);
                lt3 = (LT3) fragment;
                strA0p = null;
                userInput = new UserInput();
                userInput.mFirstName = null;
                userInput.mLastName = null;
                userInput.mCardFirstSix = null;
                userInput.mDobYear = null;
                userInput.mDobMonth = null;
                userInput.mDobDay = null;
                userInput.mSsnLastFour = strA152;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                break;
            case 2:
                if (itemId != R.id._name_removed__res_0x7f0b0067) {
                    return false;
                }
                LSx lSx = (LSx) this.A00;
                if (lSx.A05) {
                    Fragment fragment2 = lSx.mParentFragment;
                    String strA0p4 = AbstractC22356AkH.A0p(lSx.A03);
                    String strA0p5 = AbstractC22356AkH.A0p(lSx.A04);
                    String strValueOf = String.valueOf(lSx.A00.getYear());
                    String strValueOf2 = String.valueOf(lSx.A00.getMonth() + 1);
                    String strValueOf3 = String.valueOf(lSx.A00.getDayOfMonth());
                    UserInput userInput2 = new UserInput();
                    userInput2.mFirstName = strA0p4;
                    userInput2.mLastName = strA0p5;
                    userInput2.mCardFirstSix = null;
                    userInput2.mDobYear = strValueOf;
                    userInput2.mDobMonth = strValueOf2;
                    userInput2.mDobDay = strValueOf3;
                    userInput2.mSsnLastFour = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Preconditions.checkNotNull(fragment2);
                    ((LT3) fragment2).A1X(userInput2, null);
                    LSx.A01(lSx);
                    return true;
                }
                Bundle bundle = lSx.mArguments;
                Preconditions.checkNotNull(bundle);
                ScreenData screenData = (ScreenData) bundle.get("screen_data");
                lSx.A02.A00.setText(2132031842);
                lSx.A02.A01.setText(2132031841);
                if (screenData != null) {
                    datePicker = lSx.A00;
                    i = screenData.mDobYear;
                    i2 = screenData.mDobMonth - 1;
                    i3 = screenData.mDobDay;
                    nc0 = new C48847Nbz(lSx);
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(1, -18);
                    datePicker = lSx.A00;
                    i = calendar.get(1);
                    i2 = calendar.get(2);
                    i3 = calendar.get(5);
                    nc0 = new Nc0(lSx);
                }
                datePicker.init(i, i2, i3, nc0);
                lSx.A01.setVisibility(8);
                lSx.A00.setVisibility(0);
                lSx.A05 = true;
                return true;
            default:
                if (itemId != R.id._name_removed__res_0x7f0b0067) {
                    return false;
                }
                LSr lSr = (LSr) this.A00;
                lt3 = (LT3) lSr.mParentFragment;
                strA0p = AbstractC22356AkH.A0p(lSr.A05.A02);
                userInput = null;
                break;
        }
        lt3.A1X(userInput, strA0p);
        return true;
    }
}
