package p000X;

import android.content.Context;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;

/* renamed from: X.Ey1, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32041Ey1 extends AbstractC63432tz {
    public static final MigColorScheme A03 = LightColorScheme.A00();

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAF A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C32041Ey1() {
        super("M4OmnipickerSearchEditText");
        this.A01 = A03;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C34952Gi5();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        ((C34952Gi5) AbstractC63432tz.A0C(c41681s6)).A00 = new C34472Ga0(this.A00, 4);
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((C34952Gi5) interfaceC44101Kr7).A00 = ((C34952Gi5) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32100Eyy();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C32100Eyy c32100Eyy = (C32100Eyy) AbstractC165617oR.A0K(c41681s6);
        TextView textView = (TextView) obj;
        String str = this.A02;
        MigColorScheme migColorScheme = this.A01;
        TextWatcher textWatcher = ((C34952Gi5) AbstractC63432tz.A0C(c41681s6)).A00;
        InputMethodManager inputMethodManager = c32100Eyy.A01;
        View.OnFocusChangeListener onFocusChangeListener = c32100Eyy.A00;
        boolean z = c32100Eyy.A03;
        boolean z2 = c32100Eyy.A02;
        C24750yX.A0G(textView, 1);
        AbstractC22363AkO.A0u(3, migColorScheme, textWatcher, inputMethodManager, onFocusChangeListener);
        ECF.A1L(textView, migColorScheme);
        AbstractC22355AkG.A16(textView, migColorScheme);
        textView.setHintTextColor(migColorScheme.B5o());
        textView.setTextSize(1, 16.0f);
        textView.setHint(2132029776);
        textView.setSingleLine();
        textView.setImeOptions(33554438);
        textView.addTextChangedListener(textWatcher);
        textView.setOnEditorActionListener(new C42276K1h(inputMethodManager, textView, 0));
        if (!z2 && str != null && str.length() != 0) {
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, true);
            }
            textView.setTextKeepState(str);
            textView.requestFocus();
        }
        if (!z) {
            textView.requestFocus();
            textView.post(new RunnableC36039HCh(textView, inputMethodManager));
            if (c41681s6.A02 != null) {
                c41681s6.A0R(new C52122Sr(AbstractC93744aC.A1a(true), Process.WAIT_RESULT_STOPPED));
            }
        }
        textView.setOnFocusChangeListener(onFocusChangeListener);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        TextView textView = (TextView) obj;
        TextWatcher textWatcher = ((C34952Gi5) AbstractC63432tz.A0C(c41681s6)).A00;
        C18P.A1I(textView, textWatcher);
        textView.removeTextChangedListener(textWatcher);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C32100Eyy c32100Eyy = (C32100Eyy) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        InputMethodManager inputMethodManager = (InputMethodManager) AbstractC22356AkH.A0m(c41681s6, 131209);
        c32100Eyy.A00 = new HV2(inputMethodManager, 2);
        c32100Eyy.A03 = false;
        c32100Eyy.A01 = inputMethodManager;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C32041Ey1 c32041Ey1 = (C32041Ey1) c1gb;
                MigColorScheme migColorScheme = this.A01;
                MigColorScheme migColorScheme2 = c32041Ey1.A01;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                String str = this.A02;
                String str2 = c32041Ey1.A02;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                EAF eaf = this.A00;
                EAF eaf2 = c32041Ey1.A00;
                if (eaf != null) {
                    if (!eaf.equals(eaf2)) {
                        return false;
                    }
                } else if (eaf2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new EditText(context);
    }
}
