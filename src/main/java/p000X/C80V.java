package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.xapp.messaging.composer.attachmentpreview.events.SendAttachmentEvent;
import com.facebook.xapp.messaging.composer.audio.event.RequestSendRecording;
import com.facebook.xapp.messaging.composer.edit.event.SendEditedMessageEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.topsheet.event.SendTopSheetAttachmentEvent;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.80V */
/* loaded from: classes5.dex */
public final class C80V extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;
    public C89744Gn A06;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Runnable A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    public C80V() {
        super("SendGlyphComponent");
        this.A00 = -16743169;
        this.A01 = -5196872;
    }

    public static C80W A05(C41681s6 c41681s6) {
        return new C80W(c41681s6, new C80V());
    }

    public static final void A06(C41681s6 c41681s6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C89744Gn c89744Gn;
        InterfaceC872644c c74n;
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn = ((C80V) c1gb).A06) == null) {
            return;
        }
        if (z) {
            c74n = RequestSendRecording.A03;
        } else if (z2) {
            c74n = new SendEditedMessageEvent();
        } else if (z3) {
            c74n = SendAttachmentEvent.A00;
        } else if (z4) {
            c74n = SendTopSheetAttachmentEvent.A00;
        } else if (z5) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            long jNowNanos = AwakeTimeSinceBootClock.INSTANCE.nowNanos();
            AJX ajx = new AJX();
            ajx.A00 = jNowNanos;
            ajx.A01 = AbstractC93724aA.A00(841);
            ajx.A02 = Collections.unmodifiableSet(hashSetA0x);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c74n = ajx;
        } else {
            c74n = new C74n(null, null, null, null, AnonymousClass001.A0x(), AwakeTimeSinceBootClock.INSTANCE.nowNanos());
        }
        C170877yM.A00(c89744Gn, (ComposerEvent) c74n);
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1336101728) {
            C112665Pu c112665Pu = (C112665Pu) obj;
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = c112665Pu.A01;
            MotionEvent motionEvent = c112665Pu.A00;
            C80V c80v = (C80V) c4aq;
            boolean z = c80v.A0E;
            boolean z2 = c80v.A0F;
            boolean z3 = c80v.A09;
            boolean z4 = c80v.A0A;
            boolean z5 = c80v.A0B;
            boolean z6 = c80v.A0C;
            Runnable runnable = c80v.A08;
            C24750yX.A0G(c41681s6, 0);
            C18P.A1I(view, motionEvent);
            if (motionEvent.getAction() == 0 && runnable != null) {
                runnable.run();
            }
            if (z4 && motionEvent.getAction() == 0) {
                A06(c41681s6, z, z2, z3, z6, z5);
            }
            return false;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1076156448) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            C80V c80v2 = (C80V) c4aq2;
            AnonymousClass260 anonymousClass260A0I = c41681s62.A05;
            if (anonymousClass260A0I == null) {
                anonymousClass260A0I = c41681s62.A0I();
            }
            C80Y c80y = (C80Y) anonymousClass260A0I.A00();
            boolean z7 = c80v2.A0E;
            boolean z8 = c80v2.A0F;
            boolean z9 = c80v2.A09;
            boolean z10 = c80v2.A0A;
            boolean z11 = c80v2.A0B;
            boolean z12 = c80v2.A0C;
            Runnable runnable2 = c80v2.A08;
            if (!c80y.A01 && runnable2 != null) {
                runnable2.run();
            }
            if (!z10) {
                A06(c41681s62, z7, z8, z9, z12, z11);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x008e  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        float f;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C80Y c80y = (C80Y) anonymousClass260A0I.A00();
        boolean z = this.A0D;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        boolean z2 = this.A0G;
        ImageView.ScaleType scaleType = this.A04;
        boolean z3 = this.A0A;
        C89744Gn c89744GnA06 = this.A07;
        Drawable drawable = c80y.A00;
        boolean z4 = c80y.A01;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A28("android.widget.Button");
        c2ggA05.A1Q(z ? c41681s6.A0C.getDrawable(C01903.attachments_emoji_selector) : new ColorDrawable(0));
        c2ggA05.A1i(z4 ? c41681s6.A0E(C80V.class, "SendGlyphComponent", -1336101728) : null);
        if (c89744GnA06 == null) {
            c89744GnA06 = !z3 ? c41681s6.A06(C1GE.A03, C80V.class, "SendGlyphComponent", null, 1076156448) : null;
        }
        c2ggA05.A1a(c89744GnA06);
        if (!z && !z2) {
            i = i2;
        }
        c2ggA05.A2P(i);
        c2ggA05.A17(z ? 2132035671 : 2132035668);
        c2ggA05.A2T(drawable);
        c2ggA05.A0Z(0.0f);
        c2ggA05.A2U(scaleType);
        c2ggA05.A24(AnonymousClass277.ALL, i3);
        C29Y c29y = C29X.A02;
        if (z2) {
            f = z ? 1.0f : 0.5f;
        }
        C29X c29xA00 = AbstractC120875mq.A00(c29y, f);
        Integer num = C0RG.A0F;
        Boolean boolValueOf = Boolean.valueOf(z);
        AbstractC49322Fi.A00(c2ggA05, new C29X(new C29X(c29xA00, new C61692qy(num, boolValueOf, 2)), new C61692qy(C0RG.A01, boolValueOf, 2)));
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C24750yX.A0C(c2gf);
        return c2gf;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C80Y();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C80Y c80y = (C80Y) abstractC64162vT;
        Drawable drawable = null;
        Drawable drawable2 = this.A03;
        boolean z = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        Boolean boolValueOf = Boolean.valueOf(z);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        if (drawable2 == null && (drawable2 = context.getDrawable(C01892.fb_ic_send_filled_24)) == null) {
            C18960nH.A0G("SendGlyphComponentSpec", "Couldn't find drawable icon");
        } else {
            drawable = drawable2;
        }
        c80y.A00 = drawable;
        c80y.A01 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Boolean.valueOf(this.A09), this.A03, Boolean.valueOf(this.A0A), Boolean.valueOf(this.A0B), this.A05, Boolean.valueOf(this.A0C), Integer.valueOf(this.A01), Boolean.valueOf(this.A0D), Boolean.valueOf(this.A0E), Boolean.valueOf(this.A0F), this.A07, this.A04, this.A08, Integer.valueOf(this.A02), Boolean.valueOf(this.A0G)};
    }
}
