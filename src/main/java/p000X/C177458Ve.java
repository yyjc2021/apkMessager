package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.8Ve */
/* loaded from: classes5.dex */
public final class C177458Ve {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C177458Ve(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = C273318u.A00(65848);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A02 = C273318u.A01(contextA00, 67071);
        this.A03 = C273518x.A00(16758);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A01 = C273318u.A01(contextA002, 98766);
    }

    public final C177498Vi A00(C1GB c1gb, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC22117Afz interfaceC22117Afz, C181488gO c181488gO, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, boolean z, boolean z2) {
        return new InterfaceC22170Agy() { // from class: X.8Vi
            public final /* synthetic */ C1GB A00;
            public final /* synthetic */ C41681s6 A01;
            public final /* synthetic */ ImageAttachmentData A02;
            public final /* synthetic */ InterfaceC187048r6 A03;
            public final /* synthetic */ InterfaceC22326Ajn A04;
            public final /* synthetic */ C177488Vh A05;
            public final /* synthetic */ C177458Ve A06;
            public final /* synthetic */ C181488gO A07;
            public final /* synthetic */ InterfaceC22189AhI A08;
            public final /* synthetic */ InterfaceC22076AfC A09;
            public final /* synthetic */ boolean A0A;
            public final /* synthetic */ boolean A0B;

            public C177498Vi(C1GB c1gb2, C41681s6 c41681s62, ImageAttachmentData imageAttachmentData, InterfaceC187048r6 interfaceC187048r62, InterfaceC22326Ajn interfaceC22326Ajn2, C177488Vh c177488Vh, C177458Ve this, C181488gO c181488gO2, InterfaceC22189AhI interfaceC22189AhI2, InterfaceC22076AfC interfaceC22076AfC2, boolean z3, boolean z22) {
                c177458Ve = this;
                imageAttachmentData = imageAttachmentData;
                c181488gO = c181488gO2;
                c41681s6 = c41681s62;
                interfaceC187048r6 = interfaceC187048r62;
                z = z3;
                c177488Vh = c177488Vh;
                interfaceC22076AfC = interfaceC22076AfC2;
                interfaceC22189AhI = interfaceC22189AhI2;
                z = z22;
                interfaceC22326Ajn = interfaceC22326Ajn2;
                c1gb = c1gb2;
            }

            @Override // p000X.InterfaceC22170Agy
            public C1GB ACX() {
                C1GB c1gb2 = c1gb;
                if ((c1gb2 instanceof C179578cH) || (c1gb2 instanceof C8W5)) {
                    return c1gb2;
                }
                return null;
            }

            @Override // p000X.InterfaceC22170Agy
            public C1GB ACi() {
                C1GB c1gb2 = c1gb;
                if (c1gb2 instanceof C8W4) {
                    return c1gb2;
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:135:0x012f  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x0139  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x0160  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x003b  */
            @Override // p000X.InterfaceC22170Agy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr, boolean z3, boolean z4) throws Resources.NotFoundException {
                boolean z5;
                C1282862g c1282862gB3z;
                String strA01;
                boolean z6;
                boolean z7;
                boolean z8;
                int i;
                C24750yX.A0G(c8w1, 0);
                C177458Ve c177458Ve = c177458Ve;
                ImageAttachmentData imageAttachmentData = imageAttachmentData;
                if (imageAttachmentData == null) {
                    C24750yX.A0F(imageAttachmentData);
                }
                C181488gO c181488gO2 = c181488gO;
                C41681s6 c41681s62 = c41681s6;
                InterfaceC187048r6 interfaceC187048r62 = interfaceC187048r6;
                boolean z9 = z;
                C177488Vh c177488Vh = c177488Vh;
                InterfaceC22076AfC interfaceC22076AfC2 = interfaceC22076AfC;
                InterfaceC22189AhI interfaceC22189AhI2 = interfaceC22189AhI;
                boolean z10 = z;
                Integer num = (imageAttachmentData == null || imageAttachmentData.A05 == null) ? C0RG.A00 : C0RG.A0Y;
                C24750yX.A0C(num);
                if (zArr != null) {
                    z5 = zArr[0];
                }
                if (interfaceC22189AhI2 != null) {
                    Context context = c41681s62.A0C;
                    C24750yX.A0C(context);
                    c1282862gB3z = interfaceC22189AhI2.B3z(context, num == C0RG.A0Y ? C0RG.A01 : C0RG.A00);
                } else {
                    c1282862gB3z = null;
                }
                C8W7 c8w7 = new C8W7(c41681s62, new C8W6());
                FbUserSession fbUserSession = c177458Ve.A00;
                c8w7.A2P(fbUserSession);
                c8w7.A2P(((C19p) C272118f.A01(66011)).A02());
                c8w7.A2T(c181488gO2);
                Message message = c181488gO2.A03;
                ThreadKey threadKey = message.A0V;
                if (threadKey == null) {
                    throw AnonymousClass001.A0O();
                }
                c8w7.A2S(threadKey);
                c8w7.A2A("message_photo");
                c8w7.A2Q(imageAttachmentData);
                c8w7.A2R(interfaceC187048r62);
                C8W6 c8w6 = c8w7.A01;
                c8w6.A0C = c8w1;
                c8w6.A0B = c8w2;
                c177458Ve.A04.A00.get();
                if (C101734oz.A00(fbUserSession)) {
                    strA01 = ((C184688mO) C273418w.A0D(c177458Ve.A01)).A01(fbUserSession, message, interfaceC187048r62.AiP(), false);
                } else {
                    Integer num2 = C0RG.A0Y;
                    Resources resources = c41681s62.A0C.getResources();
                    boolean z11 = c181488gO2.A0a;
                    if (num == num2) {
                        i = 2132025854;
                        if (z11) {
                            i = 2132025965;
                        }
                    } else {
                        i = 2132025855;
                        if (z11) {
                            i = 2132025966;
                        }
                    }
                    strA01 = resources.getString(i);
                    if (strA01 == null) {
                        C24750yX.A0F(strA01);
                    }
                }
                c8w7.A2L(strA01);
                c8w6.A03 = new C8W8(z5 ? new C36485HVc(c41681s62.A0C, num) : null, c8w3Arr != null ? c8w3Arr[0] : null, message.A1f, z5);
                c8w6.A06 = z5 ? ((C2A6) C273418w.A0D(c177458Ve.A03)).A00(imageAttachmentData, message) : null;
                c8w6.A0F = interfaceC22076AfC2;
                c8w6.A01 = c1282862gB3z != null ? c1282862gB3z.A00 : null;
                c8w6.A0J = z9;
                c8w6.A04 = ((C8W9) c177458Ve.A02.A00.get()).A00(c181488gO2, false);
                c8w6.A0D = c177488Vh;
                if (z10) {
                    String str = imageAttachmentData.A0D;
                    z6 = C24750yX.areEqual(str, EnumC118355hZ.A02.value) || C24750yX.areEqual(str, EnumC118355hZ.A08.value);
                }
                c8w6.A0I = z6;
                C8W6 c8w6A2N = c8w7.A2N();
                boolean z12 = true;
                if (zArr != null) {
                    z7 = zArr[0];
                }
                if (c8w1 != C8W1.PREVIEW) {
                    z8 = c8w1 == C8W1.HIDDEN;
                }
                C178498aH c178498aHA05 = C178488aG.A05(c41681s62);
                c178498aHA05.A2P(fbUserSession);
                c178498aHA05.A2Q(c8w6A2N);
                c178498aHA05.A2S(c181488gO2);
                c178498aHA05.A2R(interfaceC22326Ajn);
                C178488aG c178488aG = c178498aHA05.A01;
                c178488aG.A04 = c177488Vh;
                c178488aG.A00 = imageAttachmentData;
                if (!z7 && !z8) {
                    z12 = false;
                }
                c178488aG.A06 = z12;
                return c178498aHA05.A2N();
            }
        };
    }
}
