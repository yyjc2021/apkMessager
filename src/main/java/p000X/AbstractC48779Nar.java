package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.facebook.orca.R;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.form.model.AmountFormData;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.model.FormFieldProperty;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.google.common.base.Preconditions;

/* renamed from: X.Nar, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48779Nar implements TextWatcher {
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) throws Resources.NotFoundException {
        String string;
        C47802MoV c47802MoV;
        N1X n1x;
        boolean z;
        View view;
        boolean zBVA;
        Resources resources;
        int i;
        Object[] objArr;
        if (this instanceof C46460M2s) {
            C46460M2s c46460M2s = (C46460M2s) this;
            switch (c46460M2s.f2788$t) {
                case 0:
                    NvQ nvQ = (NvQ) c46460M2s.A00;
                    boolean zBVA2 = nvQ.BVA();
                    LTA.A01(nvQ.A02.A00, zBVA2);
                    nvQ.A04.A0e(zBVA2);
                    PaymentFormEditTextView paymentFormEditTextView = nvQ.A04;
                    Context context = nvQ.A00;
                    String strA0p = AbstractC22356AkH.A0p(paymentFormEditTextView.A02);
                    AmountFormData amountFormData = nvQ.A03;
                    C183928l4 c183928l4 = nvQ.A01;
                    String string2 = null;
                    if (!zBVA2) {
                        String str = amountFormData.A06;
                        if (str == null || AbstractC29281Ij.A09(strA0p) || strA0p.matches(str)) {
                            CurrencyAmount currencyAmount = amountFormData.A00;
                            if (currencyAmount != null || amountFormData.A01 != null) {
                                FormFieldAttributes formFieldAttributes = amountFormData.A02;
                                Preconditions.checkNotNull(formFieldAttributes);
                                Integer num = formFieldAttributes.A02.inputType == ML7.PRICE.inputType ? C0RG.A00 : C0RG.A0C;
                                CurrencyAmount currencyAmount2 = amountFormData.A01;
                                if (currencyAmount2 != null) {
                                    resources = context.getResources();
                                    if (currencyAmount != null) {
                                        i = 2132018579;
                                        objArr = new Object[]{c183928l4.A01(currencyAmount2, num), c183928l4.A01(currencyAmount, num)};
                                        string2 = resources.getString(i, objArr);
                                    } else {
                                        i = 2132018582;
                                        objArr = new Object[1];
                                        currencyAmount = currencyAmount2;
                                    }
                                } else {
                                    Preconditions.checkNotNull(currencyAmount);
                                    resources = context.getResources();
                                    i = 2132018581;
                                    objArr = new Object[1];
                                }
                                objArr[0] = c183928l4.A01(currencyAmount, num);
                                string2 = resources.getString(i, objArr);
                            }
                        } else {
                            string2 = amountFormData.A04;
                            if (string2 == null) {
                                string2 = context.getResources().getString(2132018580);
                            }
                        }
                    }
                    paymentFormEditTextView.A0Y(string2);
                    return;
                case 1:
                    NvS nvS = (NvS) c46460M2s.A00;
                    nvS.A03.A00(((FormFieldAttributes) c46460M2s.A01).A03, editable.toString(), R.id._name_removed__res_0x7f0b08eb);
                    c47802MoV = nvS.A01;
                    Preconditions.checkNotNull(c47802MoV);
                    zBVA = nvS.BVA();
                    break;
                default:
                    NvP nvP = (NvP) c46460M2s.A00;
                    nvP.A02.A00(((FormFieldAttributes) c46460M2s.A01).A03, editable.toString(), R.id._name_removed__res_0x7f0b08f0);
                    c47802MoV = nvP.A03;
                    Preconditions.checkNotNull(c47802MoV);
                    n1x = nvP.A02;
                    break;
            }
            zBVA = n1x.A01();
        } else {
            if (this instanceof M2q) {
                M2q m2q = (M2q) this;
                switch (m2q.f2787$t) {
                    case 0:
                        LT6 lt6 = (LT6) m2q.A00;
                        lt6.A01.setEnabled(C18O.A1T(AbstractC36437HSs.A0J(lt6.A02)));
                        return;
                    case 1:
                        LTR ltr = (LTR) m2q.A00;
                        boolean zA09 = AbstractC29281Ij.A09(ltr.A07.getText());
                        z = false;
                        View view2 = ltr.A00;
                        if (!zA09) {
                            view2.setVisibility(0);
                            view = ltr.A02;
                            z = true;
                            break;
                        } else {
                            view2.setVisibility(8);
                            view = ltr.A02;
                            break;
                        }
                    case 2:
                        LTP ltp = (LTP) m2q.A00;
                        z = !AbstractC29281Ij.A09(ltp.A02.getText());
                        view = ltp.A00;
                        break;
                    case 3:
                        C40911JXo c40911JXo = ((C42348K4b) m2q.A00).A0Q;
                        if (c40911JXo != null) {
                            c40911JXo.A00(editable.toString());
                            return;
                        }
                        return;
                    default:
                        NvR nvR = (NvR) m2q.A00;
                        c47802MoV = nvR.A03;
                        zBVA = nvR.BVA();
                        break;
                }
                view.setEnabled(z);
                return;
            }
            if (this instanceof C46459M2r) {
                C46459M2r c46459M2r = (C46459M2r) this;
                c46459M2r.A01.A01.A00(c46459M2r.A02.A00.A03, editable.toString(), c46459M2r.A00);
                return;
            }
            if (this instanceof C46458M2p) {
                C46458M2p c46458M2p = (C46458M2p) this;
                if (c46458M2p.A00) {
                    return;
                }
                c46458M2p.A00 = true;
                editable.replace(0, editable.length(), editable.toString().toUpperCase());
                c46458M2p.A00 = false;
                return;
            }
            C46461M2t c46461M2t = (C46461M2t) this;
            NvT nvT = c46461M2t.A01;
            N1X n1x2 = nvT.A02;
            int i2 = c46461M2t.A00;
            FormFieldAttributes formFieldAttributes2 = c46461M2t.A02;
            FormFieldProperty formFieldProperty = formFieldAttributes2.A03;
            n1x2.A00(formFieldProperty, editable.toString(), i2);
            if (AbstractC29281Ij.A0A(editable.toString()) || (formFieldAttributes2.A02 == ML7.PRICE && !editable.toString().matches("-?\\d+(.\\d+)?"))) {
                nvT.A01.removeExtra(c46461M2t.A03);
                string = null;
            } else {
                nvT.A01.putExtra(c46461M2t.A03, editable.toString());
                string = editable.toString();
            }
            n1x2.A00(formFieldProperty, string, i2);
            c47802MoV = nvT.A03;
            Preconditions.checkNotNull(c47802MoV);
            n1x = nvT.A02;
            zBVA = n1x.A01();
        }
        LTA.A01(c47802MoV.A00, zBVA);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
