package p000X;

import com.facebook.rsys.callmanager.gen.AppModelListener;
import com.facebook.rsys.state.gen.State;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.90f */
/* loaded from: classes5.dex */
public final class C90f extends AppModelListener {
    public Integer A00;
    public final /* synthetic */ C90e A01;

    public C90f(C90e c90e) {
        this.A01 = c90e;
    }

    @Override // com.facebook.rsys.callmanager.gen.AppModelListener
    public void onModels(final Map map) {
        C24750yX.A0G(map, 0);
        final C90e c90e = this.A01;
        c90e.A05.invoke(new Runnable(this) { // from class: X.8p1
            public static final String __redex_internal_original_name = "DefaultCall$1$onModels$1";
            public final /* synthetic */ C90f A00;

            {
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C176888Pk c176888Pk = new C176888Pk(map);
                InterfaceC881448s interfaceC881448s = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                int i = ((State) c176888Pk.A06(interfaceC881448s)).callState;
                C90e c90e2 = c90e;
                if (i != 0) {
                    c90e2.A00 = c176888Pk;
                    Iterator it = c90e2.A04.iterator();
                    while (it.hasNext()) {
                        ((Ag6) it.next()).CFe(c90e2, c176888Pk);
                    }
                } else {
                    c90e2.A00 = null;
                }
                C90f c90f = this.A00;
                Integer num = c90f.A00;
                InterfaceC881448s interfaceC881448s2 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                int i2 = ((State) c176888Pk.A06(interfaceC881448s2)).callState;
                if (num == null || num.intValue() != i2) {
                    InterfaceC881448s interfaceC881448s3 = State.CONVERTER;
                    C24750yX.A0D(interfaceC881448s3);
                    if (((State) c176888Pk.A06(interfaceC881448s3)).callState == 0) {
                        synchronized (c90e2) {
                            c90e2.A01 = true;
                        }
                        Iterator it2 = c90e2.A04.iterator();
                        while (it2.hasNext()) {
                            ((Ag6) it2.next()).Bsb(c90e2);
                        }
                    }
                }
                InterfaceC881448s interfaceC881448s4 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s4);
                c90f.A00 = Integer.valueOf(((State) c176888Pk.A06(interfaceC881448s4)).callState);
            }
        });
    }
}
