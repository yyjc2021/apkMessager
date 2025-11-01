package p000X;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.threadview.ThreadViewVideoStateButton;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3j7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77623j7 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public VideoAttachmentData A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Message A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22325Ajm A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C8W1 A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C142326lE A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C181488gO A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C77623j7() {
        super("ThreadViewVideoPlayerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C4QP();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        FbUserSession fbUserSession = this.A02;
        VideoAttachmentData videoAttachmentData = this.A03;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c44301x5, 4);
        C24750yX.A0G(fbUserSession, 5);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68333);
        if (videoAttachmentData != null) {
            C178518aJ c178518aJ = (C178518aJ) c29931Lm.get();
            int i3 = videoAttachmentData.A0C;
            int i4 = videoAttachmentData.A08;
            Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            Point pointA00 = c178518aJ.A00(context, i, i3, i4, 0, true);
            AbstractC53732aN.A05(c44301x5, i, i2, pointA00.x, pointA00.y);
            c44301x5.A01 = (int) Math.max(0.0d, c44301x5.A01);
            c44301x5.A00 = (int) Math.max(0.0d, c44301x5.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        boolean zA01;
        String str;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C4QP c4qp = (C4QP) anonymousClass260A0I.A00();
        C138126dU c138126dU = (C138126dU) obj;
        FbUserSession fbUserSession = this.A02;
        final Message message = this.A04;
        C0X0 c0x0 = this.A01;
        final InterfaceC22325Ajm interfaceC22325Ajm = this.A05;
        C142326lE c142326lE = this.A07;
        boolean z = this.A09;
        View.OnClickListener onClickListener = this.A00;
        final C181488gO c181488gO = this.A08;
        C8W1 c8w1 = this.A06;
        final C95Z c95z = c4qp.A00;
        C24750yX.A0G(c138126dU, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c95z, 11);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(context, fbUserSession, 68333);
        if (c142326lE != null) {
            c142326lE.A02 = c138126dU;
        }
        if (message != null) {
            C82Q c82q = (C82Q) C272118f.A01(66521);
            ImmutableList immutableList = C2A7.A06;
            zA01 = message.A1V != null ? c82q.A01(message) : false;
        }
        if (zA01 != c138126dU.A1A) {
            c138126dU.A1A = zA01;
            C138506e9 c138506e9 = c138126dU.A0j;
            C24750yX.A0F(c138506e9);
            if (c138126dU.A0I == null) {
                str = "fbUserSession";
            } else {
                c138506e9.A00 = zA01;
                C138506e9.A00(c138506e9);
                c138126dU.A0Y(EnumC105054wK.A24);
                C113475Ty c113475Ty = c138126dU.A0v;
                if (c113475Ty == null) {
                    str = "fullScreenSpring";
                } else if (c113475Ty.A01 == 0.0d) {
                    C138126dU.A0E(c138126dU);
                } else {
                    C138126dU.A04(c138126dU);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        c138126dU.A0H = c0x0;
        c138126dU.A0b = new AnonymousClass965(message, interfaceC22325Ajm, c181488gO);
        c138126dU.A0p = new InterfaceC164857ms(message, interfaceC22325Ajm, c95z, c181488gO) { // from class: X.966
            public final Message A00;
            public final InterfaceC22325Ajm A01;
            public final C181488gO A02;
            public final C95Z A03;

            {
                this.A03 = c95z;
                this.A01 = interfaceC22325Ajm;
                this.A00 = message;
                this.A02 = c181488gO;
            }

            @Override // p000X.InterfaceC164857ms
            public void C4Q() {
                Message message2;
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 == null || (message2 = this.A00) == null) {
                    return;
                }
                C95Z c95z2 = this.A03;
                long jA01 = C273418w.A01(c95z2.A01);
                long j = c95z2.A00;
                if (j == 0 || jA01 - j >= 250) {
                    c95z2.A00 = jA01;
                    interfaceC22325Ajm2.CQn(message2);
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void C9Q(Message message2, int i) {
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    interfaceC22325Ajm2.CdS(message2, i);
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void C9R(Message message2) {
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    interfaceC22325Ajm2.C9R(message2);
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void C9S() {
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    interfaceC22325Ajm2.C9S();
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void C9U(Message message2, EnumC105054wK enumC105054wK) {
                C24750yX.A0G(enumC105054wK, 2);
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    interfaceC22325Ajm2.C9T(message2);
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void C9W(Message message2, EnumC105054wK enumC105054wK) {
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    interfaceC22325Ajm2.C9W(message2, enumC105054wK);
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void C9X(Message message2) {
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    interfaceC22325Ajm2.C9X(message2);
                }
            }

            @Override // p000X.InterfaceC164857ms
            public void CDT(MotionEvent motionEvent, View view, VideoAttachmentData videoAttachmentData) {
                Message message2;
                InterfaceC22325Ajm interfaceC22325Ajm2 = this.A01;
                if (interfaceC22325Ajm2 != null) {
                    InterfaceC22329Ajq interfaceC22329AjqAue = this.A02;
                    if (interfaceC22329AjqAue == null && ((message2 = this.A00) == null || (interfaceC22329AjqAue = interfaceC22325Ajm2.Aue(message2)) == null)) {
                        return;
                    }
                    interfaceC22325Ajm2.Bpn(videoAttachmentData, motionEvent, view, interfaceC22329AjqAue);
                }
            }
        };
        c138126dU.A0g = c8w1;
        c138126dU.A1D = z;
        c138126dU.A0X(message);
        c138126dU.A0s = c181488gO;
        if (message == null || !c138126dU.A1D) {
            return;
        }
        boolean z2 = c181488gO != null ? c181488gO.A0m : false;
        C178518aJ c178518aJ = (C178518aJ) c29931Lm.get();
        if (onClickListener == null) {
            throw AnonymousClass001.A0O();
        }
        GaC gaC = new GaC(onClickListener, message, c178518aJ, z2);
        ThreadViewVideoStateButton threadViewVideoStateButton = c138126dU.A0y;
        if (threadViewVideoStateButton != null) {
            threadViewVideoStateButton.setOnClickListener(gaC);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ThreadViewVideoStateButton threadViewVideoStateButton;
        C138126dU c138126dU = (C138126dU) obj;
        C24750yX.A0G(c138126dU, 1);
        c138126dU.A0b = null;
        c138126dU.A0p = null;
        if (!c138126dU.A1D || (threadViewVideoStateButton = c138126dU.A0y) == null) {
            return;
        }
        threadViewVideoStateButton.setOnClickListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C4QP c4qp = (C4QP) abstractC64162vT;
        Object objA05 = AbstractC272018e.A05(69038);
        if (objA05 != null) {
            c4qp.A00 = (C95Z) objA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C77623j7 c77623j7 = (C77623j7) c1gb;
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c77623j7.A02;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C0X0 c0x0 = this.A01;
                C0X0 c0x02 = c77623j7.A01;
                if (c0x0 != null) {
                    if (!c0x0.equals(c0x02)) {
                        return false;
                    }
                } else if (c0x02 != null) {
                    return false;
                }
                C181488gO c181488gO = this.A08;
                C181488gO c181488gO2 = c77623j7.A08;
                if (c181488gO != null) {
                    if (!c181488gO.equals(c181488gO2)) {
                        return false;
                    }
                } else if (c181488gO2 != null) {
                    return false;
                }
                InterfaceC22325Ajm interfaceC22325Ajm = this.A05;
                InterfaceC22325Ajm interfaceC22325Ajm2 = c77623j7.A05;
                if (interfaceC22325Ajm != null) {
                    if (!interfaceC22325Ajm.equals(interfaceC22325Ajm2)) {
                        return false;
                    }
                } else if (interfaceC22325Ajm2 != null) {
                    return false;
                }
                C8W1 c8w1 = this.A06;
                C8W1 c8w12 = c77623j7.A06;
                if (c8w1 != null) {
                    if (!c8w1.equals(c8w12)) {
                        return false;
                    }
                } else if (c8w12 != null) {
                    return false;
                }
                Message message = this.A04;
                Message message2 = c77623j7.A04;
                if (message != null) {
                    if (!message.equals(message2)) {
                        return false;
                    }
                } else if (message2 != null) {
                    return false;
                }
                if (this.A09 == c77623j7.A09) {
                    View.OnClickListener onClickListener = this.A00;
                    View.OnClickListener onClickListener2 = c77623j7.A00;
                    if (onClickListener != null) {
                        if (!onClickListener.equals(onClickListener2)) {
                            return false;
                        }
                    } else if (onClickListener2 != null) {
                        return false;
                    }
                    VideoAttachmentData videoAttachmentData = this.A03;
                    VideoAttachmentData videoAttachmentData2 = c77623j7.A03;
                    if (videoAttachmentData != null) {
                        if (!videoAttachmentData.equals(videoAttachmentData2)) {
                            return false;
                        }
                    } else if (videoAttachmentData2 != null) {
                        return false;
                    }
                    C142326lE c142326lE = this.A07;
                    C142326lE c142326lE2 = c77623j7.A07;
                    if (c142326lE != null) {
                        if (!c142326lE.equals(c142326lE2)) {
                            return false;
                        }
                    } else if (c142326lE2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new C138126dU(((C19p) C272118f.A01(66011)).A02(), context);
    }
}
