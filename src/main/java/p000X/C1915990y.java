package p000X;

import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebook.rtc.fbwebrtc.overlayconfig.overlayconfiglayer.OverlayConfigLayerInterface;
import com.facebook.xanalytics.XAnalyticsHolder;
import kotlin.jvm.functions.Function0;

/* renamed from: X.90y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1915990y {
    public Function0 A00;
    public final AppInfo A01;
    public final AbstractC189838wu A02;
    public final OverlayConfigLayerInterface A03;
    public final XAnalyticsHolder A04;
    public final String A05;
    public final Function0 A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function0 A09;
    public final Function0 A0A;
    public final byte[] A0B;

    public C1915990y(AppInfo appInfo, AbstractC189838wu abstractC189838wu, OverlayConfigLayerInterface overlayConfigLayerInterface, XAnalyticsHolder xAnalyticsHolder, String str, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, byte[] bArr) {
        C18P.A1J(str, abstractC189838wu);
        C18O.A1Q(function03, 7, xAnalyticsHolder);
        this.A05 = str;
        this.A01 = appInfo;
        this.A02 = abstractC189838wu;
        this.A03 = overlayConfigLayerInterface;
        this.A09 = function0;
        this.A0A = function02;
        this.A07 = function03;
        this.A06 = function04;
        this.A04 = xAnalyticsHolder;
        this.A0B = bArr;
        this.A08 = function05;
    }
}
