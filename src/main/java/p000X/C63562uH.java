package p000X;

/* renamed from: X.2uH */
/* loaded from: classes2.dex */
public final class C63562uH implements C44D {

    /* renamed from: $t */
    public final int f237$t;
    public final Object A00;

    public C63562uH(Object obj, int i) {
        this.f237$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C44D
    public void Ccv() {
        switch (this.f237$t) {
            case 0:
                C36161hH c36161hH = (C36161hH) this.A00;
                ((AnonymousClass214) c36161hH.A0E.get()).A02("InboxActiveNowController", "onUserControlActionSucceeded", C18N.A1Z());
                C36161hH.A02(c36161hH);
                break;
            case 1:
                C35961gv c35961gv = (C35961gv) this.A00;
                C36051h5 c36051h5 = c35961gv.A00;
                if (c36051h5 != null) {
                    c36051h5.A0B(c35961gv.A04);
                    break;
                }
                break;
            default:
                ((C36301hX) this.A00).A00("other", false);
                break;
        }
    }
}
