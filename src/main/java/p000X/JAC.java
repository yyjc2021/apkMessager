package p000X;

/* loaded from: classes8.dex */
public final class JAC {
    public C41782JnS A00;
    public InterfaceC44544KyQ A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAC) {
                JAC jac = (JAC) obj;
                if (!C24750yX.areEqual(this.A01, jac.A01) || !C24750yX.areEqual(this.A00, jac.A00) || !C24750yX.areEqual(this.A02, jac.A02) || this.A03 != jac.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = AnonymousClass001.A04(this.A02, AnonymousClass002.A03(this.A00, C18N.A06(this.A01)));
        int iA00 = AbstractC56782gY.A00();
        return ((AbstractC56782gY.A01((iA04 + iA00) * 31, this.A03) + iA00) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiConfiguration(iconResolver=");
        sbA0k.append(this.A01);
        sbA0k.append(", metaAiLinks=");
        sbA0k.append(this.A00);
        sbA0k.append(", appName=");
        sbA0k.append(this.A02);
        AbstractC165647oU.A1K(sbA0k, ", shouldShowCloseButton=");
        sbA0k.append(", shouldShowFeedbackInPopover=");
        sbA0k.append(this.A03);
        boolean zA1b = AbstractC36440HSv.A1b(", shouldLockBottomSheetHeight=", sbA0k);
        sbA0k.append(", headerAlignLeftWhenFullScreen=");
        return AbstractC36440HSv.A0i(sbA0k, zA1b);
    }
}
