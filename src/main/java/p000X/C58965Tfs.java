package p000X;

/* renamed from: X.Tfs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58965Tfs implements EAY {
    public final /* synthetic */ C27329Csm A00;

    public C58965Tfs(C27329Csm c27329Csm) {
        this.A00 = c27329Csm;
    }

    @Override // p000X.EAY
    public boolean Bzh(int i) {
        return false;
    }

    @Override // p000X.EAY
    public void C6S(int i, boolean z) {
    }

    @Override // p000X.EAY
    public void C92() {
    }

    @Override // p000X.EAY
    public void CZF(int i, String str) {
        TG3 tg3 = this.A00.A03.A00.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        tg3.A06 = str;
        boolean zA00 = TG3.A00(tg3);
        if (tg3.A09 != zA00) {
            tg3.A09 = zA00;
            tg3.A01();
        }
    }
}
