package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.6IC */
/* loaded from: classes4.dex */
public final class C6IC extends AbstractC36448HTg implements InterfaceC22028AeQ {
    public final C4C8 A00;
    public final C1CI A01;
    public final C273418w A02;
    public final ConcurrentHashMap A03;
    public final AtomicReference A04;

    public C6IC(C4C8 c4c8, C1CI c1ci) {
        C24750yX.A0G(c1ci, 1);
        this.A01 = c1ci;
        this.A00 = c4c8;
        this.A04 = new AtomicReference();
        this.A02 = C273318u.A00(16425);
        this.A03 = new ConcurrentHashMap();
    }

    public static final void A01(C7c1 c7c1, AbstractC1521779z abstractC1521779z) {
        if (abstractC1521779z.A04()) {
            if (Systrace.A0F(32L)) {
                C02M.A04(AbstractC34521e6.A01(c7c1), AbstractC34521e6.A01(abstractC1521779z), "%s.%s", 1646132162);
            }
            try {
                abstractC1521779z.A06(c7c1);
                if (Systrace.A0F(32L)) {
                    C02M.A00(705379047);
                }
            } catch (Throwable th) {
                if (Systrace.A0F(32L)) {
                    C02M.A00(217506876);
                }
                throw th;
            }
        }
    }

    @Override // p000X.AbstractC36448HTg
    public /* bridge */ /* synthetic */ void A07(InterfaceC21871Abq interfaceC21871Abq, List list) {
        C7c1 c7c1 = (C7c1) interfaceC21871Abq;
        C24750yX.A0G(c7c1, 0);
        C24750yX.A0G(list, 1);
        if (Systrace.A0F(32L)) {
            C02M.A07("RichVideoEventBus.dispatch_.%s", AbstractC34521e6.A01(c7c1), 1228482187);
        }
        try {
            ArrayList arrayList = new ArrayList();
            Reference reference = (Reference) this.A03.get(c7c1.getClass());
            if (reference != null) {
                reference.get();
            }
            Reference reference2 = (Reference) this.A04.get();
            if (reference2 != null) {
                reference2.get();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Reference reference3 = (Reference) it.next();
                AbstractC1521779z abstractC1521779z = (AbstractC1521779z) reference3.get();
                if (abstractC1521779z != null) {
                    if (!abstractC1521779z.A00 || this.A01.A0A()) {
                        A01(c7c1, abstractC1521779z);
                    } else if (abstractC1521779z.A04()) {
                        arrayList.add(reference3);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.A01.A04(new AUV(c7c1, this, arrayList));
            }
            if (Systrace.A0F(32L)) {
                C02M.A00(-446310159);
            }
        } catch (Throwable th) {
            if (Systrace.A0F(32L)) {
                C02M.A00(1032307466);
            }
            throw th;
        }
    }

    public void A0A(C7c1 c7c1) {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339885067734394L) && c7c1.A01()) {
            ((C4C8) C273418w.A0D(this.A02)).Chn(new ATD(c7c1, this));
            return;
        }
        C1CI c1ci = this.A01;
        if (c1ci.A0A()) {
            super.A04(c7c1);
        } else {
            c1ci.A04(new KVL(c7c1, this));
        }
    }

    public void A0B(AbstractC1521779z abstractC1521779z) {
        if (abstractC1521779z != null) {
            super.A08(abstractC1521779z);
        }
    }

    @Override // p000X.InterfaceC22028AeQ
    @NeverInline
    public boolean Cm7(AbstractC1521779z abstractC1521779z) {
        if (abstractC1521779z == null) {
            return false;
        }
        return super.A09(abstractC1521779z);
    }
}
