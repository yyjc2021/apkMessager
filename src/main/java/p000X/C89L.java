package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.89L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C89L implements InterfaceC22262Aii {
    public CopyOnWriteArrayList A00;
    public final Handler A01;

    public C89L(Handler handler) {
        this.A00 = new CopyOnWriteArrayList();
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("GrootObserversManagerThread");
            AbstractC11190Tg.A00(handlerThread);
            handlerThread.start();
            handler = new Handler(handlerThread.getLooper());
        }
        this.A01 = handler;
    }

    public static final void A00(C89L c89l, Function1 function1) {
        CopyOnWriteArrayList copyOnWriteArrayList = c89l.A00;
        ArrayList arrayList = new ArrayList();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            function1.invoke(it2.next());
        }
    }

    private final void A01(Function1 function1) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.A01;
        if (C24750yX.areEqual(looperMyLooper, handler.getLooper())) {
            A00(this, function1);
        } else {
            handler.post(new AT8(this, function1));
        }
    }

    public final void A02(InterfaceC22262Aii interfaceC22262Aii) {
        C24750yX.A0G(interfaceC22262Aii, 0);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator it = this.A00.iterator();
        C24750yX.A0C(it);
        boolean z = false;
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            Object obj = reference.get();
            if (obj != null) {
                copyOnWriteArrayList.add(reference);
                if (obj == interfaceC22262Aii) {
                    z = true;
                }
            }
        }
        if (!z) {
            copyOnWriteArrayList.add(new WeakReference(interfaceC22262Aii));
        }
        this.A00 = copyOnWriteArrayList;
    }

    public final void A03(InterfaceC22262Aii interfaceC22262Aii) {
        C24750yX.A0G(interfaceC22262Aii, 0);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator it = this.A00.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() != interfaceC22262Aii) {
                copyOnWriteArrayList.add(reference);
            } else {
                reference.clear();
            }
        }
        this.A00 = copyOnWriteArrayList;
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bn7() {
        A01(C21815Aaq.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bo8(boolean z) {
        A01(new C8t9(z, 7));
    }

    @Override // p000X.InterfaceC22262Aii
    public void BoY() {
        A01(C21816Aar.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bou(String str) {
        A01(new C22373AkZ(str, 28));
    }

    @Override // p000X.InterfaceC22262Aii
    public void BqC(String str) {
        A01(new C22373AkZ(str, 29));
    }

    @Override // p000X.InterfaceC22262Aii
    public void BqK(C6PD c6pd, C6PD c6pd2) {
        A01(new C22477AmH(39, c6pd2, c6pd));
    }

    @Override // p000X.InterfaceC22262Aii
    public void BqN(boolean z) {
        A01(new C8t9(z, 8));
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bz2(List list) {
        C24750yX.A0G(list, 0);
        A01(new C187868si(list, 42));
    }

    @Override // p000X.InterfaceC22262Aii
    public void Bz8(List list) {
        C24750yX.A0G(list, 0);
        A01(new C187868si(list, 43));
    }

    @Override // p000X.InterfaceC22262Aii
    public void C3W(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, String str, String str2) {
        C24750yX.A0I(str, enumC52206Pfv);
        C24750yX.A0G(enumC51000OiK, 3);
        A01(new HKA(enumC51000OiK, enumC52206Pfv, str, str2, 4));
    }

    @Override // p000X.InterfaceC22262Aii
    public void C67() {
        A01(C21817Aas.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void C68() {
        A01(C21818Aat.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void C6A() {
        A01(C21819Aau.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void C8b(AAR aar) {
        C24750yX.A0G(aar, 0);
        A01(new C187868si(aar, 44));
    }

    @Override // p000X.InterfaceC22262Aii
    public void C9h(byte[] bArr, long j, long j2) {
        C24750yX.A0G(bArr, 0);
        A01(new C43775Kkx(bArr, 1, j2, j));
    }

    @Override // p000X.InterfaceC22262Aii
    public void C9j(String str, JSONObject jSONObject) {
        C24750yX.A0I(str, jSONObject);
        A01(new C22481AmL(str, jSONObject, 38));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CBq(boolean z) {
        A01(new C8t9(z, 9));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CBs(boolean z) {
        A01(new C8t9(z, 10));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CHi(EnumC52206Pfv enumC52206Pfv, EnumC51000OiK enumC51000OiK, boolean z) {
        A01(new C22400Al0(23, enumC52206Pfv, enumC51000OiK, z));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CKJ(String str) {
        A01(new C22373AkZ(str, 30));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CL3(EnumC105054wK enumC105054wK, EnumC189138ve enumC189138ve, String str) {
        C24750yX.A0G(enumC189138ve, 1);
        A01(new C188428uT(enumC105054wK, enumC189138ve, str));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CM5() {
        A01(C21820Aav.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void COq(EnumC105054wK enumC105054wK) {
        C24750yX.A0G(enumC105054wK, 0);
        A01(new C187868si(enumC105054wK, 45));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CVp() {
        A01(C21821Aaw.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void CWs(List list) {
        C24750yX.A0G(list, 0);
        A01(new C187868si(list, 46));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CWx() {
        A01(C21822Aax.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void CXN(String str) {
        C24750yX.A0G(str, 0);
        A01(new C22373AkZ(str, 31));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CYX(String str) {
        C24750yX.A0G(str, 0);
        A01(new C186808qe(str, 0));
    }

    @Override // p000X.InterfaceC22262Aii
    public void CYe() {
        A01(C21823Aay.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void CYh() {
        A01(C21824Aaz.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void Cdb() {
        A01(C21825Ab0.A00);
    }

    @Override // p000X.InterfaceC22262Aii
    public void Cdr(int i, int i2, boolean z, boolean z2) {
        A01(new C21744AZf(i, i2, z, z2));
    }

    @Override // p000X.InterfaceC22262Aii
    public void Cdu(String str, String str2) {
        C24750yX.A0G(str, 0);
        A01(new C55323RfW(str, str2, 2));
    }

    public C89L() {
        this(null);
    }
}
