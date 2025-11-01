package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import java.lang.ref.WeakReference;

/* renamed from: X.BxQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25488BxQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C52052Sj A02;
    public C52052Sj A03;
    public C52052Sj A04;
    public C52052Sj A05;
    public C52052Sj A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C23899BQc A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EA9 A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public WeakReference A0A;

    public C25488BxQ() {
        super("EmojiWithTextComposer");
    }

    public static void A05(C41681s6 c41681s6, Emoji emoji) {
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(emoji), "updateState:EmojiWithTextComposer.updateSelectedEmoji");
        }
    }

    public static final void A06(MigColorScheme migColorScheme, C93834aM c93834aM, String str, WeakReference weakReference) {
        View viewFindViewWithTag;
        View view = (View) weakReference.get();
        if (view == null || (viewFindViewWithTag = view.findViewWithTag("magic_word_composer_bar")) == null) {
            return;
        }
        c93834aM.A00(null, view, viewFindViewWithTag, migColorScheme, null, str, null, -1, 1, false);
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C24750yX.A0G(c41681s6, 0);
        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(AbstractC51872Rq.A04, "emoji_glyph_scale_change");
        c51932RwA00.A03(C2IU.A03);
        c51932RwA00.A05 = c41681s6.A0E(C25488BxQ.class, "EmojiWithTextComposer", 832808755);
        return c51932RwA00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -985632433:
                C1GF c1gf = c89744Gn.A00;
                C25488BxQ c25488BxQ = (C25488BxQ) c1gf.A01;
                C25577Byr c25577Byr = (C25577Byr) AbstractC165617oR.A0K(c1gf.A00);
                C0X0 c0x0 = c25488BxQ.A00;
                EA9 ea9 = c25488BxQ.A08;
                Emoji emoji = c25577Byr.A02;
                C18P.A1I(c0x0, ea9);
                CHG chg = MigBottomSheetDialogFragment.A00;
                String strA00 = emoji != null ? emoji.A00() : null;
                C29295DqK c29295DqK = C29295DqK.A00;
                Bundle bundleA0C = AbstractC22356AkH.A0C(c29295DqK, 1);
                bundleA0C.putString("selected_emoji", strA00);
                EmojiPickerBottomSheet emojiPickerBottomSheet = new EmojiPickerBottomSheet();
                emojiPickerBottomSheet.setArguments(bundleA0C);
                emojiPickerBottomSheet.A01 = c29295DqK;
                emojiPickerBottomSheet.A0x(c0x0, "magic_words_emoji_picker_fragment_tag");
                ea9.C2i();
                return null;
            case -237958660:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq = c1gf2.A01;
                C41681s6 c41681s6 = c1gf2.A00;
                C25488BxQ c25488BxQ2 = (C25488BxQ) c4aq;
                EA9 ea92 = c25488BxQ2.A08;
                MigColorScheme migColorScheme = c25488BxQ2.A09;
                WeakReference weakReference = c25488BxQ2.A0A;
                C24750yX.A0G(c41681s6, 0);
                C18Q.A0W(ea92, migColorScheme, weakReference);
                C93834aM c93834aM = (C93834aM) AbstractC165607oQ.A13(c41681s6.A0C, 67082);
                CPL cplCXR = ea92.CXR();
                if (!(cplCXR instanceof C1B)) {
                    if (cplCXR instanceof C1A) {
                        A06(migColorScheme, c93834aM, ((C1A) cplCXR).A00, weakReference);
                        return null;
                    }
                    return null;
                }
                A05(c41681s6, null);
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1795389604, "text_input_key");
                if (eventTrigger == null) {
                    return null;
                }
                AbstractC22361AkM.A1F(eventTrigger, "");
                return null;
            case -43946493:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                if (((C25577Byr) AbstractC165617oR.A0K(c41681s62)).A02 != null || c41681s62.A02 == null) {
                    return null;
                }
                c41681s62.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(true), 3), "updateState:EmojiWithTextComposer.updateEmojiGlyphScaledUp");
                return null;
            case 378110312:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf3.A01;
                C41681s6 c41681s63 = c1gf3.A00;
                String str = ((C27484Cvt) obj).A01;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                C25488BxQ c25488BxQ3 = (C25488BxQ) c4aq2;
                C25577Byr c25577Byr2 = (C25577Byr) AbstractC165617oR.A0K(c41681s63);
                C23899BQc c23899BQc = c25488BxQ3.A07;
                EA9 ea93 = c25488BxQ3.A08;
                int i = c25577Byr2.A00;
                AbstractC93764aE.A0k(1, str, c23899BQc, ea93);
                int iA00 = AbstractC26434CdP.A00(c23899BQc.A05.A01, str, zA1b);
                if (iA00 != i && c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC165627oS.A0W(Integer.valueOf(iA00), 1), "updateState:EmojiWithTextComposer.updateSubmitButtonState");
                }
                ea93.CZG(str);
                return null;
            case 378376578:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf4.A01;
                C41681s6 c41681s64 = c1gf4.A00;
                int i2 = ((JRT) obj).A00;
                C25488BxQ c25488BxQ4 = (C25488BxQ) c4aq3;
                C25577Byr c25577Byr3 = (C25577Byr) AbstractC165617oR.A0K(c41681s64);
                EA9 ea94 = c25488BxQ4.A08;
                MigColorScheme migColorScheme2 = c25488BxQ4.A09;
                WeakReference weakReference2 = c25488BxQ4.A0A;
                Emoji emoji2 = c25577Byr3.A02;
                int i3 = c25577Byr3.A00;
                InputMethodManager inputMethodManager = c25577Byr3.A01;
                AbstractC93764aE.A0k(2, ea94, migColorScheme2, weakReference2);
                C24750yX.A0G(inputMethodManager, 7);
                C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(c41681s64, 67082);
                if (i2 != 6 || inputMethodManager.isFullscreenMode()) {
                    z = false;
                } else {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            C93834aM c93834aM2 = (C93834aM) c271918dA0Q.get();
                            CPL cplCXR2 = ea94.CXR();
                            if (cplCXR2 instanceof C1B) {
                                A05(c41681s64, null);
                                C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s64, 1795389604, "text_input_key");
                                if (eventTrigger2 != null) {
                                    AbstractC22361AkM.A1F(eventTrigger2, "");
                                }
                            } else if (cplCXR2 instanceof C1A) {
                                A06(migColorScheme2, c93834aM2, ((C1A) cplCXR2).A00, weakReference2);
                            }
                        }
                        z = false;
                    } else if (emoji2 == null && c41681s64.A02 != null) {
                        c41681s64.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(true), 3), "updateState:EmojiWithTextComposer.updateEmojiGlyphScaledUp");
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            case 832808755:
                C41681s6 c41681s65 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s65, 0);
                if (c41681s65.A02 != null) {
                    c41681s65.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(false), 3), "updateState:EmojiWithTextComposer.updateEmojiGlyphScaledUp");
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String strA00;
        C89744Gn c89744GnA0E;
        C25577Byr c25577Byr = (C25577Byr) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C23899BQc c23899BQc = this.A07;
        MigColorScheme migColorScheme = this.A09;
        WeakReference weakReference = this.A0A;
        Emoji emoji = c25577Byr.A02;
        int i = c25577Byr.A00;
        boolean z = c25577Byr.A03;
        AbstractC22363AkO.A1U(fbUserSession, c23899BQc, migColorScheme, weakReference);
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC272018e.A07(contextA00, 67082);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        InterfaceC77103i2 interfaceC77103i2A0x = AbstractC165627oS.A0x();
        AbstractC152337Aq abstractC152337Aq = (AbstractC152337Aq) C272118f.A01(66291);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        AbstractC22353AkE.A1G(anonymousClass273A01, migColorScheme);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A28("android.widget.ImageView");
        if (emoji != null) {
            c2ggA05.A2T(interfaceC77103i2A0x.Alb(emoji, AbstractC81593qX.A04(C18N.A0F(contextA00), 24.0f)));
        } else {
            AbstractC165617oR.A16(c2ggA05, c23899BQc.A02, c45761zkA0O);
            AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
            c2ggA05.A0k(z ? 1.2f : 1.0f);
            c2ggA05.A2C("emoji_glyph_scale_change");
        }
        int iA04 = AbstractC81593qX.A04(C18N.A0F(contextA00), 48.0f);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(AbstractC22352AkD.A0E(c2ggA05));
        if (emoji == null || (strA00 = emoji.A00()) == null) {
            strA00 = c23899BQc.A08;
        }
        c26uA01.A2L(strA00);
        c26uA01.A0L();
        c26uA01.A1J(iA04);
        c26uA01.A19(iA04);
        c26uA01.A1Q(AbstractC50172Iv.A03(iA04 / 2.0f, migColorScheme.BCJ(), migColorScheme.AbE()));
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        c26uA01.A2V();
        c26uA01.A1z(AnonymousClass277.END, EnumC45451zD.A04.sizeRes);
        AbstractC22354AkF.A1H(c26uA01, c41681s6, C25488BxQ.class, "EmojiWithTextComposer", -985632433);
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s6);
        c24073BZuA06.A2X(migColorScheme);
        CharSequence charSequence = c23899BQc.A07;
        if (charSequence == null) {
            charSequence = "";
        }
        c24073BZuA06.A2Y(charSequence);
        c24073BZuA06.A2Z(c23899BQc.A09);
        c24073BZuA06.A01.A00 = 16;
        c24073BZuA06.A29("text_input_key");
        c24073BZuA06.A2A("text_input_key");
        c24073BZuA06.A2V(c41681s6.A0G(C25488BxQ.class, "EmojiWithTextComposer", AbstractC93744aC.A1a(AnonymousClass001.A1S(emoji)), 378110312));
        c24073BZuA06.A2a(c23899BQc.A0B);
        c24073BZuA06.A01.A02 = c23899BQc.A01;
        c24073BZuA06.A2T(abstractC152337Aq);
        c24073BZuA06.A01.A01 = c23899BQc.A00;
        c24073BZuA06.A01.A09 = c41681s6.A0E(C25488BxQ.class, "EmojiWithTextComposer", 378376578);
        c24073BZuA06.A2R(1);
        if (i != 1) {
            if (i == 2) {
                c24073BZuA06.A2W(EnumC25925CJx.A03);
                EnumC34131dQ enumC34131dQ = c23899BQc.A03;
                C24750yX.A0G(enumC34131dQ, 0);
                U9Q u9q = c23899BQc.A04;
                C24750yX.A0G(u9q, 0);
                c24073BZuA06.A01.A0G = new Cs8(enumC34131dQ, u9q, c23899BQc.A0A, true);
                c89744GnA0E = c41681s6.A0E(C25488BxQ.class, "EmojiWithTextComposer", -237958660);
            }
            c24073BZuA06.A0K();
            C25502Bxe c25502BxeA2N = c24073BZuA06.A2N();
            C24750yX.A0C(c25502BxeA2N);
            anonymousClass273A01.A2P(c25502BxeA2N);
            anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, EnumC45451zD.A03.sizeRes);
            EnumC45451zD enumC45451zD = EnumC45451zD.A07;
            anonymousClass273A01.A1O(enumC45451zD.sizeRes);
            anonymousClass273A01.A1M(enumC45451zD.sizeRes);
            anonymousClass273A01.A2R(c28u);
            anonymousClass273A01.A27("magic_word_composer_bar");
            return anonymousClass273A01.A00;
        }
        c24073BZuA06.A2W(EnumC25925CJx.A03);
        EnumC34131dQ enumC34131dQ2 = c23899BQc.A03;
        C24750yX.A0G(enumC34131dQ2, 0);
        c24073BZuA06.A01.A0G = new Cs8(enumC34131dQ2, EnumC45781zm.A0G, c23899BQc.A0A, true);
        c89744GnA0E = c41681s6.A0E(C25488BxQ.class, "EmojiWithTextComposer", -43946493);
        c24073BZuA06.A01.A07 = c89744GnA0E;
        c24073BZuA06.A0K();
        C25502Bxe c25502BxeA2N2 = c24073BZuA06.A2N();
        C24750yX.A0C(c25502BxeA2N2);
        anonymousClass273A01.A2P(c25502BxeA2N2);
        anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, EnumC45451zD.A03.sizeRes);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
        anonymousClass273A01.A1O(enumC45451zD2.sizeRes);
        anonymousClass273A01.A1M(enumC45451zD2.sizeRes);
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A27("magic_word_composer_bar");
        return anonymousClass273A01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25577Byr();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        switch (c52052Sj.A02) {
            case -2024464949:
                C41681s6 c41681s6 = c52052Sj.A00;
                C4BA c4ba = c52052Sj.A01;
                Emoji emoji = ((C26825CkA) obj).A00;
                Emoji emoji2 = ((C25577Byr) AbstractC165617oR.A0K(c41681s6)).A02;
                C23899BQc c23899BQc = ((C25488BxQ) c4ba).A07;
                int i = ((C25577Byr) AbstractC165617oR.A0K(c41681s6)).A00;
                C18O.A1L(emoji, 1, c23899BQc);
                C27140CpW c27140CpW = c23899BQc.A05;
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -727841488, "text_input_key");
                int iA00 = AbstractC26434CdP.A00(c27140CpW.A01, eventTrigger == null ? null : (CharSequence) AbstractC22361AkM.A0m(eventTrigger), true);
                if (emoji.equals(emoji2) || iA00 == i) {
                    if (!emoji.equals(emoji2)) {
                        A05(c41681s6, emoji);
                        return null;
                    }
                } else if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(AnonymousClass001.A1a(emoji, iA00), 2), "updateState:EmojiWithTextComposer.updateSelectedEmojiAndButtonState");
                    return null;
                }
                return null;
            case -1781741200:
                C41681s6 c41681s62 = c52052Sj.A00;
                C24750yX.A0G(c41681s62, 0);
                C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s62, 1609528372, "text_input_key");
                if (eventTrigger2 != null) {
                    AbstractC22352AkD.A1J(eventTrigger2, new Ca5());
                    return null;
                }
                return null;
            case -1370434174:
                C41681s6 c41681s63 = c52052Sj.A00;
                String str = ((C26824Ck9) obj).A00;
                C24750yX.A0I(c41681s63, str);
                C52052Sj eventTrigger3 = C1GB.getEventTrigger(c41681s63, 1795389604, "text_input_key");
                if (eventTrigger3 == null) {
                    return null;
                }
                AbstractC22361AkM.A1F(eventTrigger3, str);
                return null;
            case 253781501:
                C41681s6 c41681s64 = c52052Sj.A00;
                C4BA c4ba2 = c52052Sj.A01;
                String str2 = ((C26826CkB) obj).A00;
                C25488BxQ c25488BxQ = (C25488BxQ) c4ba2;
                MigColorScheme migColorScheme = c25488BxQ.A09;
                WeakReference weakReference = c25488BxQ.A0A;
                C24750yX.A0G(c41681s64, 0);
                C18Q.A0W(str2, migColorScheme, weakReference);
                A06(migColorScheme, (C93834aM) AbstractC165607oQ.A13(c41681s64.A0C, 67082), str2, weakReference);
                return null;
            case 1337103827:
                C41681s6 c41681s65 = c52052Sj.A00;
                C25488BxQ c25488BxQ2 = (C25488BxQ) c52052Sj.A01;
                Emoji emoji3 = ((C25577Byr) AbstractC165617oR.A0K(c41681s65)).A02;
                C23899BQc c23899BQc2 = c25488BxQ2.A07;
                int i2 = ((C25577Byr) AbstractC165617oR.A0K(c41681s65)).A00;
                C24750yX.A0G(c23899BQc2, 2);
                C27140CpW c27140CpW2 = c23899BQc2.A05;
                C52052Sj eventTrigger4 = C1GB.getEventTrigger(c41681s65, -727841488, "text_input_key");
                int iA002 = AbstractC26434CdP.A00(c27140CpW2.A01, eventTrigger4 == null ? null : (CharSequence) eventTrigger4.A00(new C167457sX(), new Object[0]), false);
                if (emoji3 != null) {
                    if (iA002 == i2) {
                        A05(c41681s65, null);
                        return null;
                    }
                    if (c41681s65.A02 != null) {
                        c41681s65.A0S(AbstractC22352AkD.A0U(AnonymousClass001.A1a(null, iA002), 2), "updateState:EmojiWithTextComposer.updateSelectedEmojiAndButtonState");
                        return null;
                    }
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A02, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A03, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A06, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A04, this, c44501xT);
        C52052Sj c52052Sj = this.A05;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25577Byr c25577Byr = (C25577Byr) abstractC64162vT;
        C23899BQc c23899BQc = this.A07;
        C18O.A1N(c41681s6, 0, c23899BQc);
        Object objA0m = AbstractC22356AkH.A0m(c41681s6, 131209);
        Emoji emoji = c23899BQc.A06;
        C27140CpW c27140CpW = c23899BQc.A05;
        int iA00 = AbstractC26434CdP.A00(c27140CpW.A01, c23899BQc.A07, AnonymousClass001.A1S(emoji));
        c25577Byr.A02 = emoji;
        c25577Byr.A00 = iA00;
        c25577Byr.A03 = false;
        c25577Byr.A01 = (InputMethodManager) objA0m;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A07, this.A01, this.A00, C18N.A0g(), this.A08, this.A0A};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
