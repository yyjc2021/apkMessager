package p000X;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.DateUtils;
import android.view.View;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.resources.p103ui.FbAutoCompleteTextView;
import java.text.ParseException;
import java.util.Calendar;
import java.util.List;

/* renamed from: X.IdE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractViewOnFocusChangeListenerC38968IdE extends PaymentFormEditTextView implements TextWatcher, InterfaceC44528KyA, View.OnFocusChangeListener, InterfaceC44321Kug {
    public C58462jc A00;
    public final List A01;

    public AbstractViewOnFocusChangeListenerC38968IdE(Context context) {
        super(context, null);
        this.A01 = C18N.A11();
        AbstractC165617oR.A11(this, -1);
        FbAutoCompleteTextView fbAutoCompleteTextView = ((PaymentFormEditTextView) this).A02;
        fbAutoCompleteTextView.setTextSize(C0CS.A06(getResources(), C01882._name_removed__res_0x7f1900c6));
        fbAutoCompleteTextView.setSingleLine();
        fbAutoCompleteTextView.setImeOptions(134217728);
        Context context2 = getContext();
        setPadding(AbstractC36437HSs.A09(context2, C01882._name_removed__res_0x7f19001b), AbstractC36437HSs.A09(context2, C01882._name_removed__res_0x7f19001f), AbstractC36437HSs.A09(context2, C01882._name_removed__res_0x7f19001b), AbstractC36437HSs.A09(context2, C01882._name_removed__res_0x7f19001f));
    }

    private String A00() {
        C58462jc c58462jc = this.A00;
        if (c58462jc == null || c58462jc.A1K(2117924273, 1366449572).isEmpty()) {
            return null;
        }
        String str = (String) getValue();
        C4GG it = this.A00.A1K(2117924273, 1366449572).iterator();
        while (it.hasNext()) {
            C58462jc c58462jcA0S = ECF.A0S(it);
            if (!AbstractC47320Mg8.A00(c58462jcA0S, str)) {
                return c58462jcA0S.A0t(-1938755376);
            }
        }
        return null;
    }

    @Override // p000X.InterfaceC44528KyA
    public void A68(C40774JRt c40774JRt) {
        this.A01.add(c40774JRt);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    @Override // p000X.InterfaceC44321Kug
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cy8(C58462jc c58462jc) {
        int i;
        boolean z = this instanceof C38965Id9;
        AnonymousClass066.A04((z ? "TEXT_FIELD" : "DATE").equals(c58462jc.A1L()));
        this.A00 = c58462jc;
        setOnFocusChangeListener(this);
        FbAutoCompleteTextView fbAutoCompleteTextView = ((PaymentFormEditTextView) this).A02;
        fbAutoCompleteTextView.addTextChangedListener(this);
        C4GG it = this.A00.A1K(2117924273, 1366449572).iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0u = ht4A0V.A0u(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(115));
            if ("MAX_LENGTH".equals(strA0u) || AbstractC44809L6o.A00(223).equals(strA0u)) {
                String strA0r = ht4A0V.A0r();
                AnonymousClass066.A00(strA0r);
                A0k(Integer.parseInt(strA0r));
            }
        }
        String strA0v = this.A00.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(255), 2043344200);
        if (strA0v != null) {
            int i2 = 2;
            switch (strA0v.hashCode()) {
                case -118820860:
                    i = 267;
                    i2 = 4097;
                    if (!strA0v.equals(AbstractC44809L6o.A00(i))) {
                        i2 = 1;
                        break;
                    }
                    break;
                case 239183832:
                    if (!strA0v.equals("NUMERICAL")) {
                    }
                    break;
                case 1361014559:
                    i = 184;
                    i2 = 4097;
                    if (!strA0v.equals(AbstractC44809L6o.A00(i))) {
                    }
                    break;
            }
            fbAutoCompleteTextView.setInputType(i2);
        }
        String strA0s = this.A00.A0s();
        if (strA0s != null) {
            A0Z(strA0s);
        }
        if (this.A00.getBooleanValue(-1113584459)) {
            fbAutoCompleteTextView.setEnabled(false);
        }
        if (z) {
            HT4 ht4A0J = C18N.A0J(this.A00, C58462jc.class, 1318671859, -1373545378);
            if (ht4A0J != null) {
                A0l(ht4A0J.A0r());
                return;
            }
            return;
        }
        ViewOnClickListenerC38966IdA viewOnClickListenerC38966IdA = (ViewOnClickListenerC38966IdA) this;
        if (((AbstractViewOnFocusChangeListenerC38968IdE) viewOnClickListenerC38966IdA).A00.A0L(1318671859, C58462jc.class, -1373545378) != null) {
            try {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(viewOnClickListenerC38966IdA.A01.parse(C18N.A0J(((AbstractViewOnFocusChangeListenerC38968IdE) viewOnClickListenerC38966IdA).A00, C58462jc.class, 1318671859, -1373545378).A0t(1346899394)));
                Context context = viewOnClickListenerC38966IdA.getContext();
                AbstractC93744aC.A17(context);
                viewOnClickListenerC38966IdA.A02 = calendar;
                viewOnClickListenerC38966IdA.A0l(DateUtils.formatDateTime(context, calendar.getTimeInMillis(), 20));
            } catch (ParseException unused) {
                C18N.A0I(viewOnClickListenerC38966IdA.A00).DBI("PaymentsSectionDatePickerView", "Error parsing default form date field value");
            }
        }
    }

    @Override // p000X.InterfaceC44528KyA
    public boolean DKE() {
        String strA00 = A00();
        if (strA00 != null) {
            A0m(strA00);
            return false;
        }
        A0Y(null);
        A0e(false);
        return true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (A00() == null) {
            A0Y(null);
            A0e(false);
            C58462jc c58462jc = this.A00;
            if (c58462jc == null || c58462jc.A0t(-929008000) == null) {
                return;
            }
            for (C40774JRt c40774JRt : this.A01) {
                c40774JRt.A02.put(this.A00.A0t(-929008000), getValue());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (z) {
            return;
        }
        DKE();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
