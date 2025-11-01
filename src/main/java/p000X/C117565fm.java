package p000X;

import android.content.Context;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.5fm */
/* loaded from: classes4.dex */
public final class C117565fm {
    public static final C28051Cd A0G;
    public static final C28051Cd A0H;
    public final C273418w A00;
    public final C273418w A04;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0C;
    public final C1ZI A0D;
    public final Set A0E;
    public final Set A0F;
    public final C273418w A01 = C273518x.A00(131160);
    public final C273418w A02 = C273518x.A00(65727);
    public final C273418w A03 = C273518x.A00(66186);
    public final C273418w A05 = C273518x.A00(65663);
    public final C273418w A0B = C273318u.A00(67575);

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("mqtt/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A0G = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("push_channel");
        C24750yX.A0C(c4jcA062);
        A0H = (C28051Cd) c4jcA062;
    }

    public C117565fm() {
        Set setA02 = C272118f.A02(76);
        C24750yX.A0C(setA02);
        this.A0F = setA02;
        C273418w c273418wA00 = C273518x.A00(16645);
        this.A08 = c273418wA00;
        this.A04 = C273318u.A00(65539);
        this.A09 = C273518x.A00(68786);
        this.A07 = C273518x.A00(81927);
        this.A06 = C273518x.A00(67803);
        this.A00 = C273518x.A00(65725);
        this.A0A = C273518x.A00(164004);
        this.A0C = C273518x.A00(67805);
        this.A0D = ((C1ZH) c273418wA00.A00.get()).A00("notification_instance");
        this.A0E = new HashSet();
    }

    public static final void A00(Context context, C186418px c186418px, PushProperty pushProperty, EnumC110885Ia enumC110885Ia, C117565fm c117565fm, InterfaceC164297lu interfaceC164297lu, PushInfraMetaData pushInfraMetaData, String str, String str2, String str3, AtomicBoolean atomicBoolean) {
        try {
            interfaceC164297lu.CHr(context, c186418px, pushProperty, pushInfraMetaData);
        } catch (Exception e) {
            if (interfaceC164297lu instanceof ENO) {
                ENO eno = (ENO) interfaceC164297lu;
                AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
                C24750yX.A0G(abstractC38141kx, 0);
                if (abstractC38141kx.A0d("flow_id")) {
                    ((C5v7) C273418w.A0D(eno.A00)).A0A(C0RG.A00, e.getMessage(), AbstractC93754aD.A08(abstractC38141kx, "flow_id"));
                }
            }
            String canonicalName = interfaceC164297lu.getClass().getCanonicalName();
            StringBuilder sbA0n = AnonymousClass001.A0n(canonicalName);
            sbA0n.append(' ');
            String strA0b = AnonymousClass001.A0b(enumC110885Ia, sbA0n);
            C273418w.A06(c117565fm.A02).softReport("FbPushDataHandler.onNotification exception", strA0b, e);
            C0M4 c0m4 = c117565fm.A09.A00;
            C117535fj c117535fj = (C117535fj) c0m4.get();
            C35261ff c35261ff = (C35261ff) C273418w.A0D(c117535fj.A00);
            StringBuilder sbA0o = AnonymousClass001.A0o("handler_exception-");
            EnumC110885Ia enumC110885Ia2 = pushProperty.A04;
            sbA0o.append(enumC110885Ia2);
            sbA0o.append("-");
            c35261ff.A00(AnonymousClass001.A0e(pushProperty.A0D, sbA0o));
            String string = enumC110885Ia2.toString();
            C2L6 c2l6A0H = ((C47P) C273418w.A0D(c117535fj.A02)).A0H();
            c2l6A0H.A0r("handler", canonicalName);
            c2l6A0H.A0r("exception", e.toString());
            c2l6A0H.A0r(AbstractC50862Ofx.A00(42), AbstractC059703u.A00(e));
            String strA03 = C24750yX.A03(c2l6A0H);
            C62112rg c62112rgA0A = C18O.A0A(C117535fj.A00(c117535fj), "notif_abnormal");
            if (c62112rgA0A.isSampled()) {
                AbstractC93764aE.A0w(c62112rgA0A, "d1_handler_exception", strA03, string);
            }
            if (NotificationType.A6O.A00(str)) {
                ((C117535fj) c0m4.get()).A01(pushProperty, "handler_exception");
            }
            C1ZI c1zi = c117565fm.A0D;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Handler_Exception: notifId = ");
            sbA0k.append(str2);
            sbA0k.append("; msgId = ");
            sbA0k.append(str3);
            sbA0k.append("; handler = ");
            sbA0k.append(canonicalName);
            c1zi.Bes(AnonymousClass001.A0Z(e, "; exception = ", sbA0k));
            C126115wb c126115wbA0B = ((C186188pa) C273418w.A0D(c117565fm.A04)).A0B(pushProperty.A00);
            c126115wbA0B.A03("handler_exception_base_info", AbstractC10760Rg.A0Z("FbPushDataHandler.onNotification exception", strA0b));
            c126115wbA0B.A03("handler_exception_message", e.getMessage());
            if (interfaceC164297lu instanceof C126215wm) {
                c126115wbA0B.A04("exception_during_render_handler.onNotification", pushProperty.A08, pushInfraMetaData.A0E, enumC110885Ia.name(), (short) 3);
            }
            ((C110905Ic) C273418w.A0D(c117565fm.A07)).A08(pushProperty, AnonymousClass001.A0Z(e, "push_handler_exception:", AnonymousClass001.A0k()));
            C1WI.A00().A00(e.toString());
            atomicBoolean.set(false);
        }
    }

    public static final void A01(Context context, C186418px c186418px, PushProperty pushProperty, EnumC110885Ia enumC110885Ia, C117565fm c117565fm, PushInfraMetaData pushInfraMetaData, String str, String str2, String str3, Set set, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        for (InterfaceC164297lu interfaceC164297lu : AbstractC12100Xa.A0j(set)) {
            if (interfaceC164297lu instanceof C126215wm) {
                atomicBoolean2.set(true);
            }
            if (interfaceC164297lu.CjR() || (str != null && interfaceC164297lu.BR9(c186418px, str))) {
                A00(context, c186418px, pushProperty, enumC110885Ia, c117565fm, interfaceC164297lu, pushInfraMetaData, str, str2, str3, atomicBoolean);
            }
        }
    }
}
