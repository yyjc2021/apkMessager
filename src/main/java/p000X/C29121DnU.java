package p000X;

import android.view.ViewConfiguration;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DnU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29121DnU extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1494$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29121DnU(int i, int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.f1494$t = i3;
        this.A03 = obj;
        this.A00 = i;
        this.A02 = obj2;
        this.A04 = obj3;
        this.A01 = i2;
        this.A05 = obj4;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.f1494$t) {
            case 0:
                C03G c03g = (C03G) this.A04;
                C41681s6 c41681s6 = ((AnonymousClass260) this.A03).A05;
                C24750yX.A0G(c41681s6, 1);
                C81583qW c81583qW = new C81583qW(c41681s6);
                if (!c81583qW.A05) {
                    throw AnonymousClass001.A0P(C18M.A00(853));
                }
                c81583qW.A05 = false;
                try {
                    c81583qW.A02 = (C466623n) this.A02;
                    Function2 function2 = ((C81573qV) this.A05).A00;
                    C49502Gb c49502Gb = C49502Gb.$redex_init_class;
                    C1GB c1gb = (C1GB) function2.invoke(c81583qW, new C49502Gb(AbstractC49552Gg.A00(this.A01, this.A00)));
                    c81583qW.A02 = null;
                    c03g.element = new AnonymousClass297(c81583qW.A03, c1gb, c81583qW.A04);
                    break;
                } catch (Throwable th) {
                    c81583qW.A02 = null;
                    throw th;
                }
            case 1:
                float scaledTouchSlop = ViewConfiguration.get(AbstractC22353AkE.A0A(this.A03)).getScaledTouchSlop();
                float f = this.A00;
                BQE bqe = new BQE();
                bqe.A00 = 100.0f;
                bqe.A05 = 1200.0f;
                bqe.A04 = scaledTouchSlop;
                bqe.A01 = 0.4f;
                bqe.A03 = f;
                bqe.A02 = 50.0f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C27292Cs6 c27292Cs6 = new C27292Cs6((C2JG) this.A02, (C2JG) this.A04, (C24917BnW) this.A05, this.A01);
                CV8 cv8 = new CV8();
                cv8.A04 = bqe;
                cv8.A03 = c27292Cs6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return cv8;
            default:
                C25226Bsd.A06((C1075453g) this.A03, (C25226Bsd) this.A05, (MessengerExternalMediaResource) this.A04, (List) this.A02, this.A01);
                break;
        }
        return C0Es.A00;
    }
}
