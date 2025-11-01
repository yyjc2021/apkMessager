package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.base.Supplier;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6Mx */
/* loaded from: classes4.dex */
public final class C132966Mx implements InterfaceC55596RlJ {
    public InterfaceC165187nV A00 = null;
    public final C157257Zc A01;
    public final InterfaceC56114RwE A02;
    public final EnumC132956Mw A03;
    public final C132016Je A04;
    public final C6NL A05;
    public final Supplier A06;
    public final AtomicBoolean A07;
    public final AtomicBoolean A08;
    public final /* synthetic */ C6K5 A09;

    public C132966Mx(C157257Zc c157257Zc, InterfaceC56114RwE interfaceC56114RwE, EnumC132956Mw enumC132956Mw, C132016Je c132016Je, C6K5 c6k5, C6NL c6nl, Supplier supplier, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        this.A09 = c6k5;
        this.A06 = supplier;
        this.A04 = c132016Je;
        this.A03 = enumC132956Mw;
        this.A02 = interfaceC56114RwE;
        this.A05 = c6nl;
        this.A08 = atomicBoolean;
        this.A07 = atomicBoolean2;
        this.A01 = c157257Zc;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00a8  */
    @Override // p000X.InterfaceC55596RlJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC56106Rw6 AJw() {
        InterfaceC56106Rw6 interfaceC56106Rw6AJw;
        boolean z;
        InterfaceC56106Rw6 c54241Qyt;
        C157257Zc c157257Zc;
        Uri uri;
        C132016Je c132016Je = this.A04;
        InterfaceC55596RlJ interfaceC55596RlJ = c132016Je.A0L;
        if (interfaceC55596RlJ != null || (c132016Je.A0h && (interfaceC55596RlJ = this.A09.A01.A02) != null)) {
            interfaceC56106Rw6AJw = interfaceC55596RlJ.AJw();
            InterfaceC165187nV interfaceC165187nV = this.A00;
            if (interfaceC165187nV != null) {
                interfaceC56106Rw6AJw.A7p(interfaceC165187nV);
            }
        } else {
            C6K5 c6k5 = this.A09;
            HeroPlayerSetting heroPlayerSetting = c6k5.A05;
            if (heroPlayerSetting.gen.enable_hero_file_data_source && this.A03 == EnumC132956Mw.PROGRESSIVE && (uri = c132016Je.A0R.A06) != null && !TextUtils.isEmpty(uri.toString()) && (TextUtils.isEmpty(uri.getScheme()) || AnonymousClass001.A1Q(uri, "file"))) {
                interfaceC56106Rw6AJw = new C51425Ot8(false);
                InterfaceC165187nV interfaceC165187nV2 = this.A00;
                if (interfaceC165187nV2 != null) {
                    interfaceC56106Rw6AJw.A7p(interfaceC165187nV2);
                }
            } else {
                EnumC132956Mw enumC132956Mw = this.A03;
                EnumC132956Mw enumC132956Mw2 = EnumC132956Mw.PROGRESSIVE;
                if (enumC132956Mw == enumC132956Mw2 && C6L4.A00(c132016Je.A0R.A06)) {
                    interfaceC56106Rw6AJw = new C54241Qyt(c6k5.A00, heroPlayerSetting.userAgent);
                    InterfaceC165187nV interfaceC165187nV3 = this.A00;
                    if (interfaceC165187nV3 != null) {
                        interfaceC56106Rw6AJw.A7p(interfaceC165187nV3);
                    }
                } else {
                    C6NL c6nl = this.A05;
                    String str = null;
                    String str2 = c6nl != null ? c6nl.A0I : null;
                    if (enumC132956Mw == EnumC132956Mw.DASH_TEXT) {
                        if (!heroPlayerSetting.gen.use_subtitle_config_to_create_dash_text_data_source || (c157257Zc = this.A01) == null) {
                            z = false;
                        } else {
                            z = true;
                            if (!C6L4.A00(c157257Zc.A02)) {
                            }
                        }
                        boolean z2 = !heroPlayerSetting.gen.use_subtitle_config_to_create_dash_text_data_source && C6L4.A00(c132016Je.A0R.A05);
                        if (z || z2) {
                            c54241Qyt = new C54241Qyt(c6k5.A00, heroPlayerSetting.userAgent);
                            InterfaceC165187nV interfaceC165187nV4 = this.A00;
                            if (interfaceC165187nV4 != null) {
                                c54241Qyt.A7p(interfaceC165187nV4);
                            }
                        } else {
                            String str3 = heroPlayerSetting.userAgent;
                            C131986Jb c131986Jb = c132016Je.A0R;
                            C139526g2 c139526g2 = new C139526g2(c132016Je.A0P, c131986Jb.A07, c131986Jb.A0K, c131986Jb.A0C, c131986Jb.A0D, str2, this.A08, c131986Jb.A0R, c132016Je.A0v);
                            AbstractC152207Ac abstractC152207Ac = AbstractC152207Ac.A01;
                            C24750yX.A0G(str3, 0);
                            c54241Qyt = AbstractC152207Ac.A00.A01(null, null, c139526g2, str3, 8000, 8000);
                        }
                        return new C133116Nm(c54241Qyt, false);
                    }
                    C116265dO c116265dO = c6k5.A01;
                    C131986Jb c131986Jb2 = c132016Je.A0R;
                    String str4 = c131986Jb2.A0K;
                    String str5 = c131986Jb2.A0C;
                    String str6 = c131986Jb2.A0D;
                    AtomicBoolean atomicBoolean = this.A08;
                    C139526g2 c139526g22 = new C139526g2(c132016Je.A0P, c131986Jb2.A07, str4, str5, str6, str2, atomicBoolean, c131986Jb2.A0R, c132016Je.A0v, false);
                    long jLongValue = ((Number) this.A06.get()).longValue();
                    String str7 = c132016Je.A0X;
                    int i = c132016Je.A0D;
                    boolean z3 = enumC132956Mw == enumC132956Mw2;
                    Map map = c131986Jb2.A0N;
                    InterfaceC56114RwE interfaceC56114RwE = this.A02;
                    InterfaceC165187nV interfaceC165187nV5 = this.A00;
                    ServiceEventCallbackImpl serviceEventCallbackImpl = c6k5.A04;
                    int iA01 = C115755cT.A01(c6k5.A03, 0);
                    boolean z4 = c131986Jb2.A0T;
                    boolean z5 = c131986Jb2.A0U;
                    InterfaceC165427nw interfaceC165427nw = c6k5.A06;
                    if (c6nl != null && c6nl.A0P.size() > 0) {
                        str = ((AbstractC54000QlN) ((QXX) C6NL.A01(c6nl, 0).get(0)).A0D.get(0)).A03.A0W;
                    }
                    interfaceC56106Rw6AJw = c116265dO.A04(interfaceC56114RwE, serviceEventCallbackImpl, interfaceC165187nV5, enumC132956Mw, c139526g22, interfaceC165427nw, str7, "", str, c132016Je.A0Z, map, atomicBoolean, this.A07, i, 0, 8000, iA01, jLongValue, false, z3, z4, z5, false, false, false, false);
                }
            }
        }
        return new C133116Nm(interfaceC56106Rw6AJw, false);
    }
}
