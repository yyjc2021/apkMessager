package p000X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.SearchView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.search.singlepickerview.SinglePickerSearchView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$style.C01942;
import com.facebook.tigon.tigonhuc.HucClient;

/* renamed from: X.ExV */
/* loaded from: classes7.dex */
public final class C32009ExV extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33871FxL A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;

    public C32009ExV() {
        super("AddParticipantsSearchComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190027);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        SinglePickerSearchView singlePickerSearchView = (SinglePickerSearchView) obj;
        String str = this.A01;
        C33871FxL c33871FxL = this.A00;
        C18Q.A0W(singlePickerSearchView, str, c33871FxL);
        singlePickerSearchView.A00 = ViewOnClickListenerC34510Gai.A00(c33871FxL, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        SearchView searchView = singlePickerSearchView.A01;
        if (searchView == null) {
            C24750yX.A0O("searchView");
            throw C0RU.createAndThrow();
        }
        searchView.onSearchClicked();
        searchView.setQueryHint(str);
        searchView.setQuery("", false);
        searchView.setInputType(8193);
        searchView.requestFocus();
        searchView.mOnQueryChangeListener = new C34539GbC(c33871FxL, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L35;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C32009ExV c32009ExV = (C32009ExV) c1gb;
                String str = this.A01;
                String str2 = c32009ExV.A01;
                if (str == null) {
                    if (str2 != null) {
                        return false;
                    }
                }
                C33871FxL c33871FxL = this.A00;
                C33871FxL c33871FxL2 = c32009ExV.A00;
                if (c33871FxL != null) {
                    if (!c33871FxL.equals(c33871FxL2)) {
                        return false;
                    }
                } else if (c33871FxL2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        LinearLayout.LayoutParams layoutParams = SinglePickerSearchView.A03;
        return new SinglePickerSearchView(new ContextThemeWrapper(context, C01942._name_removed__res_0x7f1f0325));
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        return false;
    }
}
