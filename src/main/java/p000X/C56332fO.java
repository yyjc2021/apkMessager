package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.2fO */
/* loaded from: classes2.dex */
public final class C56332fO extends C0Ma implements C0K7, InterfaceC09810Mu {

    /* renamed from: $t */
    public final int f88$t;

    public C56332fO(C0JZ c0jz, int i) {
        this.f88$t = i;
        this.A00 = c0jz;
    }

    public static C56332fO A01(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C18O.A0A(interfaceC12540aG, "fb_meta_ai_silverstone_growth"), 54);
    }

    public static C56332fO A02(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C18O.A0A(interfaceC12540aG, AbstractC22351AkC.A00(60)), 64);
    }

    public static C56332fO A03(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C18O.A0A(interfaceC12540aG, "leftovers_openurl_and_other"), 68);
    }

    public static C56332fO A04(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "message_thread_events"), 92);
    }

    public static C56332fO A05(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "messaging_notifications_bubble"), 95);
    }

    @NeverInline
    public static C56332fO A06(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C18O.A0A(interfaceC12540aG, "messenger_new_friend_bump"), 113);
    }

    public static C56332fO A07(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C18O.A0A(interfaceC12540aG, "secure_uri_launcher"), 210);
    }

    @NeverInline
    public /* bridge */ /* synthetic */ void A0E(Boolean bool) {
        A0A(AbstractC44809L6o.A00(StringTreeSet.OFFSET_BASE_ENCODING), bool);
    }

    @NeverInline
    public /* bridge */ /* synthetic */ void A0F(Map map) {
        this.A00.A6Z("extra", map);
    }

    public /* bridge */ /* synthetic */ void A0G(Map map) {
        this.A00.A6Z("extra_data", map);
    }

    @Override // p000X.C0Ma, p000X.C0K7
    public void Beo() {
        switch (this.f88$t) {
            case 19:
            case 21:
            case 22:
            case 64:
            case 65:
            case 66:
                A0C(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                super.Beo();
                break;
            case 24:
            case 25:
            case 29:
            case 30:
                String str = MKL.ANDROID.mValue;
                C24750yX.A0C(str);
                A0C("platform", str);
                A0B("actual_event_time", AnonymousClass002.A06());
                super.Beo();
                break;
            case 26:
            case 27:
            case 28:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case 220:
                A0C("session_id", AbstractC47526Mjo.A00);
                A0C(AbstractC76793hO.A00(85), AbstractC47525Mjn.A00);
                String str2 = MKL.ANDROID.mValue;
                C24750yX.A0C(str2);
                A0C("platform", str2);
                A0B("actual_event_time", AnonymousClass002.A06());
                super.Beo();
                break;
            case 91:
                A0C("canonical_correlation_id", C3A7.A00);
                A0C(AbstractC22351AkC.A00(2), AbstractC55752eO.A00);
                super.Beo();
                break;
            default:
                super.Beo();
                break;
        }
    }
}
