package p000X;

import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingSelectorView;
import com.facebook.zero.common.ZeroUrlRewriteRule;
import com.google.common.collect.ImmutableList;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

/* renamed from: X.Nap, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48777Nap implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f2821$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C48777Nap(int i, Object obj, Object obj2, Object obj3) {
        this.f2821$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0128, code lost:
    
        if (r9 == 7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012e, code lost:
    
        if (r9 == 5) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0130, code lost:
    
        r0 = r8.codePointAt(2);
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterTextChanged(Editable editable) throws ParseException {
        int length;
        TextView textView;
        ImmutableList immutableList;
        ZeroUrlRewriteRule zeroUrlRewriteRule;
        switch (this.f2821$t) {
            case 0:
                LMD lmd = (LMD) this.A00;
                List list = C44C.A0J;
                String strA0p = AbstractC22356AkH.A0p(lmd.A0D);
                if (strA0p != null && (length = strA0p.length()) != 0) {
                    lmd.A0H = false;
                    String strReplace = strA0p.replace("/", "");
                    if (strReplace.matches("[0-9]+")) {
                        int length2 = strReplace.length();
                        if (length2 == 3 && length == 3) {
                            editable.insert(2, "/");
                        }
                        int iA01 = AnonymousClass001.A01(this.A02);
                        switch (iA01) {
                            case 0:
                            case 1:
                            case 5:
                                if (length2 == 4) {
                                }
                                break;
                            case 2:
                            case 4:
                                if (length2 != 5) {
                                    if (length2 == 8 && length == 10 && strA0p.codePointAt(2) == 47) {
                                        int iCodePointAt = strA0p.codePointAt(5);
                                        if (iCodePointAt == 47) {
                                            String str = iA01 != 0 ? iA01 != 1 ? iA01 != 5 ? iA01 != 3 ? iA01 != 4 ? "ddMMyyyy" : "MMddyyyy" : "MMyyyy" : "MMyy" : "MMdd" : "ddMM";
                                            try {
                                                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, AbstractC165617oR.A0A(lmd.A01).locale);
                                                simpleDateFormat.setLenient(false);
                                                simpleDateFormat.parse(strReplace);
                                                lmd.A0H = true;
                                                break;
                                            } catch (NumberFormatException | ParseException e) {
                                                AbstractC19000nL.A04("PIIGenericTextViewHolder", AbstractC10760Rg.A0x("Failed to parse date format: ", str, " with input: ", strReplace), e);
                                                lmd.A0H = false;
                                                break;
                                            }
                                        }
                                    }
                                } else if (length == 6) {
                                    editable.insert(5, "/");
                                    break;
                                }
                                break;
                            case 3:
                                if (length2 == 6) {
                                    break;
                                }
                                break;
                        }
                        if (lmd.A0H) {
                            lmd.A0A(true, null);
                        }
                    } else {
                        LMD.A00(lmd);
                    }
                }
                C48342Mzd c48342Mzd = lmd.A09;
                if (c48342Mzd != null) {
                    c48342Mzd.A00();
                    return;
                }
                return;
            case 1:
                return;
            case 2:
                C667230a c667230a = (C667230a) this.A00;
                if (c667230a.A01 == null) {
                    return;
                }
                String string = editable.toString();
                C4GG it = c667230a.A01.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        TextView textView2 = (TextView) this.A02;
                        AnonymousClass066.A00(textView2);
                        textView2.setTextColor(-16776961);
                        textView2.setText(string);
                        textView = (TextView) this.A01;
                        immutableList = c667230a.A01;
                        zeroUrlRewriteRule = null;
                        break;
                    } else {
                        zeroUrlRewriteRule = (ZeroUrlRewriteRule) it.next();
                        if (C18O.A1V(string, zeroUrlRewriteRule.A01)) {
                            TextView textView3 = (TextView) this.A02;
                            AnonymousClass066.A00(textView3);
                            textView3.setTextColor(-65536);
                            textView3.setText(zeroUrlRewriteRule.A00(string));
                            textView = (TextView) this.A01;
                            immutableList = c667230a.A01;
                            break;
                        }
                    }
                }
            default:
                C667230a c667230a2 = (C667230a) this.A00;
                if (c667230a2.A00 == null) {
                    return;
                }
                String string2 = editable.toString();
                C4GG it2 = c667230a2.A00.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        TextView textView4 = (TextView) this.A02;
                        AnonymousClass066.A00(textView4);
                        textView4.setTextColor(-16776961);
                        textView4.setText(string2);
                        textView = (TextView) this.A01;
                        immutableList = c667230a2.A00;
                        zeroUrlRewriteRule = null;
                        break;
                    } else {
                        zeroUrlRewriteRule = (ZeroUrlRewriteRule) it2.next();
                        if (C18O.A1V(string2, zeroUrlRewriteRule.A01)) {
                            TextView textView5 = (TextView) this.A02;
                            AnonymousClass066.A00(textView5);
                            textView5.setTextColor(-65536);
                            textView5.setText(zeroUrlRewriteRule.A00(string2));
                            textView = (TextView) this.A01;
                            immutableList = c667230a2.A00;
                            break;
                        }
                    }
                }
        }
        C667230a.A03(textView, zeroUrlRewriteRule, immutableList);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (1 - this.f2821$t == 0) {
            AbstractC93754aD.A17((View) this.A01);
            BuyerShippingSelectorView buyerShippingSelectorView = (BuyerShippingSelectorView) this.A00;
            C24750yX.A0G(((FbFragmentActivity) this.A02).A2g(), 0);
            BuyerShippingSelectorView.A04(buyerShippingSelectorView);
            buyerShippingSelectorView.A0o();
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
