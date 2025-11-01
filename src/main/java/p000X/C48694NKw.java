package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;

/* renamed from: X.NKw */
/* loaded from: classes9.dex */
public final class C48694NKw {
    public final C0M4 A0A = C271818c.A00(65728);
    public final C0M4 A01 = C271818c.A00(114953);
    public final C0M4 A00 = C271918d.A00(132769);
    public final C0M4 A0C = C271918d.A00(132770);
    public final C0M4 A02 = C271918d.A00(132768);
    public final C0M4 A0B = C271818c.A00(132767);
    public final C0M4 A07 = C271918d.A00(131513);
    public final C0M4 A05 = C271918d.A00(132505);
    public final C0M4 A0D = AbstractC36436HSr.A0X();
    public final C0M4 A04 = C271818c.A00(132773);
    public final C0M4 A09 = C271818c.A00(132777);
    public final C0M4 A08 = C271818c.A00(132776);
    public final C0M4 A03 = C271818c.A00(132772);
    public final C0M4 A06 = C271818c.A00(132775);
    public final C0M4 A0E = C271918d.A00(115148);

    public static final C48694NKw A00() {
        return new C48694NKw();
    }

    public static ImmutableList A01(C48694NKw c48694NKw, List list, int i, int i2, int i3) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i4 = 0; i4 < Math.min(list.size(), i3); i4++) {
            NCY ncy = (NCY) c48694NKw.A0E.get();
            Uri uri = (Uri) list.get(i4);
            C28371Dz c28371Dz = (C28371Dz) c48694NKw.A0A.get();
            SettableFuture settableFutureA0f = C18N.A0f();
            C2F8 c2f8A01 = C2F8.A01(uri);
            c2f8A01.A06 = new C78303kQ(i, i2, 2048.0f, 0.6666667f);
            c2f8A01.A0C = new C49526Npz();
            ((C2DT) C273418w.A0D(ncy.A00)).A09(c2f8A01.A04(), NCY.A01).DDv(new LZm(uri, c28371Dz, settableFutureA0f, i, i2), c28371Dz);
            builder.add((Object) settableFutureA0f);
        }
        return builder.build();
    }
}
