package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.memorytimeline.MemoryTimelineSerializer;
import com.facebook.memorytimeline.p020di.enabler.MemoryTimelineEnabler;
import com.facebook.orca.R$style.C01942;
import com.facebook.video.exoserviceclient.FbVpsController;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.L7h */
/* loaded from: classes9.dex */
public final class C44825L7h implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2644$t;
    public final Object A00;

    @NeverInline
    public C44825L7h(Object obj, int i) {
        this.f2644$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        M7D m7d;
        switch (this.f2644$t) {
            case 0:
                return C59542mx.A00((Context) this.A00);
            case 1:
                return AbstractC93744aC.A0b(49667);
            case 2:
                return AbstractC272018e.A09(((C106374zC) this.A00).A00, 100732);
            case 3:
                return AbstractC272018e.A09(((C106374zC) this.A00).A00, 132465);
            case 4:
                Context context = (Context) this.A00;
                Nq0 nq0 = new Nq0();
                nq0.A00 = context;
                nq0.A02 = AbstractC22354AkF.A0M();
                nq0.A01 = AbstractC44810L6p.A0I();
                m7d = nq0;
                break;
            case 5:
                Context context2 = (Context) this.A00;
                C24750yX.A0F(context2);
                C46756MOk c46756MOk = new C46756MOk();
                JA4 ja4A01 = C95914eP.A01();
                C24750yX.A0F(ja4A01);
                c46756MOk.A00 = new LHL(context2, ja4A01);
                ja4A01.A01(context2);
                m7d = c46756MOk;
                break;
            case 6:
                return new PLx();
            case 7:
                return MemoryTimelineSerializer.A00(((MemoryTimeline) ((MemoryTimelineEnabler) this.A00).A04.get()).AvP());
            case 8:
                FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(this.A00);
                MWU mwu = new MWU();
                mwu.A00 = fbUserSessionA0A;
                m7d = mwu;
                break;
            case 9:
                Context context3 = (Context) this.A00;
                MP6 mp6 = new MP6();
                mp6.A00 = context3;
                m7d = mp6;
                break;
            case 10:
                return this.A00;
            case 11:
                return AbstractC272018e.A05(66296);
            case 12:
                return C28231Dh.A01(FbInjector.A00(), 115319);
            case 13:
                return AbstractC272018e.A05(131911);
            case 14:
                return AnonymousClass001.A0F(((Context) this.A00).getCacheDir(), "video-performance-tracking.data");
            case 15:
                return ((C45O) C273418w.A0D(((C111215Jj) this.A00).A06)).AMI(1135097519);
            case 16:
                C115615cB c115615cB = (C115615cB) C273418w.A0D(((FbVpsController) this.A00).A0N);
                C115625cC c115625cC = new C115625cC();
                c115625cC.A00 = c115615cB;
                return c115625cC;
            case 17:
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A00;
                M7D m7d2 = new M7D();
                m7d2.A00 = interfaceC12750aj;
                m7d = m7d2;
                break;
            default:
                Map map = (Map) ((InterfaceC12750aj) this.A00).get();
                C47992Mri c47992Mri = new C47992Mri();
                c47992Mri.A00 = C01942._name_removed__res_0x7f1f0164;
                c47992Mri.A01 = map;
                m7d = c47992Mri;
                break;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m7d;
    }
}
