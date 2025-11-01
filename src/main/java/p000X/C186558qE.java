package p000X;

import com.facebook.xapp.messaging.admin.event.OnAdminTextFullImpressionEvent;
import com.facebook.xapp.messaging.admin.event.OnAdminTextVisibleEvent;
import java.lang.ref.Reference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186558qE extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f438$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186558qE(Object obj, int i) {
        super(1);
        this.f438$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        InterfaceC875945w interfaceC875945w;
        InterfaceC872644c onAdminTextVisibleEvent;
        Function1 function1;
        boolean z;
        switch (this.f438$t) {
            case 0:
                C6DJ c6dj = (C6DJ) obj;
                C24750yX.A0G(c6dj, 0);
                return ((C134206Ru) this.A00).A00.Ah8(c6dj);
            case 1:
                C6DJ c6dj2 = (C6DJ) obj;
                C24750yX.A0G(c6dj2, 0);
                return ((C134206Ru) this.A00).A00.AhA(c6dj2);
            case 2:
                C6DJ c6dj3 = (C6DJ) obj;
                C24750yX.A0G(c6dj3, 0);
                return ((C134206Ru) this.A00).A00.AhH(c6dj3);
            case 3:
                C6DJ c6dj4 = (C6DJ) obj;
                C24750yX.A0G(c6dj4, 0);
                return ((C134206Ru) this.A00).A00.AhI(c6dj4);
            case 4:
                AnonymousClass857 anonymousClass857 = (AnonymousClass857) this.A00;
                interfaceC875945w = anonymousClass857.A09;
                if (interfaceC875945w != null) {
                    onAdminTextVisibleEvent = new OnAdminTextVisibleEvent(anonymousClass857.A07, anonymousClass857.A0A, anonymousClass857.A0C);
                    interfaceC875945w.Cjl(onAdminTextVisibleEvent);
                }
                return C0Es.A00;
            case 5:
                AnonymousClass857 anonymousClass8572 = (AnonymousClass857) this.A00;
                interfaceC875945w = anonymousClass8572.A09;
                if (interfaceC875945w != null) {
                    onAdminTextVisibleEvent = new OnAdminTextFullImpressionEvent(anonymousClass8572.A07, anonymousClass8572.A0A, anonymousClass8572.A0C);
                    interfaceC875945w.Cjl(onAdminTextVisibleEvent);
                }
                return C0Es.A00;
            case 6:
                ((C86M) this.A00).A02.invoke();
                return C0Es.A00;
            case 7:
                C8AE c8ae = (C8AE) this.A00;
                String str = c8ae.A03;
                if (str != null && (function1 = c8ae.A04) != null) {
                    function1.invoke(str);
                }
                return C0Es.A00;
            default:
                Reference reference = (Reference) obj;
                C24750yX.A0G(reference, 0);
                if (reference.get() != this.A00) {
                    z = reference.get() == null;
                }
                return Boolean.valueOf(z);
        }
    }
}
