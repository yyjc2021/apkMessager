package p000X;

import android.view.View;
import java.util.Comparator;

/* renamed from: X.Twn */
/* loaded from: classes11.dex */
public final class C59752Twn implements Comparator {
    public View A00;
    public C56375S3u A01;
    public C42121sv A02;
    public C42121sv A03;
    public C2JQ A04;
    public U6C A05;

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null) {
                if (obj2 == null) {
                    return 1;
                }
                C42121sv c42121sv = this.A02;
                Object objA04 = c42121sv.A04(obj);
                Object objA042 = c42121sv.A04(obj2);
                if (objA04 == objA042) {
                    if (objA04 != null) {
                        if (obj != objA04 && (obj2 == objA04 || this.A03.A04(obj) == null)) {
                            return 1;
                        }
                    }
                } else if (objA04 != null) {
                    obj = objA04;
                }
                if (objA042 != null) {
                    obj2 = objA042;
                }
                if (objA04 != null || objA042 != null) {
                    C56375S3u c56375S3u = this.A01;
                    return c56375S3u.A05(obj) < c56375S3u.A05(obj2) ? -1 : 1;
                }
            }
            return -1;
        }
        return 0;
    }
}
