package p000X;

import com.facebook.quicklog.MarkerEditor;

/* loaded from: classes7.dex */
public final class EM2 {
    public final C273418w A01 = AbstractC165607oQ.A0L();
    public final C273418w A00 = C273518x.A00(101294);

    public static final void A00(EM2 em2, String str, short s, boolean z) {
        if (z) {
            MarkerEditor markerEditorWithMarker = C273418w.A0C(em2.A01).withMarker(231281612);
            markerEditorWithMarker.annotate("INVALID_RESULT", z);
            markerEditorWithMarker.markerEditingCompleted();
        }
        C273418w.A0C(em2.A01).markerEnd(231281612, s);
        if (s == 4) {
            ((AbstractC63092tJ) C273418w.A0D(em2.A00)).A0G(str);
            return;
        }
        if (s == 3 || s == 87) {
            ((AbstractC63092tJ) C273418w.A0D(em2.A00)).A0H(str);
        } else if (s == 2) {
            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(em2.A00);
            if (z) {
                abstractC63092tJ.A0X("INVALID_RESULT", z);
            }
            abstractC63092tJ.A0K("community_list");
        }
    }

    public final void A01() {
        C273418w.A0C(this.A01).markerStart(231281612);
        C32140Ezg c32140Ezg = (C32140Ezg) C273418w.A0D(this.A00);
        c32140Ezg.A09(231281676);
        ECI.A1O(c32140Ezg);
        c32140Ezg.A0Q("community_list", 16, C273418w.A00(c32140Ezg.A00));
        AbstractC63092tJ.A05(c32140Ezg, "community_list", "get_community_folders_list");
    }

    public final void A02(Integer num) {
        String str;
        boolean z;
        String str2;
        boolean z2;
        C24750yX.A0G(num, 1);
        MarkerEditor markerEditorWithMarker = C273418w.A0C(this.A01).withMarker(231281612);
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 0:
            case 2:
                str = "SWIPE";
                break;
            case 1:
            default:
                str = "BUTTON";
                break;
        }
        markerEditorWithMarker.annotate("SOURCE", str);
        switch (iIntValue) {
            case 0:
            case 1:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        markerEditorWithMarker.annotate("IS_INITIALIZING_DRAWER", z);
        markerEditorWithMarker.markerEditingCompleted();
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(this.A00);
        switch (iIntValue) {
            case 0:
            case 2:
                str2 = "SWIPE";
                break;
            case 1:
            default:
                str2 = "BUTTON";
                break;
        }
        abstractC63092tJ.A0V("SOURCE", str2);
        switch (iIntValue) {
            case 0:
            case 1:
                z2 = true;
                break;
            default:
                z2 = false;
                break;
        }
        abstractC63092tJ.A0X("IS_INITIALIZING_DRAWER", z2);
    }
}
