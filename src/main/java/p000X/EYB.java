package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;

/* loaded from: classes7.dex */
public final class EYB extends AbstractC34804Gfb {
    public InterfaceC36268HLu A00;
    public PlatformSearchData A01;
    public InterfaceC36422HSc A02;
    public boolean A03;

    private String A00() {
        PlatformSearchData platformSearchData = this.A01;
        if (platformSearchData instanceof PlatformSearchUserData) {
            return ((PlatformSearchUserData) platformSearchData).A05;
        }
        C18960nH.A0G("ContactPickerPlatformSearchRow", "Unhandled PlatformSearch data type");
        return "-1";
    }

    @Override // p000X.HMP
    public Object A3e(InterfaceC36399HQz interfaceC36399HQz, Object obj) {
        return interfaceC36399HQz.DKd(this, obj);
    }

    @Override // p000X.AbstractC34804Gfb
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return A00().equals(((EYB) obj).A00());
    }

    @Override // p000X.AbstractC34804Gfb
    public int hashCode() {
        return A00().hashCode();
    }
}
