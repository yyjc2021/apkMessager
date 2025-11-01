package p000X;

import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Handler;
import android.text.Editable;
import android.text.NoCopySpan;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.p070ui.searchbar.ExpressionSearchBarView;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.redrawable.ReDrawableDebugActivity;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.zero.internal.ZeroE2ETestActivity;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.JyC */
/* loaded from: classes8.dex */
public final class C42131JyC implements NoCopySpan, TextWatcher {

    /* renamed from: $t */
    public final int f2304$t;
    public final Object A00;

    public C42131JyC(Object obj, int i) {
        this.f2304$t = i;
        this.A00 = obj;
    }

    public static void A00(TextView textView, Object obj, int i) {
        textView.addTextChangedListener(new C42131JyC(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0050  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void afterTextChanged(Editable editable) {
        C27541Cwy c27541Cwy;
        String strA0p;
        boolean z;
        switch (this.f2304$t) {
            case 6:
                if (((C42132JyD[]) editable.getSpans(0, editable.length(), C42132JyD.class)).length == 0) {
                    C42132JyD c42132JyD = new C42132JyD();
                    for (Object obj : editable.getSpans(0, editable.length(), C37199HkH.class)) {
                        editable.removeSpan(obj);
                    }
                    for (C42161Jyg c42161Jyg : (C42161Jyg[]) editable.getSpans(0, editable.length(), C42161Jyg.class)) {
                        editable.setSpan(new C37199HkH(), editable.getSpanStart(c42161Jyg) + 1, editable.getSpanEnd(c42161Jyg), 33);
                    }
                    editable.setSpan(c42132JyD, 0, editable.length(), 18);
                    return;
                }
                return;
            case 7:
            case 11:
            case 16:
            default:
                return;
            case 8:
                C40665JNh c40665JNh = ((C37758Hwy) this.A00).A00;
                String string = editable.toString();
                C37784HxQ c37784HxQ = c40665JNh.A00;
                AnonymousClass066.A00(c37784HxQ.A01);
                C209899yk.A00(c37784HxQ.A05, "services_request_appointment_title_changed", c37784HxQ.A06);
                c37784HxQ.A04 = string;
                return;
            case 9:
                C40665JNh c40665JNh2 = ((C37758Hwy) this.A00).A00;
                editable.toString();
                C37784HxQ c37784HxQ2 = c40665JNh2.A00;
                AnonymousClass066.A00(c37784HxQ2.A01);
                C209899yk.A00(c37784HxQ2.A05, "services_request_appointment_note_changed", c37784HxQ2.A06);
                return;
            case 10:
                C24750yX.A0G(editable, 0);
                ExpressionSearchBarView expressionSearchBarView = (ExpressionSearchBarView) this.A00;
                expressionSearchBarView.A05.setVisibility(editable.length() > 0 ? 0 : 8);
                c27541Cwy = (C27541Cwy) expressionSearchBarView.A07.getValue();
                strA0p = AbstractC22356AkH.A0p(expressionSearchBarView.A02);
                break;
            case 12:
                C37333Hnw c37333Hnw = (C37333Hnw) this.A00;
                c37333Hnw.A0J.A08 = editable.toString();
                C37333Hnw.A00(c37333Hnw);
                return;
            case 13:
                String string2 = editable.toString();
                ReDrawableDebugActivity reDrawableDebugActivity = (ReDrawableDebugActivity) this.A00;
                List list = reDrawableDebugActivity.A07;
                list.clear();
                if (string2.trim().isEmpty()) {
                    list.addAll(reDrawableDebugActivity.A06);
                } else {
                    for (C40162J3b c40162J3b : reDrawableDebugActivity.A06) {
                        if (c40162J3b.A01.startsWith(string2)) {
                            list.add(c40162J3b);
                        }
                    }
                }
                reDrawableDebugActivity.A04.A07();
                return;
            case 14:
                C24750yX.A0G(editable, 0);
                GeneratedStickerSearchFragment generatedStickerSearchFragment = (GeneratedStickerSearchFragment) this.A00;
                FbImageButton fbImageButton = generatedStickerSearchFragment.A06;
                if (fbImageButton != null) {
                    fbImageButton.setVisibility(editable.length() > 0 ? 0 : 8);
                }
                if (AbstractC36439HSu.A1b(generatedStickerSearchFragment)) {
                    Integer num = generatedStickerSearchFragment.A0I;
                    if (num != C0RG.A01) {
                        num = C0RG.A0C;
                    }
                    GeneratedStickerSearchFragment.A0E(generatedStickerSearchFragment, num);
                    return;
                }
                c27541Cwy = (C27541Cwy) generatedStickerSearchFragment.A0a.getValue();
                strA0p = generatedStickerSearchFragment.A1R();
                break;
            case 15:
                Handler handler = ((AnimatedHintsTextLayout) this.A00).A0C;
                handler.sendEmptyMessage(1);
                handler.sendEmptyMessage(0);
                return;
            case 17:
                ZeroE2ETestActivity.A1B((ZeroE2ETestActivity) this.A00, editable.toString());
                return;
            case 18:
                C39324Imy c39324Imy = (C39324Imy) this.A00;
                TextInputLayout textInputLayout = ((JSG) c39324Imy).A02;
                if (textInputLayout.A0f == null) {
                    if (textInputLayout.hasFocus()) {
                        z = editable.length() > 0;
                    }
                    C39324Imy.A00(c39324Imy, z);
                    return;
                }
                return;
            case 19:
                TextInputLayout textInputLayout2 = (TextInputLayout) this.A00;
                TextInputLayout.A0K(textInputLayout2, !textInputLayout2.A0r, false);
                if (textInputLayout2.A0g) {
                    textInputLayout2.A0T(editable.length());
                }
                if (textInputLayout2.A0q) {
                    TextInputLayout.A0I(textInputLayout2, editable.length());
                    return;
                }
                return;
            case 20:
                if (editable != null) {
                    ((IR1) this.A00).A02.A0A(AbstractC93744aC.A0r(editable));
                    return;
                }
                return;
        }
        c27541Cwy.A00(strA0p);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x018c  */
    @Override // android.text.TextWatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) throws Resources.NotFoundException {
        String string;
        int length;
        String string2;
        switch (this.f2304$t) {
            case 0:
                ((SearchView) this.A00).onTextChanged(charSequence);
                break;
            case 1:
                if (charSequence == null || (string = charSequence.toString()) == null) {
                    string = "";
                }
                IRD ird = (IRD) this.A00;
                RectF rectF = IRD.A08;
                ((C45042LLk) ird.A01.A00.A04.getValue()).A02 = string;
                break;
            case 2:
                C37290Hmc c37290Hmc = (C37290Hmc) this.A00;
                C47743MnS c47743MnS = c37290Hmc.A06;
                if (c47743MnS != null && (string2 = charSequence.toString()) != null) {
                    c47743MnS.A00 = string2;
                }
                C89744Gn c89744Gn = c37290Hmc.A04;
                if (c89744Gn != null) {
                    String string3 = charSequence.toString();
                    C40718JPl c40718JPl = new C40718JPl();
                    c40718JPl.A01 = string3;
                    c40718JPl.A00 = c37290Hmc;
                    c89744Gn.A00(c40718JPl);
                }
                I06 i06 = c37290Hmc.A05;
                if (i06 != null) {
                    i06.A03();
                }
                if (c37290Hmc.getHintTextColors() != null && i3 == 0) {
                    c37290Hmc.setHintTextColor(c37290Hmc.getHintTextColors().getDefaultColor());
                    break;
                }
                break;
            case 3:
                C37274HmF c37274HmF = ((IY7) this.A00).A01;
                if (c37274HmF != null) {
                    c37274HmF.getFilter().filter(charSequence);
                    break;
                }
                break;
            case 4:
                C24750yX.A0G(charSequence, 0);
                String string4 = charSequence.toString();
                int length2 = string4.length() - 1;
                int i4 = 0;
                boolean z = false;
                while (i4 <= length2) {
                    int i5 = length2;
                    if (!z) {
                        i5 = i4;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(string4, i5);
                    if (z) {
                        if (!zA1K) {
                            String strA0o = AbstractC93754aD.A0o(length2, i4, string4);
                            length = strA0o.length();
                            C41707JmA c41707JmA = (C41707JmA) this.A00;
                            if (length <= 0) {
                                c41707JmA.A0C.setVisibility(8);
                                c41707JmA.A08.setVisibility(8);
                                c41707JmA.A07.setVisibility(0);
                                c41707JmA.A0K.A00 = ((C209409xW) C273418w.A0D(c41707JmA.A0F)).A00(strA0o);
                                ImmutableList.Builder builder = ImmutableList.builder();
                                Set<Emoji> set = c41707JmA.A0K.A00;
                                if (set != null && C0DB.A00(set)) {
                                    String strA0k = AbstractC93744aC.A0k(c41707JmA.A04.getResources(), 2132027152);
                                    C42560KCg c42560KCg = new C42560KCg();
                                    c42560KCg.A00 = strA0k;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) c42560KCg);
                                    for (Emoji emoji : set) {
                                        C24750yX.A0G(emoji, 1);
                                        C42559KCf c42559KCf = new C42559KCf();
                                        c42559KCf.A00 = emoji;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        builder.add((Object) c42559KCf);
                                    }
                                }
                                C37517HsC c37517HsC = (C37517HsC) C273418w.A0D(c41707JmA.A0H);
                                c37517HsC.A01 = C1C4.A01(builder);
                                c37517HsC.A07();
                                break;
                            } else {
                                c41707JmA.A0C.setVisibility(c41707JmA.A0L.A01 > 1 ? 0 : 8);
                                c41707JmA.A08.setVisibility(0);
                                c41707JmA.A07.setVisibility(8);
                                break;
                            }
                        } else {
                            length2--;
                        }
                    } else if (zA1K) {
                        i4++;
                    } else {
                        z = true;
                    }
                }
                String strA0o2 = AbstractC93754aD.A0o(length2, i4, string4);
                length = strA0o2.length();
                C41707JmA c41707JmA2 = (C41707JmA) this.A00;
                if (length <= 0) {
                }
                break;
            case 5:
                ((SwipeableSavedRepliesTrayCreationView) this.A00).A0X();
                break;
            case 6:
                C40224J5n c40224J5n = (C40224J5n) this.A00;
                c40224J5n.A05 = C18O.A1S(AbstractC22356AkH.A0p(c40224J5n.A01).indexOf(64));
                break;
            case 7:
                C38806IaL c38806IaL = (C38806IaL) this.A00;
                Editable text = c38806IaL.A07.getText();
                for (Object obj : text.getSpans(0, text.length(), UnderlineSpan.class)) {
                    if (!C37199HkH.class.isInstance(obj)) {
                        text.removeSpan(obj);
                    }
                }
                ((InterfaceC77103i2) c38806IaL.A03.get()).A6B(text, i, i3);
                c38806IaL.A0B.A0C(text);
                break;
            case 11:
                C37763Hx3 c37763Hx3 = (C37763Hx3) this.A00;
                if (c37763Hx3.A03 != null) {
                    c37763Hx3.A03.A03(charSequence.toString().replaceAll("^\\s+", ""));
                    break;
                }
                break;
            case 16:
                ((I00) this.A00).A01.getFilter().filter(charSequence, new K1S(this));
                break;
        }
    }
}
