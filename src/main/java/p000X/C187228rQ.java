package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannedString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.messages.Publicity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;

/* renamed from: X.8rQ */
/* loaded from: classes5.dex */
public final class C187228rQ {
    public final C273418w A00 = C273518x.A00(69414);
    public final C273418w A01 = AbstractC165607oQ.A0Q();

    /* JADX WARN: Removed duplicated region for block: B:110:0x0031 A[PHI: r0
      0x0031: PHI (r0v75 boolean) = (r0v10 boolean), (r0v16 boolean), (r0v64 boolean), (r0v73 boolean), (r0v79 boolean) binds: [B:130:0x00a9, B:139:0x00d9, B:146:0x010a, B:121:0x0079, B:109:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, Uri uri, FbUserSession fbUserSession, ThreadKey threadKey, C187228rQ c187228rQ, EnumC93794aH enumC93794aH, InterfaceC164647mX interfaceC164647mX, String str) throws NumberFormatException {
        boolean zA09;
        Message messageA00;
        EnumC27841Bf enumC27841Bf;
        C113955Wf c113955Wf = interfaceC164647mX instanceof C113955Wf ? (C113955Wf) interfaceC164647mX : null;
        if (C24750yX.areEqual(uri.getScheme(), "fb-biz-internal")) {
            zA09 = AbstractC10200Or.A09(context, ((HQV) C272118f.A01(101306)).Au1(context, uri.toString()));
            if (interfaceC164647mX != null) {
                str = ((AbstractC187088rA) interfaceC164647mX).A08;
            }
        } else if (C24750yX.areEqual(uri.getScheme(), "fb-messenger-secure") && C24750yX.areEqual(uri.getHost(), "memu_onboarding")) {
            Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
            intentA08.setData(uri);
            intentA08.putExtra(AbstractC76793hO.A00(181), threadKey);
            zA09 = AbstractC10200Or.A09(context, intentA08);
            if (interfaceC164647mX != null) {
            }
        } else if ((C24750yX.areEqual(uri.getScheme(), "fb-messenger-secure") || C24750yX.areEqual(uri.getScheme(), "fb-messenger")) && C24750yX.areEqual(uri.getHost(), "ai_studio_edit_character")) {
            Intent intentA082 = AnonymousClass001.A08("android.intent.action.VIEW");
            intentA082.setData(uri);
            zA09 = AbstractC10200Or.A09(context, intentA082);
            if (interfaceC164647mX != null) {
            }
        } else if ((C24750yX.areEqual(uri.getScheme(), "fb-messenger-secure") || C24750yX.areEqual(uri.getScheme(), "fb-messenger")) && C24750yX.areEqual(uri.getHost(), "ai_group_activity")) {
            zA09 = AbstractC10200Or.A09(context, new Intent("com.facebook.orca.notify.SECURE_VIEW", uri));
            if (interfaceC164647mX != null) {
            }
        } else {
            if (!C24750yX.areEqual(uri.getScheme(), "fb-messenger") || !C24750yX.areEqual(uri.getHost(), "threadkeystring")) {
                ((C34421GQn) C273418w.A0D(c187228rQ.A00)).A04(interfaceC164647mX != null ? ((AbstractC187088rA) interfaceC164647mX).A08 : null, "opened_by_link_handling_helper");
                boolean z = interfaceC164647mX instanceof C5W2;
                C140926iV c140926iV = (C140926iV) c187228rQ.A01.A00.get();
                if (z) {
                    C5W2 c5w2 = (C5W2) interfaceC164647mX;
                    messageA00 = null;
                    if (c5w2 == null || threadKey == null) {
                        messageA00 = null;
                    } else {
                        CharSequence charSequence = c5w2.A02;
                        if (charSequence != null) {
                            InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(98315);
                            C51X c51x = (C51X) C272118f.A01(68224);
                            String strValueOf = c5w2.A0A;
                            if (strValueOf == null) {
                                strValueOf = String.valueOf(c51x.A02());
                            }
                            C5W0 c5w0 = ((AbstractC187088rA) c5w2).A05;
                            UserKey userKey = c5w0.A03;
                            if (userKey != null && (enumC27841Bf = userKey.type) != null) {
                                Comparator comparator = ParticipantInfo.A0S;
                                C1CP c1cp = new C1CP();
                                c1cp.A01(enumC27841Bf, c5w0.A06);
                                c1cp.A0S = new Name(c5w0.A07);
                                c1cp.A0j = C1CS.A05;
                                ParticipantInfo participantInfo = new ParticipantInfo(new User(c1cp));
                                ThreadSummary threadSummaryA05 = ((C36611i3) C1C7.A02(null, fbUserSession, 16671)).A05(threadKey);
                                Long lValueOf = threadSummaryA05 != null ? Long.valueOf(threadSummaryA05.A0F) : null;
                                C5QF c5qf = new C5QF();
                                c5qf.A05(C2A9.A0M);
                                c5qf.A0D(AbstractC10760Rg.A0Z("sent.", strValueOf));
                                c5qf.A0V = threadKey;
                                c5qf.A02 = 0L;
                                c5qf.A1q = strValueOf;
                                c5qf.A1g = strValueOf;
                                c5qf.A05 = interfaceC17960lN.now();
                                c5qf.A04 = interfaceC17960lN.now();
                                c5qf.A0L = participantInfo;
                                c5qf.A2C = true;
                                c5qf.A03(C5QH.SEND);
                                c5qf.A1v = "mobile";
                                c5qf.A06(Publicity.A02);
                                c5qf.A1V = lValueOf;
                                c5qf.A0D(c5w2.A08);
                                c5qf.A0V = threadKey;
                                C5QF.A00(c5qf, c5w2.A03);
                                SpannedString spannedStringValueOf = SpannedString.valueOf(charSequence);
                                if (spannedStringValueOf == null) {
                                    spannedStringValueOf = new SpannedString("");
                                }
                                C167497sc[] c167497scArr = (C167497sc[]) spannedStringValueOf.getSpans(0, charSequence.length(), C167497sc.class);
                                if (c167497scArr == null) {
                                    c167497scArr = new C167497sc[0];
                                }
                                int length = spannedStringValueOf.length();
                                int length2 = 0;
                                while (true) {
                                    if (length2 >= length) {
                                        break;
                                    }
                                    if (spannedStringValueOf.charAt(length2) != ' ') {
                                        if (length2 == -1) {
                                            break;
                                        }
                                    } else {
                                        length2++;
                                    }
                                }
                                length2 = spannedStringValueOf.length();
                                ImmutableList.Builder builder = ImmutableList.builder();
                                for (C167497sc c167497sc : c167497scArr) {
                                    int spanStart = spannedStringValueOf.getSpanStart(c167497sc);
                                    String str2 = c167497sc.A01;
                                    int i = spanStart - length2;
                                    if (i < 0) {
                                        i = 0;
                                    }
                                    builder.add((Object) new ProfileRange(C0RG.A01, str2, i, spannedStringValueOf.getSpanEnd(c167497sc) - spanStart));
                                }
                                c5qf.A16 = C1C4.A01(builder);
                                messageA00 = AbstractC93734aB.A0g(c5qf);
                            }
                        }
                    }
                } else if (c113955Wf != null && threadKey != null) {
                    messageA00 = C7UJ.A00(threadKey, c113955Wf);
                }
                c140926iV.A0J(context, uri, fbUserSession, messageA00, threadKey, enumC93794aH, str);
                return;
            }
            Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", uri);
            intent.putExtra(AbstractC76793hO.A00(15), false);
            zA09 = AbstractC10200Or.A09(context, intent);
            if (interfaceC164647mX != null) {
            }
        }
        ((C34421GQn) C273418w.A0D(c187228rQ.A00)).A03(C0RG.A0C, str, zA09 ? null : "launch_internal_activity_failure", zA09);
    }

    public final void A01(Context context, Uri uri, FbUserSession fbUserSession) {
        A03(context, uri, fbUserSession, null, EnumC93794aH.A0i, null, null);
    }

    public final void A02(Context context, Uri uri, FbUserSession fbUserSession) {
        A03(context, uri, fbUserSession, null, EnumC93794aH.A13, null, null);
    }

    @NeverInline
    public void A03(Context context, Uri uri, FbUserSession fbUserSession, ThreadKey threadKey, EnumC93794aH enumC93794aH, InterfaceC164647mX interfaceC164647mX, String str) {
        AbstractC93764aE.A13(fbUserSession, context, uri);
        A00(context, uri, fbUserSession, threadKey, this, enumC93794aH, interfaceC164647mX, str);
    }

    public final void A04(Context context, Uri uri, FbUserSession fbUserSession, EnumC93794aH enumC93794aH) {
        A03(context, uri, fbUserSession, null, enumC93794aH, null, null);
    }
}
