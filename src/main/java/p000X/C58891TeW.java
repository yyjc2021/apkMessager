package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.TeW, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58891TeW implements UAD {
    public final AnonymousClass061 A00 = new AnonymousClass061();

    @Override // p000X.UAD
    public void BoK(TN2 tn2, Integer num, boolean z) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                ((UAD) listA00.get(i)).BoK(tn2, num, z);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.UAD
    public void BzH(SZG szg, SZG szg2, ImmutableList immutableList, int i) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((UAD) listA00.get(i2)).BzH(szg, szg2, immutableList, i);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.UAD
    public void CXB(SZG szg) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                ((UAD) listA00.get(i)).CXB(szg);
            }
        } finally {
            anonymousClass061.A01();
        }
    }
}
