package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.6Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132066Jk {
    public final String A00;
    public final List A01;
    public final boolean A02;

    public C132066Jk(String str, List list, boolean z) {
        this.A01 = new ArrayList(list);
        this.A00 = str;
        this.A02 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C132066Jk c132066Jk = (C132066Jk) obj;
                if (this.A02 == c132066Jk.A02 && this.A01.equals(c132066Jk.A01)) {
                    String str = this.A00;
                    String str2 = c132066Jk.A00;
                    if (str != null) {
                        if (str.equals(str2)) {
                        }
                    } else if (str2 == null) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CaptionsState{availableTextLanguages=");
        sbA0k.append(this.A01);
        sbA0k.append(", selectedTextLanguage='");
        sbA0k.append(this.A00);
        sbA0k.append('\'');
        sbA0k.append(AbstractC36434HSp.A00(64));
        sbA0k.append(this.A02);
        return AnonymousClass001.A0f(sbA0k);
    }

    public C132066Jk() {
        this(null, Collections.emptyList(), false);
    }
}
