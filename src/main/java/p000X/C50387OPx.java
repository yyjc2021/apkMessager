package p000X;

import com.fbpay.w3c.Address;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.OPx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50387OPx extends C0RQ implements Function1 {
    public static final C50387OPx A00 = new C50387OPx();

    public C50387OPx() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C46969MYo c46969MYo = (C46969MYo) obj;
        C24750yX.A0G(c46969MYo, 0);
        ImmutableList immutableList = c46969MYo.A01;
        C24750yX.A0C(immutableList);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            InterfaceC50825Oet interfaceC50825Oet = (InterfaceC50825Oet) it.next();
            arrayListA1R.add(new Address(interfaceC50825Oet.AeF(), interfaceC50825Oet.Aeg(), null, interfaceC50825Oet.getId(), interfaceC50825Oet.BFT(), interfaceC50825Oet.BG8(), interfaceC50825Oet.BG9(), interfaceC50825Oet.B6j()));
        }
        return arrayListA1R;
    }
}
