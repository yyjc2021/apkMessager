package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import java.util.BitSet;
import java.util.concurrent.Executor;

/* renamed from: X.95C, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C95C extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public VideoAttachmentData A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22325Ajm A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W1 A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C181488gO A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public C95C() {
        super("ThreadViewVideoComponent");
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0007, code lost:
    
        if (r10 == false) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(C41681s6 c41681s6, VideoAttachmentData videoAttachmentData, C178518aJ c178518aJ, C95Y c95y, boolean z, boolean z2) {
        boolean z3;
        Uri uri;
        C4AG c4agA0A;
        if (videoAttachmentData == null || videoAttachmentData.A0I == null) {
            z3 = true;
            if (!z) {
                z3 = false;
            } else if (!z2) {
                if (videoAttachmentData == null || (uri = videoAttachmentData.A0F) == null) {
                    c4agA0A = null;
                } else {
                    Context context = c41681s6.A0C;
                    C2DT c2dt = (C2DT) C273418w.A0D(c178518aJ.A02);
                    C2F8 c2f8A01 = C2F8.A01(uri);
                    c2f8A01.A0B = EnumC49242Fa.DISK_CACHE;
                    c4agA0A = c2dt.A0A(c2f8A01.A04(), context);
                }
            }
            c95y.A00 = c4agA0A;
            if (c4agA0A != null) {
                c4agA0A.DDv(c95y, c95y.A02);
            }
        }
        return z3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        Object[] objArrA1a;
        int i;
        Message message;
        switch (c89744Gn.A01) {
            case -1932591986:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                AnonymousClass964 anonymousClass964 = (AnonymousClass964) C1GB.A01(c1gf.A00).A00();
                InterfaceC22325Ajm interfaceC22325Ajm = ((C95C) c4aq).A04;
                C142326lE c142326lE = anonymousClass964.A03;
                C18P.A1I(interfaceC22325Ajm, c142326lE);
                interfaceC22325Ajm.Cdc(c142326lE);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1803022739:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                C95C c95c = (C95C) c4aq2;
                AnonymousClass964 anonymousClass9642 = (AnonymousClass964) c41681s6.A0J(C1GB.A01(c41681s6).A00());
                InterfaceC22325Ajm interfaceC22325Ajm2 = c95c.A04;
                C181488gO c181488gO = c95c.A06;
                C142326lE c142326lE2 = anonymousClass9642.A03;
                boolean z = anonymousClass9642.A04;
                C18O.A1L(interfaceC22325Ajm2, 1, c142326lE2);
                interfaceC22325Ajm2.Cdd(c142326lE2);
                if (z && (message = c142326lE2.A01) != null) {
                    interfaceC22325Ajm2.C9P(message, c181488gO);
                    if (c41681s6.A02 != null) {
                        AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(true), -2147483644);
                    }
                    if (c41681s6.A02 != null) {
                        objArrA1a = AbstractC93744aC.A1a(false);
                        i = Integer.MIN_VALUE;
                        break;
                    }
                }
                return null;
            case 2003752247:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                c41681s6 = c1gf3.A00;
                float f = ((C2KK) obj).A00;
                C95C c95c2 = (C95C) c4aq3;
                AnonymousClass964 anonymousClass9643 = (AnonymousClass964) c41681s6.A0J(C1GB.A01(c41681s6).A00());
                Message message2 = c95c2.A03;
                VideoAttachmentData videoAttachmentData = c95c2.A02;
                InterfaceC22325Ajm interfaceC22325Ajm3 = c95c2.A04;
                C181488gO c181488gO2 = c95c2.A06;
                boolean z2 = anonymousClass9643.A06;
                boolean z3 = false;
                AbstractC93764aE.A0k(2, message2, videoAttachmentData, interfaceC22325Ajm3);
                if (videoAttachmentData.A0R) {
                    if (z2) {
                        if (f < 90.0f) {
                            interfaceC22325Ajm3.C9V(message2);
                            if (c41681s6.A02 != null) {
                                objArrA1a = AbstractC93744aC.A1a(z3);
                                i = -2147483644;
                                break;
                            }
                        }
                    } else if (f >= 90.0f) {
                        interfaceC22325Ajm3.C9P(message2, c181488gO2);
                        z3 = true;
                        if (c41681s6.A02 != null) {
                        }
                    }
                }
                return null;
            default:
                return null;
        }
        AbstractC165617oR.A1M(c41681s6, objArrA1a, i);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0167  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(final C41681s6 c41681s6) {
        C78673l8 c78673l8;
        AnonymousClass964 anonymousClass964 = (AnonymousClass964) C1GB.A01(c41681s6).A00();
        FbUserSession fbUserSession = this.A01;
        Message message = this.A03;
        boolean z = this.A07;
        VideoAttachmentData videoAttachmentData = this.A02;
        InterfaceC22325Ajm interfaceC22325Ajm = this.A04;
        C0X0 c0x0 = this.A00;
        C181488gO c181488gO = this.A06;
        C8W1 c8w1 = this.A05;
        C142326lE c142326lE = anonymousClass964.A03;
        C95Y c95y = anonymousClass964.A02;
        Uri uri = anonymousClass964.A00;
        TriState triState = anonymousClass964.A01;
        boolean z2 = anonymousClass964.A05;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, message);
        AbstractC93754aD.A1M(interfaceC22325Ajm, c0x0);
        AbstractC93744aC.A1L(c142326lE, 9, c95y);
        C24750yX.A0G(triState, 12);
        C178518aJ c178518aJ = (C178518aJ) C1C7.A02(null, fbUserSession, 68333);
        c142326lE.A01 = message;
        c142326lE.A00 = videoAttachmentData;
        c95y.A01 = c41681s6;
        Uri uri2 = videoAttachmentData != null ? videoAttachmentData.A0F : null;
        boolean zAreEqual = C24750yX.areEqual(uri2, uri);
        boolean zA05 = A05(c41681s6, videoAttachmentData, c178518aJ, c95y, z, zAreEqual);
        boolean z3 = false;
        if (zA05 && !zAreEqual) {
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{uri2}, Process.WAIT_RESULT_STOPPED);
            }
            TriState triState2 = TriState.UNSET;
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, new Object[]{triState2}, -2147483645);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AbstractC93744aC.A1a(false), Process.WAIT_RESULT_RUNNING);
            }
        } else if (z2) {
            zA05 = false;
        } else if (zAreEqual && triState.isSet()) {
            zA05 = true;
            if (triState.asBoolean()) {
            }
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C138116dT c138116dT = new C138116dT(c41681s6, new C77623j7());
        C77623j7 c77623j7 = c138116dT.A01;
        c77623j7.A02 = fbUserSession;
        BitSet bitSet = c138116dT.A02;
        bitSet.set(0);
        c77623j7.A04 = message;
        bitSet.set(3);
        c77623j7.A03 = videoAttachmentData;
        bitSet.set(6);
        c77623j7.A08 = c181488gO;
        c77623j7.A05 = interfaceC22325Ajm;
        bitSet.set(2);
        c77623j7.A01 = c0x0;
        bitSet.set(1);
        c77623j7.A07 = c142326lE;
        bitSet.set(7);
        if (zA05 && c8w1 == null) {
            z3 = true;
        }
        c77623j7.A09 = z3;
        bitSet.set(4);
        c77623j7.A06 = c8w1;
        c77623j7.A00 = new View.OnClickListener(c41681s6) { // from class: X.95X
            public final C41681s6 A00;

            {
                this.A00 = c41681s6;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iA05 = C0DX.A05(423337080);
                C41681s6 c41681s62 = this.A00;
                if (c41681s62.A02 != null) {
                    c41681s62.A0T(new C52122Sr(AbstractC93744aC.A1a(true), 1), "updateState:ThreadViewVideoComponent.onUpdateThumbnailRequested");
                }
                C0DX.A0B(-1553245798, iA05);
            }
        };
        bitSet.set(5);
        c138116dT.A1l(c41681s6.A0C(C95C.class, "ThreadViewVideoComponent"));
        c138116dT.A1f(c41681s6.A09(C95C.class, "ThreadViewVideoComponent"));
        c138116dT.A1k(c41681s6.A0E(C95C.class, "ThreadViewVideoComponent", 2003752247));
        c26uA01.A2P(c138116dT.A2N());
        if (videoAttachmentData == null || !videoAttachmentData.A0P) {
            c78673l8 = null;
        } else {
            C2GD c2gd = C2GD.ABSOLUTE;
            C29Y c29y = C29X.A02;
            C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, c2gd, 1);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(C8t6.A00(r0));
            c78673l8 = new C78673l8(AbstractC120875mq.A00(AbstractC165637oT.A0U(C61682qx.A00(AbstractC165607oQ.A0d(c29xA01, AbstractC165607oQ.A0s(C0RG.A15, 1, jDoubleToRawLongBits)), C0RG.A1O, 0, jDoubleToRawLongBits), c41681s6.A0P(2132023450), 0), 0.7f), EnumC78663l7.A0f, C0RG.A0C, C0RG.A0l);
        }
        return AbstractC165607oQ.A0X(c26uA01, c78673l8);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new AnonymousClass964();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        AnonymousClass964 anonymousClass964 = (AnonymousClass964) abstractC64162vT;
        Uri uri = null;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A07;
        VideoAttachmentData videoAttachmentData = this.A02;
        C18O.A1P(c41681s6, 0, fbUserSession);
        Executor executorA1F = AbstractC93734aB.A1F(16422);
        C178518aJ c178518aJ = (C178518aJ) C1C7.A02(null, fbUserSession, 68333);
        C142326lE c142326lE = new C142326lE();
        C95Y c95y = new C95Y(c41681s6, executorA1F);
        TriState triState = TriState.UNSET;
        if (A05(c41681s6, videoAttachmentData, c178518aJ, c95y, z, false) && videoAttachmentData != null) {
            uri = videoAttachmentData.A0F;
        }
        anonymousClass964.A03 = c142326lE;
        anonymousClass964.A02 = c95y;
        anonymousClass964.A00 = uri;
        anonymousClass964.A01 = triState;
        anonymousClass964.A06 = false;
        anonymousClass964.A04 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A06, this.A04, this.A05, this.A03, Boolean.valueOf(this.A07), this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
