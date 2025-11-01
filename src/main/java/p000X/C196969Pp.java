package p000X;

import android.content.Context;
import android.view.GestureDetector;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.xapp.messaging.threadview.renderer.audio.AudioMessageBubbleView;
import com.facebook.xapp.messaging.threadview.renderer.audio.ClipProgressLayout;
import com.google.common.base.Objects;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196969Pp extends AbstractC63432tz {
    public static final C6BA A0A = C6BA.A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;
    public C52052Sj A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public C196969Pp() {
        super("AudioMessagePlayerComponent");
        this.A06 = A0A;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C9QK();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        C148256vi c148256vi;
        if (c52052Sj.A02 == -162684467) {
            C41681s6 c41681s6 = c52052Sj.A00;
            FbUserSession fbUserSession = ((C196969Pp) c52052Sj.A01).A04;
            AtomicReference atomicReference = ((C9QK) AbstractC165617oR.A0K(c41681s6)).A00;
            C18P.A1I(fbUserSession, atomicReference);
            C9W1 c9w1 = (C9W1) atomicReference.get();
            if (c9w1 != null && (c148256vi = c9w1.A08) != null) {
                c148256vi.A03();
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A05;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C9W1 c9w1 = (C9W1) obj;
        AtomicReference atomicReference = ((C9QK) AbstractC165617oR.A0K(c41681s6)).A00;
        FbUserSession fbUserSession = this.A04;
        InterfaceC21908AcS interfaceC21908AcS = this.A07;
        boolean z = this.A09;
        boolean z2 = this.A08;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A03;
        int i4 = this.A02;
        C6BA c6ba = this.A06;
        C18Q.A0J(1, c9w1, atomicReference, fbUserSession, interfaceC21908AcS);
        C24750yX.A0G(c6ba, 11);
        atomicReference.set(c9w1);
        c9w1.setId(R.id._name_removed__res_0x7f0b0178);
        c9w1.A02 = c6ba;
        A8E a8e = new A8E(c9w1, 2);
        c9w1.A05.setOnTouchListener(a8e);
        c9w1.A04.setOnTouchListener(a8e);
        if (!Objects.equal(c9w1.A03, interfaceC21908AcS)) {
            float fA02 = AbstractC187088rA.A02(interfaceC21908AcS);
            float f = c9w1.A00;
            c9w1.A02((long) (fA02 * (1.0f - (f / 100.0f))), f);
            c9w1.A03 = interfaceC21908AcS;
            if (z) {
                C9W1.A00(fbUserSession, c9w1);
            }
        }
        AudioMessageBubbleView audioMessageBubbleView = c9w1.A05;
        audioMessageBubbleView.setBackgroundColor(i);
        audioMessageBubbleView.A04.setTextColor(i);
        AudioMessageBubbleView audioMessageBubbleView2 = c9w1.A04;
        audioMessageBubbleView2.setBackgroundColor(i2);
        audioMessageBubbleView2.A04.setTextColor(i3);
        c9w1.A05.A0F(i4);
        c9w1.A04.A0F(i4);
        if (z2) {
            c9w1.A03(C0RG.A0N);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C9W1 c9w1 = (C9W1) obj;
        AtomicReference atomicReference = ((C9QK) AbstractC165617oR.A0K(c41681s6)).A00;
        C18Q.A0W(c9w1, atomicReference, this.A04);
        C148256vi c148256vi = c9w1.A08;
        if (c148256vi != null) {
            c148256vi.A03();
        }
        C148256vi c148256vi2 = c9w1.A08;
        if (c148256vi2 != null) {
            C54003QlR c54003QlR = c148256vi2.A03;
            if (c54003QlR != null) {
                c54003QlR.A0C(c148256vi2.A02);
            }
            c148256vi2.A05 = null;
        }
        c9w1.A05.setOnTouchListener(null);
        c9w1.A04.setOnTouchListener(null);
        atomicReference.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C9QK) abstractC64162vT).A00 = new AtomicReference();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C196969Pp c196969Pp = (C196969Pp) c1gb;
                if (this.A00 == c196969Pp.A00 && this.A01 == c196969Pp.A01) {
                    FbUserSession fbUserSession = this.A04;
                    FbUserSession fbUserSession2 = c196969Pp.A04;
                    if (fbUserSession != null) {
                        if (fbUserSession.equals(fbUserSession2)) {
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A02 == c196969Pp.A02 && this.A08 == c196969Pp.A08 && this.A09 == c196969Pp.A09) {
                        InterfaceC21908AcS interfaceC21908AcS = this.A07;
                        InterfaceC21908AcS interfaceC21908AcS2 = c196969Pp.A07;
                        if (interfaceC21908AcS != null) {
                            if (!interfaceC21908AcS.equals(interfaceC21908AcS2)) {
                                return false;
                            }
                        } else if (interfaceC21908AcS2 != null) {
                            return false;
                        }
                        if (this.A03 == c196969Pp.A03) {
                            C6BA c6ba = this.A06;
                            C6BA c6ba2 = c196969Pp.A06;
                            if (c6ba != null) {
                                if (!c6ba.equals(c6ba2)) {
                                    return false;
                                }
                            } else if (c6ba2 != null) {
                                return false;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C9W1 c9w1 = new C9W1(context);
        c9w1.A0C = C4aJ.A00;
        c9w1.A09 = new AR3(c9w1);
        c9w1.A0B = new AR5(c9w1);
        c9w1.A0A = new AR4(c9w1);
        c9w1.A06 = new AML(c9w1);
        c9w1.A01 = new GestureDetector(context, new C1932499t(context, c9w1, 2));
        c9w1.setContentView(C01932._name_removed__res_0x7f1e0085);
        c9w1.A05 = (AudioMessageBubbleView) AbstractC07540Bh.A02(c9w1, R.id._name_removed__res_0x7f0b0181);
        c9w1.A04 = (AudioMessageBubbleView) AbstractC07540Bh.A02(c9w1, R.id._name_removed__res_0x7f0b0182);
        c9w1.A07 = (ClipProgressLayout) AbstractC07540Bh.A02(c9w1, R.id._name_removed__res_0x7f0b0183);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9w1;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C196969Pp c196969Pp = (C196969Pp) c1gb;
        C196969Pp c196969Pp2 = (C196969Pp) c1gb2;
        InterfaceC21908AcS interfaceC21908AcS = c196969Pp == null ? null : c196969Pp.A07;
        InterfaceC21908AcS interfaceC21908AcS2 = c196969Pp2 == null ? null : c196969Pp2.A07;
        return interfaceC21908AcS == null || interfaceC21908AcS2 == null || !C24750yX.areEqual(c196969Pp2 != null ? Boolean.valueOf(c196969Pp2.A08) : null, c196969Pp == null ? null : Boolean.valueOf(c196969Pp.A08)) || !C24750yX.areEqual(AbstractC165607oQ.A0w(interfaceC21908AcS).A08, AbstractC165607oQ.A0w(interfaceC21908AcS2).A08);
    }
}
