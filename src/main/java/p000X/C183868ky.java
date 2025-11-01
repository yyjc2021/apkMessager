package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8ky */
/* loaded from: classes5.dex */
public final class C183868ky {
    public int A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final InterfaceC77103i2 A08;
    public final C54212bL A09;

    public C183868ky(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A08 = (InterfaceC77103i2) C272118f.A01(66287);
        this.A06 = C273318u.A01(contextA00, 49184);
        this.A07 = C273318u.A01(contextA00, 66264);
        this.A05 = C273318u.A00(68001);
        this.A03 = C273318u.A01(contextA00, 66203);
        this.A05.A00.get();
        this.A09 = new C54212bL(contextA00, null, null, ((MigColorScheme) this.A03.A00.get()).B7S(), ((MigColorScheme) this.A03.A00.get()).BCT(), ((MigColorScheme) this.A03.A00.get()).BCT(), contextA00.getResources().getDimensionPixelSize(C2IH.A06.textSizeResId), C01942._name_removed__res_0x7f1f071f, C01942._name_removed__res_0x7f1f071e, true, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311118104431372L), false, false, false, false, true);
        this.A04 = C273318u.A00(67905);
        this.A00 = -1;
    }

    public static final int A00(C183868ky c183868ky) {
        int i = c183868ky.A00;
        if (i != -1) {
            return i;
        }
        Context context = c183868ky.A01;
        int iA02 = C0DE.A02(context, R.attr._name_removed__res_0x7f0409db, context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190118)) - C0CS.A00(context, 1.0f);
        c183868ky.A00 = iA02;
        return iA02;
    }

    public static final SpannableStringBuilder A01(C183868ky c183868ky, Message message, String str, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        C273418w c273418w;
        C6TI c6ti;
        InterfaceC77103i2 interfaceC77103i2;
        C273418w c273418wA02 = AbstractC29061Hl.A02(c183868ky.A02, 66539);
        if (message.A14.isEmpty() || !((ViewerContext) C273418w.A0D(c183868ky.A07)).mIsPageContext) {
            boolean zA00 = ((C181278g2) c273418wA02.A00.get()).A00(message);
            ImmutableList immutableList = C2A7.A06;
            message.A1B.containsKey("message_with_markdown");
            spannableStringBuilder = new SpannableStringBuilder(Spannable.Factory.getInstance().newSpannable(str));
            c183868ky.A03(spannableStringBuilder, zA00);
            c273418w = c183868ky.A05;
            c6ti = (C6TI) c273418w.A00.get();
        } else {
            spannableStringBuilder = AbstractC165607oQ.A0A(Spannable.Factory.getInstance().newSpannable(str));
            boolean zA002 = ((C181278g2) C273418w.A0D(c273418wA02)).A00(message);
            ImmutableList immutableList2 = C2A7.A06;
            ImmutableMap immutableMap = message.A1B;
            immutableMap.containsKey("message_with_markdown");
            c183868ky.A03(spannableStringBuilder, zA002);
            c273418w = c183868ky.A05;
            c6ti = (C6TI) C273418w.A0D(c273418w);
            immutableMap.containsKey("message_with_markdown");
        }
        c6ti.A00.A00.get();
        c273418w.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157245464322221L) && (interfaceC77103i2 = c183868ky.A08) != null) {
            if (z) {
                boolean zBbq = interfaceC77103i2.Bbq(spannableStringBuilder, 3);
                Context context = c183868ky.A01;
                Resources resources = context.getResources();
                int i = R.integer._name_removed__res_0x7f0c0018;
                if (zBbq) {
                    i = R.integer._name_removed__res_0x7f0c000c;
                }
                interfaceC77103i2.A7b(spannableStringBuilder, (int) TypedValue.applyDimension(1, resources.getInteger(i), context.getResources().getDisplayMetrics()));
            } else {
                interfaceC77103i2.A7c(spannableStringBuilder, A00(c183868ky));
            }
        }
        Context context2 = c183868ky.A01;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324535582152356L)) {
            spannableStringBuilder.insert(0, (CharSequence) "_");
            Drawable drawable = context2.getDrawable(C01892.msgr_ic_gallery);
            if (drawable == null) {
                throw AnonymousClass001.A0O();
            }
            spannableStringBuilder.setSpan(new C37180Hjy(drawable), 0, 1, 33);
        }
        return spannableStringBuilder;
    }

    public static final String A02(C183868ky c183868ky, Message message, SecretString secretString, String str) {
        CharSequence charSequenceSubSequence;
        String str2 = secretString.A00;
        if (str2 == null || AbstractC18130li.A0Q(str2)) {
            String strA02 = C101044nh.A02(message, null, null, (C101044nh) C273418w.A0D(c183868ky.A06));
            C24750yX.A0C(strA02);
            return strA02;
        }
        if (!message.A28 || str == null || AbstractC18130li.A0Q(str)) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                int i2 = length;
                if (!z) {
                    i2 = i;
                }
                boolean zA1J = AbstractC93764aE.A1J(str2, i2);
                if (z) {
                    if (!zA1J) {
                        break;
                    }
                    length--;
                } else if (zA1J) {
                    i++;
                } else {
                    z = true;
                }
            }
            charSequenceSubSequence = str2.subSequence(i, length + 1);
        } else {
            int length2 = str.length() - 1;
            int i3 = 0;
            boolean z2 = false;
            while (i3 <= length2) {
                int i4 = length2;
                if (!z2) {
                    i4 = i3;
                }
                boolean zA1J2 = AbstractC93764aE.A1J(str, i4);
                if (z2) {
                    if (!zA1J2) {
                        break;
                    }
                    length2--;
                } else if (zA1J2) {
                    i3++;
                } else {
                    z2 = true;
                }
            }
            charSequenceSubSequence = str.subSequence(i3, length2 + 1);
        }
        return charSequenceSubSequence.toString();
    }

    private final void A03(Editable editable, boolean z) {
        C0M4 c0m4 = this.A05.A00;
        ((C6TI) c0m4.get()).A00.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311118104300299L)) {
            C273418w.A0G(((C6TI) c0m4.get()).A01);
            this.A09.A04(editable, null, z);
        }
    }

    private final boolean A04(Message message) {
        String str = message.A0F().A00;
        return str != null && str.length() != 0 && message.A10.isEmpty() && message.A09 == null && this.A08.Bbp(str);
    }

    public final SpannableStringBuilder A05(String str, int i) {
        InterfaceC77103i2 interfaceC77103i2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Spannable.Factory.getInstance().newSpannable(str));
        C0M4 c0m4 = this.A05.A00;
        ((C6TI) c0m4.get()).A00.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311118104300299L)) {
            this.A09.A04(spannableStringBuilder, null, false);
        }
        c0m4.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157245464322221L) && (interfaceC77103i2 = this.A08) != null) {
            interfaceC77103i2.A7c(spannableStringBuilder, i);
        }
        return spannableStringBuilder;
    }

    public final String A06(ParticipantInfo participantInfo, ThreadKey threadKey) {
        C36611i3 c36611i3 = (C36611i3) AbstractC29061Hl.A06(this.A02, 16671);
        if (participantInfo != null) {
            return c36611i3.A09(participantInfo, threadKey);
        }
        throw AnonymousClass001.A0O();
    }

    public final boolean A07(Message message) {
        C24750yX.A0G(message, 0);
        this.A05.A00.get();
        FbUserSession fbUserSession = this.A02;
        boolean z = false;
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342157245464322221L)) {
            return false;
        }
        if (message.A1I.intValue() > 0 && ((C178908b1) this.A04.A00.get()).A00(message)) {
            z = true;
        }
        String str = message.A1f;
        if (str == null || z) {
            return A04(message);
        }
        C17340kF c17340kF = (C17340kF) AbstractC29061Hl.A06(fbUserSession, 67259);
        C178318Zv c178318Zv = (C178318Zv) c17340kF.A03(str);
        if (c178318Zv == null) {
            c178318Zv = new C178318Zv();
            c17340kF.A05(str, c178318Zv);
        }
        Boolean bool = c178318Zv.A00;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zA04 = A04(message);
        c178318Zv.A00 = Boolean.valueOf(zA04);
        return zA04;
    }
}
