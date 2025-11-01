package p000X;

import androidx.media3.common.Timeline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6NB */
/* loaded from: classes4.dex */
public final class C6NB implements InterfaceC163377kM {
    public int A00;
    public boolean A01;
    public final C6NC A02;
    public final List A04 = new ArrayList();
    public final Object A03 = new Object();

    public C6NB(InterfaceC56006RuA interfaceC56006RuA, boolean z) {
        this.A02 = new C6NC(interfaceC56006RuA, z);
    }

    @Override // p000X.InterfaceC163377kM
    public Timeline BJm() {
        return this.A02.A00;
    }

    @Override // p000X.InterfaceC163377kM
    public Object BLh() {
        return this.A03;
    }
}
