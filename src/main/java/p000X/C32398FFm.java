package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.contacts.picker.ContactPickerSingleTapActionButton;
import com.facebook.messaging.contacts.picker.common.ContactPickerListItem$SavedState;
import com.facebook.messaging.montage.widget.tile.MontageTileView;
import com.facebook.messaging.presence.PresenceIndicatorView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.User;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomRelativeLayout;
import com.facebook.widget.text.SimpleVariableTextLayoutView;
import com.google.common.base.Preconditions;

@Deprecated
/* renamed from: X.FFm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32398FFm extends CustomRelativeLayout {
    public int A00;
    public int A01;
    public int A02;
    public ViewStub A03;
    public Button A04;
    public CheckBox A05;
    public ImageView A06;
    public TextView A07;
    public TextView A08;
    public EYC A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public MontageTileView A0C;
    public PresenceIndicatorView A0D;
    public UserTileView A0E;
    public C43961wV A0F;
    public C43961wV A0G;
    public C43961wV A0H;
    public C43961wV A0I;
    public C43961wV A0J;
    public C43961wV A0K;
    public SimpleVariableTextLayoutView A0L;
    public final FbUserSession A0M;
    public final C0M4 A0N;

    public C32398FFm(FbUserSession fbUserSession, Context context) {
        super(context, null, R.attr._name_removed__res_0x7f04027b);
        this.A0N = C271818c.A00(68311);
        this.A0M = fbUserSession;
        Context context2 = getContext();
        this.A0A = AbstractC22352AkD.A0J(context2, 66203);
        this.A0B = AbstractC93734aB.A0L(fbUserSession, 16785);
        setId(R.id._name_removed__res_0x7f0b0571);
        A0D(C01932._name_removed__res_0x7f1e0579);
        setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = (SimpleVariableTextLayoutView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b056c);
        this.A0L = simpleVariableTextLayoutView;
        this.A01 = simpleVariableTextLayoutView.getTextColor();
        this.A07 = ECG.A08(this, R.id._name_removed__res_0x7f0b057d);
        this.A08 = ECG.A08(this, R.id._name_removed__res_0x7f0b057e);
        this.A0E = (UserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b057f);
        this.A0D = (PresenceIndicatorView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0577);
        this.A05 = (CheckBox) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0be3);
        this.A04 = (Button) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0bdd);
        this.A0J = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b14a7);
        this.A0H = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b0eb3);
        this.A06 = (ImageView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0a6d);
        this.A03 = (ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b06d6);
        this.A0K = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b1817);
        this.A0I = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b1099);
        this.A0G = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b00c8);
        this.A0F = AbstractC93754aD.A0e(this, R.id._name_removed__res_0x7f0b1015);
        this.A02 = context2.getColor(C01872._name_removed__res_0x7f1802a5);
        this.A00 = context2.getColor(C01872._name_removed__res_0x7f180003);
        this.A0H.A02 = new C35866H5e(this, 1);
    }

    private void A00() {
        EYC eyc = this.A09;
        Preconditions.checkNotNull(eyc);
        if (eyc.A07 == C0RG.A00) {
            Preconditions.checkNotNull(this.A09);
            return;
        }
        EYC eyc2 = this.A09;
        Preconditions.checkNotNull(eyc2);
        if (eyc2.A07 != C0RG.A0u) {
            EYC eyc3 = this.A09;
            Preconditions.checkNotNull(eyc3);
            if (((AbstractC34804Gfb) eyc3).A01) {
                return;
            }
            this.A0N.get();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(FbUserSession fbUserSession, C32398FFm c32398FFm) {
        C53512a1 c53512a1A04;
        String string;
        Context context;
        int i;
        UserTileView userTileView = c32398FFm.A0E;
        userTileView.setVisibility(0);
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = c32398FFm.A0L;
        simpleVariableTextLayoutView.setVisibility(0);
        TextView textView = c32398FFm.A07;
        textView.setVisibility(0);
        Preconditions.checkNotNull(c32398FFm.A09);
        EYC eyc = c32398FFm.A09;
        User user = eyc.A06;
        if (eyc.A08 || eyc.A09 || eyc.A0A) {
            c32398FFm.A00();
            c53512a1A04 = C53512a1.A04(user.A0n, EnumC51172Oe.A01);
        } else {
            c53512a1A04 = C53512a1.A01(user, ((C51282Os) ECG.A0t(c32398FFm.A0B)).A02(user));
        }
        userTileView.A03(c53512a1A04);
        userTileView.A01(c32398FFm.A00);
        A03(c32398FFm);
        c32398FFm.A0H.A03();
        c32398FFm.A00();
        c32398FFm.A0D.setVisibility(8);
        Preconditions.checkNotNull(c32398FFm.A09);
        User user2 = c32398FFm.A09.A06;
        textView.setSingleLine(true);
        if (user2.A0h == EnumC27841Bf.FACEBOOK) {
            EYC eyc2 = c32398FFm.A09;
            Preconditions.checkNotNull(eyc2);
            if (eyc2.A07 == C0RG.A0Y) {
                Preconditions.checkNotNull(c32398FFm.A09);
                EYC eyc3 = c32398FFm.A09;
                if (eyc3.A08) {
                    context = c32398FFm.getContext();
                    i = 2132030925;
                } else if (eyc3.A0B) {
                    context = c32398FFm.getContext();
                    i = 2132030945;
                } else {
                    String str = eyc3.A06.A1b;
                    string = null;
                    if (str != null) {
                        string = str;
                    }
                }
                string = context.getString(i);
            } else if (user2.A1h || (string = user2.A1b) == null) {
                string = null;
            }
        }
        textView.setText(string);
        textView.setVisibility(TextUtils.isEmpty(string) ? 8 : 0);
        TextView textView2 = c32398FFm.A08;
        textView2.setText((CharSequence) null);
        textView2.setVisibility(TextUtils.isEmpty(null) ? 8 : 0);
        A02(c32398FFm);
        Preconditions.checkNotNull(c32398FFm.A09);
        EYC eyc4 = c32398FFm.A09;
        Preconditions.checkNotNull(eyc4);
        if (((AbstractC34804Gfb) eyc4).A01 && ((AbstractC34804Gfb) c32398FFm.A09).A02) {
            CheckBox checkBox = c32398FFm.A05;
            checkBox.setClickable(true);
            checkBox.setOnClickListener(new GaD(5, c32398FFm, fbUserSession, c32398FFm));
        } else {
            CheckBox checkBox2 = c32398FFm.A05;
            checkBox2.setOnClickListener(null);
            checkBox2.setClickable(false);
        }
        Preconditions.checkNotNull(c32398FFm.A09);
        Preconditions.checkNotNull(c32398FFm.A09);
        C43961wV c43961wV = c32398FFm.A0G;
        c43961wV.A03();
        if (c32398FFm.A09.A02) {
            boolean z = true;
            String str2 = user.A1S;
            C43961wV c43961wV2 = c32398FFm.A0K;
            if (textView.getVisibility() != 0 && !c43961wV.A06()) {
                z = false;
            }
            C24750yX.A0H(fbUserSession, 0, c43961wV2);
            Context context2 = c43961wV2.A02().getContext();
            C24750yX.A0F(context2);
            C24750yX.A0G(context2, 0);
            String strA00 = AbstractC30432EMv.A00(C18N.A0F(context2), z ? "" : null, str2, true);
            if (strA00 == null || AbstractC18130li.A0Q(strA00)) {
                c43961wV2.A03();
            } else {
                View viewA01 = c43961wV2.A01();
                String strA002 = AbstractC44809L6o.A00(140);
                C24750yX.A0K(viewA01, strA002);
                ((TextView) viewA01).setText(strA00);
                Context context3 = c43961wV2.A02().getContext();
                View viewA012 = c43961wV2.A01();
                C24750yX.A0K(viewA012, strA002);
                TextView textView3 = (TextView) viewA012;
                textView3.setTextAppearance(context3, C01942._name_removed__res_0x7f1f0543);
                textView3.setIncludeFontPadding(false);
                c43961wV2.A04();
            }
        } else {
            C43961wV c43961wV3 = c32398FFm.A0K;
            C24750yX.A0G(c43961wV3, 0);
            c43961wV3.A03();
        }
        c32398FFm.A06.setVisibility(8);
        Preconditions.checkNotNull(c32398FFm.A09);
        c32398FFm.A0I.A03();
        EYC eyc5 = c32398FFm.A09;
        Preconditions.checkNotNull(eyc5);
        if (eyc5.A07 == C0RG.A0j) {
            Preconditions.checkNotNull(c32398FFm.A09);
            Button button = c32398FFm.A04;
            button.setVisibility(0);
            boolean z2 = c32398FFm.A09.A01;
            button.setEnabled(!z2);
            button.setText(c32398FFm.getResources().getString(z2 ? 2132024485 : 2132024480));
            button.setOnClickListener(new GaD(5, c32398FFm, fbUserSession, c32398FFm));
        } else {
            c32398FFm.A04.setVisibility(8);
        }
        EYC eyc6 = c32398FFm.A09;
        Preconditions.checkNotNull(eyc6);
        if (eyc6.A07 == C0RG.A0u) {
            Preconditions.checkNotNull(c32398FFm.A09);
            ContactPickerSingleTapActionButton contactPickerSingleTapActionButton = (ContactPickerSingleTapActionButton) c32398FFm.A0J.A01();
            contactPickerSingleTapActionButton.setVisibility(0);
            contactPickerSingleTapActionButton.A0U(c32398FFm.A09);
        } else {
            c32398FFm.A0J.A03();
        }
        Preconditions.checkNotNull(c32398FFm.A09);
        c32398FFm.A0F.A03();
        c32398FFm.setBackground(null);
        simpleVariableTextLayoutView.setTextColor(((MigColorScheme) ECG.A0t(c32398FFm.A0A)).B7S());
    }

    public static void A02(C32398FFm c32398FFm) {
        Preconditions.checkNotNull(c32398FFm.A09);
        EYC eyc = c32398FFm.A09;
        Preconditions.checkNotNull(eyc);
        if (eyc.A07 == C0RG.A0j || !((AbstractC34804Gfb) c32398FFm.A09).A01) {
            c32398FFm.A05.setVisibility(8);
            return;
        }
        Context context = c32398FFm.getContext();
        C133596Pk c133596PkA01 = ((FhC) AbstractC272018e.A07(context, 98803)).A01(Integer.valueOf(c32398FFm.A02), Integer.valueOf(((MigColorScheme) ECG.A0t(c32398FFm.A0A)).BCP()));
        CheckBox checkBox = c32398FFm.A05;
        checkBox.setChecked(c32398FFm.A09.A01);
        checkBox.setButtonDrawable(c133596PkA01);
        checkBox.setVisibility(0);
        if (((AbstractC34804Gfb) c32398FFm.A09).A02) {
            int iA00 = C0CS.A00(context, 15.0f);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) checkBox.getLayoutParams();
            marginLayoutParams.setMargins(iA00, 0, iA00, 0);
            checkBox.setLayoutParams(marginLayoutParams);
        }
    }

    public static void A03(C32398FFm c32398FFm) {
        Preconditions.checkNotNull(c32398FFm.A09);
        EYC eyc = c32398FFm.A09;
        Preconditions.checkNotNull(eyc);
        if (eyc.A07 == C0RG.A0C) {
            c32398FFm.A0L.setTextColor(c32398FFm.A09.A01 ? c32398FFm.A02 : c32398FFm.A01);
        }
        EYC eyc2 = c32398FFm.A09;
        Preconditions.checkNotNull(eyc2);
        if (eyc2.A07 == C0RG.A0u) {
            c32398FFm.A0L.setTextColor(c32398FFm.A02);
        }
        String str = c32398FFm.A09.A06.A0a.displayName;
        SimpleVariableTextLayoutView simpleVariableTextLayoutView = c32398FFm.A0L;
        if (str == null) {
            str = "";
        }
        simpleVariableTextLayoutView.A09(str);
        simpleVariableTextLayoutView.setVisibility(0);
    }

    public String getUserId() {
        EYC eyc = this.A09;
        Preconditions.checkNotNull(eyc);
        return eyc.A06.A17;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ContactPickerListItem$SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ContactPickerListItem$SavedState contactPickerListItem$SavedState = (ContactPickerListItem$SavedState) parcelable;
        super.onRestoreInstanceState(contactPickerListItem$SavedState.getSuperState());
        if (contactPickerListItem$SavedState.A00.isSet()) {
            this.A0F.A01().setEnabled(contactPickerListItem$SavedState.A00.asBoolean());
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        Preconditions.checkNotNull(parcelableOnSaveInstanceState);
        ContactPickerListItem$SavedState contactPickerListItem$SavedState = new ContactPickerListItem$SavedState(parcelableOnSaveInstanceState);
        TriState triStateValueOf = TriState.UNSET;
        contactPickerListItem$SavedState.A00 = triStateValueOf;
        C43961wV c43961wV = this.A0F;
        if (c43961wV.A05()) {
            triStateValueOf = TriState.valueOf(c43961wV.A01().isEnabled());
        }
        contactPickerListItem$SavedState.A00 = triStateValueOf;
        return contactPickerListItem$SavedState;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (this.A00 != i) {
            this.A00 = i;
            A01(this.A0M, this);
        }
    }
}
