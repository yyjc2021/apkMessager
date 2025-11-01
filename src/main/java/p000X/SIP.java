package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.regularpowerup.RegularPowerUpSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.sticker.StickerSearchSuggestionRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.FbImageView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIP extends AbstractC39182Ii6 {
    public View A00;
    public EditText A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public InterfaceC44271Kts A0C;
    public TEZ A0D;
    public TFW A0E;
    public SeL A0F;
    public MigColorScheme A0G;
    public FbLinearLayout A0H;
    public AnimatedHintsTextLayout A0I;
    public FbImageView A0J;
    public Integer A0K;
    public C0K4 A0L;
    public C0K4 A0M;
    public boolean A0N;
    public boolean A0O;
    public Capabilities A0P;
    public String A0Q;

    public static JZB A00(SIP sip) {
        return (JZB) sip.A0M.getValue();
    }

    public static final void A01(SIP sip) {
        if (sip.A0I != null) {
            int i = A09(sip) ? 2132032670 : 2132032697;
            String str = sip.A0Q;
            Context context = sip.getContext();
            if (C24750yX.areEqual(str, context.getString(i))) {
                return;
            }
            sip.A0Q = context.getString(i);
            A05(sip, (A09(sip) && !sip.A0O && sip.A0N) ? C0RG.A01 : C0RG.A0C);
        }
    }

    public static final void A05(SIP sip, Integer num) {
        String str;
        List listA07;
        sip.A0K = num;
        AnimatedHintsTextLayout animatedHintsTextLayout = sip.A0I;
        if (animatedHintsTextLayout == null || (str = sip.A0Q) == null) {
            return;
        }
        if (num.intValue() == 1) {
            C273418w.A0G(sip.A06);
            listA07 = C41113JcM.A00();
        } else {
            animatedHintsTextLayout.A05();
            listA07 = C24750yX.A07(str);
        }
        animatedHintsTextLayout.A06(listA07);
    }

    public static final void A08(SIP sip, boolean z) {
        sip.A0N = z;
        SeL seL = sip.A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "setSearchFocused");
        try {
            if (TV0.A04(tv0)) {
                AbstractC56224RyX.A16(c1ye, "setSearchFocused", atomicIntegerA15);
                try {
                    try {
                        RegularPowerUpSuggestedRow regularPowerUpSuggestedRow = tv0.A0E;
                        regularPowerUpSuggestedRow.A0D = z;
                        RegularPowerUpSuggestedRow.A00(regularPowerUpSuggestedRow);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (TV0.A01(tv0)) {
                AbstractC56224RyX.A1C(c1ye, "setSearchFocused", atomicIntegerA15);
                AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = tv0.A0B;
                avatarPowerUpSuggestedRow.A0G = z;
                AvatarPowerUpSuggestedRow.A00(avatarPowerUpSuggestedRow);
            }
            if (TV0.A06(tv0)) {
                AbstractC56224RyX.A10(c1ye, "setSearchFocused", atomicIntegerA15);
                StickerHintSuggestedRow stickerHintSuggestedRow = tv0.A0G;
                stickerHintSuggestedRow.A0B = z;
                StickerHintSuggestedRow.A00(stickerHintSuggestedRow);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    public static final boolean A09(SIP sip) {
        C180208df c180208df;
        Capabilities capabilities = sip.A0P;
        if (capabilities == null) {
            return false;
        }
        C146606sq c146606sq = (C146606sq) C273418w.A0D(sip.A05);
        TEZ tez = sip.A0D;
        return c146606sq.A05((tez == null || (c180208df = ((C136696ax) tez.A00.A08).A00.A0I) == null) ? null : c180208df.A01, capabilities);
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        super.A0c(migColorScheme);
        this.A0G = migColorScheme;
        SeL seL = this.A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "setColorScheme");
        try {
            try {
                if (TV0.A02(tv0)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow", "setColorScheme");
                    try {
                        GenAiSearchSuggestedRow genAiSearchSuggestedRow = tv0.A0C;
                        genAiSearchSuggestedRow.A0A = migColorScheme;
                        FbTextView fbTextView = genAiSearchSuggestedRow.A0C;
                        ECG.A1B(fbTextView, migColorScheme);
                        genAiSearchSuggestedRow.A0D.setTextColor(migColorScheme.B7L());
                        C42018Jtu c42018Jtu = genAiSearchSuggestedRow.A0E;
                        c42018Jtu.A0A(migColorScheme);
                        Context context = fbTextView.getContext();
                        int iAoq = migColorScheme.Aoq();
                        Resources resources = context.getResources();
                        C273418w.A0G(genAiSearchSuggestedRow.A04);
                        int dimensionPixelSize = resources.getDimensionPixelSize(C41576Jjs.A00() ? C01882._name_removed__res_0x7f19002a : 2132344937) - 1;
                        C24896BnB c24896BnB = new C24896BnB();
                        c24896BnB.A00 = iAoq;
                        c24896BnB.A01 = dimensionPixelSize;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        LithoView lithoViewA01 = LithoView.A01(context, c24896BnB);
                        ContentSearchResultsView contentSearchResultsView = (ContentSearchResultsView) c42018Jtu.A0H.A01();
                        contentSearchResultsView.A02.removeAllViews();
                        contentSearchResultsView.A02.addView(lithoViewA01);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (TV0.A00(tv0)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.avatar.AvatarSearchSuggestedRow", "setColorScheme");
                    AvatarSearchSuggestedRow avatarSearchSuggestedRow = tv0.A0A;
                    ECG.A1B(avatarSearchSuggestedRow.A08, migColorScheme);
                    avatarSearchSuggestedRow.A09.A0A(migColorScheme);
                    C18P.A18(c1ye);
                }
                if (TV0.A03(tv0)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.recentemoji.RecentEmojiSuggestedRow", "setColorScheme");
                    ECG.A1B(tv0.A0D.A04, migColorScheme);
                }
                if (TV0.A05(tv0)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow", "setColorScheme");
                    StickerSearchSuggestionRow stickerSearchSuggestionRow = tv0.A0F;
                    ECG.A1B(stickerSearchSuggestionRow.A05, migColorScheme);
                    stickerSearchSuggestionRow.A07.A0A(migColorScheme);
                }
                if (TV0.A04(tv0)) {
                    AbstractC56224RyX.A16(c1ye, "setColorScheme", atomicIntegerA15);
                    ECG.A1B(tv0.A0E.A0B, migColorScheme);
                }
                if (TV0.A01(tv0)) {
                    AbstractC56224RyX.A1C(c1ye, "setColorScheme", atomicIntegerA15);
                    ECG.A1B(tv0.A0B.A0E, migColorScheme);
                }
                if (TV0.A06(tv0)) {
                    AbstractC56224RyX.A10(c1ye, "setColorScheme", atomicIntegerA15);
                    StickerHintSuggestedRow stickerHintSuggestedRow = tv0.A0G;
                    ECG.A1B(stickerHintSuggestedRow.A07, migColorScheme);
                    stickerHintSuggestedRow.A09.A0A(migColorScheme);
                    C18P.A18(c1ye);
                }
                c1ye.A00();
                AbstractC165617oR.A11(this.A00, this.A0G.BHB());
                EditText editText = this.A01;
                if (editText != null) {
                    editText.setTextColor(this.A0G.B7S());
                    editText.setHintTextColor(this.A0G.B5o());
                    FbImageView fbImageView = this.A0J;
                    if (fbImageView != null) {
                        fbImageView.setImageDrawable(((C45761zk) C273418w.A0D(this.A08)).A0A(EnumC34131dQ.A4s, this.A0G.BCP()));
                        editText.setBackground(null);
                        FbLinearLayout fbLinearLayout = this.A0H;
                        if (fbLinearLayout != null) {
                            fbLinearLayout.setBackground(new C64X(getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001a), this.A0G.B7V()));
                        }
                    }
                }
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0d(boolean z) {
        this.A0O = z;
        SeL seL = this.A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        boolean z2 = !z;
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "setTrayExpanded");
        try {
            if (TV0.A04(tv0)) {
                AbstractC56224RyX.A16(c1ye, "setTrayExpanded", atomicIntegerA15);
                try {
                    try {
                        RegularPowerUpSuggestedRow regularPowerUpSuggestedRow = tv0.A0E;
                        regularPowerUpSuggestedRow.A0F = z2;
                        RegularPowerUpSuggestedRow.A00(regularPowerUpSuggestedRow);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (TV0.A01(tv0)) {
                AbstractC56224RyX.A1C(c1ye, "setTrayExpanded", atomicIntegerA15);
                AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = tv0.A0B;
                avatarPowerUpSuggestedRow.A0I = z2;
                AvatarPowerUpSuggestedRow.A00(avatarPowerUpSuggestedRow);
            }
            if (TV0.A06(tv0)) {
                AbstractC56224RyX.A10(c1ye, "setTrayExpanded", atomicIntegerA15);
                StickerHintSuggestedRow stickerHintSuggestedRow = tv0.A0G;
                stickerHintSuggestedRow.A0D = z2;
                StickerHintSuggestedRow.A00(stickerHintSuggestedRow);
                C18P.A18(c1ye);
            }
            c1ye.A00();
            Integer num = (A09(this) && !this.A0O && this.A0N) ? C0RG.A01 : C0RG.A0C;
            if (this.A0K != num) {
                A05(this, num);
            }
            if (z) {
                A08(this, false);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0i(Capabilities capabilities) {
        this.A0P = capabilities;
        SeL seL = this.A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "setCapabilities");
        try {
            try {
                if (TV0.A02(tv0)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow", "setCapabilities");
                    try {
                        GenAiSearchSuggestedRow genAiSearchSuggestedRow = tv0.A0C;
                        genAiSearchSuggestedRow.A0F = capabilities;
                        GenAiSearchSuggestedRow.A00(genAiSearchSuggestedRow);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (TV0.A05(tv0)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow", "setCapabilities");
                    StickerSearchSuggestionRow stickerSearchSuggestionRow = tv0.A0F;
                    if (capabilities != null) {
                        C42018Jtu c42018Jtu = stickerSearchSuggestionRow.A07;
                        if (((C146606sq) C273418w.A0D(stickerSearchSuggestionRow.A03)).A06(stickerSearchSuggestionRow.A04, capabilities)) {
                            ?? r1 = C18N.A1X(C146606sq.A00((C146606sq) C273418w.A0D(stickerSearchSuggestionRow.A03)), 36319566307278269L) ? 0 : 1;
                            c42018Jtu.A0T = AbstractC93754aD.A1U(r1, c42018Jtu.A0S ? 1 : 0);
                            c42018Jtu.A0S = r1;
                        }
                    }
                    C18P.A18(c1ye);
                }
                if (TV0.A04(tv0)) {
                    AbstractC56224RyX.A16(c1ye, "setCapabilities", atomicIntegerA15);
                    tv0.A0E.A0E = capabilities != null ? capabilities.A00(59) : false;
                    C18P.A18(c1ye);
                }
                if (TV0.A01(tv0)) {
                    AbstractC56224RyX.A1C(c1ye, "setCapabilities", atomicIntegerA15);
                    tv0.A0B.A0H = capabilities != null ? capabilities.A00(59) : false;
                }
                if (TV0.A06(tv0)) {
                    AbstractC56224RyX.A10(c1ye, "setCapabilities", atomicIntegerA15);
                    tv0.A0G.A0C = capabilities != null ? capabilities.A00(59) : false;
                    C18P.A18(c1ye);
                }
                c1ye.A00();
                A01(this);
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}
