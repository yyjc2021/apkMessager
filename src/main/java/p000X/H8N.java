package p000X;

/* loaded from: classes7.dex */
public final class H8N implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C34447GSv A01;
    public final /* synthetic */ C34852GgT A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public H8N(C34447GSv c34447GSv, C34852GgT c34852GgT, String str, long j, boolean z) {
        this.A04 = z;
        this.A03 = str;
        this.A02 = c34852GgT;
        this.A01 = c34447GSv;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        if (this.A04) {
            C34447GSv c34447GSv = this.A01;
            long j = this.A00;
            c34447GSv.A07(FOX.A0L, EnumC32520FNw.DEFAULT, null, null, this.A03, j);
            return;
        }
        C34447GSv c34447GSv2 = this.A01;
        long j2 = this.A00;
        c34447GSv2.A09(FOX.A0L, EnumC32520FNw.DEFAULT, null, null, this.A03, j2);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws FQ9 {
        HT4 ht4;
        HT4 ht4A0J;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null) {
            abstractC1519679d = null;
        }
        try {
            boolean z = this.A04;
            String str = this.A03;
            if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C31412EmD.class, -1990903816, -1692694694)) != null && ht4A0J.A0t(1210412029) != null) {
                FMY fmy = FMY.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                if (ht4A0J.A0h(fmy, -601407516) != null && ht4A0J.A0t(37109963) != null) {
                    if (!C24750yX.areEqual(ht4A0J.A0t(37109963), str)) {
                        throw new FQ9("Unexpected request ID");
                    }
                    if (ht4A0J.A0h(fmy, -601407516) != (z ? FMY.BLOCK : FMY.UNBLOCK)) {
                        throw new FQ9("Unexpected block status");
                    }
                    if (z) {
                        this.A01.A08(FOX.A0L, EnumC32520FNw.DEFAULT, null, null, str, this.A00);
                    } else {
                        this.A01.A0A(FOX.A0L, EnumC32520FNw.DEFAULT, null, null, str, this.A00);
                    }
                }
            }
        } catch (FQ9 e) {
            onFailure(e);
        }
    }
}
