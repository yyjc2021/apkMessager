package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.mention.event.MentionInsertedEvent;
import com.facebook.xapp.messaging.composer.mention.event.SelectCompletionEvent;
import com.facebook.xapp.messaging.composer.text.event.OnTextPastedEvent;
import com.facebook.xapp.messaging.composer.text.event.ReplaceTextEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.6x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC149036x1 {
    public static final InterfaceC164517mJ A00 = new C149046x2();
    public static final InterfaceC163937lJ A01 = new C146226sD();

    public static final void A00(ThreadKey threadKey, Capabilities capabilities, C137236bs c137236bs, InterfaceC163937lJ interfaceC163937lJ, C1511871q c1511871q, C146906tL c146906tL, EBO ebo, C60X c60x, boolean z, boolean z2) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(ebo, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(capabilities, 6);
        C24750yX.A0G(c1511871q, 7);
        C24750yX.A0G(c146906tL, 9);
        CharSequence text = ebo.getText();
        C7sY c7sYBCr = ebo.BCr();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(c137236bs.A00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        Function0 function0 = (Function0) c146906tL.A00;
        if (function0 != null) {
            function0.invoke();
        }
        c146906tL.A00 = interfaceC163937lJ.AOz(fbUserSessionA06, threadKey, capabilities, c137236bs, c1511871q, c60x, text, c7sYBCr.A01, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(ThreadKey threadKey, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, SelectCompletionEvent selectCompletionEvent, C1511871q c1511871q, C146906tL c146906tL, EBO ebo, int i, boolean z) {
        int i2;
        StringBuilder sbA0k;
        int i3;
        int i4;
        String strA0e;
        int iA00;
        int length;
        ComposerEvent addAiBotCommandsWithNux;
        SpannableStringBuilder spannableStringBuilder;
        C24750yX.A0G(c137236bs, 0);
        C18Q.A0J(1, selectCompletionEvent, interfaceC1518978u, c1511871q, ebo);
        C24750yX.A0G(threadKey, 7);
        C24750yX.A0G(c146906tL, 8);
        Function0 function0 = (Function0) c146906tL.A00;
        if (function0 != null) {
            function0.invoke();
        }
        c146906tL.A00 = null;
        InterfaceC161597hN interfaceC161597hN = selectCompletionEvent.A00;
        Context context = c137236bs.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        if (interfaceC161597hN instanceof C7Jc) {
            C5W0 c5w0 = ((C7Jc) interfaceC161597hN).A00;
            boolean zA0Q = C24750yX.A0Q(0, fbUserSessionA0M, c5w0);
            CharSequence text = ebo.getText();
            C7sY c7sYBCr = ebo.BCr();
            int iA002 = C1511871q.A00(c1511871q, text.subSequence(0, c7sYBCr.A01), false, false);
            if (iA002 >= 0) {
                int i5 = c7sYBCr.A00;
                String string = text.subSequence(iA002, i5).toString();
                if (string.length() != 0) {
                    String strA1B = AbstractC93734aB.A1B(c1511871q.A01.A04(), string);
                    if (C24750yX.A0W("@", zA0Q ? 1 : 0, strA1B) || C24750yX.A0W("/", zA0Q ? 1 : 0, strA1B)) {
                        strA1B = AbstractC93734aB.A18(strA1B, zA0Q ? 1 : 0);
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (strA1B.length() > 0) {
                        String str = c5w0.A08;
                        if (C1511871q.A03(c1511871q, str, strA1B)) {
                            for (String str2 : AbstractC93764aE.A1M(AbstractC10760Rg.A0N(str, '@'), " ", 0)) {
                                C1511871q.A02(spannableStringBuilder2, str2, arrayListA0t, i);
                            }
                        } else {
                            for (String str3 : AbstractC93764aE.A1M(AbstractC10760Rg.A0N(c5w0.A07, '@'), " ", 0)) {
                                C1511871q.A02(spannableStringBuilder2, str3, arrayListA0t, i);
                            }
                        }
                        String str4 = c5w0.A06;
                        C24750yX.A0C(str4);
                        HeterogeneousMap heterogeneousMapA02 = c5w0.A02();
                        C24750yX.A0C(heterogeneousMapA02);
                        C167497sc c167497sc = new C167497sc();
                        c167497sc.A01 = str4;
                        c167497sc.A02 = arrayListA0t;
                        c167497sc.A00 = heterogeneousMapA02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        spannableStringBuilder2.setSpan(c167497sc, 0, spannableStringBuilder2.length() - (zA0Q ? 1 : 0), 33);
                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(text);
                        length = spannableStringBuilder2.length() + iA002;
                        spannableStringBuilder3.replace(iA002, i5, (CharSequence) spannableStringBuilder2);
                        spannableStringBuilder = spannableStringBuilder3;
                        ebo.D5M(spannableStringBuilder);
                        ebo.D4U(length, length);
                    }
                }
            } else {
                C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
            }
            C70M.A00(interfaceC1518978u);
            MentionInsertedEvent mentionInsertedEvent = new MentionInsertedEvent();
            mentionInsertedEvent.A00 = interfaceC161597hN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, mentionInsertedEvent);
            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
        } else if (interfaceC161597hN instanceof C154407Jd) {
            C154407Jd c154407Jd = (C154407Jd) interfaceC161597hN;
            EnumC134246Ry enumC134246Ry = c154407Jd.A00;
            if (!enumC134246Ry.A00() || selectCompletionEvent.A01) {
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C7VM c7vm = C7VM.$redex_init_class;
                switch (enumC134246Ry.ordinal()) {
                    case 2:
                        i2 = 2132026020;
                        strA0e = context.getString(i2);
                        C24750yX.A0F(strA0e);
                        Integer num = c154407Jd.A01;
                        C18O.A1L(fbUserSessionA0M, 0, strA0e);
                        CharSequence text2 = ebo.getText();
                        C7sY c7sYBCr2 = ebo.BCr();
                        iA00 = C1511871q.A00(c1511871q, text2.subSequence(0, c7sYBCr2.A01), z, false);
                        if (iA00 >= 0) {
                            String str5 = "/";
                            String str6 = enumC134246Ry.alwaysUseSlash ? "/" : "@";
                            if (enumC134246Ry == EnumC134246Ry.A04 || enumC134246Ry == EnumC134246Ry.A05) {
                                if (threadKey.A15() || threadKey.A1S()) {
                                    str5 = "@";
                                } else if (C18N.A1X(C1CO.A08(), 36324067430651037L)) {
                                    str5 = "";
                                }
                                str6 = str5;
                            }
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(AbstractC10760Rg.A0a(str6, strA0e, ' '));
                            spannableStringBuilder4.setSpan(new C5WC(enumC134246Ry, num, i), 0, spannableStringBuilder4.length() - 1, 33);
                            SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(text2);
                            length = spannableStringBuilder4.length() + iA00;
                            spannableStringBuilder5.replace(iA00, c7sYBCr2.A00, (CharSequence) spannableStringBuilder4);
                            spannableStringBuilder = spannableStringBuilder5;
                            ebo.D5M(spannableStringBuilder);
                            ebo.D4U(length, length);
                            C70M.A00(interfaceC1518978u);
                            MentionInsertedEvent mentionInsertedEvent2 = new MentionInsertedEvent();
                            mentionInsertedEvent2.A00 = interfaceC161597hN;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC167517se.A02(c137236bs, mentionInsertedEvent2);
                            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                            break;
                        }
                        C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                        C70M.A00(interfaceC1518978u);
                        MentionInsertedEvent mentionInsertedEvent22 = new MentionInsertedEvent();
                        mentionInsertedEvent22.A00 = interfaceC161597hN;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(c137236bs, mentionInsertedEvent22);
                        addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                        break;
                    case 4:
                        i2 = 2132026030;
                        strA0e = context.getString(i2);
                        C24750yX.A0F(strA0e);
                        Integer num2 = c154407Jd.A01;
                        C18O.A1L(fbUserSessionA0M, 0, strA0e);
                        CharSequence text22 = ebo.getText();
                        C7sY c7sYBCr22 = ebo.BCr();
                        iA00 = C1511871q.A00(c1511871q, text22.subSequence(0, c7sYBCr22.A01), z, false);
                        if (iA00 >= 0) {
                        }
                        C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                        C70M.A00(interfaceC1518978u);
                        MentionInsertedEvent mentionInsertedEvent222 = new MentionInsertedEvent();
                        mentionInsertedEvent222.A00 = interfaceC161597hN;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(c137236bs, mentionInsertedEvent222);
                        addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                        break;
                    case 5:
                        i2 = 2132026015;
                        strA0e = context.getString(i2);
                        C24750yX.A0F(strA0e);
                        Integer num22 = c154407Jd.A01;
                        C18O.A1L(fbUserSessionA0M, 0, strA0e);
                        CharSequence text222 = ebo.getText();
                        C7sY c7sYBCr222 = ebo.BCr();
                        iA00 = C1511871q.A00(c1511871q, text222.subSequence(0, c7sYBCr222.A01), z, false);
                        if (iA00 >= 0) {
                        }
                        C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                        C70M.A00(interfaceC1518978u);
                        MentionInsertedEvent mentionInsertedEvent2222 = new MentionInsertedEvent();
                        mentionInsertedEvent2222.A00 = interfaceC161597hN;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(c137236bs, mentionInsertedEvent2222);
                        addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                        break;
                    case 6:
                        if (threadKey.A15() || threadKey.A1S()) {
                            boolean zA1X = C18N.A1X(interfaceC90164IoA08, 36324067430651037L);
                            sbA0k = AnonymousClass001.A0k();
                            String string2 = context.getString(2132026015);
                            if (zA1X) {
                                sbA0k.append(string2);
                                sbA0k.append(' ');
                            } else {
                                sbA0k.append(string2);
                                sbA0k.append(" /");
                            }
                            i3 = 2132026022;
                            strA0e = AnonymousClass001.A0e(context.getString(i3), sbA0k);
                            C24750yX.A0F(strA0e);
                            Integer num222 = c154407Jd.A01;
                            C18O.A1L(fbUserSessionA0M, 0, strA0e);
                            CharSequence text2222 = ebo.getText();
                            C7sY c7sYBCr2222 = ebo.BCr();
                            iA00 = C1511871q.A00(c1511871q, text2222.subSequence(0, c7sYBCr2222.A01), z, false);
                            if (iA00 >= 0) {
                            }
                            C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                            C70M.A00(interfaceC1518978u);
                            MentionInsertedEvent mentionInsertedEvent22222 = new MentionInsertedEvent();
                            mentionInsertedEvent22222.A00 = interfaceC161597hN;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC167517se.A02(c137236bs, mentionInsertedEvent22222);
                            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                            break;
                        } else {
                            i4 = 2132026022;
                            strA0e = context.getString(i4);
                            C24750yX.A0F(strA0e);
                            C24750yX.A0F(strA0e);
                            Integer num2222 = c154407Jd.A01;
                            C18O.A1L(fbUserSessionA0M, 0, strA0e);
                            CharSequence text22222 = ebo.getText();
                            C7sY c7sYBCr22222 = ebo.BCr();
                            iA00 = C1511871q.A00(c1511871q, text22222.subSequence(0, c7sYBCr22222.A01), z, false);
                            if (iA00 >= 0) {
                            }
                            C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                            C70M.A00(interfaceC1518978u);
                            MentionInsertedEvent mentionInsertedEvent222222 = new MentionInsertedEvent();
                            mentionInsertedEvent222222.A00 = interfaceC161597hN;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC167517se.A02(c137236bs, mentionInsertedEvent222222);
                            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                        }
                        break;
                    case 7:
                        if (threadKey.A15() || threadKey.A1S()) {
                            boolean zA1X2 = C18N.A1X(interfaceC90164IoA08, 36324067430651037L);
                            sbA0k = AnonymousClass001.A0k();
                            String string3 = context.getString(2132026015);
                            if (zA1X2) {
                                sbA0k.append(string3);
                                sbA0k.append(' ');
                            } else {
                                sbA0k.append(string3);
                                sbA0k.append(" /");
                            }
                            i3 = 2132026021;
                            strA0e = AnonymousClass001.A0e(context.getString(i3), sbA0k);
                            C24750yX.A0F(strA0e);
                            Integer num22222 = c154407Jd.A01;
                            C18O.A1L(fbUserSessionA0M, 0, strA0e);
                            CharSequence text222222 = ebo.getText();
                            C7sY c7sYBCr222222 = ebo.BCr();
                            iA00 = C1511871q.A00(c1511871q, text222222.subSequence(0, c7sYBCr222222.A01), z, false);
                            if (iA00 >= 0) {
                            }
                            C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                            C70M.A00(interfaceC1518978u);
                            MentionInsertedEvent mentionInsertedEvent2222222 = new MentionInsertedEvent();
                            mentionInsertedEvent2222222.A00 = interfaceC161597hN;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC167517se.A02(c137236bs, mentionInsertedEvent2222222);
                            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                            break;
                        } else {
                            i4 = 2132026021;
                            strA0e = context.getString(i4);
                            C24750yX.A0F(strA0e);
                            C24750yX.A0F(strA0e);
                            Integer num222222 = c154407Jd.A01;
                            C18O.A1L(fbUserSessionA0M, 0, strA0e);
                            CharSequence text2222222 = ebo.getText();
                            C7sY c7sYBCr2222222 = ebo.BCr();
                            iA00 = C1511871q.A00(c1511871q, text2222222.subSequence(0, c7sYBCr2222222.A01), z, false);
                            if (iA00 >= 0) {
                            }
                            C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                            C70M.A00(interfaceC1518978u);
                            MentionInsertedEvent mentionInsertedEvent22222222 = new MentionInsertedEvent();
                            mentionInsertedEvent22222222.A00 = interfaceC161597hN;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC167517se.A02(c137236bs, mentionInsertedEvent22222222);
                            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                        }
                        break;
                    case 8:
                        i2 = 2132026014;
                        strA0e = context.getString(i2);
                        C24750yX.A0F(strA0e);
                        Integer num2222222 = c154407Jd.A01;
                        C18O.A1L(fbUserSessionA0M, 0, strA0e);
                        CharSequence text22222222 = ebo.getText();
                        C7sY c7sYBCr22222222 = ebo.BCr();
                        iA00 = C1511871q.A00(c1511871q, text22222222.subSequence(0, c7sYBCr22222222.A01), z, false);
                        if (iA00 >= 0) {
                        }
                        C18960nH.A0G("MentionsSearchUtil", "@ symbol or partial match was not found when mentions typeahead was clicked.");
                        C70M.A00(interfaceC1518978u);
                        MentionInsertedEvent mentionInsertedEvent222222222 = new MentionInsertedEvent();
                        mentionInsertedEvent222222222.A00 = interfaceC161597hN;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(c137236bs, mentionInsertedEvent222222222);
                        addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
                        break;
                }
                return;
            }
            addAiBotCommandsWithNux = new AddAiBotCommandsWithNux(null, C24750yX.A07(new C22571Anq(enumC134246Ry)));
        } else {
            C70M.A00(interfaceC1518978u);
            MentionInsertedEvent mentionInsertedEvent2222222222 = new MentionInsertedEvent();
            mentionInsertedEvent2222222222.A00 = interfaceC161597hN;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, mentionInsertedEvent2222222222);
            addAiBotCommandsWithNux = AbstractC26589CgE.A00(CON.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03);
        }
        AbstractC167517se.A02(c137236bs, addAiBotCommandsWithNux);
    }

    public static final void A02(C137236bs c137236bs, OnTextPastedEvent onTextPastedEvent, int i) {
        boolean zA0U = C24750yX.A0U(c137236bs, onTextPastedEvent);
        String string = onTextPastedEvent.A00.toString();
        String strA0N = AbstractC10760Rg.A0N(c137236bs.A00.getString(2132026015), '@');
        int iA08 = AbstractC18130li.A08(string, strA0N, zA0U ? 1 : 0, zA0U);
        C1BN.A0A();
        if (iA08 == -1 || !C18N.A1X(C1CO.A08(), 36324475452544615L)) {
            return;
        }
        int i2 = 0;
        List listA0w = C18O.A0w(string, strA0N, zA0U ? 1 : 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        C24750yX.A0G(strA0N, zA0U ? 1 : 0);
        SpannableString spannableString = new SpannableString(strA0N);
        spannableString.setSpan(new C5WC(EnumC134246Ry.A03, Integer.valueOf(zA0U ? 1 : 0), i), zA0U ? 1 : 0, spannableString.length(), 33);
        for (Object obj : listA0w) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            String str = (String) obj;
            if (i2 > 0) {
                spannableStringBuilder.append((CharSequence) spannableString).append((CharSequence) str);
            } else if (str.length() > 0) {
                spannableStringBuilder.append((CharSequence) str);
            }
            i2 = i3;
        }
        ReplaceTextEvent replaceTextEvent = new ReplaceTextEvent();
        replaceTextEvent.A00 = spannableStringBuilder;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, replaceTextEvent);
    }
}
