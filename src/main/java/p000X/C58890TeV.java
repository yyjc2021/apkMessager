package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.TeV, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58890TeV implements InterfaceC60145UAn {
    public final AnonymousClass061 A00 = new AnonymousClass061();

    @Override // p000X.InterfaceC60145UAn
    public void Bpe(TNC tnc) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC60145UAn) listA00.get(i)).Bpe(tnc);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.InterfaceC60145UAn
    public void BzI(TNC tnc, TNC tnc2, ImmutableList immutableList, int i) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((InterfaceC60145UAn) listA00.get(i2)).BzI(tnc, tnc2, immutableList, i);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.InterfaceC60145UAn
    public void CCJ(TN2 tn2, Integer num, Object obj, Throwable th) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC60145UAn) listA00.get(i)).CCJ(tn2, num, obj, th);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.InterfaceC60145UAn
    public void CCb(TN2 tn2, Integer num, Object obj) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC60145UAn) listA00.get(i)).CCb(tn2, num, obj);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.InterfaceC60145UAn
    public void CCs(TN2 tn2, Integer num, Object obj, boolean z) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                ((InterfaceC60145UAn) listA00.get(i)).CCs(tn2, num, obj, z);
            }
        } finally {
            anonymousClass061.A01();
        }
    }
}
