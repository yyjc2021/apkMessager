package p000X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dl3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29012Dl3 extends C0NU implements Function1 {

    /* renamed from: $t */
    public final int f1432$t;
    public int A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29012Dl3(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(1, interfaceC09350Kg);
        this.f1432$t = i;
        this.A02 = obj;
        this.A03 = str;
        this.A01 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        String str;
        Object obj;
        Object obj2;
        int i;
        if (this.f1432$t != 0) {
            obj = this.A02;
            str = this.A03;
            obj2 = this.A01;
            i = 1;
        } else {
            str = this.A03;
            obj = this.A02;
            obj2 = this.A01;
            i = 0;
        }
        return new C29012Dl3(obj, obj2, str, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C29012Dl3) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C07290Ad c07290AdA02;
        C22390Akq c22390Akq;
        Object objA01 = obj;
        if (this.f1432$t != 0) {
            C0AY c0ay = C0AY.A02;
            int i = this.A00;
            if (i == 0) {
                C0AX.A01(objA01);
                MessengerMsysDbNetworkFetcher messengerMsysDbNetworkFetcher = (MessengerMsysDbNetworkFetcher) this.A02;
                String str = this.A03;
                this.A00 = 1;
                objA01 = MessengerMsysDbNetworkFetcher.A01(messengerMsysDbNetworkFetcher, str, this);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            if (objA01 != null) {
                ((AbstractC879847y) ((ECD) this.A01)).A0U(objA01);
            }
        } else {
            C0AY c0ay2 = C0AY.A02;
            if (this.A00 != 0) {
                C0AX.A01(objA01);
            } else {
                C0AX.A01(objA01);
                int length = this.A03.length();
                C23100Ax7 c23100Ax7 = (C23100Ax7) this.A02;
                CWw cWw = c23100Ax7.A03;
                Application application = c23100Ax7.A00;
                if (length == 0) {
                    c07290AdA02 = cWw.A00(AbstractC22353AkE.A08(application), (LifecycleOwner) this.A01);
                    c22390Akq = new C22390Akq(c23100Ax7, null, 20);
                    this.A00 = 1;
                } else {
                    Context contextA08 = AbstractC22353AkE.A08(application);
                    String str2 = c23100Ax7.A05;
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A01;
                    C24750yX.A0G(str2, 1);
                    C24750yX.A0G(lifecycleOwner, 2);
                    InterfaceC17500kW interfaceC17500kWA00 = C0Qt.A00(new C07400Ar(new C29026Dlo(contextA08, cWw, str2, null, 1)), 2000L);
                    c07290AdA02 = AbstractC07350Aj.A02(new C23954BSr((List) null, (List) null, 28, true, false), AbstractC22356AkH.A13(lifecycleOwner), interfaceC17500kWA00, C07320Ag.A01);
                    c22390Akq = new C22390Akq(c23100Ax7, null, 22);
                    this.A00 = 2;
                }
                if (C0B1.A00(this, c22390Akq, c07290AdA02) == c0ay2) {
                    return c0ay2;
                }
            }
        }
        return C0Es.A00;
    }
}
