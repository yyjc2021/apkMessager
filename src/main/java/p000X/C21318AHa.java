package p000X;

import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.widget.checkedimagebutton.CheckedImageButton;

/* renamed from: X.AHa */
/* loaded from: classes5.dex */
public final class C21318AHa implements InterfaceC44347KvA {
    public final /* synthetic */ MsgrCallControlsView A00;
    public final /* synthetic */ S1N A01;

    public C21318AHa(MsgrCallControlsView msgrCallControlsView, S1N s1n) {
        this.A00 = msgrCallControlsView;
        this.A01 = s1n;
    }

    @Override // p000X.InterfaceC44347KvA
    public final void BuF(CheckedImageButton checkedImageButton, boolean z) {
        this.A00.A05(this.A01, z);
    }
}
