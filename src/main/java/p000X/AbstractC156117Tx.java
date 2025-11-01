package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.7Tx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156117Tx {
    public static final boolean A00(Message message) {
        String str;
        String str2;
        String str3 = message.A1w;
        return (str3 == null || AbstractC18130li.A0Q(str3) || (str = message.A1y) == null || AbstractC18130li.A0Q(str) || (str2 = message.A0E().A00) == null || AbstractC18130li.A0Q(str2)) ? false : true;
    }
}
