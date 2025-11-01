package p000X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.QzY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54278QzY implements C6KA {
    public final /* synthetic */ boolean A00;
    public final /* synthetic */ boolean A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C54278QzY(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A00 = z;
        this.A04 = z2;
        this.A03 = z3;
        this.A01 = z4;
        this.A02 = z5;
    }

    @Override // p000X.C6KA
    public List Ais(String str, boolean z, boolean z2) {
        C6KA c6ka = C6KA.A00;
        c6ka.getClass();
        ArrayList arrayListA0v = AnonymousClass001.A0v(c6ka.Ais(str, z, z2));
        C6K9.A01(str, arrayListA0v, this.A00, this.A04, this.A03);
        if ("video/av01".equals(str) || this.A01) {
            Collections.sort(arrayListA0v, new C55011RWx(str, this, 1));
            AbstractC103564sq.A02("MediaCodecSelectorHelper", "%s dec order (sw first) %s", str, arrayListA0v);
        }
        return arrayListA0v;
    }
}
