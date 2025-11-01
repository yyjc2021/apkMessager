package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.8aG */
/* loaded from: classes5.dex */
public final class C178488aG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Parcelable A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22326Ajn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC21999Adw A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C178488aG() {
        super("ReactionsGestureWrapper");
    }

    public static C178498aH A05(C41681s6 c41681s6) {
        return new C178498aH(c41681s6, new C178488aG());
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean zOnTouch;
        int i = c89744Gn.A01;
        if (i == -1806852260) {
            C133776Qc c133776Qc = (C133776Qc) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = c133776Qc.A01;
            MotionEvent motionEvent = c133776Qc.A00;
            C179448c4 c179448c4 = (C179448c4) C1GB.A01(c41681s6).A00();
            boolean z = ((C178488aG) c4aq).A07;
            C179468c6 c179468c6 = c179448c4.A00;
            C18O.A1M(motionEvent, 2, c179468c6);
            if (z) {
                c179468c6.A00 = view;
                c179468c6.A03.onTouchEvent(motionEvent);
                if (motionEvent.getAction() == 0) {
                    c179468c6.A01 = true;
                }
                zOnTouch = c179468c6.A02;
            } else {
                zOnTouch = false;
            }
        } else {
            if (i != -1336101728) {
                if (i == -1048037474) {
                    C1GB.A04(c89744Gn, obj);
                }
                return null;
            }
            C112665Pu c112665Pu = (C112665Pu) obj;
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            View view2 = c112665Pu.A01;
            MotionEvent motionEvent2 = c112665Pu.A00;
            C179448c4 c179448c42 = (C179448c4) C1GB.A01(c41681s62).A00();
            boolean z2 = ((C178488aG) c4aq2).A07;
            C179468c6 c179468c62 = c179448c42.A00;
            C179458c5 c179458c5 = c179448c42.A01;
            AbstractC165637oT.A1P(view2, motionEvent2, c179468c62);
            C24750yX.A0G(c179458c5, 5);
            if (z2 && motionEvent2.getAction() == 0) {
                c179468c62.A01 = false;
            }
            zOnTouch = c179458c5.onTouch(view2, motionEvent2);
        }
        return Boolean.valueOf(zOnTouch);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C179448c4 c179448c4 = (C179448c4) anonymousClass260A0I.A00();
        C181488gO c181488gO = this.A05;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A03;
        C1GB c1gb = this.A02;
        InterfaceC21999Adw interfaceC21999Adw = this.A04;
        Parcelable parcelable = this.A00;
        boolean z = this.A06;
        C179458c5 c179458c5 = c179448c4.A01;
        C24750yX.A0G(c179458c5, 7);
        c179458c5.A03 = c181488gO;
        c179458c5.A01 = interfaceC22326Ajn;
        c179458c5.A02 = interfaceC21999Adw;
        c179458c5.A00 = parcelable;
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb);
        c2goA00.A2H(true);
        if (!z) {
            C1GE c1ge = C1GE.A03;
            c2goA00.A1e(c41681s6.A06(c1ge, C178488aG.class, "ReactionsGestureWrapper", null, -1806852260));
            c2goA00.A1i(c41681s6.A06(c1ge, C178488aG.class, "ReactionsGestureWrapper", null, -1336101728));
        }
        return c2goA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C179448c4();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C179448c4 c179448c4 = (C179448c4) abstractC64162vT;
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A05;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A03;
        InterfaceC21999Adw interfaceC21999Adw = this.A04;
        Parcelable parcelable = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 3);
        C24750yX.A0G(c181488gO, 4);
        C179458c5 c179458c5 = new C179458c5(parcelable, fbUserSession, c41681s6, interfaceC22326Ajn, interfaceC21999Adw, c181488gO);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C179468c6 c179468c6 = new C179468c6(context, c179458c5);
        c179448c4.A01 = c179458c5;
        c179448c4.A00 = c179468c6;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, this.A00, this.A01, this.A05, this.A03, Boolean.valueOf(this.A06), Boolean.valueOf(this.A07)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C178488aG c178488aG = (C178488aG) super.makeShallowCopy();
        C1GB c1gb = c178488aG.A02;
        c178488aG.A02 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return c178488aG;
    }
}
