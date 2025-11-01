package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;

/* renamed from: X.9hP */
/* loaded from: classes5.dex */
public final class C201569hP {
    public Uri A00;
    public Bundle A01;
    public View A02;
    public String A03;
    public String A04;
    public Date A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(obj, this)) {
                C201569hP c201569hP = (C201569hP) obj;
                if (C24750yX.areEqual(this.A00, c201569hP.A00) && C24750yX.areEqual(this.A03, c201569hP.A03) && C24750yX.areEqual(this.A04, c201569hP.A04)) {
                    Bundle bundle = this.A01;
                    Bundle bundle2 = c201569hP.A01;
                    if (bundle == null) {
                        if (bundle2 == null) {
                        }
                    } else if (bundle2 != null && bundle.size() == bundle2.size()) {
                        Iterator<String> it = bundle.keySet().iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            Object obj2 = bundle.get(strA0h);
                            Object obj3 = bundle2.get(strA0h);
                            if (obj2 == null) {
                                if (obj3 == null) {
                                }
                            } else if (!obj2.equals(obj3)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.A00, this.A03, this.A04, this.A01, C18N.A0g()});
    }
}
