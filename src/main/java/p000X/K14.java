package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerCallToActionButton;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerItemDescriptionView;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerResetButton;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K14 implements ViewTreeObserver.OnPreDrawListener {
    public final WeakReference A00;
    public final WeakReference A01;
    public final WeakReference A02;
    public final WeakReference A03;
    public final WeakReference A04;
    public final WeakReference A05;
    public final /* synthetic */ CircularArtPickerView A06;

    public K14(CircularArtPickerCallToActionButton circularArtPickerCallToActionButton, CircularArtPickerItemDescriptionView circularArtPickerItemDescriptionView, CircularArtPickerResetButton circularArtPickerResetButton, CircularArtPickerView circularArtPickerView, InterfaceC44600KzK interfaceC44600KzK, CustomLinearLayout customLinearLayout, BetterRecyclerView betterRecyclerView) {
        this.A06 = circularArtPickerView;
        this.A05 = AbstractC93734aB.A1C(interfaceC44600KzK);
        this.A03 = AbstractC93734aB.A1C(betterRecyclerView);
        this.A04 = AbstractC93734aB.A1C(circularArtPickerResetButton);
        this.A02 = AbstractC93734aB.A1C(customLinearLayout);
        this.A01 = AbstractC93734aB.A1C(circularArtPickerItemDescriptionView);
        this.A00 = AbstractC93734aB.A1C(circularArtPickerCallToActionButton);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        View viewBNo;
        InterfaceC44600KzK interfaceC44600KzK = (InterfaceC44600KzK) this.A05.get();
        BetterRecyclerView betterRecyclerView = (BetterRecyclerView) this.A03.get();
        CircularArtPickerResetButton circularArtPickerResetButton = (CircularArtPickerResetButton) this.A04.get();
        CustomLinearLayout customLinearLayout = (CustomLinearLayout) this.A02.get();
        CircularArtPickerItemDescriptionView circularArtPickerItemDescriptionView = (CircularArtPickerItemDescriptionView) this.A01.get();
        CircularArtPickerCallToActionButton circularArtPickerCallToActionButton = (CircularArtPickerCallToActionButton) this.A00.get();
        if (interfaceC44600KzK == null || (viewBNo = interfaceC44600KzK.BNo()) == null || betterRecyclerView == null || customLinearLayout == null || circularArtPickerResetButton == null || circularArtPickerItemDescriptionView == null || circularArtPickerCallToActionButton == null) {
            return true;
        }
        AbstractC36436HSr.A1C(viewBNo, this);
        CircularArtPickerView circularArtPickerView = this.A06;
        CircularArtPickerView.A03(circularArtPickerCallToActionButton, circularArtPickerItemDescriptionView, circularArtPickerResetButton, circularArtPickerView, interfaceC44600KzK, customLinearLayout, betterRecyclerView);
        C37523HsI c37523HsI = circularArtPickerView.A0F;
        if (c37523HsI == null || c37523HsI.getItemCount() != 0) {
            return true;
        }
        customLinearLayout.setVisibility(0);
        return true;
    }
}
