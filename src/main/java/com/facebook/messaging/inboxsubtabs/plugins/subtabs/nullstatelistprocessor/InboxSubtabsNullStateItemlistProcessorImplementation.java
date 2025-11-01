package com.facebook.messaging.inboxsubtabs.plugins.subtabs.nullstatelistprocessor;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p000X.AbstractC11850Vz;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C29B;
import p000X.C37601jo;
import p000X.C477428f;
import p000X.C4GG;
import p000X.C57292hS;
import p000X.C57302hT;
import p000X.C75103cU;
import p000X.C77743jK;
import p000X.InterfaceC877646s;

/* loaded from: classes2.dex */
public final class InboxSubtabsNullStateItemlistProcessorImplementation {
    public final FbUserSession A00;

    public InboxSubtabsNullStateItemlistProcessorImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ImmutableList A00(ImmutableList immutableList) {
        InterfaceC877646s interfaceC877646s;
        ImmutableList.Builder builder;
        Iterator<E> it;
        C24750yX.A0G(immutableList, 0);
        if (!immutableList.isEmpty()) {
            interfaceC877646s = (InterfaceC877646s) immutableList.get(immutableList.size() - 1);
            if (interfaceC877646s != null && (interfaceC877646s instanceof C57292hS)) {
                builder = ImmutableList.builder();
                builder.addAll(immutableList);
                builder.add((Object) new C57302hT(((C57292hS) interfaceC877646s).A00));
            }
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0F(immutableListBuild);
            return immutableListBuild;
        }
        interfaceC877646s = null;
        if (!((MobileConfigUnsafeContext) C37601jo.A00((C37601jo) C272118f.A01(66943))).Ac4(36322985098890884L)) {
            if (interfaceC877646s != null) {
                it = immutableList.iterator();
                while (it.hasNext()) {
                }
            }
            return immutableList;
        }
        C4GG it2 = immutableList.iterator();
        C24750yX.A0C(it2);
        while (it2.hasNext()) {
            Object next = it2.next();
            if ((next instanceof C29B) || (next instanceof C57302hT)) {
                if (interfaceC877646s != null && (((interfaceC877646s instanceof C477428f) || (interfaceC877646s instanceof C77743jK)) && (!(immutableList instanceof Collection) || !immutableList.isEmpty()))) {
                    it = immutableList.iterator();
                    while (it.hasNext()) {
                        if (it.next() instanceof C57302hT) {
                            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableList);
                            AbstractC11850Vz.A08(arrayListA0v, C75103cU.A00);
                            builder = ImmutableList.builder();
                            builder.addAll(arrayListA0v);
                        }
                    }
                }
                return immutableList;
            }
        }
        builder = ImmutableList.builder();
        C4GG it3 = immutableList.iterator();
        C24750yX.A0C(it3);
        while (it3.hasNext()) {
            InterfaceC877646s interfaceC877646s2 = (InterfaceC877646s) it3.next();
            builder.add((Object) interfaceC877646s2);
            if (interfaceC877646s2 instanceof C57292hS) {
                builder.add((Object) new C57302hT(((C57292hS) interfaceC877646s2).A00));
            }
        }
        ImmutableList immutableListBuild2 = builder.build();
        C24750yX.A0F(immutableListBuild2);
        return immutableListBuild2;
    }
}
