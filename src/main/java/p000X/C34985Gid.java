package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.Gid */
/* loaded from: classes7.dex */
public final class C34985Gid implements HMW {
    public ImmutableList A00;

    @Override // p000X.HMW
    public boolean BPm(Uri uri) {
        ImmutableList immutableList = this.A00;
        if (!(immutableList instanceof Collection) || !immutableList.isEmpty()) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                if (((HMW) it.next()).BPm(uri)) {
                    return true;
                }
            }
        }
        return false;
    }
}
