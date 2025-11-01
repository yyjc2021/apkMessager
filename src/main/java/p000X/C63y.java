package p000X;

import android.app.Person;
import android.content.pm.ShortcutInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.63y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C63y {
    public final int A00;
    public final Person A01;
    public final ShortcutInfo A02;
    public final ThreadKey A03;
    public final String A04;

    public C63y(Person person, ShortcutInfo shortcutInfo, ThreadKey threadKey, String str, int i) {
        this.A04 = str;
        this.A00 = i;
        this.A01 = person;
        C2N6.A07(shortcutInfo, "shortcutInfo");
        this.A02 = shortcutInfo;
        this.A03 = threadKey;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C63y) {
                C63y c63y = (C63y) obj;
                if (!C24750yX.areEqual(this.A04, c63y.A04) || this.A00 != c63y.A00 || !C24750yX.areEqual(this.A01, c63y.A01) || !C24750yX.areEqual(this.A02, c63y.A02) || !C24750yX.areEqual(this.A03, c63y.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A01, (C2N6.A03(this.A04) * 31) + this.A00)));
    }
}
