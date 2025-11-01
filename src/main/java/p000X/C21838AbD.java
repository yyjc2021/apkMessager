package p000X;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AbD, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21838AbD extends C0RQ implements Function1 {
    public static final C21838AbD A00 = new C21838AbD();

    public C21838AbD() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C10610Qo c10610Qo = (C10610Qo) obj;
        C24750yX.A0G(c10610Qo, 0);
        String strA00 = c10610Qo.A00();
        int length = strA00.length();
        ArrayList arrayListA0u = AnonymousClass001.A0u(length);
        for (int i = 0; i < length; i++) {
            arrayListA0u.add(C9X7.A08.get(Character.valueOf(strA00.charAt(i))));
        }
        return C18N.A17(Integer.valueOf(c10610Qo.A02().A00), AbstractC12100Xa.A0b("", "", "", arrayListA0u, null, -1));
    }
}
