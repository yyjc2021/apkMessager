package p000X;

/* renamed from: X.Dc7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28517Dc7 implements C4LW {
    public final Object A00;
    public final /* synthetic */ C27556CxS A01;

    public C28517Dc7(C27556CxS c27556CxS, Object obj) {
        this.A01 = c27556CxS;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C89744Gn c89744Gn;
        C27527Cwj c27527Cwj = (C27527Cwj) this.A01.A06.get();
        if (c27527Cwj != null) {
            Object obj = this.A00;
            C44101wk c44101wk = c27527Cwj.A00;
            if (c44101wk.A0V() != null && (c89744Gn = ((C25630Bzi) c44101wk.A0V()).A01) != null) {
                if (obj == null) {
                    obj = "";
                }
                C27319CsZ c27319CsZ = new C27319CsZ();
                c27319CsZ.A04 = false;
                c27319CsZ.A01 = obj;
                c27319CsZ.A03 = th;
                c27319CsZ.A00 = null;
                c27319CsZ.A02 = null;
                c89744Gn.A00(c27319CsZ);
            }
            if (c44101wk.A0V() != null) {
                c44101wk.A0S(AbstractC165627oS.A0W(th, 1), "updateState:ContentSearchLoaderSection.updateErrorState");
            }
            AbstractC90174Ip.A0L(c44101wk, C0RG.A0N, th, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        boolean z;
        C27201CqW c27201CqW = (C27201CqW) obj;
        C27556CxS c27556CxS = this.A01;
        C27527Cwj c27527Cwj = (C27527Cwj) c27556CxS.A06.get();
        if (c27527Cwj != null) {
            Object obj3 = c27556CxS.A05.get();
            if (!(obj3 == null && (obj2 = this.A00) == null) && ((obj2 = this.A00) == null || !obj2.equals(obj3))) {
                return;
            }
            c27527Cwj.A00(c27201CqW, obj2);
            if (c27201CqW != null) {
                z = c27201CqW.A00.isEmpty();
            }
            c27556CxS.A08 = z;
        }
    }
}
