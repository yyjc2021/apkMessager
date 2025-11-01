package p000X;

import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G8M {
    public final C273418w A00 = ECG.A0H();

    public final ImmutableList A00(ImmutableList immutableList, String str, boolean z) {
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        boolean z2 = false;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object f2s = (FSz) it.next();
            if (f2s instanceof F2r) {
                ImmutableList immutableListBuild = builder2.build();
                if (!immutableListBuild.isEmpty()) {
                    int i2 = i + 1;
                    boolean z6 = z3 && z4;
                    C31751Eru c31751Eru = new C31751Eru();
                    c31751Eru.A00 = i;
                    c31751Eru.A01 = immutableListBuild;
                    c31751Eru.A03 = z6;
                    c31751Eru.A02 = z5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c31751Eru);
                    builder2 = ImmutableList.builder();
                    i = i2;
                    z3 = false;
                    z4 = false;
                    z5 = false;
                }
            } else if (f2s instanceof F2s) {
                C41321rL c41321rLA0R = ECH.A0R(this.A00);
                F2s f2s2 = (F2s) f2s;
                User user = f2s2.A05;
                if (C2wZ.A00(c41321rLA0R, str, user.A1S)) {
                    G51 g51 = new G51(f2s2.A02, f2s2.A03, f2s2.A04, user);
                    g51.A01 = f2s2.A01;
                    g51.A02 = f2s2.A06;
                    g51.A00 = f2s2.A00;
                    f2s = new F2s(g51);
                }
                F2s f2s3 = (F2s) f2s;
                C51b c51b = f2s3.A03;
                C51b c51b2 = C51b.A07;
                if (c51b == c51b2) {
                    z5 = true;
                }
                if (!z || c51b == c51b2) {
                    if (f2s3.A05.A0C()) {
                        z4 = true;
                    } else {
                        z3 = true;
                    }
                }
            }
            builder2.add(f2s);
        }
        ImmutableList immutableListBuild2 = builder2.build();
        if (!immutableListBuild2.isEmpty()) {
            if (z3 && z4) {
                z2 = true;
            }
            C31751Eru c31751Eru2 = new C31751Eru();
            c31751Eru2.A00 = i;
            c31751Eru2.A01 = immutableListBuild2;
            c31751Eru2.A03 = z2;
            c31751Eru2.A02 = z5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c31751Eru2);
        }
        return C1C4.A01(builder);
    }
}
