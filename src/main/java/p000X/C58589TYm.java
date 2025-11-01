package p000X;

import androidx.compose.runtime.MutableState;

/* renamed from: X.TYm */
/* loaded from: classes11.dex */
public final class C58589TYm implements U7M {
    public final /* synthetic */ C58592TYp A00;

    public C58589TYm(C58592TYp c58592TYp) {
        this.A00 = c58592TYp;
    }

    @Override // p000X.U7M
    public float Cu9(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        C58592TYp c58592TYp = this.A00;
        float fA00 = C18N.A00(c58592TYp.A05.invoke(Float.valueOf(f)));
        MutableState.A01(c58592TYp.A03, C18O.A1T((fA00 > 0.0f ? 1 : (fA00 == 0.0f ? 0 : -1))));
        MutableState.A01(c58592TYp.A02, fA00 < 0.0f);
        return fA00;
    }
}
