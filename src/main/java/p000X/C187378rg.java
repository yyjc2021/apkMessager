package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.widget.TextView;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.8rg */
/* loaded from: classes5.dex */
public final class C187378rg implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f495$t;
    public final Object A00;

    @NeverInline
    public C187378rg(Object obj, int i) {
        this.f495$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC17470kT
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C067607w c067607w;
        InterfaceC880948m interfaceC880948m;
        AnonymousClass794 anonymousClass794;
        Object c186238pf;
        switch (this.f495$t) {
            case 0:
                ((C0U1) this.A00).accept(obj);
                break;
            case 1:
                C1920993o c1920993o = (C1920993o) obj;
                C33461c4 c33461c4 = (C33461c4) this.A00;
                C24750yX.A0G(c1920993o, 0);
                c33461c4.A00 = c1920993o;
                if (c33461c4.A03 && C33461c4.A00(c33461c4) && (c067607w = c33461c4.A01) != null) {
                    C07Y c07y = c067607w.A00;
                    c07y.A0U().A2q();
                    c07y.A0h(1);
                    break;
                }
                break;
            case 2:
                ((AvatarGreetingQuickReplyDataLoaderImplementation) this.A00).A00 = null;
                break;
            case 3:
                Object obj2 = ((MailboxNullable) obj).value;
                if (obj2 != null) {
                    ((AnonymousClass794) this.A00).A09(obj2);
                    break;
                }
                break;
            case 4:
                if (!((List) obj).isEmpty()) {
                    ((C6V3) this.A00).A06();
                    break;
                }
                break;
            case 5:
                String str = (String) obj;
                TextView textView = ((C207459sy) this.A00).A00;
                if (textView != null) {
                    textView.setText(str);
                    break;
                }
                break;
            case 6:
                C195009Hp c195009Hp = (C195009Hp) obj;
                Number number = (Number) c195009Hp.A02;
                C171157yr c171157yr = (C171157yr) this.A00;
                AnonymousClass289 anonymousClass289 = C171157yr.A0B;
                long jA0x = c171157yr.A04.A0x();
                if (number != null && number.longValue() == jA0x) {
                    if (!A2d.A02((Integer) c195009Hp.A00)) {
                        if (!A2d.A02((Integer) c195009Hp.A01)) {
                            Object obj3 = c195009Hp.A00;
                            Integer num = C0RG.A0Y;
                            if (obj3 == num && c195009Hp.A01 == num && (interfaceC880948m = c171157yr.A09) != null) {
                                interfaceC880948m.ADv(null);
                                break;
                            }
                        } else {
                            boolean zA1W = C18O.A1W(c195009Hp.A01, C0RG.A01);
                            InterfaceC162937jd interfaceC162937jd = c171157yr.A07;
                            InterfaceC22035AeX interfaceC22035AeX = c171157yr.A05;
                            Context context = c171157yr.A00;
                            C24750yX.A0G(interfaceC162937jd, 1);
                            C18O.A1L(interfaceC22035AeX, 2, context);
                            C74D c74d = new C74D();
                            c74d.A01 = 13;
                            c74d.A0Y = true;
                            c74d.A08 = interfaceC162937jd;
                            c74d.A03 = 2;
                            c74d.A05(context.getString(2132019087));
                            c74d.A06(C6FS.A1Y.actionName);
                            c74d.A0F = 2L;
                            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                            AnonymousClass289 anonymousClass2892 = AIF.A02;
                            AIF aif = new AIF();
                            aif.A01 = null;
                            aif.A00 = interfaceC22035AeX;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C24750yX.A0G(anonymousClass2892, 0);
                            C35821gg c35821ggA00 = C35811gf.A00();
                            c35821ggA00.A01(anonymousClass2892, aif);
                            c74d.A01(c35821ggA00.A00());
                            if (zA1W) {
                                c74d.A02(context.getString(2132019094));
                                c74d.A0S = "MSGR_ES_ERROR_MESSAGE_BUBBLE_INTERSTITIAL";
                                c74d.A0B = context.getString(2132019086);
                                c74d.A0P = context.getString(2132019092);
                                c74d.A0O = "CAUTION_TRIANGLE";
                                c74d.A0R = context.getString(2132019093);
                                c74d.A0Q = "TRASH";
                                c74d.A00 = 2;
                                c74d.A02 = 1;
                                c74d.A03(context.getString(2132017749));
                                c74d.A04(C6FS.A1W.actionName);
                            } else {
                                c74d.A02(context.getString(2132019096));
                                c74d.A0B = context.getString(2132019095);
                                c74d.A05 = C01903.pb_j_qps_msgr_img_camera_qp;
                                c74d.A07 = new AII(interfaceC22035AeX, 1);
                                c74d.A00 = 0;
                            }
                            c171157yr.A09(new C143726nf(AbstractC165627oS.A0o(c171157yr.A03), new C142566lf(c74d)));
                            break;
                        }
                    } else {
                        ((C2BR) C273318u.A05(c171157yr.A00, 66826)).A01(C18N.A0a(c195009Hp.A03)).A01(new C21190ABu(c195009Hp, c171157yr, 3));
                        break;
                    }
                }
                break;
            case 7:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                anonymousClass794 = (AnonymousClass794) this.A00;
                c186238pf = new C186238pf(!zBooleanValue, 1);
                anonymousClass794.A09(c186238pf);
                break;
            case 8:
                anonymousClass794 = (AnonymousClass794) this.A00;
                c186238pf = new C186278pj(6, (Map) obj);
                anonymousClass794.A09(c186238pf);
                break;
            default:
                ((C2JG) this.A00).A03(((C86A) obj).A02);
                break;
        }
        return C0Es.A00;
    }
}
