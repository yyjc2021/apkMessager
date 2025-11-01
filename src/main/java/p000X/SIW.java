package p000X;

import android.content.Context;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.expandablecomponent.ExpandableBottomSheetContainer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.genai.GenAiSearchSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.recentemoji.RecentEmojiSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.regularpowerup.RegularPowerUpSuggestedRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.sticker.StickerSearchSuggestionRow;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.stickerhint.StickerHintSuggestedRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.facebook.systrace.Systrace;
import com.facebook.widget.FbImageView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SIW extends AbstractC42536KBi {
    public C0X0 A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public AbstractC90674Kz A03;
    public C273418w A04;
    public C273418w A05;
    public C136706ay A06;
    public C37512Hs7 A07;
    public J54 A08;
    public InterfaceC161457h9 A09;
    public EBB A0A;
    public C0K4 A0B;
    public MigColorScheme A0C;

    private final void A00(FbUserSession fbUserSession) {
        if (this.A07 == null) {
            if (this.A0C == null) {
                this.A0C = this.A06.A00.A0P.B0P();
            }
            this.A07 = ((HTL) C273418w.A0D(this.A05)).A0J(fbUserSession, this.A0C);
        }
    }

    /* JADX WARN: Type inference failed for: r13v8, types: [boolean, int] */
    @Override // p000X.AbstractC42536KBi
    public /* bridge */ /* synthetic */ View A01(ViewGroup viewGroup) {
        String str;
        List listA1H;
        long j;
        C24750yX.A0G(viewGroup, 0);
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        SIP sip = new SIP(contextA0B, null, 0);
        sip.A05 = C273518x.A00(68452);
        sip.A06 = C273318u.A00(115517);
        sip.A09 = C273318u.A00(68078);
        sip.A04 = C273318u.A00(67370);
        sip.A03 = C273518x.A00(67365);
        sip.A0B = C273318u.A00(69268);
        sip.A0A = C273318u.A01(contextA0B, 131906);
        sip.A07 = C273518x.A00(16587);
        sip.A08 = C273518x.A00(16710);
        sip.A0C = new C58954Tfd(sip);
        sip.A0K = C0RG.A00;
        sip.A0O = true;
        sip.A0G = LightColorScheme.A00();
        Integer num = C0RG.A0C;
        sip.A0L = AnonymousClass016.A00(num, new C22386Akm(sip, 16));
        sip.A0M = AnonymousClass016.A00(num, new C22386Akm(sip, 17));
        sip.A0E = new TFW(sip);
        View viewInflate = LayoutInflater.from(contextA0B).inflate(C01932._name_removed__res_0x7f1e076e, (ViewGroup) sip, false);
        sip.A00 = viewInflate;
        sip.A0Z(viewInflate, null);
        C42529KBb c42529KBb = new C42529KBb(sip, 2);
        ExpandableBottomSheetContainer expandableBottomSheetContainer = ((AbstractC39182Ii6) sip).A04;
        if (expandableBottomSheetContainer != null) {
            expandableBottomSheetContainer.A01 = c42529KBb;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A02;
        C0X0 c0x0 = this.A00;
        LifecycleOwner lifecycleOwner = this.A01;
        AbstractC90674Kz abstractC90674Kz = this.A03;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c0x0, 1);
        C18O.A1L(lifecycleOwner, 2, abstractC90674Kz);
        FbLinearLayout fbLinearLayout = (FbLinearLayout) AbstractC07540Bh.A02(sip, R.id._name_removed__res_0x7f0b13c9);
        sip.A0H = fbLinearLayout;
        if (fbLinearLayout != null) {
            fbLinearLayout.setVisibility(0);
            sip.A0I = (AnimatedHintsTextLayout) AbstractC07540Bh.A02(sip, R.id._name_removed__res_0x7f0b0113);
            sip.A01 = (EditText) AbstractC07540Bh.A02(sip, R.id._name_removed__res_0x7f0b15dd);
            sip.A0J = (FbImageView) AbstractC07540Bh.A02(sip, R.id._name_removed__res_0x7f0b13d6);
            EditText editText = sip.A01;
            if (editText != null) {
                editText.setVisibility(0);
                editText.setTypeface(C2I4.A04.A00(AbstractC93734aB.A0B(sip)));
            }
        }
        sip.A02 = fbUserSession;
        TA9 ta9 = (TA9) C1Y5.A00("com_facebook_messaging_suggestedkeyboard_plugins_interfaces_suggestionrow_SuggestedRowInterfaceSpec", "All", new Object[]{sip.getContext(), fbUserSession, sip.A0E, new C22386Akm(sip, 15), c0x0, lifecycleOwner, abstractC90674Kz, sip.A01});
        SeL seL = new SeL();
        seL.A00 = ta9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sip.A0F = seL;
        ViewGroup viewGroup2 = (ViewGroup) AbstractC07540Bh.A02(sip, R.id._name_removed__res_0x7f0b15de);
        if (sip.A02 != null) {
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
            int iAxI = (int) mobileConfigUnsafeContext.AxI(36602643305011577L);
            int iAxI2 = (int) mobileConfigUnsafeContext.AxI(36602643304946040L);
            int iAxI3 = (int) mobileConfigUnsafeContext.AxI(36602643305077114L);
            int iAxI4 = (int) mobileConfigUnsafeContext.AxI(36602643305142651L);
            int iAxI5 = (int) mobileConfigUnsafeContext.AxI(36602643305208188L);
            int iAxI6 = (int) mobileConfigUnsafeContext.AxI(36602643305273725L);
            int iAxI7 = (int) mobileConfigUnsafeContext.AxI(36602643305339262L);
            String strA00 = AbstractC165597oP.A00(702);
            C03R c03rA0y = C18O.A0y(strA00, iAxI3);
            C03R c03rA0y2 = C18O.A0y("gen_ai_search", iAxI2);
            C03R c03rA0y3 = C18O.A0y("avatar", iAxI);
            String strA002 = C18M.A00(582);
            List listA0s = AbstractC12100Xa.A0s(AbstractC16250gj.A1H(c03rA0y, c03rA0y2, c03rA0y3, C18O.A0y(strA002, iAxI4), C18O.A0y("regular_power_ups", iAxI5), C18O.A0y("avatar_power_ups", iAxI6), C18O.A0y("sticker_hint", iAxI7)), new C56262RzE(8));
            ArrayList arrayListA1R = AnonymousClass177.A1R(listA0s);
            Iterator it = listA0s.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((C03R) it.next()).first);
            }
            Set setA0x = AbstractC12100Xa.A0x(arrayListA1R);
            SeL seL2 = sip.A0F;
            if (seL2 == null) {
                str = "suggestionRows";
            } else {
                TV0 tv0 = seL2.A00.A00;
                String[] strArr = tv0.A0I;
                if (strArr == null) {
                    int i = tv0.A00;
                    int i2 = i;
                    if (i == -1) {
                        ?? A1N = AnonymousClass001.A1N(TV0.A02(tv0) ? 1 : 0);
                        int i3 = A1N;
                        if (TV0.A00(tv0)) {
                            i3 = A1N + 1;
                        }
                        int i4 = i3;
                        if (TV0.A03(tv0)) {
                            i4 = i3 + 1;
                        }
                        int i5 = i4;
                        if (TV0.A05(tv0)) {
                            i5 = i4 + 1;
                        }
                        int i6 = i5;
                        if (TV0.A04(tv0)) {
                            i6 = i5 + 1;
                        }
                        int i7 = i6;
                        if (TV0.A01(tv0)) {
                            i7 = i6 + 1;
                        }
                        int i8 = i7;
                        if (TV0.A06(tv0)) {
                            i8 = i7 + 1;
                        }
                        tv0.A00 = i8;
                        i2 = i8;
                    }
                    strArr = new String[i2];
                    int i9 = 0;
                    if (TV0.A02(tv0)) {
                        strArr[0] = "gen_ai_search";
                        i9 = 1;
                    }
                    if (TV0.A00(tv0)) {
                        strArr[i9] = "avatar";
                        i9++;
                    }
                    if (TV0.A03(tv0)) {
                        strArr[i9] = strA00;
                        i9++;
                    }
                    if (TV0.A05(tv0)) {
                        strArr[i9] = strA002;
                        i9++;
                    }
                    if (TV0.A04(tv0)) {
                        strArr[i9] = "regular_power_ups";
                        i9++;
                    }
                    if (TV0.A01(tv0)) {
                        strArr[i9] = "avatar_power_ups";
                        i9++;
                    }
                    if (TV0.A06(tv0)) {
                        strArr[i9] = "sticker_hint";
                    }
                    tv0.A0I = strArr;
                }
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (String str2 : strArr) {
                    if (!setA0x.contains(str2)) {
                        arrayListA0t.add(str2);
                    }
                }
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                arrayListA0t2.addAll(arrayListA1R);
                arrayListA0t2.addAll(arrayListA0t);
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it2 = arrayListA0t2.iterator();
                while (true) {
                    str = "suggestionRows";
                    if (it2.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it2);
                        SeL seL3 = sip.A0F;
                        if (seL3 == null) {
                            break;
                        }
                        TV0 tv02 = seL3.A00.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = tv02.A08;
                        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "createViews");
                        try {
                            if (strA0h.equals("gen_ai_search") && TV0.A02(tv02)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow", "createViews");
                                try {
                                    try {
                                        GenAiSearchSuggestedRow genAiSearchSuggestedRow = tv02.A0C;
                                        listA1H = AbstractC16250gj.A1H(genAiSearchSuggestedRow.A01, genAiSearchSuggestedRow.A02);
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                }
                            } else if (strA0h.equals("avatar") && TV0.A00(tv02)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.avatar.AvatarSearchSuggestedRow", "createViews");
                                AvatarSearchSuggestedRow avatarSearchSuggestedRow = tv02.A0A;
                                listA1H = AbstractC16250gj.A1H(avatarSearchSuggestedRow.A08, avatarSearchSuggestedRow.A02);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (strA0h.equals(strA00) && TV0.A03(tv02)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.recentemoji.RecentEmojiSuggestedRow", "createViews");
                                RecentEmojiSuggestedRow recentEmojiSuggestedRow = tv02.A0D;
                                listA1H = AbstractC16250gj.A1H(recentEmojiSuggestedRow.A04, recentEmojiSuggestedRow.A03);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (strA0h.equals(strA002) && TV0.A05(tv02)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow", "createViews");
                                StickerSearchSuggestionRow stickerSearchSuggestionRow = tv02.A0F;
                                listA1H = AbstractC16250gj.A1H(stickerSearchSuggestionRow.A05, stickerSearchSuggestionRow.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (strA0h.equals("regular_power_ups") && TV0.A04(tv02)) {
                                AbstractC56224RyX.A16(c1ye, "createViews", atomicIntegerA15);
                                RegularPowerUpSuggestedRow regularPowerUpSuggestedRow = tv02.A0E;
                                listA1H = AbstractC16250gj.A1H(regularPowerUpSuggestedRow.A0B, regularPowerUpSuggestedRow.A07);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (strA0h.equals("avatar_power_ups") && TV0.A01(tv02)) {
                                AbstractC56224RyX.A1C(c1ye, "createViews", atomicIntegerA15);
                                AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = tv02.A0B;
                                listA1H = AbstractC16250gj.A1H(avatarPowerUpSuggestedRow.A0E, avatarPowerUpSuggestedRow.A0A);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else if (strA0h.equals("sticker_hint") && TV0.A06(tv02)) {
                                AbstractC56224RyX.A10(c1ye, "createViews", atomicIntegerA15);
                                StickerHintSuggestedRow stickerHintSuggestedRow = tv02.A0G;
                                listA1H = AbstractC16250gj.A1H(stickerHintSuggestedRow.A07, stickerHintSuggestedRow.A01);
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, 820237276);
                                }
                            } else {
                                c1ye.A00();
                                listA1H = C17700kr.A00;
                            }
                            AbstractC11850Vz.A05(listA1H, arrayListA0t3);
                        } finally {
                        }
                    } else {
                        Iterator it3 = arrayListA0t3.iterator();
                        while (it3.hasNext()) {
                            viewGroup2.addView((View) it3.next());
                        }
                        SeL seL4 = sip.A0F;
                        if (seL4 != null) {
                            TV0 tv03 = seL4.A00.A00;
                            AtomicInteger atomicIntegerA152 = C18N.A15();
                            C1YE c1ye2 = tv03.A08;
                            c1ye2.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "onInit");
                            try {
                                if (TV0.A02(tv03)) {
                                    atomicIntegerA152.getAndIncrement();
                                    c1ye2.A04("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow", "onInit");
                                    try {
                                        try {
                                            GenAiSearchSuggestedRow genAiSearchSuggestedRow2 = tv03.A0C;
                                            C0X0 c0x02 = tv03.A03;
                                            LifecycleOwner lifecycleOwner2 = tv03.A04;
                                            C24750yX.A0G(c0x02, 0);
                                            C24750yX.A0G(lifecycleOwner2, 1);
                                            C42018Jtu c42018Jtu = genAiSearchSuggestedRow2.A0E;
                                            C59167TjV c59167TjV = genAiSearchSuggestedRow2.A0B;
                                            C37529HsO c37529HsO = ((ContentSearchResultsView) c42018Jtu.A0H.A01()).A07;
                                            if (c37529HsO != null) {
                                                c37529HsO.A08 = c59167TjV;
                                            }
                                            c42018Jtu.A08(c0x02);
                                            c42018Jtu.A09(lifecycleOwner2);
                                            C18P.A18(c1ye2);
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                    } finally {
                                    }
                                }
                                if (TV0.A00(tv03)) {
                                    atomicIntegerA152.getAndIncrement();
                                    c1ye2.A04("messaging.suggestedkeyboard.core.composer.rows.avatar.AvatarSearchSuggestedRow", "onInit");
                                    AvatarSearchSuggestedRow avatarSearchSuggestedRow2 = tv03.A0A;
                                    C0X0 c0x03 = tv03.A03;
                                    LifecycleOwner lifecycleOwner3 = tv03.A04;
                                    C24750yX.A0G(c0x03, 0);
                                    C24750yX.A0G(lifecycleOwner3, 1);
                                    C42018Jtu c42018Jtu2 = avatarSearchSuggestedRow2.A09;
                                    c42018Jtu2.A08(c0x03);
                                    c42018Jtu2.A09(lifecycleOwner3);
                                    ((AvatarConfigRepository) C273418w.A0D(avatarSearchSuggestedRow2.A04)).A02(new C58914Teu(avatarSearchSuggestedRow2));
                                    if (((C208469vO) AbstractC272018e.A05(68508)).A00(avatarSearchSuggestedRow2.A01, avatarSearchSuggestedRow2.A03)) {
                                        AbstractC26291Cb0.A00(c0x03);
                                    }
                                }
                                if (TV0.A05(tv03)) {
                                    atomicIntegerA152.getAndIncrement();
                                    c1ye2.A04("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow", "onInit");
                                    StickerSearchSuggestionRow stickerSearchSuggestionRow2 = tv03.A0F;
                                    C0X0 c0x04 = tv03.A03;
                                    LifecycleOwner lifecycleOwner4 = tv03.A04;
                                    C24750yX.A0G(c0x04, 0);
                                    C24750yX.A0G(lifecycleOwner4, 1);
                                    C42018Jtu c42018Jtu3 = stickerSearchSuggestionRow2.A07;
                                    c42018Jtu3.A08(c0x04);
                                    c42018Jtu3.A09(lifecycleOwner4);
                                    C59167TjV c59167TjV2 = new C59167TjV(stickerSearchSuggestionRow2, 1);
                                    C37529HsO c37529HsO2 = ((ContentSearchResultsView) c42018Jtu3.A0H.A01()).A07;
                                    if (c37529HsO2 != null) {
                                        c37529HsO2.A08 = c59167TjV2;
                                    }
                                }
                                if (TV0.A01(tv03)) {
                                    AbstractC56224RyX.A1C(c1ye2, "onInit", atomicIntegerA152);
                                    AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow2 = tv03.A0B;
                                    AbstractC42681u7.A02(null, AbstractC43031uk.A05(false), new C22556Anb(avatarPowerUpSuggestedRow2, null, 25), AbstractC43061un.A00(avatarPowerUpSuggestedRow2.A01, AbstractC43031uk.A01()), 2);
                                }
                                if (TV0.A06(tv03)) {
                                    AbstractC56224RyX.A10(c1ye2, "onInit", atomicIntegerA152);
                                    StickerHintSuggestedRow stickerHintSuggestedRow2 = tv03.A0G;
                                    C0X0 c0x05 = tv03.A03;
                                    LifecycleOwner lifecycleOwner5 = tv03.A04;
                                    C24750yX.A0G(c0x05, 0);
                                    C24750yX.A0G(lifecycleOwner5, 1);
                                    C42018Jtu c42018Jtu4 = stickerHintSuggestedRow2.A09;
                                    c42018Jtu4.A08(c0x05);
                                    c42018Jtu4.A09(lifecycleOwner5);
                                    AbstractC42681u7.A02(null, AbstractC43031uk.A05(false), new C22411AlB(stickerHintSuggestedRow2, null, 38), AbstractC43061un.A00(lifecycleOwner5, AbstractC43031uk.A01()), 2);
                                }
                                c1ye2.A00();
                                SIP.A01(sip);
                                C34331dm c34331dm = (C34331dm) C273418w.A0D(sip.A03);
                                FbUserSession fbUserSession2 = sip.A02;
                                if (fbUserSession2 != null) {
                                    if (c34331dm.A03(fbUserSession2, 15) && C18N.A1X(AbstractC93744aC.A0L(((C136276a9) C273418w.A0D(sip.A09)).A00), 36313531877104913L)) {
                                        ((MobileConfigUnsafeContext) AbstractC93744aC.A0L(((C136276a9) C273418w.A0D(sip.A09)).A00)).AcD(C1DO.A0A, 36313531877235986L);
                                    }
                                    sip.A0c(LightColorScheme.A00());
                                    C180208df c180208df = ((C136696ax) this.A09).A00.A0I;
                                    sip.A0i(c180208df != null ? c180208df.A04 : null);
                                    A00(fbUserSession);
                                    C273418w.A0G(sip.A04);
                                    if (sip.A02 != null) {
                                        ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314889086706732L);
                                        return sip;
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                }
            }
        } else {
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean Bqr() {
        View view = super.A00;
        if (view != null) {
            return ((AbstractC39182Ii6) view).A0f();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CAw() {
        ThreadKey threadKey;
        Editable text;
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        SIP sip = (SIP) view;
        SeL seL = sip.A0F;
        String string = null;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "onKeyboardClosed");
        try {
            if (TV0.A01(tv0)) {
                AbstractC56224RyX.A1C(c1ye, "onKeyboardClosed", atomicIntegerA15);
                try {
                    try {
                        ((A24) C273418w.A0D(tv0.A0B.A04)).A01(C9WY.A00);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            c1ye.A00();
            JZB jzbA00 = SIP.A00(sip);
            TEZ tez = sip.A0D;
            if (tez != null) {
                C180208df c180208df = ((C136696ax) tez.A00.A08).A00.A0I;
                threadKey = c180208df != null ? c180208df.A01 : null;
            } else {
                threadKey = null;
            }
            EditText editText = sip.A01;
            if (editText != null && (text = editText.getText()) != null) {
                string = text.toString();
            }
            if (string == null) {
                string = "";
            }
            ((C41792Jnf) C273418w.A0D(jzbA00.A02)).A05(true, string);
            C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(jzbA00.A03);
            if (!C41620Jka.A01(c41620Jka)) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(504));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f("creation_session_id", c41620Jka.A03);
                    c62112rgA0A.A6X("thread_id", Long.valueOf(C41620Jka.A00(threadKey, c41620Jka)));
                    c62112rgA0A.Beo();
                }
            }
            C41620Jka c41620Jka2 = (C41620Jka) C273418w.A0D(jzbA00.A03);
            c41620Jka2.A03 = "";
            c41620Jka2.A04.clear();
            EditText editText2 = sip.A01;
            if (editText2 != null) {
                editText2.setText("");
            }
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB2(ParcelableSecondaryData parcelableSecondaryData) {
        String str;
        Capabilities capabilities;
        C180208df c180208df;
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        SIP sip = (SIP) view;
        TEZ tez = sip.A0D;
        ThreadKey threadKey = null;
        if (tez != null) {
            str = ((OneLineComposerView) ((C136686aw) tez.A00.A07).A00).A0Z.A0P.A01().A00;
            if (str == null) {
                str = "";
            }
        } else {
            str = null;
        }
        JZB jzbA00 = SIP.A00(sip);
        TEZ tez2 = sip.A0D;
        if (tez2 != null && (c180208df = ((C136696ax) tez2.A00.A08).A00.A0I) != null) {
            threadKey = c180208df.A01;
        }
        boolean zA00 = AbstractC31971Xk.A00(sip.getContext());
        boolean zA1S = AnonymousClass001.A1S(str);
        ((C41792Jnf) C273418w.A0D(jzbA00.A02)).A04(true);
        ((C41620Jka) C273418w.A0D(jzbA00.A03)).A03 = C18P.A0i();
        C41620Jka c41620Jka = (C41620Jka) C273418w.A0D(jzbA00.A03);
        if (!C41620Jka.A01(c41620Jka)) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(505));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("creation_session_id", c41620Jka.A03);
                c62112rgA0A.A0G(AbstractC93724aA.A00(89));
                c62112rgA0A.A69(AbstractC93724aA.A00(415), Integer.valueOf(zA1S ? 5 : 0));
                c62112rgA0A.A5N(AbstractC93724aA.A00(370), Boolean.valueOf(zA00));
                c62112rgA0A.A6X("thread_id", Long.valueOf(C41620Jka.A00(threadKey, c41620Jka)));
                c62112rgA0A.Beo();
            }
        }
        C37512Hs7 c37512Hs7 = this.A07;
        if (c37512Hs7 != null) {
            c37512Hs7.A09 = AbstractC40546JIn.A00;
            c37512Hs7.A07();
        }
        C37512Hs7 c37512Hs72 = this.A07;
        if (c37512Hs72 != null) {
            c37512Hs72.A07();
        }
        C180208df c180208df2 = ((C136696ax) this.A09).A00.A0I;
        if (c180208df2 == null || (capabilities = c180208df2.A04) == null || !capabilities.A00(149)) {
            return;
        }
        C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
        EBB ebb = this.A0A;
        ebb.Bjc(EnumC147206tq.A03);
        ebb.Bjc(c146606sq.A03() ? EnumC147206tq.A04 : EnumC147206tq.A05);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CB7() {
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        SeL seL = ((SIP) view).A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "onKeyboardShown");
        try {
            if (TV0.A02(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow", "onKeyboardShown");
                try {
                    try {
                        GenAiSearchSuggestedRow genAiSearchSuggestedRow = tv0.A0C;
                        genAiSearchSuggestedRow.A0H = true;
                        if (genAiSearchSuggestedRow.A0I) {
                            genAiSearchSuggestedRow.A0E.A07();
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } finally {
                    C18P.A18(c1ye);
                }
            }
            if (TV0.A00(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.avatar.AvatarSearchSuggestedRow", "onKeyboardShown");
                tv0.A0A.A09.A07();
                C18P.A18(c1ye);
            }
            if (TV0.A03(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.recentemoji.RecentEmojiSuggestedRow", "onKeyboardShown");
                RecentEmojiSuggestedRow.A00(tv0.A0D);
                C18P.A18(c1ye);
            }
            if (TV0.A05(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow", "onKeyboardShown");
                tv0.A0F.A07.A07();
                C18P.A18(c1ye);
            }
            if (TV0.A04(tv0)) {
                AbstractC56224RyX.A16(c1ye, "onKeyboardShown", atomicIntegerA15);
                RegularPowerUpSuggestedRow regularPowerUpSuggestedRow = tv0.A0E;
                String strA0r = AbstractC93744aC.A0r((String) regularPowerUpSuggestedRow.A0C.invoke());
                if (!AbstractC18130li.A0Q(strA0r)) {
                    D3Z d3z = regularPowerUpSuggestedRow.A09;
                    C24750yX.A0G(strA0r, 0);
                    d3z.A03 = strA0r;
                    D3Z.A00(d3z);
                }
                RegularPowerUpSuggestedRow.A00(regularPowerUpSuggestedRow);
                C18P.A18(c1ye);
            }
            if (TV0.A01(tv0)) {
                AbstractC56224RyX.A1C(c1ye, "onKeyboardShown", atomicIntegerA15);
                AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = tv0.A0B;
                String strA0r2 = AbstractC93744aC.A0r((String) avatarPowerUpSuggestedRow.A0F.invoke());
                if (!AbstractC18130li.A0Q(strA0r2)) {
                    D3Z d3z2 = avatarPowerUpSuggestedRow.A0C;
                    C24750yX.A0G(strA0r2, 0);
                    d3z2.A03 = strA0r2;
                    D3Z.A00(d3z2);
                }
                AvatarPowerUpSuggestedRow.A00(avatarPowerUpSuggestedRow);
                if (((AvatarConfigRepository) C273418w.A0D(avatarPowerUpSuggestedRow.A03)).A00 != null && avatarPowerUpSuggestedRow.A0C.A04.isEmpty()) {
                    A24 a24 = (A24) C273418w.A0D(avatarPowerUpSuggestedRow.A04);
                    C273418w.A0G(((CXW) C273418w.A0D(avatarPowerUpSuggestedRow.A05)).A00);
                    C1BN.A0A();
                    a24.A02(false, C18N.A1X(C1CO.A08(), 36320322221064429L));
                }
            }
            if (TV0.A06(tv0)) {
                AbstractC56224RyX.A10(c1ye, "onKeyboardShown", atomicIntegerA15);
                StickerHintSuggestedRow stickerHintSuggestedRow = tv0.A0G;
                if (stickerHintSuggestedRow.A0C) {
                    C42018Jtu c42018Jtu = stickerHintSuggestedRow.A09;
                    c42018Jtu.A0O = (List) ((StickerSuggestionsController) C273418w.A0D(stickerHintSuggestedRow.A04)).A01.A01;
                    c42018Jtu.A07();
                }
                StickerHintSuggestedRow.A00(stickerHintSuggestedRow);
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void CxQ(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        this.A0C = migColorScheme;
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        ((AbstractC39182Ii6) view).A0c(migColorScheme);
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 0);
        MigColorScheme migColorSchemeB0P = interfaceC187048r6.B0P();
        C24750yX.A0C(migColorSchemeB0P);
        CxQ(migColorSchemeB0P);
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0O();
        }
        SeL seL = ((SIP) view).A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "setThreadViewTheme");
        try {
            try {
                if (TV0.A04(tv0)) {
                    AbstractC56224RyX.A16(c1ye, "setThreadViewTheme", atomicIntegerA15);
                    try {
                        D3Z d3z = tv0.A0E.A09;
                        d3z.A01 = interfaceC187048r6;
                        D3Z.A00(d3z);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (TV0.A01(tv0)) {
                    AbstractC56224RyX.A1C(c1ye, "setThreadViewTheme", atomicIntegerA15);
                    D3Z d3z2 = tv0.A0B.A0C;
                    d3z2.A01 = interfaceC187048r6;
                    D3Z.A00(d3z2);
                    C18P.A18(c1ye);
                }
            } finally {
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public boolean D84() {
        if (super.A00 != null) {
            return !((AbstractC39182Ii6) r0).A0g();
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.AbstractC42536KBi, p000X.InterfaceC164997nA
    public void DJT(C180208df c180208df) {
        A00(this.A02);
        if (this.A08 == null) {
            J54 j54A0K = ((HTL) C273418w.A0D(this.A04)).A0K(this.A02, new C58952Tfb(this), this.A09);
            this.A08 = j54A0K;
            C37512Hs7 c37512Hs7 = this.A07;
            if (c37512Hs7 != null) {
                c37512Hs7.A04 = j54A0K;
            }
        }
        C37512Hs7 c37512Hs72 = this.A07;
        if (c37512Hs72 != null) {
            c37512Hs72.A0J(AbstractC12100Xa.A0m(((C137006bS) this.A0B.getValue()).A00()));
        }
        View view = super.A00;
        if (view == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ((SIP) view).A0i(c180208df != null ? c180208df.A04 : null);
        View view2 = super.A00;
        if (view2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        SIP sip = (SIP) view2;
        ThreadKey threadKey = c180208df != null ? c180208df.A01 : null;
        SeL seL = sip.A0F;
        if (seL == null) {
            C24750yX.A0O("suggestionRows");
            throw C0RU.createAndThrow();
        }
        TV0 tv0 = seL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tv0.A08;
        c1ye.A05("messaging.suggestedkeyboard.suggestionrow.SuggestedRowInterfaceSpec", "setThreadKey");
        try {
            if (TV0.A02(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.genai.GenAiSearchSuggestedRow", "setThreadKey");
                try {
                    try {
                        GenAiSearchSuggestedRow genAiSearchSuggestedRow = tv0.A0C;
                        genAiSearchSuggestedRow.A07 = threadKey;
                        GenAiSearchSuggestedRow.A00(genAiSearchSuggestedRow);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (TV0.A00(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.avatar.AvatarSearchSuggestedRow", "setThreadKey");
                tv0.A0A.A05 = threadKey;
                C18P.A18(c1ye);
            }
            if (TV0.A05(tv0)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.composer.rows.sticker.StickerSearchSuggestionRow", "setThreadKey");
                tv0.A0F.A04 = threadKey;
                C18P.A18(c1ye);
            }
            if (TV0.A04(tv0)) {
                AbstractC56224RyX.A16(c1ye, "setThreadKey", atomicIntegerA15);
                tv0.A0E.A08 = threadKey;
                C18P.A18(c1ye);
            }
            if (TV0.A01(tv0)) {
                AbstractC56224RyX.A1C(c1ye, "setThreadKey", atomicIntegerA15);
                tv0.A0B.A0B = threadKey;
            }
            if (TV0.A06(tv0)) {
                AbstractC56224RyX.A10(c1ye, "setThreadKey", atomicIntegerA15);
                tv0.A0G.A05 = threadKey;
                C18P.A18(c1ye);
            }
        } finally {
            c1ye.A00();
        }
    }
}
