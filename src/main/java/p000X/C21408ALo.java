package p000X;

import android.content.res.Resources;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.ALo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21408ALo implements C67T {
    public static final C21408ALo A00 = new C21408ALo();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e0  */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.C67T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4p(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC21890AcA interfaceC21890AcA, Capabilities capabilities, C6D4 c6d4, int i, int i2) throws Resources.NotFoundException {
        ?? A0t;
        Object next;
        int i3;
        AbstractC187648sH abstractC187648sHA02;
        ImmutableList immutableListA06;
        C24750yX.A0G(interfaceC165077nI, 1);
        Object objB8u = interfaceC165077nI.B8u(i);
        if (objB8u == null || (abstractC187648sHA02 = ((AbstractC187648sH) objB8u).A02(C9DM.class, "spectra_action_history")) == null || (immutableListA06 = new C9DO(abstractC187648sHA02.A00).A06("spectra_actions", C9DN.class)) == null) {
            A0t = C17700kr.A00;
        } else {
            A0t = AnonymousClass001.A0t();
            Iterator it = immutableListA06.iterator();
            while (it.hasNext()) {
                A0t.add(new C9DP(AbstractC93744aC.A11(it)));
            }
        }
        Iterator it2 = A0t.iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                EnumC198389Yt enumC198389Yt = EnumC198389Yt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                EnumC198389Yt enumC198389Yt2 = (EnumC198389Yt) ((AbstractC187648sH) next).A09("action_source", enumC198389Yt);
                if (enumC198389Yt2 != null) {
                    int iOrdinal = enumC198389Yt2.ordinal();
                    char c = 4;
                    if (iOrdinal != 3) {
                        if (iOrdinal == 4) {
                            c = 3;
                        } else if (iOrdinal != 1) {
                            c = 1;
                            if (iOrdinal != 2) {
                                c = 0;
                            }
                        } else {
                            c = 2;
                        }
                    }
                    do {
                        Object next2 = it2.next();
                        EnumC198389Yt enumC198389Yt3 = (EnumC198389Yt) ((AbstractC187648sH) next2).A09("action_source", enumC198389Yt);
                        if (enumC198389Yt3 != null) {
                            int iOrdinal2 = enumC198389Yt3.ordinal();
                            char c2 = 4;
                            if (iOrdinal2 != 3) {
                                if (iOrdinal2 == 4) {
                                    c2 = 3;
                                } else if (iOrdinal2 == 1) {
                                    c2 = 2;
                                } else if (iOrdinal2 == 2) {
                                    c2 = 1;
                                }
                                if (c < c2) {
                                }
                            } else if (c < c2) {
                                next = next2;
                                c = c2;
                            }
                        }
                    } while (it2.hasNext());
                }
            }
        } else {
            next = null;
        }
        AbstractC187648sH abstractC187648sH = (AbstractC187648sH) next;
        if (abstractC187648sH == null) {
            return null;
        }
        Resources resourcesA0E = AbstractC93754aD.A0E();
        EnumC198389Yt enumC198389Yt4 = (EnumC198389Yt) abstractC187648sH.A09("action_source", EnumC198389Yt.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (enumC198389Yt4 == null) {
            i3 = 2132033360;
        } else {
            int iOrdinal3 = enumC198389Yt4.ordinal();
            if (iOrdinal3 == 4 || iOrdinal3 == 3) {
                i3 = 2132033357;
            } else if (iOrdinal3 != 1) {
                i3 = 2132033358;
                if (iOrdinal3 != 2) {
                }
            } else {
                i3 = 2132033359;
            }
        }
        String string = resourcesA0E.getString(i3);
        C24750yX.A0F(string);
        C24750yX.A0G(string, 1);
        C131206Fh c131206Fh = new C131206Fh();
        c131206Fh.A00 = string;
        return c131206Fh;
    }
}
