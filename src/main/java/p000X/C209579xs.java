package p000X;

/* renamed from: X.9xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209579xs {
    public C9sK A00;
    public EnumC139026fD A01 = EnumC139026fD.A02;

    public final void A00() {
        A02(EnumC139026fD.A02);
        C9sK c9sK = this.A00;
        if (c9sK == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        C41681s6 c41681s6 = c9sK.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(new C52122Sr(AbstractC93744aC.A1a(true), 1), "updateState:RecordingControlsDialog.updateLimitReached");
        }
    }

    public final void A01() {
        C9sK c9sK = this.A00;
        if (c9sK == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        C41681s6 c41681s6 = c9sK.A00;
        if (c41681s6.A02 != null) {
            c41681s6.A0S(new C52122Sr(AbstractC93744aC.A1a(false), 3), "updateState:RecordingControlsDialog.updateAvatarButtonEnabled");
        }
    }

    public final void A02(EnumC139026fD enumC139026fD) {
        C9sK c9sK = this.A00;
        if (c9sK == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        C9Q6.A06(c9sK.A00, c9sK.A01, enumC139026fD);
    }
}
