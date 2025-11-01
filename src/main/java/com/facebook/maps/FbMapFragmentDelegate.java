package com.facebook.maps;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.maps.ttrc.common.MapboxTTRC;
import java.util.ArrayDeque;
import p000X.AbstractC883449r;
import p000X.C0DX;
import p000X.C0LR;
import p000X.C0SN;
import p000X.C42521KAt;
import p000X.InterfaceC55675Rmc;
import p000X.InterfaceC55973RtZ;
import p000X.QBX;

/* loaded from: classes8.dex */
public class FbMapFragmentDelegate extends AbstractC883449r implements C0LR {
    public FbMapViewDelegate A00;
    public final ArrayDeque A02 = new ArrayDeque();
    public MapOptions A01 = new MapOptions();

    public void A1Q(InterfaceC55675Rmc interfaceC55675Rmc) {
        FbMapViewDelegate fbMapViewDelegate = this.A00;
        if (fbMapViewDelegate == null) {
            this.A02.add(interfaceC55675Rmc);
        } else {
            fbMapViewDelegate.A06(interfaceC55675Rmc);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(481050998);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Parcelable parcelable = bundle2.getParcelable("MAP_OPTIONS");
            if (parcelable instanceof MapOptions) {
                this.A01 = (MapOptions) parcelable;
            }
        }
        FbMapViewDelegate fbMapViewDelegate = new FbMapViewDelegate(getContext(), this.A01);
        this.A00 = fbMapViewDelegate;
        fbMapViewDelegate.A06(new C42521KAt(this, 0));
        this.A00.A04(bundle);
        FbMapViewDelegate fbMapViewDelegate2 = this.A00;
        C0DX.A08(-329861152, iA02);
        return fbMapViewDelegate2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1932162752);
        super.onDestroy();
        this.A00.A01();
        C0DX.A08(374429861, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        if (attributeSet != null) {
            this.A01 = MapOptions.A00(attributeSet);
        }
        super.onInflate(context, attributeSet, bundle);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        InterfaceC55973RtZ interfaceC55973RtZ = this.A00.A00;
        if (interfaceC55973RtZ != null) {
            interfaceC55973RtZ.onLowMemory();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(812549774);
        super.onPause();
        if (this.A00.A02 != null) {
            C0SN c0sn = QBX.A00;
            MapboxTTRC.cancel("maps_perf_logger_on_pause");
        }
        C0DX.A08(-1920851275, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(2077179985);
        super.onResume();
        this.A00.A02();
        C0DX.A08(-614315196, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        this.A00.A05(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1275881498);
        super.onStart();
        this.A00.A03();
        C0DX.A08(-1145662283, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(-620535331);
        super.onStop();
        InterfaceC55973RtZ interfaceC55973RtZ = this.A00.A00;
        if (interfaceC55973RtZ != null) {
            interfaceC55973RtZ.onStop();
        }
        C0DX.A08(1958817162, iA02);
    }
}
