package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.SliderConfiguration;
import com.facebook.cameracore.mediapipeline.services.uicontrol.UIControlServiceDelegateWrapper;
import redex.C$StoreFenceHelper;

/* renamed from: X.OyR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51699OyR extends AbstractC53982QkK {
    public static final C48619NCr A02 = new C48619NCr(EnumC52240Phk.A0r);
    public final R3V A00;
    public final UIControlServiceDelegateWrapper A01;

    public C51699OyR(InterfaceC55904Rs6 interfaceC55904Rs6, InterfaceC55793Rpm interfaceC55793Rpm, InterfaceC55905Rs7 interfaceC55905Rs7, InterfaceC44216Ksy interfaceC44216Ksy, String str) {
        R3V r3v = new R3V();
        r3v.A05 = str;
        r3v.A01 = interfaceC55904Rs6;
        r3v.A04 = interfaceC44216Ksy;
        r3v.A02 = interfaceC55793Rpm;
        r3v.A03 = interfaceC55905Rs7;
        r3v.A00 = AnonymousClass001.A09();
        interfaceC55905Rs7.CUu(new SliderConfiguration(0, 0, null, null));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = r3v;
        UIControlServiceDelegateWrapper uIControlServiceDelegateWrapper = new UIControlServiceDelegateWrapper();
        uIControlServiceDelegateWrapper.mEffectId = str;
        uIControlServiceDelegateWrapper.mCommonDelegate = r3v;
        r3v.A00.post(new RQK(new SliderConfiguration(0, 0, null, null), r3v));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = uIControlServiceDelegateWrapper;
    }
}
