package p000X;

import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.location.addresspicker.AddressPickerLocationDialogFragment;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.messaging.location.nearbyplacespicker.NearbyPlacesPickerDialogFragment;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.CompositionInfo;

/* renamed from: X.KBp */
/* loaded from: classes8.dex */
public final class C42543KBp implements InterfaceC55677Rme {

    /* renamed from: $t */
    public final int f2387$t;
    public final Object A00;

    public C42543KBp(Object obj, int i) {
        this.f2387$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55677Rme
    public final void CGt(NearbyPlace nearbyPlace) {
        String str;
        F2l f2l;
        NearbyPlace nearbyPlace2;
        AddressPickerLocationDialogFragment addressPickerLocationDialogFragment;
        String str2;
        Integer num;
        try {
            switch (this.f2387$t) {
                case 0:
                    C24750yX.A0G(nearbyPlace, 0);
                    C23358B5e c23358B5e = (C23358B5e) this.A00;
                    int i = C23358B5e.A08;
                    D9H d9h = c23358B5e.A02;
                    if (d9h != null) {
                        D9H.A01(d9h, nearbyPlace, null);
                        c23358B5e.getParentFragmentManager().A1P(AbstractC22351AkC.A00(711), Bundle.EMPTY);
                        return;
                    } else {
                        str = "eventsCreationLocationUiModel";
                        break;
                    }
                case 1:
                    ((C37744Hvw) this.A00).A0H(JDL.A00(AbstractC40412JDh.A00(nearbyPlace)));
                    return;
                case 2:
                    ((C37744Hvw) this.A00).A0I(AbstractC40412JDh.A00(nearbyPlace));
                    return;
                case 3:
                    C24750yX.A0G(nearbyPlace, 0);
                    AddressPickerLocationDialogFragment addressPickerLocationDialogFragment2 = (AddressPickerLocationDialogFragment) this.A00;
                    Fx1 fx1 = addressPickerLocationDialogFragment2.A01;
                    if (fx1 != null && ((nearbyPlace2 = (f2l = fx1.A00.A00).A02) == null || !nearbyPlace2.equals(nearbyPlace))) {
                        f2l.A02 = nearbyPlace;
                        f2l.A1Z();
                    }
                    View view = addressPickerLocationDialogFragment2.mView;
                    addressPickerLocationDialogFragment = addressPickerLocationDialogFragment2;
                    if (view != null) {
                        InputMethodManager inputMethodManager = addressPickerLocationDialogFragment2.A00;
                        if (inputMethodManager == null) {
                            str = "inputMethodManager";
                            break;
                        } else {
                            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                            addressPickerLocationDialogFragment = addressPickerLocationDialogFragment2;
                        }
                    }
                    addressPickerLocationDialogFragment.A10();
                    return;
                default:
                    C24750yX.A0G(nearbyPlace, 0);
                    NearbyPlacesPickerDialogFragment nearbyPlacesPickerDialogFragment = (NearbyPlacesPickerDialogFragment) this.A00;
                    C40759JRe c40759JRe = nearbyPlacesPickerDialogFragment.A00;
                    addressPickerLocationDialogFragment = nearbyPlacesPickerDialogFragment;
                    if (c40759JRe != null) {
                        C42041JuR c42041JuR = c40759JRe.A00.A01;
                        ArtItem artItem = c40759JRe.A01;
                        ArtPickerCategory artPickerCategory = c40759JRe.A02;
                        if (artPickerCategory == null || (str2 = artPickerCategory.A02) == null) {
                            str2 = "";
                        }
                        String str3 = nearbyPlace.A07;
                        if (C42041JuR.A0N(c42041JuR)) {
                            C42041JuR.A0D(c42041JuR);
                            CircularArtPickerView circularArtPickerView = c42041JuR.A0V;
                            CompositionInfo compositionInfo = new CompositionInfo(C0RG.A0u, C0RG.A0N, "-1", null, null, null, null, null, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1);
                            JYU jyu = circularArtPickerView.A0D;
                            addressPickerLocationDialogFragment = nearbyPlacesPickerDialogFragment;
                            if (jyu != null) {
                                jyu.A00(artItem, compositionInfo, str3);
                                addressPickerLocationDialogFragment = nearbyPlacesPickerDialogFragment;
                            }
                        } else {
                            addressPickerLocationDialogFragment = nearbyPlacesPickerDialogFragment;
                            if (C42041JuR.A0K(c42041JuR)) {
                                JVU jvu = c42041JuR.A0S;
                                if (jvu == null) {
                                    num = C0RG.A0N;
                                } else {
                                    C42349K4c c42349K4c = jvu.A00;
                                    CallerContext callerContext = C42349K4c.A1j;
                                    num = KDC.A00(c42349K4c) ? C0RG.A01 : C0RG.A00;
                                }
                                c42041JuR.A0p(artItem, new CompositionInfo(c42041JuR.A0W(), num, artItem.A09, null, null, null, null, str2, null, null, -1, 0, 0, 0, 0, 0, -1, -1, -1, 0, -1), str3, false);
                                addressPickerLocationDialogFragment = nearbyPlacesPickerDialogFragment;
                            }
                        }
                    }
                    addressPickerLocationDialogFragment.A10();
                    return;
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        } catch (J00 unused) {
            A0D();
        }
    }
}
