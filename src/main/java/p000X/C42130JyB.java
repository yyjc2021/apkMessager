package p000X;

import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2m.buyershipping.AddShippingAddressActivity;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingSelectorView;
import com.facebook.resources.p103ui.FbTextView;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Set;
import java.util.TreeMap;

/* renamed from: X.JyB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42130JyB implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f2303$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C42130JyB(AddShippingAddressActivity addShippingAddressActivity, BuyerShippingSelectorView buyerShippingSelectorView, BuyerShippingSelectorView buyerShippingSelectorView2, BuyerShippingSelectorView buyerShippingSelectorView3, FbTextView fbTextView, int i) {
        this.f2303$t = i;
        if (i != 0) {
            this.A01 = fbTextView;
            this.A00 = buyerShippingSelectorView;
            this.A04 = addShippingAddressActivity;
            this.A03 = buyerShippingSelectorView2;
            this.A02 = buyerShippingSelectorView3;
        } else {
            this.A02 = fbTextView;
            this.A01 = buyerShippingSelectorView;
            this.A04 = addShippingAddressActivity;
            this.A00 = buyerShippingSelectorView2;
            this.A03 = buyerShippingSelectorView3;
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        BuyerShippingSelectorView buyerShippingSelectorView;
        AddShippingAddressActivity addShippingAddressActivity;
        TreeMap treeMap;
        AbstractMap abstractMap;
        int i;
        Object[] array;
        TreeMap treeMap2;
        AbstractMap abstractMap2;
        AbstractCollection abstractCollection;
        if (this.f2303$t != 0) {
            buyerShippingSelectorView = (BuyerShippingSelectorView) this.A03;
            buyerShippingSelectorView.A0n();
            String strA0p = AbstractC22356AkH.A0p(((PaymentFormEditTextView) this.A02).A02);
            C24750yX.A0C(strA0p);
            String strA0p2 = AbstractC22356AkH.A0p(((PaymentFormEditTextView) this.A00).A02);
            C24750yX.A0C(strA0p2);
            if (strA0p.length() == 0 || strA0p2.length() == 0 || (treeMap2 = (addShippingAddressActivity = (AddShippingAddressActivity) this.A04).A02) == null || (abstractMap2 = (AbstractMap) treeMap2.get(strA0p)) == null || (abstractCollection = (AbstractCollection) abstractMap2.get(strA0p2)) == null) {
                return;
            }
            i = 0;
            array = abstractCollection.toArray(new String[0]);
        } else {
            buyerShippingSelectorView = (BuyerShippingSelectorView) this.A00;
            buyerShippingSelectorView.A0n();
            ((BuyerShippingSelectorView) this.A03).A0n();
            String strA0p3 = AbstractC22356AkH.A0p(((PaymentFormEditTextView) this.A01).A02);
            C24750yX.A0C(strA0p3);
            if (strA0p3.length() == 0 || (treeMap = (addShippingAddressActivity = (AddShippingAddressActivity) this.A04).A02) == null || (abstractMap = (AbstractMap) treeMap.get(strA0p3)) == null) {
                return;
            }
            Set setKeySet = abstractMap.keySet();
            C24750yX.A0C(setKeySet);
            i = 0;
            array = setKeySet.toArray(new String[0]);
        }
        buyerShippingSelectorView.A0p(addShippingAddressActivity.A2g(), (String[]) array);
        FbUserSession fbUserSessionA2g = addShippingAddressActivity.A2g();
        C24750yX.A0G(fbUserSessionA2g, i);
        buyerShippingSelectorView.A01 = true;
        buyerShippingSelectorView.setEnabled(true);
        buyerShippingSelectorView.A0o();
        BuyerShippingSelectorView.A04(buyerShippingSelectorView);
        BuyerShippingSelectorView.A03(fbUserSessionA2g, buyerShippingSelectorView);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Object obj;
        if (this.f2303$t != 0) {
            AbstractC93754aD.A17((View) this.A01);
            obj = this.A00;
        } else {
            AbstractC93754aD.A17((View) this.A02);
            obj = this.A01;
        }
        BuyerShippingSelectorView buyerShippingSelectorView = (BuyerShippingSelectorView) obj;
        C24750yX.A0G(((FbFragmentActivity) this.A04).A2g(), 0);
        BuyerShippingSelectorView.A04(buyerShippingSelectorView);
        buyerShippingSelectorView.A0o();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
