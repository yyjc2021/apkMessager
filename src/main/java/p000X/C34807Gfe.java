package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.picker.ContactPickerSingleTapActionButton;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gfe */
/* loaded from: classes7.dex */
public final class C34807Gfe implements InterfaceC36399HQz {
    public int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C0M4 A03;

    public C34807Gfe(FbUserSession fbUserSession, Context context) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A03 = AbstractC22352AkD.A0J(context, 66203);
        AbstractC272018e.A05(164072);
        C24750yX.A0G(context, 0);
        this.A00 = C0DE.A01(context, R.attr._name_removed__res_0x7f040a24, C01872._name_removed__res_0x7f1802a5);
    }

    @Override // p000X.InterfaceC36399HQz
    public /* bridge */ /* synthetic */ Object DKa(EYA eya, Object obj) {
        C32397FFl c32397FFl = (C32397FFl) ((View) obj);
        if (c32397FFl == null) {
            c32397FFl = new C32397FFl(this.A01, null, R.attr._name_removed__res_0x7f04027b);
            Context context = c32397FFl.getContext();
            c32397FFl.A05 = AbstractC22352AkD.A0J(context, 98803);
            c32397FFl.A0D(C01932._name_removed__res_0x7f1e0578);
            c32397FFl.setPadding(0, c32397FFl.getPaddingTop(), 0, c32397FFl.getPaddingBottom());
            c32397FFl.setId(R.id._name_removed__res_0x7f0b0563);
            ThreadNameView threadNameView = (ThreadNameView) AbstractC07540Bh.A02(c32397FFl, R.id._name_removed__res_0x7f0b0999);
            c32397FFl.A07 = threadNameView;
            c32397FFl.A00 = threadNameView.getTextColor();
            c32397FFl.A06 = (ThreadNameView) AbstractC07540Bh.A02(c32397FFl, R.id._name_removed__res_0x7f0b0991);
            c32397FFl.A09 = (ThreadTileView) AbstractC07540Bh.A02(c32397FFl, R.id._name_removed__res_0x7f0b0564);
            c32397FFl.A03 = (ImageView) AbstractC07540Bh.A02(c32397FFl, R.id._name_removed__res_0x7f0b11e1);
            int iA00 = ECI.A00(context, R.attr._name_removed__res_0x7f04023a);
            CheckBox checkBox = (CheckBox) AbstractC07540Bh.A02(c32397FFl, R.id._name_removed__res_0x7f0b0be2);
            c32397FFl.A02 = checkBox;
            checkBox.setButtonDrawable(((FhC) ECG.A0t(c32397FFl.A05)).A01(Integer.valueOf(iA00), null));
            c32397FFl.A01 = (ViewStub) AbstractC07540Bh.A02(c32397FFl, R.id._name_removed__res_0x7f0b06d6);
            c32397FFl.A08 = AbstractC93754aD.A0e(c32397FFl, R.id._name_removed__res_0x7f0b14a7);
        }
        FbUserSession fbUserSession = this.A02;
        c32397FFl.A04 = eya;
        ThreadSummary threadSummary = eya.A02;
        C5TN c5tnA04 = ((C5TM) C1C7.A04(fbUserSession, 65584)).A04(threadSummary);
        c32397FFl.A07.A09(c5tnA04);
        c32397FFl.A07.setVisibility(0);
        c32397FFl.A09.A01(((C36571hz) C1C7.A04(fbUserSession, 16670)).A0P(threadSummary));
        c32397FFl.A09.setVisibility(0);
        boolean zA09 = C2P5.A09(threadSummary);
        ThreadNameView threadNameView2 = c32397FFl.A06;
        if (zA09) {
            threadNameView2.A09(c5tnA04);
            c32397FFl.A06.setVisibility(0);
        } else {
            threadNameView2.setVisibility(8);
        }
        c32397FFl.A03.setVisibility(8);
        boolean z = ((AbstractC34804Gfb) c32397FFl.A04).A01;
        CheckBox checkBox2 = c32397FFl.A02;
        if (z) {
            checkBox2.setVisibility(0);
            c32397FFl.A02.setChecked(c32397FFl.A04.A05);
        } else {
            checkBox2.setVisibility(8);
        }
        c32397FFl.A07.setTextColor(c32397FFl.A04.A05 ? c32397FFl.getContext().getColor(C01872._name_removed__res_0x7f1802a5) : c32397FFl.A00);
        boolean z2 = c32397FFl.A04.A06;
        C43961wV c43961wV = c32397FFl.A08;
        if (!z2) {
            c43961wV.A03();
            return c32397FFl;
        }
        ContactPickerSingleTapActionButton contactPickerSingleTapActionButton = (ContactPickerSingleTapActionButton) c43961wV.A01();
        contactPickerSingleTapActionButton.setVisibility(0);
        contactPickerSingleTapActionButton.A0U(c32397FFl.A04);
        return c32397FFl;
    }

    @Override // p000X.InterfaceC36399HQz
    public /* bridge */ /* synthetic */ Object DKb(C34803Gfa c34803Gfa, Object obj) {
        C32396FFk c32396FFk = (C32396FFk) ((View) obj);
        if (c32396FFk == null) {
            c32396FFk = new C32396FFk(this.A01, null, R.attr._name_removed__res_0x7f04027b);
            c32396FFk.A04 = C271818c.A00(66287);
            c32396FFk.A0D(C01932._name_removed__res_0x7f1e0146);
            c32396FFk.setMinimumHeight(C0DE.A02(c32396FFk.getContext(), R.attr._name_removed__res_0x7f04027e, 0));
            c32396FFk.A05 = (UserTileView) AbstractC07540Bh.A02(c32396FFk, R.id._name_removed__res_0x7f0b0e13);
            c32396FFk.A01 = ECG.A08(c32396FFk, R.id._name_removed__res_0x7f0b0e15);
            c32396FFk.A00 = ECG.A08(c32396FFk, R.id._name_removed__res_0x7f0b0e11);
            c32396FFk.A02 = ECG.A08(c32396FFk, R.id._name_removed__res_0x7f0b0e14);
        }
        if (c32396FFk.A03 != c34803Gfa) {
            c32396FFk.A03 = c34803Gfa;
            Preconditions.checkNotNull(c34803Gfa);
            c32396FFk.A05.A03(c32396FFk.A03.A00);
            c32396FFk.A01.setText(c32396FFk.A03.A03 != null ? ((InterfaceC77103i2) ECG.A0t(c32396FFk.A04)).BjE(c32396FFk.A03.A03, c32396FFk.A01.getTextSize()) : null);
            c32396FFk.A02.setText(c32396FFk.A03.A04);
            Preconditions.checkNotNull(c32396FFk.A03);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c32396FFk.A03.A02);
            ImmutableList immutableList = c32396FFk.A03.A01;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    MessageSearchMatchRangesModel messageSearchMatchRangesModel = (MessageSearchMatchRangesModel) it.next();
                    StyleSpan styleSpan = new StyleSpan(1);
                    int i = messageSearchMatchRangesModel.A01;
                    int i2 = i + messageSearchMatchRangesModel.A00;
                    spannableStringBuilder.setSpan(styleSpan, i, i2, 33);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(c32396FFk.getContext().getColor(C01872._name_removed__res_0x7f180257)), i, i2, 33);
                }
            }
            c32396FFk.A00.setText(((InterfaceC77103i2) ECG.A0t(c32396FFk.A04)).BjE(spannableStringBuilder, c32396FFk.A00.getTextSize()));
            c32396FFk.A00.setMaxLines(c32396FFk.A03.A06 ? Integer.MAX_VALUE : 3);
            if (c32396FFk.A03.A05) {
                c32396FFk.setBackgroundColor(c32396FFk.getContext().getColor(C01872._name_removed__res_0x7f1800db));
                return c32396FFk;
            }
            c32396FFk.setBackground(null);
        }
        return c32396FFk;
    }

    @Override // p000X.InterfaceC36399HQz
    public /* bridge */ /* synthetic */ Object DKc(C34802GfZ c34802GfZ, Object obj) {
        FFj fFj = (FFj) ((View) obj);
        if (fFj == null) {
            fFj = new FFj(this.A01, null, R.attr._name_removed__res_0x7f04027b);
            fFj.A03 = C271818c.A00(66287);
            fFj.A0D(C01932._name_removed__res_0x7f1e0147);
            fFj.setMinimumHeight(C0DE.A02(fFj.getContext(), R.attr._name_removed__res_0x7f04027e, 0));
            fFj.A01 = ECG.A08(fFj, R.id._name_removed__res_0x7f0b0e15);
            fFj.A04 = (ThreadTileView) AbstractC07540Bh.A02(fFj, R.id._name_removed__res_0x7f0b0e13);
            fFj.A00 = ECG.A08(fFj, R.id._name_removed__res_0x7f0b0e12);
        }
        FbUserSession fbUserSession = this.A02;
        if (fFj.A02 != c34802GfZ) {
            fFj.A02 = c34802GfZ;
            Preconditions.checkNotNull(c34802GfZ);
            fFj.A01.setText(((InterfaceC77103i2) ECG.A0t(fFj.A03)).BjE(fFj.A02.A02, fFj.A01.getTextSize()));
            fFj.A04.A01(((C36571hz) C1C7.A04(fbUserSession, 16670)).A0P(fFj.A02.A01));
            fFj.A00.setText(AbstractC93744aC.A0l(fFj.getResources(), Integer.valueOf(fFj.A02.A00), 2132025951));
        }
        return fFj;
    }

    @Override // p000X.InterfaceC36399HQz
    public /* bridge */ /* synthetic */ Object DKd(EYB eyb, Object obj) {
        C53512a1 c53512a1;
        int i;
        FFi fFi = (FFi) ((View) obj);
        if (fFi == null) {
            fFi = new FFi(this.A01, null, R.attr._name_removed__res_0x7f04027b);
            fFi.A01 = C271818c.A00(99234);
            fFi.A0D(C01932._name_removed__res_0x7f1e057b);
            fFi.A02 = AbstractC93754aD.A0e(fFi, R.id._name_removed__res_0x7f0b0f7a);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        fFi.A00 = eyb;
        Preconditions.checkNotNull(eyb);
        Preconditions.checkNotNull(fFi.A00.A01);
        fFi.A02.A04();
        UserTileView userTileView = (UserTileView) AbstractC07540Bh.A02(fFi, R.id._name_removed__res_0x7f0b0f79);
        HVJ hvj = (HVJ) AbstractC07540Bh.A02(fFi, R.id._name_removed__res_0x7f0b0f76);
        TextView textViewA08 = ECG.A08(fFi, R.id._name_removed__res_0x7f0b0f78);
        View viewA02 = AbstractC07540Bh.A02(fFi, R.id._name_removed__res_0x7f0b0f77);
        PicSquare picSquare = fFi.A00.A01.A02;
        if (picSquare != null) {
            c53512a1 = new C53512a1(null, null, picSquare, EnumC53502a0.PIC_SQUARE, null, ((G7j) fFi.A01.get()).A00(fFi.A00.A01), null, 0);
        } else {
            c53512a1 = null;
        }
        userTileView.A03(c53512a1);
        String str = fFi.A00.A01.A01.displayName;
        if (str == null) {
            str = "";
        }
        hvj.A09(str);
        C0M4 c0m4 = fFi.A01;
        c0m4.get();
        PlatformSearchData platformSearchData = fFi.A00.A01;
        String strConcat = null;
        if (platformSearchData instanceof PlatformSearchUserData) {
            String str2 = ((PlatformSearchUserData) platformSearchData).A06;
            if (!Platform.stringIsNullOrEmpty(str2)) {
                strConcat = ((Resources) ECG.A0p()).getString(2132035090).concat(str2);
            }
        }
        if (Platform.stringIsNullOrEmpty(strConcat)) {
            i = 8;
        } else {
            textViewA08.setText(strConcat);
            i = 0;
        }
        textViewA08.setVisibility(i);
        c0m4.get();
        viewA02.setVisibility(8);
        return fFi;
    }

    @Override // p000X.InterfaceC36399HQz
    public /* bridge */ /* synthetic */ Object DKe(InterfaceC36419HRz interfaceC36419HRz, Object obj) {
        if (interfaceC36419HRz != AbstractC33506Fql.A00) {
            return null;
        }
        if (obj != null) {
            return obj;
        }
        C32399FFn c32399FFn = new C32399FFn(this.A01, null, 0);
        c32399FFn.setContentView(C01932._name_removed__res_0x7f1e057d);
        return c32399FFn;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    @Override // p000X.InterfaceC36399HQz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DKf(C34806Gfd c34806Gfd, Object obj) {
        View.OnClickListener onClickListener;
        int i;
        C32400FFo c32400FFo = (C32400FFo) ((View) obj);
        if (c32400FFo == null) {
            Context context = this.A01;
            C24750yX.A0G(context, 1);
            c32400FFo = new C32400FFo(context, null, 0);
            c32400FFo.setContentView(C01932._name_removed__res_0x7f1e054a);
            Button button = (Button) AbstractC07540Bh.A02(c32400FFo, R.id._name_removed__res_0x7f0b100e);
            c32400FFo.A02 = button;
            TextView textViewA08 = ECG.A08(c32400FFo, R.id._name_removed__res_0x7f0b100f);
            c32400FFo.A03 = textViewA08;
            textViewA08.setAccessibilityHeading(true);
            ViewOnClickListenerC34509Gah.A02(button, c32400FFo, 10);
            c32400FFo.A00 = button.getCurrentTextColor();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        String str = c34806Gfd.A03;
        C24750yX.A0G(str, 0);
        c32400FFo.A03.setText(str);
        c32400FFo.setTextColor(ECF.A0v(this.A03).BCT());
        String str2 = c34806Gfd.A01;
        if (Platform.stringIsNullOrEmpty(str2) || (onClickListener = c34806Gfd.A00) == null) {
            Button button2 = c32400FFo.A02;
            button2.setText((CharSequence) null);
            button2.setVisibility(8);
            c32400FFo.A02.setTextColor(c32400FFo.A00);
            return c32400FFo;
        }
        Button button3 = c32400FFo.A02;
        button3.setText(str2);
        if (str2 != null) {
            i = str2.length() == 0 ? 8 : 0;
        }
        button3.setVisibility(i);
        c32400FFo.A01 = onClickListener;
        c32400FFo.A02.setTextColor(C0DE.A01(this.A01, R.attr._name_removed__res_0x7f040a24, C01872._name_removed__res_0x7f1802a5));
        return c32400FFo;
    }

    @Override // p000X.InterfaceC36399HQz
    public /* bridge */ /* synthetic */ Object DKg(EYC eyc, Object obj) {
        C32398FFm c32398FFm = (C32398FFm) ((View) obj);
        if (c32398FFm == null) {
            c32398FFm = new C32398FFm(this.A02, this.A01);
        }
        FbUserSession fbUserSession = this.A02;
        c32398FFm.A09 = eyc;
        C32398FFm.A01(fbUserSession, c32398FFm);
        int i = this.A00;
        if (c32398FFm.A02 != i) {
            c32398FFm.A02 = i;
            C32398FFm.A03(c32398FFm);
            C32398FFm.A02(c32398FFm);
        }
        return c32398FFm;
    }
}
