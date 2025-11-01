package p000X;

import java.util.List;

/* renamed from: X.1LX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1LX extends C49G {
    public final AnonymousClass061 A00 = new AnonymousClass061();

    @Override // p000X.C49G
    public void A00(C99034jw c99034jw, C06T c06t) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i = 0; i < size; i++) {
                C3D6.A00((AnonymousClass471) listA00.get(i), c99034jw, c06t);
            }
        } finally {
            anonymousClass061.A01();
        }
    }

    @Override // p000X.C49G, p000X.AnonymousClass471
    public void C3j(int i) {
        AnonymousClass061 anonymousClass061 = this.A00;
        List listA00 = anonymousClass061.A00();
        try {
            int size = listA00.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((AnonymousClass471) listA00.get(i2)).C3j(i);
            }
        } finally {
            anonymousClass061.A01();
        }
    }
}
