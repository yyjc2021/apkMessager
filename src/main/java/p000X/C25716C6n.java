package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.users.username.EditUsernameEditText;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.C6n */
/* loaded from: classes6.dex */
public final class C25716C6n extends AbstractC25831CFz implements CallerContextable {
    public static final String __redex_internal_original_name = "M4EditUsernameFragment";
    public int A00;
    public FrameLayout A01;
    public TextView A02;
    public TextView A03;
    public TextView A04;
    public FbUserSession A05;
    public C41681s6 A06;
    public LithoView A07;
    public C27020CnW A08;
    public C26159CUp A09;
    public EditUsernameEditText A0A;
    public C57202Sik A0B;
    public C27825D8f A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public D4J A0L;
    public GPe A0M;
    public final Observer A0N;
    public final HandlerC23024Avd A0O;
    public final C27466Cva A0P;

    public C25716C6n(int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A01(C25716C6n c25716C6n) {
        boolean z;
        String str;
        if (!c25716C6n.A0G || c25716C6n.A0K || c25716C6n.A0I) {
            z = false;
        } else {
            z = true;
            if (c25716C6n.A0J) {
            }
        }
        if (c25716C6n.A05 == null) {
            str = "fbUserSession";
        } else {
            int i = C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151373025L) ? 2132027462 : 2132029703;
            DSI dsiA01 = DSI.A01(c25716C6n, 99);
            C28260DSg c28260DSgA00 = C28260DSg.A00(c25716C6n, 57);
            D4J d4j = c25716C6n.A0L;
            if (d4j == null) {
                str = "settingTitleBarFactory";
            } else {
                C41681s6 c41681s6 = c25716C6n.A06;
                if (c41681s6 != null) {
                    return d4j.A01(c41681s6, new C27357CtL(null, dsiA01, c28260DSgA00, null, i, 2132032569, false, z, false), AbstractC22354AkF.A0k(c25716C6n));
                }
                str = "componentContext";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A02() {
        if (getContext() != null) {
            if (this.A05 != null) {
                if (!AbstractC22998Av9.A00()) {
                    return;
                }
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession != null) {
                    ((C26193CXv) C1C7.A05(fbUserSession, 81972)).A00();
                    return;
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    private final void A03(TextView textView, CharSequence charSequence, boolean z) {
        C29T c29t = C29T.A04;
        float fA03 = AbstractC165607oQ.A03(c29t);
        Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(requireContext());
        textView.setVisibility(0);
        textView.setText(charSequence);
        textView.setTextSize(fA03);
        textView.setTypeface(typefaceA00);
        if (z) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static final void A04(C25716C6n c25716C6n) {
        C26159CUp c26159CUp = c25716C6n.A09;
        if (c26159CUp != null) {
            AbstractC22356AkH.A1W(c26159CUp.A04);
        }
        c25716C6n.A0O.removeMessages(100);
        c25716C6n.A0I = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0082 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A05(C25716C6n c25716C6n) throws Resources.NotFoundException {
        EditUsernameEditText editUsernameEditText;
        String str;
        String str2;
        EditUsernameEditText editUsernameEditText2;
        Resources resources;
        int i;
        Context context = c25716C6n.getContext();
        if (context == null) {
            if (!c25716C6n.A0K || c25716C6n.A0J) {
                editUsernameEditText = c25716C6n.A0A;
                if (editUsernameEditText == null) {
                    View view = c25716C6n.mView;
                    EditText editText = editUsernameEditText.A02;
                    str = "editText";
                    if (editText != null) {
                        editText.setEnabled(false);
                        EditText editText2 = editUsernameEditText.A02;
                        if (editText2 != null) {
                            editText2.clearFocus();
                            if (view != null) {
                                AbstractC1072652a.A01(view);
                            }
                        }
                    }
                }
            } else {
                EditUsernameEditText editUsernameEditText3 = c25716C6n.A0A;
                if (editUsernameEditText3 != null) {
                    EditText editText3 = editUsernameEditText3.A02;
                    if (editText3 != null) {
                        editText3.setEnabled(true);
                    }
                    str = "editText";
                }
            }
            str2 = c25716C6n.A0E;
            if (str2 == null) {
                EditUsernameEditText editUsernameEditText4 = c25716C6n.A0A;
                if (editUsernameEditText4 == null) {
                    editUsernameEditText2 = c25716C6n.A0A;
                    if (editUsernameEditText2 == null) {
                        return;
                    }
                    MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c25716C6n);
                    MigColorScheme migColorScheme = editUsernameEditText2.A07;
                    if (migColorScheme != null && migColorScheme.equals(migColorSchemeA0k)) {
                        return;
                    }
                    editUsernameEditText2.A07 = migColorSchemeA0k;
                    EditText editText4 = editUsernameEditText2.A02;
                    str = "editText";
                    if (editText4 != null) {
                        AbstractC22355AkG.A16(editText4, migColorSchemeA0k);
                        EditText editText5 = editUsernameEditText2.A02;
                        if (editText5 != null) {
                            editText5.setHintTextColor(migColorSchemeA0k.B5o());
                            if (editUsernameEditText2.A0B) {
                                EditUsernameEditText.A03(editUsernameEditText2);
                            } else {
                                EditUsernameEditText.A02(editUsernameEditText2);
                            }
                            TextView textView = editUsernameEditText2.A04;
                            if (textView != null) {
                                textView.setTextColor(migColorSchemeA0k.B98());
                                TextView textView2 = editUsernameEditText2.A05;
                                if (textView2 != null) {
                                    textView2.setTextColor(migColorSchemeA0k.BCT());
                                    return;
                                }
                                str = "numCharactersTextView";
                            } else {
                                str = "errorStatusTextView";
                            }
                        }
                    }
                } else {
                    TextView textView3 = editUsernameEditText4.A04;
                    if (textView3 != null) {
                        textView3.setText(str2);
                        editUsernameEditText4.A0B = true;
                        EditUsernameEditText.A03(editUsernameEditText4);
                        editUsernameEditText2 = c25716C6n.A0A;
                        if (editUsernameEditText2 == null) {
                        }
                    }
                    str = "errorStatusTextView";
                }
            } else {
                EditUsernameEditText editUsernameEditText5 = c25716C6n.A0A;
                if (editUsernameEditText5 != null) {
                    TextView textView4 = editUsernameEditText5.A04;
                    if (textView4 != null) {
                        textView4.setText("");
                        editUsernameEditText5.A0B = false;
                        EditUsernameEditText.A02(editUsernameEditText5);
                        editUsernameEditText2 = c25716C6n.A0A;
                        if (editUsernameEditText2 == null) {
                        }
                    }
                    str = "errorStatusTextView";
                }
            }
        } else {
            if (!C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151635171L) || c25716C6n.A0H) {
                resources = context.getResources();
                i = R.integer._name_removed__res_0x7f0c0036;
            } else {
                resources = context.getResources();
                i = R.integer._name_removed__res_0x7f0c0037;
            }
            int integer = resources.getInteger(i);
            EditUsernameEditText editUsernameEditText6 = c25716C6n.A0A;
            if (editUsernameEditText6 != null) {
                Integer numValueOf = Integer.valueOf(integer);
                editUsernameEditText6.A08 = numValueOf;
                EditText editText6 = editUsernameEditText6.A02;
                if (editText6 != null) {
                    if (numValueOf == null) {
                        integer = editUsernameEditText6.A00;
                    }
                    editText6.setFilters(new InputFilter[]{new InputFilter.LengthFilter(integer)});
                    EditUsernameEditText.A01(context, editUsernameEditText6);
                    if (c25716C6n.A0K) {
                        editUsernameEditText = c25716C6n.A0A;
                        if (editUsernameEditText == null) {
                            str2 = c25716C6n.A0E;
                            if (str2 == null) {
                            }
                        }
                    }
                }
                str = "editText";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A06(C25716C6n c25716C6n) throws Resources.NotFoundException {
        GPe gPe;
        Resources resources;
        int i;
        CharSequence string;
        CharSequence charSequenceA0k;
        TextView textView = c25716C6n.A04;
        if (textView == null || (gPe = c25716C6n.A0M) == null) {
            return;
        }
        FbUserSession fbUserSession = c25716C6n.A05;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        boolean z = c25716C6n.A0H;
        if (C18P.A0Y().A2E) {
            resources = gPe.A00.getResources();
            i = 2132021944;
        } else {
            C273418w c273418w = AbstractC22998Av9.A00;
            if (C18N.A1X(AbstractC93744aC.A0L(c273418w), 36324136151373025L)) {
                if (z && C18N.A1X(AbstractC93744aC.A0L(c273418w), 36324136151504098L)) {
                    Context context = gPe.A00;
                    string = GPe.A00(GPe.A03, fbUserSession, gPe, AbstractC93744aC.A0k(context.getResources(), 2132027463), AbstractC93744aC.A0k(context.getResources(), 2132027461));
                } else {
                    string = gPe.A00.getResources().getString(2132027460);
                    C24750yX.A0F(string);
                }
                charSequenceA0k = string;
                c25716C6n.A03(textView, charSequenceA0k, c25716C6n.A0H);
            }
            resources = gPe.A00.getResources();
            i = 2132021943;
        }
        charSequenceA0k = AbstractC93744aC.A0k(resources, i);
        c25716C6n.A03(textView, charSequenceA0k, c25716C6n.A0H);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A05 = C18P.A0L(this);
        this.A0C = (C27825D8f) AbstractC272018e.A05(163910);
        this.A09 = (C26159CUp) AbstractC165617oR.A0l(this, 163911);
        this.A0B = (C57202Sik) AbstractC165617oR.A0l(this, 163913);
        this.A0L = (D4J) AbstractC272018e.A05(82277);
        this.A0M = (GPe) AbstractC272018e.A05(163912);
        if (getContext() != null) {
            if (this.A05 != null) {
                if (!AbstractC22998Av9.A00()) {
                    return;
                }
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession != null) {
                    C26193CXv c26193CXv = (C26193CXv) C1C7.A05(fbUserSession, 81972);
                    FbUserSession fbUserSession2 = this.A05;
                    if (fbUserSession2 != null) {
                        Long lA0g = AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession2).A00);
                        if (lA0g != null) {
                            C5Rs.A00(new C29105DnE(new CAi((C4GJ) AbstractC29061Hl.A06(c26193CXv.A00, 16585)), lA0g.longValue(), 10), C22690Apq.A01(c26193CXv, 2)).observe(this, this.A0N);
                            A02();
                            return;
                        }
                        return;
                    }
                }
            }
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-233966552);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e058d, viewGroup, false);
        C0DX.A08(-554149228, iA02);
        return viewInflate;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-813125356);
        A04(this);
        super.onDestroy();
        C0DX.A08(732393404, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(768929503);
        super.onDestroyView();
        this.A02 = null;
        this.A04 = null;
        this.A03 = null;
        C0DX.A08(-1916815184, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-142829145);
        super.onPause();
        View view = this.mView;
        if (view != null) {
            AbstractC1072652a.A01(view);
        }
        C0DX.A08(1793888223, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1342506967);
        super.onResume();
        A02();
        A1d();
        C0DX.A08(-297346656, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0101  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        TextView textView;
        EditUsernameEditText editUsernameEditText;
        EditUsernameEditText editUsernameEditText2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        this.A06 = AbstractC22352AkD.A0L(contextRequireContext);
        this.A0F = contextRequireContext.getResources().getString(2132035093);
        this.A0D = contextRequireContext.getResources().getString(2132035094);
        this.A01 = (FrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b0748);
        TextView textView2 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b0746);
        this.A02 = textView2;
        String str = "fbUserSession";
        if (textView2 == null || this.A0M == null) {
            this.A04 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b180e);
            A06(this);
            textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0747);
            this.A03 = textView;
            if (textView != null || this.A0M == null) {
                this.A0A = (EditUsernameEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1811);
                A05(this);
                editUsernameEditText = this.A0A;
                if (editUsernameEditText != null) {
                    if (this.A0C == null) {
                        str = "usernameFormatUtil";
                    } else {
                        String strA00 = C27825D8f.A00();
                        EditText editText = editUsernameEditText.A02;
                        str = "editText";
                        if (editText != null) {
                            editText.setText(strA00);
                            EditText editText2 = editUsernameEditText.A02;
                            if (editText2 != null) {
                                int length = strA00.length();
                                Integer num = editUsernameEditText.A08;
                                editText2.setSelection(Math.min(length, num != null ? num.intValue() : editUsernameEditText.A00));
                            }
                        }
                    }
                }
                editUsernameEditText2 = this.A0A;
                if (editUsernameEditText2 != null) {
                    editUsernameEditText2.A06 = new C27022CnY(this);
                }
                A1d();
                return;
            }
            if (this.A05 != null) {
                if (!C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151373025L)) {
                    TextView textView3 = this.A03;
                    if (textView3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    GPe gPe = this.A0M;
                    if (gPe == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FbUserSession fbUserSession = this.A05;
                    if (fbUserSession != null) {
                        Context context = gPe.A00;
                        A03(textView3, GPe.A00(GPe.A04, fbUserSession, gPe, AbstractC93744aC.A0k(context.getResources(), 2132021945), AbstractC93744aC.A0k(context.getResources(), 2132021941)), true);
                        this.A0A = (EditUsernameEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1811);
                        A05(this);
                        editUsernameEditText = this.A0A;
                        if (editUsernameEditText != null) {
                        }
                        editUsernameEditText2 = this.A0A;
                        if (editUsernameEditText2 != null) {
                        }
                        A1d();
                        return;
                    }
                }
            }
        } else if (this.A05 != null) {
            if (C18N.A1X(AbstractC93744aC.A0L(AbstractC22998Av9.A00), 36324136151373025L)) {
                TextView textView4 = this.A02;
                if (textView4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                GPe gPe2 = this.A0M;
                if (gPe2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession2 = this.A05;
                if (fbUserSession2 != null) {
                    Context context2 = gPe2.A00;
                    A03(textView4, GPe.A00(GPe.A04, fbUserSession2, gPe2, AbstractC93744aC.A0k(context2.getResources(), 2132027459), AbstractC93744aC.A0k(context2.getResources(), 2132027027)), true);
                    this.A04 = (TextView) view.requireViewById(R.id._name_removed__res_0x7f0b180e);
                    A06(this);
                    textView = (TextView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0747);
                    this.A03 = textView;
                    if (textView != null) {
                        this.A0A = (EditUsernameEditText) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1811);
                        A05(this);
                        editUsernameEditText = this.A0A;
                        if (editUsernameEditText != null) {
                        }
                        editUsernameEditText2 = this.A0A;
                        if (editUsernameEditText2 != null) {
                        }
                        A1d();
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public C25716C6n() {
        HandlerC23024Avd handlerC23024Avd = new HandlerC23024Avd();
        handlerC23024Avd.A00 = AbstractC93734aB.A1C(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0O = handlerC23024Avd;
        this.A0P = new C27466Cva(this);
        this.A0N = new DGJ(this, 35);
    }
}
