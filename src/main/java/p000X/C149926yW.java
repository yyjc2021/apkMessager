package p000X;

import android.content.Context;
import android.text.SpannedString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6yW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149926yW implements InterfaceC30102E8o {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C149926yW(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = fbUserSession;
        this.A01 = C27791Ba.A00(context, 69572);
        this.A00 = C273518x.A00(68224);
    }

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        C5W2 c5w2;
        CharSequence charSequence;
        C24750yX.A0I(interfaceC164647mX, threadKey);
        if (!(interfaceC164647mX instanceof C5W2) || (charSequence = (c5w2 = (C5W2) interfaceC164647mX).A02) == null || charSequence.length() == 0) {
            return null;
        }
        String strA00 = c5w2.A0A;
        if (strA00 == null) {
            strA00 = C51X.A00(this.A00);
        }
        C5QF c5qf = new C5QF(((A6P) C273418w.A0D(this.A01)).A0K(this.A02, threadKey, strA00, c5w2.A03));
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
            String str = c167497sc.A01;
            int i = spanStart - length2;
            if (i < 0) {
                i = 0;
            }
            builder.add((Object) new ProfileRange(C0RG.A01, str, i, spannedStringValueOf.getSpanEnd(c167497sc) - spanStart));
        }
        c5qf.A16 = C1C4.A01(builder);
        return AbstractC93734aB.A0g(c5qf);
    }
}
