package p000X;

import android.content.Context;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.Patterns;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.matchedmessage.MessageMatchRange;
import com.facebook.xapp.messaging.mentions.model.TextMentionRange;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.8sr */
/* loaded from: classes5.dex */
public abstract class AbstractC187958sr {
    public final AbstractC187088rA A01(Capabilities capabilities, AbstractC187088rA abstractC187088rA) {
        String str;
        C24750yX.A0G(abstractC187088rA, 0);
        C24750yX.A0G(capabilities, 1);
        if (abstractC187088rA instanceof C5W2) {
            str = ((C5W2) abstractC187088rA).A03;
        } else {
            if (!(abstractC187088rA instanceof C113955Wf)) {
                if (abstractC187088rA instanceof C130856Dp) {
                    str = ((C130856Dp) abstractC187088rA).A02;
                }
                return abstractC187088rA;
            }
            str = ((C113955Wf) abstractC187088rA).A0C;
        }
        if (str != null) {
            return A02(capabilities, abstractC187088rA, str);
        }
        return abstractC187088rA;
    }

    public AbstractC187088rA A02(Capabilities capabilities, AbstractC187088rA abstractC187088rA, String str) {
        C24750yX.A0G(abstractC187088rA, 0);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(capabilities, 2);
        C130956Dz c130956DzA03 = A03(capabilities, abstractC187088rA, str);
        if (c130956DzA03 == null) {
            return abstractC187088rA;
        }
        AbstractC187598s8 abstractC187598s8A05 = abstractC187088rA.A05();
        abstractC187598s8A05.A01(C130946Dy.A00, c130956DzA03);
        InterfaceC164647mX interfaceC164647mXA00 = abstractC187598s8A05.A00();
        if (interfaceC164647mXA00 != null) {
            return (AbstractC187088rA) interfaceC164647mXA00;
        }
        C24750yX.A0K(interfaceC164647mXA00, "null cannot be cast to non-null type T of com.facebook.xapp.messaging.threadview.renderer.text.TextSpannableManager.addMessageSpannable");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0215  */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.03L] */
    /* JADX WARN: Type inference failed for: r0v87, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.text.Spannable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v2, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r14v3, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.text.Spannable, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C130956Dz A03(Capabilities capabilities, AbstractC187088rA abstractC187088rA, String str) {
        ?? spannableString;
        C186288pk c186288pk;
        CharSequence charSequenceA0r;
        CharSequence charSequenceA0r2;
        Spannable spannableA13;
        Spannable spannableNewSpannable;
        C6S1 c6s1;
        Object foregroundColorSpan;
        EnumC134246Ry enumC134246RyA00;
        ImmutableList immutableList;
        CharSequence charSequenceA0r3;
        if (this instanceof C167717sz) {
            C167717sz c167717sz = (C167717sz) this;
            C24750yX.A0I(abstractC187088rA, str);
            if (!C6EI.A09(abstractC187088rA) && c167717sz.A03 == EnumC1517478e.A03) {
                return null;
            }
            if (C6EI.A09(abstractC187088rA) && c167717sz.A03 == EnumC1517478e.A04) {
                return null;
            }
            Spannable.Factory factory = Spannable.Factory.getInstance();
            C130956Dz c130956DzA04 = AbstractC187088rA.A04(abstractC187088rA);
            if (c130956DzA04 == null || (charSequenceA0r3 = c130956DzA04.A00) == null) {
                charSequenceA0r3 = AbstractC93744aC.A0r(str);
            }
            Spannable spannableNewSpannable2 = factory.newSpannable(charSequenceA0r3);
            C24750yX.A0C(spannableNewSpannable2);
            Editable editableNewEditable = Editable.Factory.getInstance().newEditable(spannableNewSpannable2);
            C24750yX.A0C(editableNewEditable);
            c167717sz.A01.A04(editableNewEditable, Integer.valueOf(c167717sz.A02.BIY(c167717sz.A00, abstractC187088rA)), abstractC187088rA.A0F);
            return new C130956Dz(editableNewEditable);
        }
        if (this instanceof C7t2) {
            C7t2 c7t2 = (C7t2) this;
            boolean zA0Q = C24750yX.A0Q(0, abstractC187088rA, str);
            spannableNewSpannable = (Spannable) AbstractC165627oS.A13(new C187968ss(c7t2, abstractC187088rA.B09(C130946Dy.A00), str, zA0Q ? 1 : 0), ZonePolicy.A0F);
            C7y1 c7y1 = (C7y1) abstractC187088rA.B09(C170687y0.A00);
            if (c7y1 != null && (immutableList = c7y1.A00) != null) {
                C4GG c4ggA0e = C18N.A0e(immutableList);
                while (c4ggA0e.hasNext()) {
                    MessageMatchRange messageMatchRange = (MessageMatchRange) c4ggA0e.next();
                    int i = messageMatchRange.A01;
                    int i2 = messageMatchRange.A00;
                    InterfaceC22153Agd interfaceC22153Agd = c7t2.A03;
                    Context context = c7t2.A00;
                    FbUserSession fbUserSession = c7t2.A01;
                    spannableNewSpannable.setSpan(new C37189Hk7(zA0Q ? 1 : 0, 0, 0, interfaceC22153Agd.Axw(context, fbUserSession), interfaceC22153Agd.Axx(context, fbUserSession)), i, i2 + i, 33);
                }
            }
        } else {
            if (this instanceof C186028pK) {
                C186028pK c186028pK = (C186028pK) this;
                boolean zA0Q2 = C24750yX.A0Q(0, abstractC187088rA, str);
                if (!c186028pK.A04.BZW(abstractC187088rA) || (c6s1 = (C6S1) abstractC187088rA.B09(C1298869n.A00)) == null) {
                    return null;
                }
                Spannable.Factory factory2 = Spannable.Factory.getInstance();
                C130956Dz c130956DzA042 = AbstractC187088rA.A04(abstractC187088rA);
                if (c130956DzA042 != null) {
                    Spannable spannable = c130956DzA042.A00;
                    Spannable spannableA132 = spannable;
                    if (spannable == null) {
                        spannableA132 = AbstractC165627oS.A13(new InterfaceC162707jE() { // from class: X.8pA
                            public final /* synthetic */ String A01;

                            public C185948pA(String str2) {
                                str = str2;
                            }

                            @Override // p000X.InterfaceC162707jE
                            public /* bridge */ /* synthetic */ Object get() {
                                return AbstractC165607oQ.A18(c186028pK.A02, str);
                            }
                        }, ZonePolicy.A0B);
                    }
                    spannableNewSpannable = factory2.newSpannable(spannableA132);
                    C4GG c4ggA0e2 = C18N.A0e(c6s1.A00);
                    while (c4ggA0e2.hasNext()) {
                        TextMentionRange textMentionRange = (TextMentionRange) c4ggA0e2.next();
                        int iIntValue = c186028pK.A05.intValue();
                        if (iIntValue == zA0Q2) {
                            C24750yX.A0F(spannableNewSpannable);
                            C24750yX.A0F(textMentionRange);
                            foregroundColorSpan = new ForegroundColorSpan(c186028pK.A03.BHJ(c186028pK.A00));
                        } else {
                            if (iIntValue != 0) {
                                throw C18N.A16();
                            }
                            C24750yX.A0F(spannableNewSpannable);
                            C24750yX.A0F(textMentionRange);
                            foregroundColorSpan = CharacterStyle.wrap(C186038pL.A00);
                            C24750yX.A0C(foregroundColorSpan);
                        }
                        C186028pK.A00(spannableNewSpannable, textMentionRange, foregroundColorSpan);
                        if (c186028pK.A01 != null && ((enumC134246RyA00 = textMentionRange.A00()) == EnumC134246Ry.A07 || enumC134246RyA00 == EnumC134246Ry.A03)) {
                            C186028pK.A00(spannableNewSpannable, textMentionRange, new C1931699j(zA0Q2 ? 1 : 0, c186028pK, textMentionRange, abstractC187088rA));
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            if (!(this instanceof C9X4)) {
                if (this instanceof C9X3) {
                    C9X3 c9x3 = (C9X3) this;
                    AbstractC93764aE.A13(abstractC187088rA, str2, capabilities);
                    if (!C167687sw.A00(abstractC187088rA)) {
                        return null;
                    }
                    InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) abstractC187088rA.B09(C130016Aa.A00);
                    Spannable.Factory factory3 = Spannable.Factory.getInstance();
                    C130956Dz c130956DzA043 = AbstractC187088rA.A04(abstractC187088rA);
                    if (c130956DzA043 != null) {
                        Spannable spannable2 = c130956DzA043.A00;
                        spannableA13 = spannable2;
                        if (spannable2 == null) {
                        }
                        spannableString = factory3.newSpannable(spannableA13);
                        FbUserSession fbUserSession2 = c9x3.A02;
                        Context context2 = c9x3.A00;
                        Fragment fragment = c9x3.A01;
                        C24750yX.A0F(spannableString);
                        D1G.A00(context2, spannableString, fragment, fbUserSession2, c9x3.A03, c9x3.A04, !AbstractC165627oS.A1Z(capabilities, c9x3.A0A) ? c9x3.A05 : null, c9x3.A06, inlineEntityMetadata, abstractC187088rA, new C188018sx(25, capabilities, c9x3), c9x3.A0B);
                        if (spannableString == 0) {
                            C2N6.A07(spannableString, "text");
                            throw C0RU.createAndThrow();
                        }
                    }
                    spannableA13 = AbstractC165627oS.A13(new C188348uL(str2, c9x3, 1), ZonePolicy.A0D);
                    spannableString = factory3.newSpannable(spannableA13);
                    FbUserSession fbUserSession22 = c9x3.A02;
                    Context context22 = c9x3.A00;
                    Fragment fragment2 = c9x3.A01;
                    C24750yX.A0F(spannableString);
                    D1G.A00(context22, spannableString, fragment2, fbUserSession22, c9x3.A03, c9x3.A04, !AbstractC165627oS.A1Z(capabilities, c9x3.A0A) ? c9x3.A05 : null, c9x3.A06, inlineEntityMetadata, abstractC187088rA, new C188018sx(25, capabilities, c9x3), c9x3.A0B);
                    if (spannableString == 0) {
                    }
                } else {
                    if (this instanceof C9X7) {
                        C9X7 c9x7 = (C9X7) this;
                        boolean zA0U = C24750yX.A0U(abstractC187088rA, str2);
                        if (c9x7.A07.BZW(abstractC187088rA)) {
                            Spannable.Factory factory4 = Spannable.Factory.getInstance();
                            C130956Dz c130956DzA044 = AbstractC187088rA.A04(abstractC187088rA);
                            if (c130956DzA044 == null || (charSequenceA0r2 = c130956DzA044.A00) == null) {
                                charSequenceA0r2 = AbstractC93744aC.A0r(str2);
                            }
                            spannableString = AbstractC165607oQ.A0A(factory4.newSpannable(charSequenceA0r2));
                            C09P c09pA0A = C09O.A0A(C21838AbD.A00, C9X7.A09.A05(spannableString));
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            C09S c09s = new C09S(c09pA0A);
                            while (c09s.hasNext()) {
                                C03R c03r = (C03R) c09s.next();
                                Object obj = c03r.second;
                                Object objA0w = linkedHashMapA10.get(obj);
                                if (objA0w == null) {
                                    objA0w = AbstractC165617oR.A0w(obj, linkedHashMapA10);
                                }
                                ((List) objA0w).add(Integer.valueOf(AnonymousClass001.A01(c03r.first)));
                            }
                            InterfaceC118405he interfaceC118405heB09 = abstractC187088rA.B09(C142736lx.A00);
                            if (interfaceC118405heB09 == null) {
                                throw C18N.A0j();
                            }
                            C186288pk c186288pk2 = (C186288pk) interfaceC118405heB09;
                            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                            while (itA10.hasNext()) {
                                Map.Entry entry = (Map.Entry) itA10.next();
                                String strA0j = AnonymousClass001.A0j(entry);
                                InterfaceC22548AnS interfaceC22548AnS = c9x7.A04;
                                int iCsH = interfaceC22548AnS.CsH(C0RG.A0c);
                                int iCsH2 = interfaceC22548AnS.CsH(C0RG.A0H);
                                Context context3 = c9x7.A00;
                                C37076Hi9 c37076Hi9 = new C37076Hi9(context3, strA0j, iCsH, iCsH2);
                                c37076Hi9.setBounds(zA0U ? 1 : 0, zA0U ? 1 : 0, AbstractC81593qX.A04(C18N.A0F(context3), 20.0f), AbstractC81593qX.A04(C18N.A0F(context3), 20.0f));
                                Iterator it = ((Iterable) entry.getValue()).iterator();
                                while (it.hasNext()) {
                                    int iA08 = C18P.A08(it);
                                    if (AbstractC18180ln.A0e(AnonymousClass001.A0j(entry)) != null) {
                                        String str2 = (String) entry.getKey();
                                        AISearchSource aISearchSource = (AISearchSource) AbstractC12100Xa.A0a((List) c186288pk2.A00, r0.intValue() - 1);
                                        int length = str2.length() + iA08;
                                        if (aISearchSource != null && iA08 >= 0 && iA08 <= length && length <= spannableString.length()) {
                                            spannableString.setSpan(new C36587HZx(c9x7.A01, c37076Hi9, 2), iA08, length, 33);
                                            spannableString.setSpan(new C9WF(abstractC187088rA, aISearchSource, c9x7), iA08, length, 33);
                                        }
                                    }
                                }
                            }
                        }
                        return null;
                    }
                    if (!(this instanceof C190458xz)) {
                        if (this instanceof C9X5) {
                            boolean zA0Q3 = C24750yX.A0Q(0, abstractC187088rA, str2);
                            AnonymousClass713 anonymousClass713 = ((C9X5) this).A00;
                            C24750yX.A0G(anonymousClass713, 0);
                            if (new C1512872a(anonymousClass713).BZW(abstractC187088rA)) {
                                Spannable.Factory factory5 = Spannable.Factory.getInstance();
                                int length2 = str2.length() - (zA0Q3 ? 1 : 0);
                                int i3 = 0;
                                boolean z = false;
                                while (i3 <= length2) {
                                    int i4 = length2;
                                    if (!z) {
                                        i4 = i3;
                                    }
                                    boolean zA1K = AbstractC93764aE.A1K(str2, i4);
                                    if (z) {
                                        if (!zA1K) {
                                            break;
                                        }
                                        length2--;
                                    } else if (zA1K) {
                                        i3++;
                                    } else {
                                        z = true;
                                    }
                                }
                                SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(factory5.newSpannable(AbstractC93754aD.A0o(length2, i3, str2)));
                                spannableStringBuilderA0A.setSpan(C9X5.A01, 0, spannableStringBuilderA0A.length(), 33);
                                return new C130956Dz(spannableStringBuilderA0A);
                            }
                        } else if (this instanceof C9X6) {
                            C9X6 c9x6 = (C9X6) this;
                            if (!C18N.A1X(AbstractC93734aB.A0o(str2, 1), 72343780593772732L)) {
                                return null;
                            }
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            Matcher matcher = Patterns.PHONE.matcher(str2);
                            while (matcher.find()) {
                                String strGroup = matcher.group();
                                int iStart = matcher.start();
                                int iEnd = matcher.end();
                                C24750yX.A0F(strGroup);
                                String strA01 = C9X6.A02.A01(strGroup, "");
                                if (strGroup.length() >= 7) {
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= strA01.length()) {
                                            break;
                                        }
                                        if (strA01.charAt(i5) != '5') {
                                            C200329e2 c200329e2 = new C200329e2();
                                            c200329e2.A02 = strGroup;
                                            c200329e2.A01 = iStart;
                                            c200329e2.A00 = iEnd;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t.add(c200329e2);
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                            }
                            if (arrayListA0t.isEmpty()) {
                                return null;
                            }
                            spannableString = new SpannableString(str2);
                            Iterator it2 = arrayListA0t.iterator();
                            while (it2.hasNext()) {
                                C200329e2 c200329e22 = (C200329e2) it2.next();
                                String str3 = c200329e22.A02;
                                C206909rf c206909rf = c9x6.A00;
                                C24750yX.A0H(str3, 1, c206909rf);
                                C9WE c9we = new C9WE();
                                c9we.A01 = str3;
                                c9we.A00 = c206909rf;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                spannableString.setSpan(c9we, c200329e22.A01, c200329e22.A00, 33);
                            }
                        }
                        return null;
                    }
                    boolean zA0V = C24750yX.A0V(abstractC187088rA, str2);
                    if (!C167737t1.A00(abstractC187088rA) || (c186288pk = (C186288pk) abstractC187088rA.B09(C5WI.A00)) == null) {
                        return null;
                    }
                    Spannable.Factory factory6 = Spannable.Factory.getInstance();
                    C130956Dz c130956DzA045 = AbstractC187088rA.A04(abstractC187088rA);
                    if (c130956DzA045 == null || (charSequenceA0r = c130956DzA045.A00) == null) {
                        charSequenceA0r = AbstractC93744aC.A0r(str2);
                    }
                    spannableString = factory6.newSpannable(charSequenceA0r);
                    C24750yX.A0C(spannableString);
                    for (C7JL c7jl : (List) c186288pk.A00) {
                        CharacterStyle characterStyleWrap = CharacterStyle.wrap(new StyleSpan(zA0V ? 1 : 0));
                        C24750yX.A0C(characterStyleWrap);
                        C190458xz.A00(spannableString, c7jl, characterStyleWrap);
                        C190458xz.A00(spannableString, c7jl, new C22580Anz(this, abstractC187088rA, 22));
                    }
                }
                return new C130956Dz(spannableString);
            }
            C9X4 c9x4 = (C9X4) this;
            C186188pa c186188pa = (C186188pa) C273418w.A0D(c9x4.A01);
            C273418w.A0G(c9x4.A02);
            ThreadKey threadKey = c9x4.A04;
            C6BJ c6bjA0E = c186188pa.A0E(new C6BM(c9x4.A00, threadKey, C6BL.A00(threadKey)));
            spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(str2);
            AbstractC203879m8.A00(spannableNewSpannable, (C6E5) C273418w.A0D(c9x4.A03), c6bjA0E, 15);
        }
        if (spannableNewSpannable != null) {
            return new C130956Dz(spannableNewSpannable);
        }
        C2N6.A07(spannableNewSpannable, "text");
        throw C0RU.createAndThrow();
    }
}
