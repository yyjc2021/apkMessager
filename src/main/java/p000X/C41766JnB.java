package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JnB */
/* loaded from: classes8.dex */
public final class C41766JnB {
    public boolean A01 = true;
    public boolean A02 = true;
    public boolean A04 = false;
    public boolean A03 = false;
    public boolean A05 = false;
    public boolean A00 = false;

    public C41766JnB() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41766JnB) {
                C41766JnB c41766JnB = (C41766JnB) obj;
                if (this.A01 != c41766JnB.A01 || this.A02 != c41766JnB.A02 || this.A04 != c41766JnB.A04 || this.A03 != c41766JnB.A03 || this.A05 != c41766JnB.A05 || this.A00 != c41766JnB.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AbstractC56782gY.A01(AbstractC93734aB.A06(this.A01), this.A02);
        int iA00 = AbstractC56782gY.A00();
        return ((((((((AbstractC56782gY.A01((((AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01((((iA01 + iA00) * 31) + iA00) * 31, this.A04) + iA00) * 31, this.A03), this.A05) + iA00) * 31) + 1231) * 31, this.A00) + iA00) * 31) + iA00) * 31) + iA00) * 31) + 1231) * 31) + iA00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MetaAiSourcesConfig(shouldShowAddOnIcon=");
        sbA0k.append(this.A01);
        sbA0k.append(", shouldShowCitationNumbers=");
        sbA0k.append(this.A02);
        boolean zA1b = AbstractC36440HSv.A1b(", useReferencesSubtitle=", sbA0k);
        sbA0k.append(", useSourceContentType=");
        sbA0k.append(zA1b);
        sbA0k.append(", shouldShowSubtitleIconLeft=");
        sbA0k.append(this.A04);
        AbstractC165647oU.A1K(sbA0k, ", tintFavIconColorGrey=");
        sbA0k.append(", shouldShowDividerLine=");
        sbA0k.append(this.A03);
        sbA0k.append(", useBorderColorTransparent=");
        sbA0k.append(this.A05);
        AbstractC165647oU.A1K(sbA0k, ", useBorderColorEmphasized=");
        AbstractC36437HSs.A1Y(sbA0k, ", showBorder=");
        sbA0k.append(", isContextual=");
        sbA0k.append(this.A00);
        boolean zA1b2 = AbstractC36440HSv.A1b(", overrideDragHandleColor=", sbA0k);
        sbA0k.append(", showPlaceHolderIconInBottomSheet=");
        sbA0k.append(zA1b2);
        sbA0k.append(", useSeeDetailsSourcesCTA=");
        sbA0k.append(zA1b2);
        AbstractC36437HSs.A1Y(sbA0k, ", showSourcesIconInFooter=");
        sbA0k.append(", shouldOpenCitationInBrowser=");
        return AbstractC36440HSv.A0i(sbA0k, false);
    }

    public C41766JnB(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
