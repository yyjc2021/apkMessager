package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Gl3 implements InterfaceC30069E7g {
    public final /* synthetic */ EGA A00;

    public Gl3(EGA ega) {
        this.A00 = ega;
    }

    @Override // p000X.InterfaceC30069E7g
    public void AKW(ImmutableList immutableList) {
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            EVq.A07((EVq) this.A00.A00, C18N.A0Z(it));
        }
        EVq eVq = (EVq) this.A00.A00;
        if (EVq.A0D(eVq)) {
            EVq.A05(eVq);
        }
    }
}
