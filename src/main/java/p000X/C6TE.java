package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.magicwords.plugins.consumption.spannable.MagicWordMessageSpannable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.presence.note.plugins.mention.spannable.NoteMentionSpannable;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Currency;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.6TE */
/* loaded from: classes4.dex */
public final class C6TE {
    public final Context A00;
    public final FbUserSession A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06 = new C271818c(66534);
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final MessagingPerformanceLogger A0B;
    public final C54212bL A0C;
    public final C54212bL A0D;
    public static final CharacterStyle A0E = new CharacterStyle() { // from class: X.6TF
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setAlpha(0);
            textPaint.setShadowLayer(25.0f, 0.0f, 0.0f, AbstractC43351vP.A06(textPaint.getColor(), 254));
        }
    };
    public static final InterfaceC163867lB A0G = new InterfaceC163867lB() { // from class: X.6TG
        @Override // p000X.InterfaceC163867lB
        public void A9A(Spannable spannable, int i, int i2, String str) {
            spannable.setSpan(new C177598Vx(str), i, i2, 33);
        }

        @Override // p000X.InterfaceC163867lB
        public ClickableSpan[] AwG(Spannable spannable, int i, int i2) {
            return (ClickableSpan[]) spannable.getSpans(i, i2, C177598Vx.class);
        }
    };
    public static final InterfaceC163867lB A0F = new InterfaceC163867lB() { // from class: X.6TH
        @Override // p000X.InterfaceC163867lB
        public void A9A(Spannable spannable, int i, int i2, String str) {
            EOD eod = new EOD();
            eod.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            spannable.setSpan(eod, i, i2, 33);
        }

        @Override // p000X.InterfaceC163867lB
        public ClickableSpan[] AwG(Spannable spannable, int i, int i2) {
            return (ClickableSpan[]) spannable.getSpans(i, i2, EOD.class);
        }
    };

    public C6TE(FbUserSession fbUserSession, Context context) throws Resources.NotFoundException {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A09 = c273418wA00;
        this.A0A = new C271918d(66585);
        this.A04 = new C271818c(66521);
        C271918d c271918d = new C271918d(68001);
        this.A08 = c271918d;
        C271818c c271818c = new C271818c(67762);
        this.A05 = new C271818c(67919);
        this.A02 = new C271918d(68575);
        this.A03 = new C271818c(68126);
        c271818c.get();
        boolean zA0H = C34781ei.A0H();
        c271818c.get();
        boolean zA0G = C34781ei.A0G();
        c271818c.get();
        int iA00 = C34781ei.A00();
        c271818c.get();
        boolean zA0I = C34781ei.A0I();
        this.A0B = (MessagingPerformanceLogger) C272118f.A01(66918);
        this.A00 = context;
        C271918d c271918d2 = new C271918d(context, 66203);
        this.A01 = fbUserSession;
        this.A07 = new C27801Bb(context, 68269);
        final Resources resources = context.getResources();
        boolean z = !((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c273418wA00.A00.get())).Ac4(36322589961899148L);
        c271918d.get();
        C24750yX.A0G(fbUserSession, 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311118104431372L);
        int iB7S = ((MigColorScheme) c271918d2.get()).B7S();
        int iBCT = ((MigColorScheme) c271918d2.get()).BCT();
        int iBCT2 = ((MigColorScheme) c271918d2.get()).BCT();
        C2IH c2ih = C2IH.A06;
        C127095yq c127095yq = null;
        C127105yr c127105yr = null;
        this.A0D = new C54212bL(context, null, null, iB7S, iBCT, iBCT2, resources.getDimensionPixelSize(c2ih.textSizeResId), C01942._name_removed__res_0x7f1f071f, C01942._name_removed__res_0x7f1f071e, z, zAc4, false, false, false, false, true);
        c271818c.get();
        boolean zA0F = C34781ei.A0F();
        int iB7S2 = ((MigColorScheme) c271918d2.get()).B7S();
        int iBCT3 = ((MigColorScheme) c271918d2.get()).BCT();
        int iBCT4 = ((MigColorScheme) c271918d2.get()).BCT();
        int dimensionPixelSize = resources.getDimensionPixelSize(c2ih.textSizeResId);
        c271818c.get();
        if (C34781ei.A0Z(fbUserSession)) {
            c127095yq = new C127095yq(zA0I ? new C06A<EnumC140136h7, IF2>(resources, this) { // from class: X.6i5
                public final /* synthetic */ Resources A00;
                public final /* synthetic */ C6TE A01;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.A01 = this;
                    this.A00 = resources;
                    put(EnumC140136h7.A02, new IF2(resources.getDimensionPixelSize(2132344837), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e)));
                    put(EnumC140136h7.A03, new IF2(resources.getDimensionPixelSize(2132344837), resources.getDimensionPixelSize(2132344832)));
                    put(EnumC140136h7.A04, new IF2(resources.getDimensionPixelSize(2132344832), resources.getDimensionPixelSize(2132344832)));
                    put(EnumC140136h7.A05, new IF2(resources.getDimensionPixelSize(2132344832), resources.getDimensionPixelSize(2132344832)));
                }
            } : new C06A<>(0), resources.getDimensionPixelSize(2132344832), resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), iA00, 64);
        }
        if (zA0H || zA0G) {
            int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900c8);
            c271818c.get();
            c127105yr = new C127105yr(dimensionPixelSize2, zA0H, zA0G, C34781ei.A0a(fbUserSession));
        }
        this.A0C = new C54212bL(context, c127105yr, c127095yq, iB7S2, iBCT3, iBCT4, dimensionPixelSize, C01942._name_removed__res_0x7f1f071f, C01942._name_removed__res_0x7f1f071e, true, true, true, true, zA0F, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:279:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0439 A[Catch: all -> 0x0629, TryCatch #2 {all -> 0x0629, blocks: (B:434:0x0434, B:436:0x0439, B:439:0x0441, B:441:0x0447, B:442:0x0449, B:443:0x044b, B:445:0x0451, B:455:0x04a4, B:457:0x04ac, B:484:0x055f, B:485:0x0562, B:458:0x04b2, B:460:0x04b8, B:478:0x054d, B:480:0x0555, B:446:0x045a, B:448:0x0464, B:449:0x0477, B:451:0x047d, B:452:0x048e, B:454:0x0494, B:482:0x055d, B:461:0x04c1, B:463:0x04e0, B:464:0x04ea, B:466:0x04f0, B:468:0x04fb, B:469:0x04ff, B:471:0x0505, B:473:0x051f, B:475:0x052b, B:476:0x0548, B:477:0x054c), top: B:517:0x0434, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0451 A[Catch: all -> 0x0629, TRY_LEAVE, TryCatch #2 {all -> 0x0629, blocks: (B:434:0x0434, B:436:0x0439, B:439:0x0441, B:441:0x0447, B:442:0x0449, B:443:0x044b, B:445:0x0451, B:455:0x04a4, B:457:0x04ac, B:484:0x055f, B:485:0x0562, B:458:0x04b2, B:460:0x04b8, B:478:0x054d, B:480:0x0555, B:446:0x045a, B:448:0x0464, B:449:0x0477, B:451:0x047d, B:452:0x048e, B:454:0x0494, B:482:0x055d, B:461:0x04c1, B:463:0x04e0, B:464:0x04ea, B:466:0x04f0, B:468:0x04fb, B:469:0x04ff, B:471:0x0505, B:473:0x051f, B:475:0x052b, B:476:0x0548, B:477:0x054c), top: B:517:0x0434, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x04b8 A[Catch: all -> 0x0629, TRY_LEAVE, TryCatch #2 {all -> 0x0629, blocks: (B:434:0x0434, B:436:0x0439, B:439:0x0441, B:441:0x0447, B:442:0x0449, B:443:0x044b, B:445:0x0451, B:455:0x04a4, B:457:0x04ac, B:484:0x055f, B:485:0x0562, B:458:0x04b2, B:460:0x04b8, B:478:0x054d, B:480:0x0555, B:446:0x045a, B:448:0x0464, B:449:0x0477, B:451:0x047d, B:452:0x048e, B:454:0x0494, B:482:0x055d, B:461:0x04c1, B:463:0x04e0, B:464:0x04ea, B:466:0x04f0, B:468:0x04fb, B:469:0x04ff, B:471:0x0505, B:473:0x051f, B:475:0x052b, B:476:0x0548, B:477:0x054c), top: B:517:0x0434, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x061c  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0649  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C178368a2 A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, InterfaceC22116Afy interfaceC22116Afy, C6TE c6te, C181488gO c181488gO, C135486Wt c135486Wt, InterfaceC22016AeE interfaceC22016AeE, C6E6 c6e6, Capabilities capabilities, Integer num) {
        boolean z;
        boolean z2;
        SecretString secretStringA0G;
        SpannableStringBuilder spannableStringBuilder;
        ImmutableList immutableList;
        boolean z3;
        boolean z4;
        C178338Zx c178338Zx;
        C1YE c1ye;
        InlineEntityMetadata inlineEntityMetadata;
        boolean z5;
        StringBuilder sbA0k;
        String string;
        String str;
        String str2;
        Message message = c181488gO.A03;
        boolean z6 = true;
        if (capabilities != null) {
            z = c181488gO.A06(fbUserSession, capabilities);
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        FbUserSession fbUserSession2 = c6te.A01;
        C183868ky c183868ky = (C183868ky) C1C7.A04(fbUserSession2, 115408);
        if (c183868ky.A07(message)) {
            C24750yX.A0G(message, 0);
            z2 = true;
        } else {
            z2 = false;
            if (z) {
                C24750yX.A0G(message, 0);
                secretStringA0G = message.A0G();
                C24750yX.A0C(secretStringA0G);
                spannableStringBuilder = new SpannableStringBuilder(C183868ky.A01(c183868ky, message, C183868ky.A02(c183868ky, message, secretStringA0G, null), z2));
                C82Q c82q = (C82Q) c6te.A04.get();
                ImmutableSet immutableSet = C2A7.A07;
                if (message.A1V == null && c82q.A01(message)) {
                    for (ReplacementSpan replacementSpan : (ReplacementSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ReplacementSpan.class)) {
                        spannableStringBuilder.removeSpan(replacementSpan);
                    }
                    spannableStringBuilder.setSpan(A0E, 0, spannableStringBuilder.length(), 33);
                } else if (num != C0RG.A00 && context != null && c0x0 != null && interfaceC187048r6 != null && c135486Wt != null) {
                    ThreadKey threadKey = message.A0V;
                    Preconditions.checkNotNull(threadKey);
                    Preconditions.checkNotNull(interfaceC165037nE);
                    Preconditions.checkNotNull(capabilities);
                    C178328Zw c178328Zw = (C178328Zw) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_spannable_MessageTextSpannableInterfaceSpec", "All", new Object[]{spannableStringBuilder, c181488gO, context, interfaceC165037nE, capabilities, threadKey, fbUserSession});
                    C0M4 c0m4 = c6te.A06;
                    C178348Zy c178348Zy = (C178348Zy) c0m4.get();
                    boolean z7 = c181488gO.A0a;
                    InterfaceC163867lB interfaceC163867lB = A0F;
                    immutableList = !boolValueOf.booleanValue() ? message.A17 : message.A16;
                    z3 = false;
                    if (immutableList != null) {
                        z4 = false;
                    } else {
                        c178348Zy.A00.get();
                        C4GG it = immutableList.iterator();
                        z4 = false;
                        while (it.hasNext()) {
                            ProfileRange profileRange = (ProfileRange) it.next();
                            c178348Zy.A02.get();
                            C24750yX.A0G(profileRange.f3531id, 1);
                            C7C3 c7c3 = new C7C3(1);
                            int length = spannableStringBuilder.length();
                            int i = profileRange.offset;
                            int i2 = profileRange.length;
                            if (i <= length) {
                                int iMin = Math.min(length, i + i2);
                                int iMin2 = Math.min(i, Math.max(0, iMin - i2));
                                spannableStringBuilder.setSpan(c7c3, iMin2, iMin, 33);
                                interfaceC163867lB.A9A(spannableStringBuilder, iMin2, iMin, profileRange.f3531id);
                                z4 = true;
                            }
                        }
                    }
                    if (interfaceC22016AeE != null) {
                        MessagingPerformanceLogger messagingPerformanceLogger = c6te.A0B;
                        messagingPerformanceLogger.A0a(threadKey, "add_links_start");
                        C178348Zy c178348Zy2 = (C178348Zy) c0m4.get();
                        Object objA04 = C1C7.A04(fbUserSession2, 68377);
                        if (c181488gO.A0m && !z7 && (objA04 == null || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155145226097105L))) {
                            z3 = true;
                        }
                        InterfaceC163867lB interfaceC163867lB2 = A0G;
                        boolean z8 = true;
                        if (!z3) {
                            c178348Zy2.A01.get();
                            boolean z9 = C8Vw.A00(spannableStringBuilder, (C6E5) c178348Zy2.A03.get(), c6e6, interfaceC163867lB2, 15);
                            if (AbstractC272018e.A05(66263) == TriState.YES) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Matcher matcher = C7W5.A00.matcher(spannableStringBuilder);
                                while (matcher.find()) {
                                    int iStart = matcher.start();
                                    int iEnd = matcher.end();
                                    C52A c52a = new C52A();
                                    String strGroup = matcher.group(0);
                                    C24750yX.A0C(strGroup);
                                    String strA0t = AbstractC93754aD.A0t(strGroup);
                                    if (C24750yX.A0W("D", 1, strA0t)) {
                                        sbA0k = AnonymousClass001.A0k();
                                        str2 = "https://www.internalfb.com/";
                                    } else {
                                        if (C24750yX.A0W("S", 1, strA0t)) {
                                            sbA0k = AnonymousClass001.A0k();
                                            str = "https://www.internalfb.com/intern/sevmanager/view/s/";
                                        } else {
                                            String str3 = "https://www.internalfb.com/intern/bunny/?q=";
                                            if (C24750yX.A0W("RE", 1, strA0t) || C24750yX.A0W("NWT", 1, strA0t) || C24750yX.A0W("TKT", 1, strA0t) || C24750yX.A0W("ME", 1, strA0t) || C24750yX.A0W("L", 1, strA0t)) {
                                                sbA0k = AnonymousClass001.A0k();
                                                sbA0k.append(str3);
                                                sbA0k.append(strGroup);
                                                string = sbA0k.toString();
                                            } else if (C24750yX.A0W("G", 1, strA0t)) {
                                                sbA0k = AnonymousClass001.A0k();
                                                str = "https://www.internalfb.com/intern/goals/G";
                                            } else if (C24750yX.A0W("P", 1, strA0t)) {
                                                sbA0k = AnonymousClass001.A0k();
                                                str = "https://www.internalfb.com/intern/paste/P";
                                            } else if (!C24750yX.A0W("CCN", 1, strA0t)) {
                                                string = "";
                                                if (C24750yX.A0W("C", 1, strA0t) || C24750yX.A0W("C#", 1, strA0t)) {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    sbA0k.append("https://www.internalfb.com/cases/");
                                                    strGroup = new C03L("\\D+").A01(strGroup, "");
                                                    sbA0k.append(strGroup);
                                                    string = sbA0k.toString();
                                                } else if (C24750yX.A0W("X", 1, strA0t)) {
                                                    sbA0k = AnonymousClass001.A0k();
                                                    str = "https://www.internalfb.com/intern/chronos/lucky/?query=";
                                                } else {
                                                    if (!C24750yX.A0W("WIKI-", 1, strA0t)) {
                                                        if (C24750yX.A0W("IT", 1, strA0t)) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str3 = "https://www.internalfb.com/buy/store/devices/devices/?asset_tag=";
                                                        } else if (C24750yX.A0W("M", 1, strA0t)) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str3 = "https://www.internalfb.com/metamate/";
                                                        } else if (C24750yX.A0W("AP", 1, strA0t)) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str2 = "https://www.internalfb.com/approval/";
                                                        } else if (C24750yX.A0W("T", 1, strA0t)) {
                                                            sbA0k = AnonymousClass001.A0k();
                                                            str = "https://www.internalfb.com/intern/tasks/?t=";
                                                        }
                                                    }
                                                    sbA0k.append(str3);
                                                    sbA0k.append(strGroup);
                                                    string = sbA0k.toString();
                                                }
                                            }
                                            c52a.A02 = string;
                                            c52a.A01 = iStart;
                                            c52a.A00 = iEnd;
                                            arrayListA0t.add(c52a);
                                        }
                                        sbA0k.append(str);
                                        strGroup = AbstractC93734aB.A18(strGroup, 1);
                                        sbA0k.append(strGroup);
                                        string = sbA0k.toString();
                                        c52a.A02 = string;
                                        c52a.A01 = iStart;
                                        c52a.A00 = iEnd;
                                        arrayListA0t.add(c52a);
                                    }
                                    sbA0k.append(str2);
                                    sbA0k.append(strA0t);
                                    string = sbA0k.toString();
                                    c52a.A02 = string;
                                    c52a.A01 = iStart;
                                    c52a.A00 = iEnd;
                                    arrayListA0t.add(c52a);
                                }
                                if (!arrayListA0t.isEmpty()) {
                                    Iterator itA0z = C18N.A0z(arrayListA0t);
                                    while (itA0z.hasNext()) {
                                        C52A c52a2 = (C52A) C18N.A0o(itA0z);
                                        ClickableSpan[] clickableSpanArrAwG = interfaceC163867lB2.AwG(spannableStringBuilder, c52a2.A01, c52a2.A00);
                                        C24750yX.A0C(clickableSpanArrAwG);
                                        for (ClickableSpan clickableSpan : clickableSpanArrAwG) {
                                            if (spannableStringBuilder.getSpanStart(clickableSpan) > c52a2.A01) {
                                                spannableStringBuilder.removeSpan(clickableSpan);
                                            }
                                        }
                                        String str4 = c52a2.A02;
                                        C24750yX.A0B(str4);
                                        interfaceC163867lB2.A9A(spannableStringBuilder, c52a2.A01, c52a2.A00, str4);
                                    }
                                } else if (!z9) {
                                    z8 = false;
                                }
                                messagingPerformanceLogger.A0a(threadKey, "add_links_end");
                                C0M4 c0m42 = c6te.A0A;
                                C183918l3 c183918l3 = (C183918l3) c0m42.get();
                                ThreadSummary threadSummary = c181488gO.A05;
                                C180148dZ c180148dZ = (C180148dZ) C1C7.A04(fbUserSession, 66586);
                                if (c180148dZ.A01(threadKey, threadSummary, null)) {
                                    String string2 = spannableStringBuilder.toString();
                                    ArrayList arrayList = new ArrayList();
                                    if (C183918l3.A03 == null) {
                                        C183918l3.A03 = Pattern.compile("\\$((\\d{1,3}(,\\d{3})*)|\\d+)(\\.\\d{1,2})?(?=\\s|\\.\\s|\\,\\s|$|\\.$|\\,$|\\?|\\!)");
                                    }
                                    Matcher matcher2 = C183918l3.A03.matcher(spannableStringBuilder);
                                    while (matcher2.find()) {
                                        int iStart2 = matcher2.start();
                                        int iEnd2 = matcher2.end();
                                        if (((ClickableSpan[]) spannableStringBuilder.getSpans(iStart2, iEnd2, ClickableSpan.class)).length <= 0) {
                                            try {
                                                C183928l4 c183928l4 = c183918l3.A02;
                                                String strSubstring = string2.substring(iStart2, iEnd2);
                                                CurrencyAmount.A01("USD");
                                                CurrencyAmount currencyAmountA00 = CurrencyAmount.A00(strSubstring, Currency.getInstance("USD"), c183928l4.A00.A04());
                                                if (currencyAmountA00.compareTo(AbstractC158187bQ.A00) <= 0) {
                                                    arrayList.add(new C207719tS(currencyAmountA00, c183918l3, iStart2, iEnd2));
                                                }
                                            } catch (ArithmeticException | NumberFormatException | ParseException unused) {
                                            }
                                        }
                                    }
                                    boolean zIsEmpty = arrayList.isEmpty();
                                    z5 = !zIsEmpty;
                                    if (!zIsEmpty && C18N.A1X((InterfaceC88924Cq) C273418w.A0D(((C182898j8) c180148dZ.A01.get()).A00), 36312651410904441L) && !arrayList.isEmpty()) {
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            C207719tS c207719tS = (C207719tS) it2.next();
                                            spannableStringBuilder.setSpan(new C1931699j(0, fbUserSession, c207719tS, c183918l3), c207719tS.A01, c207719tS.A00, 33);
                                        }
                                    }
                                } else {
                                    z5 = false;
                                }
                                ((C183918l3) c0m42.get()).A00 = new InterfaceC22016AeE() { // from class: X.8l5
                                    public final /* synthetic */ InterfaceC22016AeE A01;

                                    public C183938l5(InterfaceC22016AeE interfaceC22016AeE2) {
                                        interfaceC22016AeE = interfaceC22016AeE2;
                                    }

                                    @Override // p000X.InterfaceC22016AeE
                                    public void CJX(CurrencyAmount currencyAmount) {
                                        interfaceC22016AeE.CJX(currencyAmount);
                                    }
                                };
                                if (!z5) {
                                    z3 = false;
                                    if (z8) {
                                        z3 = true;
                                    }
                                }
                            }
                        }
                    }
                    ((C6TI) c6te.A08.get()).A01.A00.get();
                    c178338Zx = c178328Zw.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    c1ye = c178338Zx.A07;
                    c1ye.A05("messaging.threadview.message.spannable.MessageTextSpannableInterfaceSpec", "addSpans");
                    try {
                        if (c178338Zx.A00 == -1) {
                            int i3 = C178338Zx.A01(c178338Zx) ? 1 : 0;
                            if (C178338Zx.A00(c178338Zx)) {
                                i3++;
                            }
                            c178338Zx.A00 = i3;
                        }
                        try {
                            if (C178338Zx.A01(c178338Zx)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("presence.note.mention.spannable.NoteMentionSpannable", "addSpans");
                                try {
                                    NoteMentionSpannable noteMentionSpannable = c178338Zx.A02;
                                    NoteMetadata noteMetadata = noteMentionSpannable.A02.A03.A0v;
                                    if (noteMetadata != null) {
                                        ImmutableList immutableListA07 = noteMetadata.A00.A07("mentions", C153407Ff.class);
                                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                        Iterator<E> it3 = immutableListA07.iterator();
                                        while (it3.hasNext()) {
                                            arrayListA0t2.add(new C153397Fe(((C153407Ff) it3.next()).A00));
                                        }
                                        if (!arrayListA0t2.isEmpty()) {
                                            ((C81603qZ) C272118f.A01(100429)).A05(noteMentionSpannable.A00, noteMentionSpannable.A01, arrayListA0t2);
                                        }
                                    }
                                    long j = c1ye.A00;
                                    if (Systrace.A0F(j)) {
                                        C0CT.A00(j, 820237276);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            if (C178338Zx.A00(c178338Zx)) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.magicwords.consumption.spannable.MagicWordMessageSpannable", "addSpans");
                                MagicWordMessageSpannable magicWordMessageSpannable = c178338Zx.A01;
                                Spannable spannable = c178338Zx.A05;
                                C181488gO c181488gO2 = c178338Zx.A08;
                                ThreadKey threadKey2 = c178338Zx.A06;
                                C24750yX.A0G(spannable, 0);
                                C24750yX.A0G(c181488gO2, 1);
                                C24750yX.A0G(threadKey2, 2);
                                C8ZN c8zn = (C8ZN) c181488gO2.A04.A00(C8ZN.class);
                                if (c8zn != null) {
                                    ImmutableList immutableList2 = c8zn.A00;
                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                    Iterator<E> it4 = immutableList2.iterator();
                                    while (it4.hasNext()) {
                                        Object next = it4.next();
                                        if (!((MagicWordRange) next).A03) {
                                            arrayListA0t3.add(next);
                                        }
                                    }
                                    if (!arrayListA0t3.isEmpty()) {
                                        C0M4 c0m43 = magicWordMessageSpannable.A02.A00;
                                        c0m43.get();
                                        FbUserSession fbUserSession3 = magicWordMessageSpannable.A00;
                                        if (!C18N.A1X(C1CO.A08(), 36315099541349826L)) {
                                            C21375AKb c21375AKb = (C21375AKb) C273418w.A0D(magicWordMessageSpannable.A01);
                                            String str5 = c181488gO2.A0M;
                                            if (str5 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            c21375AKb.A00(spannable, fbUserSession3, threadKey2, str5, arrayListA0t3, C18N.A1X(C1CO.A09(c0m43), 36315099540759998L));
                                        }
                                    }
                                }
                                long j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            }
                            c1ye.A00();
                            if (!AbstractC182408iA.A05(message)) {
                                c6te.A0C.A04(spannableStringBuilder, null, z7);
                            } else if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c6te.A09.get())).Ac4(36322589961899148L)) {
                                c6te.A0D.A04(spannableStringBuilder, null, z7);
                            }
                            inlineEntityMetadata = message.A0t;
                            if (inlineEntityMetadata == null) {
                                Object objA042 = C1C7.A04(fbUserSession, 82407);
                                C78P c78p = new C78P(fbUserSession, threadKey, null, new C21422AMc(c0x0));
                                Object obj = c6te.A05.get();
                                D1G.A00(context, spannableStringBuilder, interfaceC165037nE.Api(), fbUserSession, new BTI(AbstractC93754aD.A04(obj, fbUserSession, 1), c78p, new C22660ApM(26, fbUserSession, obj)), threadKey, null, null, inlineEntityMetadata, null, new C50235OHv(1, capabilities, fbUserSession, c6te, objA042), false);
                                spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilder);
                            } else {
                                z6 = false;
                            }
                            return new C178368a2((!z3 || z4) ? new C30404ELn(context, spannableStringBuilder, c0x0, interfaceC22116Afy, c6te, c181488gO, c135486Wt) : null, spannableStringBuilder, z3, z4, ((ClickableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)).length > 0, z6);
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        c1ye.A00();
                        throw th2;
                    }
                }
                return new C178368a2(null, spannableStringBuilder, false, false, ((ClickableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)).length > 0, false);
            }
            C24750yX.A0G(message, 0);
        }
        secretStringA0G = message.A0F();
        C24750yX.A0C(secretStringA0G);
        spannableStringBuilder = new SpannableStringBuilder(C183868ky.A01(c183868ky, message, C183868ky.A02(c183868ky, message, secretStringA0G, null), z2));
        C82Q c82q2 = (C82Q) c6te.A04.get();
        ImmutableSet immutableSet2 = C2A7.A07;
        if (message.A1V == null) {
            if (num != C0RG.A00) {
                ThreadKey threadKey3 = message.A0V;
                Preconditions.checkNotNull(threadKey3);
                Preconditions.checkNotNull(interfaceC165037nE);
                Preconditions.checkNotNull(capabilities);
                C178328Zw c178328Zw2 = (C178328Zw) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_spannable_MessageTextSpannableInterfaceSpec", "All", new Object[]{spannableStringBuilder, c181488gO, context, interfaceC165037nE, capabilities, threadKey3, fbUserSession});
                C0M4 c0m44 = c6te.A06;
                C178348Zy c178348Zy3 = (C178348Zy) c0m44.get();
                boolean z72 = c181488gO.A0a;
                InterfaceC163867lB interfaceC163867lB3 = A0F;
                if (!boolValueOf.booleanValue()) {
                }
                z3 = false;
                if (immutableList != null) {
                }
                if (interfaceC22016AeE2 != null) {
                }
                ((C6TI) c6te.A08.get()).A01.A00.get();
                c178338Zx = c178328Zw2.A00;
                AtomicInteger atomicInteger2 = C1Y5.A04;
                atomicInteger2.getAndIncrement();
                c1ye = c178338Zx.A07;
                c1ye.A05("messaging.threadview.message.spannable.MessageTextSpannableInterfaceSpec", "addSpans");
                if (c178338Zx.A00 == -1) {
                }
                if (C178338Zx.A01(c178338Zx)) {
                }
                if (C178338Zx.A00(c178338Zx)) {
                }
                c1ye.A00();
                if (!AbstractC182408iA.A05(message)) {
                }
                inlineEntityMetadata = message.A0t;
                if (inlineEntityMetadata == null) {
                }
                return new C178368a2((!z3 || z4) ? new C30404ELn(context, spannableStringBuilder, c0x0, interfaceC22116Afy, c6te, c181488gO, c135486Wt) : null, spannableStringBuilder, z3, z4, ((ClickableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)).length > 0, z6);
            }
        }
        return new C178368a2(null, spannableStringBuilder, false, false, ((ClickableSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)).length > 0, false);
    }
}
