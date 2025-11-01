package com.facebook.messaging.aibot.plugins.feedback.aibuttonrail;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC182408iA;
import p000X.AbstractC49322Fi;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C134776Tz;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C22608AoS;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C61682qx;
import p000X.C9LE;
import p000X.InterfaceC141096ir;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22216Aht;
import p000X.InterfaceC22273Ait;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AIButtonRailDecorator {
    public static final C273418w A09 = C273518x.A00(67762);
    public C0X0 A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC187048r6 A03;
    public InterfaceC141096ir A04;
    public C134776Tz A05;
    public InterfaceC165037nE A06;
    public C181488gO A07;
    public Capabilities A08;

    public static final boolean A00(FbUserSession fbUserSession, C181488gO c181488gO) {
        Message message;
        C24750yX.A0G(c181488gO, 0);
        C24750yX.A0G(fbUserSession, 1);
        A09.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324380963395089L) && (message = c181488gO.A03) != null && message.A0o != null && AbstractC182408iA.A07(message) && c181488gO.A0d;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1GB A01(C1GB c1gb, C41681s6 c41681s6) {
        ImageAttachmentData imageAttachmentData;
        LinkedHashMap linkedHashMapA10;
        BotResponseMetadata botResponseMetadata;
        Object obj;
        C24750yX.A0G(c1gb, 1);
        C181488gO c181488gO = this.A07;
        Message message = c181488gO.A03;
        if (AbstractC182408iA.A09(message)) {
            List list = c181488gO.A0R;
            C24750yX.A0B(list);
            imageAttachmentData = !list.isEmpty() ? (ImageAttachmentData) list.get(0) : null;
        }
        C134776Tz c134776Tz = this.A05;
        if (c134776Tz != null) {
            HashMap mapA01 = C134776Tz.A01(message, c134776Tz);
            linkedHashMapA10 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(mapA01);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                InterfaceC22216Aht interfaceC22216Aht = (InterfaceC22216Aht) entryA13.getValue();
                Context contextA00 = C41681s6.A00(c41681s6);
                C24750yX.A0B(message);
                if (interfaceC22216Aht.D8k(contextA00, imageAttachmentData, message, c181488gO.A05, this.A08, false)) {
                    AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
                }
            }
        } else {
            linkedHashMapA10 = null;
        }
        ImmutableList immutableList = InterfaceC22273Ait.A03;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (linkedHashMapA10 != null && (obj = linkedHashMapA10.get(next)) != null) {
                arrayListA0t.add(obj);
            }
        }
        List<InterfaceC22216Aht> listA0p = AbstractC12100Xa.A0p(arrayListA0t, 4);
        String str = (message == null || (botResponseMetadata = message.A0o) == null) ? null : botResponseMetadata.A0D;
        FbUserSession fbUserSession = this.A01;
        if (!C24750yX.areEqual(str, ((FbUserSessionImpl) fbUserSession).A02) || listA0p == null || listA0p.isEmpty() || this.A04 == null || c181488gO.A05 == null) {
            return c1gb;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
        for (InterfaceC22216Aht interfaceC22216Aht2 : listA0p) {
            Context contextA002 = C41681s6.A00(c41681s6);
            C24750yX.A0B(message);
            arrayListA1R.add(interfaceC22216Aht2.AK6(contextA002, imageAttachmentData, message, "button_rail"));
        }
        View view = c134776Tz != null ? c134776Tz.A01 : null;
        C26u c26uA0W = AbstractC165607oQ.A0W(c1gb, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(this.A03);
        C22608AoS c22608AoS = new C22608AoS(11, view, this, c41681s6);
        C24750yX.A0G(fbUserSession, 1);
        C9LE c9le = new C9LE();
        c9le.A00 = fbUserSession;
        c9le.A02 = listA0p;
        c9le.A03 = arrayListA1R;
        c9le.A01 = migColorSchemeA0m;
        c9le.A04 = c22608AoS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c26uA01.A2P(c9le);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c26uA01, C61682qx.A00(C61682qx.A00(null, C0RG.A09, 0, Double.doubleToRawLongBits(60.0d)), C0RG.A0A, 0, AbstractC165617oR.A05()));
        c26uA0W.A2O(c26uA01);
        return c26uA0W.A00;
    }
}
