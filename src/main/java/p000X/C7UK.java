package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.7UK, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7UK {
    public static InterfaceC163557ke A00(InterfaceC162267iS interfaceC162267iS, MigColorScheme migColorScheme, String str, String str2, String str3, long j) {
        Preconditions.checkNotNull(str2);
        LinkedList linkedList = new LinkedList();
        linkedList.add(interfaceC162267iS);
        C59V c59v = new C59V();
        c59v.A00 = j;
        c59v.A01 = migColorScheme;
        c59v.A04 = str3;
        c59v.A03 = str2;
        c59v.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AnonymousClass575.A00(c59v, linkedList);
    }
}
