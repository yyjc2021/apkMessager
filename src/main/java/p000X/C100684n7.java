package p000X;

import com.facebook.messaging.model.share.Share;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4n7 */
/* loaded from: classes4.dex */
public final class C100684n7 {
    public final C100694n8 A01 = (C100694n8) AbstractC272018e.A05(49172);
    public final C4n5 A00 = (C4n5) C272118f.A01(98422);

    @NeverInline
    public C100684n7() {
    }

    public ImmutableList A00(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return ImmutableList.m410of();
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = this.A00.A01(str).iterator();
        while (it.hasNext()) {
            builder.add((Object) this.A01.A03((AbstractC38141kx) it.next()));
        }
        return builder.build();
    }

    public String A01(List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C77173i9 c77173i9 = new C77173i9(C38941mF.A00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c77173i9.A0h(this.A01.A04((Share) it.next()));
        }
        return c77173i9.toString();
    }
}
