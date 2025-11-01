package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.IUu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38679IUu extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnFocusChangeListener A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextView.OnEditorActionListener A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44411KwF A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;
    public static final C29T A09 = C29T.A09;
    public static final LinearLayout.LayoutParams A08 = new LinearLayout.LayoutParams(0, 0);

    public C38679IUu() {
        super("MessengerSearchEditText");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        SearchView searchView = (SearchView) obj;
        MigColorScheme migColorScheme = this.A05;
        String str = this.A07;
        InterfaceC44411KwF interfaceC44411KwF = this.A04;
        View.OnFocusChangeListener onFocusChangeListener = this.A02;
        TextView.OnEditorActionListener onEditorActionListener = this.A03;
        int i = this.A01;
        String str2 = this.A06;
        int i2 = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, searchView, migColorScheme, str, interfaceC44411KwF);
        AbstractC165617oR.A1U(onFocusChangeListener, 5, str2);
        searchView.setQueryHint(str2);
        searchView.setImeOptions(i);
        searchView.onSearchClicked();
        searchView.setQuery(str, false);
        searchView.setFocusable(true);
        searchView.setPadding(0, 0, 0, 0);
        TextView textViewA0D = ECF.A0D(searchView, R.id._name_removed__res_0x7f0b13e2);
        if (textViewA0D != null) {
            C29T c29t = A09;
            textViewA0D.setTextSize(AbstractC49822Hj.A03(c29t).textSizeSp);
            AbstractC22355AkG.A16(textViewA0D, migColorScheme);
            C2I4 c2i4A04 = AbstractC49822Hj.A04(c29t);
            Context contextA00 = C41681s6.A00(c41681s6);
            textViewA0D.setTypeface(c2i4A04.A00(contextA00));
            textViewA0D.setHintTextColor(i2);
            textViewA0D.setHint(str2);
            textViewA0D.setCursorVisible(true);
            textViewA0D.setTextAlignment(5);
            textViewA0D.setImeOptions(textViewA0D.getImeOptions() | i);
            InputMethodManager inputMethodManager = (InputMethodManager) contextA00.getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.restartInput(textViewA0D);
                textViewA0D.requestFocus();
            }
            if (onEditorActionListener != null) {
                textViewA0D.setOnEditorActionListener(onEditorActionListener);
            }
        }
        View viewFindViewById = searchView.findViewById(R.id._name_removed__res_0x7f0b13d0);
        if (viewFindViewById != null) {
            ((ViewGroup.MarginLayoutParams) AbstractC36437HSs.A0Y(viewFindViewById)).leftMargin = 0;
        }
        View viewFindViewById2 = searchView.findViewById(R.id._name_removed__res_0x7f0b13dc);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setLayoutParams(A08);
        }
        View viewFindViewById3 = searchView.findViewById(R.id._name_removed__res_0x7f0b13ce);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setLayoutParams(A08);
            viewFindViewById3.setContentDescription(c41681s6.A0P(R.string._name_removed__res_0x7f140217));
        }
        searchView.mOnQueryChangeListener = interfaceC44411KwF;
        searchView.mOnQueryTextFocusChangeListener = onFocusChangeListener;
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        SearchView searchView = (SearchView) obj;
        C24750yX.A0G(searchView, 1);
        searchView.mOnQueryChangeListener = null;
        searchView.setOnFocusChangeListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38679IUu c38679IUu = (C38679IUu) c1gb;
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = c38679IUu.A05;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                String str = this.A06;
                String str2 = c38679IUu.A06;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A00 == c38679IUu.A00 && this.A01 == c38679IUu.A01) {
                    TextView.OnEditorActionListener onEditorActionListener = this.A03;
                    TextView.OnEditorActionListener onEditorActionListener2 = c38679IUu.A03;
                    if (onEditorActionListener != null) {
                        if (!onEditorActionListener.equals(onEditorActionListener2)) {
                            return false;
                        }
                    } else if (onEditorActionListener2 != null) {
                        return false;
                    }
                    View.OnFocusChangeListener onFocusChangeListener = this.A02;
                    View.OnFocusChangeListener onFocusChangeListener2 = c38679IUu.A02;
                    if (onFocusChangeListener != null) {
                        if (!onFocusChangeListener.equals(onFocusChangeListener2)) {
                            return false;
                        }
                    } else if (onFocusChangeListener2 != null) {
                        return false;
                    }
                    InterfaceC44411KwF interfaceC44411KwF = this.A04;
                    InterfaceC44411KwF interfaceC44411KwF2 = c38679IUu.A04;
                    if (interfaceC44411KwF != null) {
                        if (!interfaceC44411KwF.equals(interfaceC44411KwF2)) {
                            return false;
                        }
                    } else if (interfaceC44411KwF2 != null) {
                        return false;
                    }
                    String str3 = this.A07;
                    String str4 = c38679IUu.A07;
                    if (str3 != null) {
                        if (!str3.equals(str4)) {
                            return false;
                        }
                    } else if (str4 != null) {
                        return false;
                    }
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
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new SearchView(context, null);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C38679IUu c38679IUu = (C38679IUu) c1gb;
        C38679IUu c38679IUu2 = (C38679IUu) c1gb2;
        String str = c38679IUu == null ? null : c38679IUu.A07;
        String str2 = c38679IUu2 == null ? null : c38679IUu2.A07;
        return (((str2 != null && str2.length() != 0) || C24750yX.areEqual(str, str2)) && C24750yX.areEqual(c38679IUu == null ? null : c38679IUu.A05, c38679IUu2 != null ? c38679IUu2.A05 : null) && C24750yX.areEqual(c38679IUu == null ? null : Integer.valueOf(c38679IUu.A01), c38679IUu2 == null ? null : Integer.valueOf(c38679IUu2.A01))) ? false : true;
    }
}
