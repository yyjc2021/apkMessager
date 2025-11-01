package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.secrettypes.SecretString;
import com.google.common.collect.ImmutableList;

/* renamed from: X.5xX */
/* loaded from: classes4.dex */
public final class C5xX {
    public final C273418w A03 = AbstractC93734aB.A0Z();
    public final C273418w A04 = C273518x.A00(32937);
    public final C273418w A02 = AbstractC93754aD.A0Q(49184);
    public final C273418w A06 = C273518x.A00(49730);
    public final C273418w A01 = C273518x.A00(100499);
    public final C273418w A05 = C273318u.A00(101378);
    public final Context A00 = C18N.A0D();

    /* JADX WARN: Code restructure failed: missing block: B:37:0x002d, code lost:
    
        if (r10.startsWith(r5) == false) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.text.SpannableString, java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CharSequence A00(FbUserSession fbUserSession, Message message, C5xX c5xX, String str, boolean z) {
        ThreadKey threadKey;
        String strA09;
        int length;
        ParticipantInfo participantInfoA05 = ((C876846i) C273418w.A0D(c5xX.A04)).A05(fbUserSession, message);
        ?? spannableString = "";
        if (participantInfoA05 == null || (threadKey = message.A0V) == null || (strA09 = ((C36611i3) C1C7.A05(fbUserSession, 16671)).A09(participantInfoA05, threadKey)) == null) {
            return str == null ? spannableString : str;
        }
        if (z) {
            if (z) {
                strA09 = AbstractC93744aC.A0l(c5xX.A00.getResources(), strA09, 2132025651);
            }
            spannableString = new SpannableString(c5xX.A00.getResources().getString(2132034195, strA09, str));
            if (strA09 != null && (length = strA09.length()) <= spannableString.length()) {
                spannableString.setSpan(new StyleSpan(1), 0, length, 33);
                return spannableString;
            }
        } else {
            String str2 = C101044nh.A0B;
            if (str != null) {
            }
        }
    }

    public final CharSequence A01(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary) {
        ImmutableList immutableList;
        C24750yX.A0G(message, 0);
        String strA06 = ((C101044nh) C273418w.A0D(this.A02)).A06(message, threadSummary != null ? threadSummary.BIp() : null);
        if (ThreadKey.A0g(message.A0V) || (threadSummary != null && ThreadKey.A0v(threadSummary.A0i) && (immutableList = threadSummary.A1B) != null && immutableList.size() == 2)) {
            return strA06;
        }
        C271818c c271818cA00 = C271818c.A00(67762);
        if (threadSummary != null) {
            ThreadKey threadKey = threadSummary.A0i;
            if (threadKey.A13() && !((C34781ei) c271818cA00.get()).A1T(C18O.A0g(threadKey))) {
                C34781ei.A02((C34781ei) c271818cA00.get());
                if (C18N.A1X(C1CO.A03(), 72340211482235400L)) {
                    return strA06;
                }
            }
        }
        return A00(fbUserSession, message, this, strA06, false);
    }

    public final CharSequence A02(FbUserSession fbUserSession, Message message, boolean z) throws Resources.NotFoundException {
        Resources resources;
        int i;
        Object[] objArr;
        String strA09;
        SecretString secretString;
        CharSequence string;
        C24750yX.A0G(fbUserSession, 2);
        C876846i c876846i = (C876846i) C273418w.A0D(this.A04);
        ThreadKey threadKey = message.A0V;
        ThreadSummary threadSummaryA06 = c876846i.A06(fbUserSession, threadKey);
        C0M4 c0m4 = this.A03.A00;
        if (((C78773lK) c0m4.get()).A07(message, threadSummaryA06)) {
            c0m4.get();
            string = A00(fbUserSession, message, this, threadSummaryA06 == null ? AbstractC93734aB.A13(message) : ((C101044nh) C273418w.A0D(this.A02)).A06(message, threadSummaryA06.BIp()), z);
        } else {
            if (z) {
                ParticipantInfo participantInfo = message.A0L;
                strA09 = null;
                if (participantInfo != null && threadKey != null) {
                    strA09 = ((C36611i3) C1C7.A02(null, fbUserSession, 16671)).A09(participantInfo, threadKey);
                }
                resources = this.A00.getResources();
                i = 2132025651;
                objArr = new Object[1];
            } else {
                resources = this.A00.getResources();
                i = 2132032908;
                objArr = new Object[1];
                ParticipantInfo participantInfo2 = message.A0L;
                strA09 = (participantInfo2 == null || (secretString = participantInfo2.A0A) == null) ? null : secretString.A00;
            }
            objArr[0] = strA09;
            string = resources.getString(i, objArr);
        }
        C126525xY c126525xY = (C126525xY) C273418w.A0D(this.A06);
        int iA03 = C0CS.A03(c126525xY.A00.getResources(), 250.0f);
        if (string != null) {
            TextPaint textPaint = c126525xY.A01;
            if (textPaint.getTypeface() != null) {
                string = TextUtils.ellipsize(string, textPaint, iA03, TextUtils.TruncateAt.END).toString();
            }
        }
        C24750yX.A0C(string);
        return string;
    }
}
