package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.6Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130236Aw implements InterfaceC163237k7 {
    public static final C130236Aw A00 = new C130236Aw();

    @Override // p000X.InterfaceC163237k7
    public ImmutableList Ciy(ImmutableList immutableList) {
        C130856Dp c130856Dp;
        C24750yX.A0G(immutableList, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) next;
            EnumC130866Dq enumC130866Dq = null;
            if (interfaceC164647mX instanceof C130856Dp) {
                c130856Dp = (C130856Dp) interfaceC164647mX;
                if (c130856Dp != null) {
                    enumC130866Dq = c130856Dp.A01;
                }
            } else {
                c130856Dp = null;
            }
            if (enumC130866Dq == EnumC130866Dq.A0D) {
                C24750yX.A0G(c130856Dp, 0);
                if (c130856Dp.B09(C69F.A00) != null) {
                }
            }
            builder.add(next);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild.size() == immutableList.size() ? immutableList : immutableListBuild;
    }
}
