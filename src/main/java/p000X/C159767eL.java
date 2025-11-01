package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.7eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159767eL implements InterfaceC163237k7 {
    public static final C159767eL A00 = new C159767eL();

    @Override // p000X.InterfaceC163237k7
    public ImmutableList Ciy(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) next;
            if (!(interfaceC164647mX instanceof C130856Dp) || ((C130856Dp) interfaceC164647mX).A01 != EnumC130866Dq.A0G) {
                builder.add(next);
            }
        }
        return C1C4.A01(builder);
    }
}
