package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.aibot.digest.model.MetaAiDigestItem;
import java.util.List;

/* loaded from: classes6.dex */
public final class CG5 extends EH8 {
    public long A00;
    public List A01;

    @Override // p000X.C0X5
    public int A0D() {
        return this.A01.size();
    }

    @Override // p000X.EH8
    public Fragment A0J(int i) {
        MetaAiDigestItem metaAiDigestItem = (MetaAiDigestItem) this.A01.get(i);
        long j = this.A00;
        C24750yX.A0G(metaAiDigestItem, 0);
        B3Z b3z = new B3Z();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("extra_digest_item", metaAiDigestItem);
        bundleA0G.putLong("extra_thread_id", j);
        b3z.setArguments(bundleA0G);
        return b3z;
    }
}
