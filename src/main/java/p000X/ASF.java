package p000X;

/* loaded from: classes5.dex */
public final class ASF implements Runnable {
    public static final String __redex_internal_original_name = "SelfVideoParticipantPresenter$updateForEffects$1";
    public final /* synthetic */ C8KY A00;
    public final /* synthetic */ String A01;

    public ASF(C8KY c8ky, String str) {
        this.A00 = c8ky;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C8KY c8ky = this.A00;
        C207999u3 c207999u3A00 = C8KY.A00(c8ky);
        c207999u3A00.A02 = this.A01;
        boolean z2 = true;
        if (!AbstractC165627oS.A0h(c8ky.A0C).A0O() || AbstractC165637oT.A0a(c8ky.A0G).A07 < 2 || AbstractC165627oS.A0k(c8ky.A0G).D8x()) {
            z = false;
        } else {
            C273418w.A0G(((C175548Hi) C273418w.A0D(c8ky.A0F)).A01);
            if (C8r3.A0S(c8ky)) {
                C80113nm c80113nm = ((AbstractC191338zW) c8ky).A00;
                C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c80113nm);
                C24750yX.A0G(c80023ndA0u, 0);
                C189518wI c189518wI = (C189518wI) c80023ndA0u.A00(C189518wI.class);
                if (c189518wI == null) {
                    C93R c93r = C93R.A00;
                    C18170lm c18170lm = C18170lm.A00;
                    c189518wI = new C189518wI(c93r, c18170lm, c18170lm, 0, 0, false);
                }
                if (!C24750yX.areEqual(c189518wI.A02, C197639Tu.A00) && !AbstractC185248nT.A01(c80113nm)) {
                    C273418w.A0G(c8ky.A0D);
                    z = true;
                    if (!C18N.A1X(C1CO.A0A(c8ky.A02), 36325222776854729L)) {
                    }
                }
            }
        }
        c207999u3A00.A05 = z;
        C8HU c8huA0O = AbstractC165627oS.A0O(c8ky.A0B);
        if (!c8huA0O.A0C() && !c8huA0O.A0D() && !c8huA0O.A0E() && !C8I7.A05(c8ky.A07) && !((A2B) C273418w.A0D(AbstractC165627oS.A0f(c8ky.A07).A0G)).A0G) {
            z2 = false;
        }
        c207999u3A00.A03 = z2;
        c8ky.A0a(new C21230ADl(c207999u3A00));
    }
}
