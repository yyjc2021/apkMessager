package p000X;

import android.net.Uri;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.BRz */
/* loaded from: classes6.dex */
public final class C23948BRz extends C0JW {

    /* renamed from: $t */
    public final int f1070$t = 1;
    public final long A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;
    public final String A05;

    public C23948BRz(Uri uri, Uri uri2, Boolean bool, String str, String str2, long j) {
        C24750yX.A0G(uri, 1);
        this.A03 = uri;
        this.A00 = j;
        this.A05 = str;
        this.A04 = str2;
        this.A02 = uri2;
        this.A01 = bool;
    }

    public boolean equals(Object obj) {
        if (1 - this.f1070$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23948BRz)) {
            return false;
        }
        C23948BRz c23948BRz = (C23948BRz) obj;
        return c23948BRz.f1070$t == 1 && C24750yX.areEqual(this.A03, c23948BRz.A03) && this.A00 == c23948BRz.A00 && C24750yX.areEqual(this.A05, c23948BRz.A05) && C24750yX.areEqual(this.A04, c23948BRz.A04) && C24750yX.areEqual(this.A02, c23948BRz.A02) && C24750yX.areEqual(this.A01, c23948BRz.A01);
    }

    public int hashCode() {
        if (1 - this.f1070$t != 0) {
            return super.hashCode();
        }
        return ((((((AbstractC22364AkP.A00(this.A00, C18N.A06(this.A03)) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        if (1 - this.f1070$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SharedLink(uri=");
        sbA0k.append(this.A03);
        sbA0k.append(", timestampMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", linkTitle=");
        sbA0k.append(this.A05);
        sbA0k.append(", linkSubtitle=");
        sbA0k.append(this.A04);
        sbA0k.append(", linkImageUri=");
        sbA0k.append(this.A02);
        sbA0k.append(", isBlockedByUser=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    public C23948BRz(Uri uri, Message message, ThreadKey threadKey, String str, String str2, long j) {
        AbstractC22360AkL.A1N(threadKey, str2);
        this.A03 = threadKey;
        this.A05 = str;
        this.A02 = message;
        this.A04 = str2;
        this.A00 = j;
        this.A01 = uri;
    }
}
