package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Koz */
/* loaded from: classes8.dex */
public final class C44004Koz extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f2617$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44004Koz(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        super(2);
        this.f2617$t = i;
        this.A02 = obj;
        this.A05 = str;
        this.A00 = obj2;
        this.A03 = obj3;
        this.A04 = obj4;
        this.A01 = obj5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (this.f2617$t != 0) {
            String str = (String) obj2;
            AbstractC22352AkD.A1R(this.A03);
            C41968Jsf c41968Jsf = (C41968Jsf) this.A00;
            InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A04;
            Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
            C24750yX.A0F(obj);
            C24750yX.A0F(str);
            String str2 = this.A05;
            Object obj3 = this.A02;
            C43748KkW c43748KkWA00 = C43748KkW.A00(obj3, 18);
            HU8 hu8 = new HU8(37, this.A01, obj3, interfaceC881248q);
            C24750yX.A0H(obj, 1, str);
            c41968Jsf.A03.invoke();
            LinkedHashMap linkedHashMapA00 = C41870Jqq.A00();
            linkedHashMapA00.put("fblite_client_id", "");
            AbstractC33121bL.A0L("login_smartlock_clicked", "login_smart_lock", "smartlock", "", linkedHashMapA00);
            C41968Jsf.A02(AbstractC44809L6o.A00(387), str2, 1);
            Activity activityA00 = C41968Jsf.A00(contextA08);
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            AbstractC36439HSu.A11(activityA00, mapA0w);
            mapA0w.put("contact_point", obj);
            bitSetA1D.set(0);
            mapA0w.put("machine_id", AbstractC33121bL.A0A());
            C273418w.A0G(AbstractC48598NBo.A00);
            mapA0w.put("encrypted_password", ((NFL) AbstractC272018e.A07(activityA00, 131544)).A02(str));
            AbstractC93734aB.A1U("from_native_screen", mapA0w, true);
            LD7 ld7A00 = AbstractC48598NBo.A00(activityA00);
            C42740KJn c42740KJn = new C42740KJn(c41968Jsf, c43748KkWA00, hu8, 6);
            if (bitSetA1D.nextClearBit(0) < 1) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            AbstractC165637oT.A0s(c42740KJn, "com.bloks.www.bloks.caa.login.async.send_google_smartlock_login_request", mapA0w, mapA0w2).A00(activityA00, ld7A00);
        } else {
            InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
            if ((AnonymousClass001.A01(obj2) & 3) == 2 && interfaceC10960Sg.BEM()) {
                interfaceC10960Sg.DB8();
            } else {
                TNp.A01(interfaceC10960Sg, (FbUserSession) this.A02, this.A05, AbstractC58461THe.A00(interfaceC10960Sg, new E49(3, this.A00, this.A03, this.A04, this.A01), 53331998), 3072, 4, false);
            }
        }
        return C0Es.A00;
    }
}
