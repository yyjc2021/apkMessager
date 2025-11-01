package com.facebook.messaging.photos.plugins.threadview.messageattachment;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import p000X.AbstractC165627oS;
import p000X.C181488gO;
import p000X.C1923594y;
import p000X.C41681s6;
import p000X.C8W1;
import p000X.C8W2;
import p000X.C8W3;
import p000X.C94x;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC22117Afz;
import p000X.InterfaceC22326Ajn;

/* loaded from: classes5.dex */
public abstract class ImagesMessageAttachment {
    public static final C94x A00(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC22117Afz interfaceC22117Afz, C8W2 c8w2, C8W1 c8w1, C181488gO c181488gO, C8W3[] c8w3Arr, boolean[] zArr, boolean z, boolean z2, boolean z3, boolean z4) {
        C1923594y c1923594y = new C1923594y(c41681s6, new C94x());
        C94x c94x = c1923594y.A01;
        c94x.A00 = fbUserSession;
        BitSet bitSet = c1923594y.A02;
        bitSet.set(0);
        c94x.A07 = c181488gO;
        bitSet.set(3);
        c94x.A01 = interfaceC187048r6;
        bitSet.set(6);
        c94x.A02 = interfaceC22326Ajn;
        bitSet.set(4);
        c94x.A03 = interfaceC22117Afz;
        bitSet.set(5);
        c94x.A08 = z;
        bitSet.set(1);
        c94x.A09 = z2;
        bitSet.set(2);
        c94x.A05 = c8w1;
        c94x.A04 = c8w2;
        c94x.A0F = zArr;
        c94x.A0E = c8w3Arr;
        c94x.A0D = z3;
        c94x.A0C = z4;
        AbstractC165627oS.A1F(c1923594y, bitSet, c1923594y.A03, 7);
        return c1923594y.A01;
    }
}
