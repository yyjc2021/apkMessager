package p000X;

import android.app.Activity;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.IEw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38287IEw extends C0JW {
    public int A00;
    public Activity A01;
    public Uri A02;
    public FbUserSession A03;
    public C6HV A04;
    public MessengerStoryCreationLoggerData A05;
    public MediaResource A06;
    public Integer A07;
    public String A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C38287IEw) {
                C38287IEw c38287IEw = (C38287IEw) obj;
                if (!C24750yX.areEqual(this.A01, c38287IEw.A01) || this.A04 != c38287IEw.A04 || this.A00 != c38287IEw.A00 || !C24750yX.areEqual(this.A03, c38287IEw.A03) || !C24750yX.areEqual(this.A08, c38287IEw.A08) || !C24750yX.areEqual(this.A06, c38287IEw.A06) || !C24750yX.areEqual(this.A02, c38287IEw.A02) || !C24750yX.areEqual(this.A05, c38287IEw.A05) || this.A07 != c38287IEw.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.A05, (((AnonymousClass001.A04(this.A08, AnonymousClass002.A03(this.A03, (AnonymousClass002.A03(this.A04, C18N.A06(this.A01)) + this.A00) * 31)) + AnonymousClass001.A00(this.A06)) * 31) + AbstractC93734aB.A02(this.A02)) * 31);
        int iIntValue = this.A07.intValue();
        return iA03 + AbstractC22353AkE.A04(1 != iIntValue ? "PARTIAL" : "LIGHTWEIGHT", iIntValue);
    }
}
