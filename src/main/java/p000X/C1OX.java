package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1OX */
/* loaded from: classes2.dex */
public final class C1OX {
    public final C4HH A00;
    public final ArrayList A02 = new ArrayList();
    public final ArrayList A01 = new ArrayList();

    public C1OX(C4HH c4hh) {
        this.A00 = c4hh;
    }

    public final void A00(InterfaceC89224Eb interfaceC89224Eb, Function1 function1) {
        C30501Oc c30501Oc = new C30501Oc(this);
        ArrayList arrayList = this.A02;
        arrayList.add(arrayList.size(), interfaceC89224Eb);
        function1.invoke(c30501Oc);
    }
}
