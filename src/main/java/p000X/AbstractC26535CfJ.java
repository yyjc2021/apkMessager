package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.CfJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26535CfJ {
    public static InterfaceC163557ke A00(InterfaceC163557ke interfaceC163557ke, UBW ubw, C27506CwL c27506CwL, MigColorScheme migColorScheme, Integer num, LinkedList linkedList, LinkedList linkedList2, LinkedList linkedList3) {
        Preconditions.checkNotNull(interfaceC163557ke);
        AnonymousClass577 anonymousClass577 = new AnonymousClass577();
        anonymousClass577.A00 = interfaceC163557ke;
        anonymousClass577.A04 = ImmutableList.copyOf((Collection) linkedList2);
        anonymousClass577.A05 = ImmutableList.copyOf((Collection) linkedList3);
        anonymousClass577.A03 = migColorScheme;
        anonymousClass577.A01 = ubw;
        anonymousClass577.A02 = c27506CwL;
        anonymousClass577.A06 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AnonymousClass575.A00(anonymousClass577, linkedList);
    }
}
