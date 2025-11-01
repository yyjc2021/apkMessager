package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeCancelComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.7v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168967v9 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A02;
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Emoji A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Object A05;

    public C168967v9() {
        super("AnimateHotLikeShortcut");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        HotLikeStartComposerEvent hotLikeStartComposerEvent;
        int i = c89744Gn.A01;
        if (i != -1860253019) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        Integer num = ((C206519qr) obj).A00;
        C168967v9 c168967v9 = (C168967v9) c4aq;
        Emoji emoji = c168967v9.A04;
        Drawable drawable = c168967v9.A02;
        C24750yX.A0G(c41681s6, 0);
        C18O.A1L(drawable, 2, num);
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn2 = ((C168967v9) c1gb).A03) == null) {
            C18960nH.A0F("AnimateHotLikeShortcutSpec", "Unable to handle HotLikeEvent; no ComposerActionEvent handler");
            return null;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            HotLikeStartComposerEvent hotLikeStartComposerEvent2 = new HotLikeStartComposerEvent();
            hotLikeStartComposerEvent2.A01 = emoji;
            hotLikeStartComposerEvent2.A00 = drawable;
            hotLikeStartComposerEvent = hotLikeStartComposerEvent2;
        } else if (iIntValue == 1) {
            HotLikeSendComposerEvent hotLikeSendComposerEvent = new HotLikeSendComposerEvent();
            hotLikeSendComposerEvent.A00 = emoji;
            hotLikeStartComposerEvent = hotLikeSendComposerEvent;
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            HotLikeCancelComposerEvent hotLikeCancelComposerEvent = new HotLikeCancelComposerEvent();
            hotLikeCancelComposerEvent.A00 = emoji;
            hotLikeStartComposerEvent = hotLikeCancelComposerEvent;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C170877yM.A00(c89744Gn2, hotLikeStartComposerEvent);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i = this.A00;
        Emoji emoji = this.A04;
        Drawable drawable = this.A02;
        Object obj = this.A05;
        int i2 = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(drawable, 3);
        C169157vS c169157vS = new C169157vS(c41681s6, new C169127vP());
        c169157vS.A28("android.widget.Button");
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A16(C01903.attachments_emoji_selector);
        if (emoji != null) {
            String strA00 = emoji.A00();
            C57152hC c57152hC = InterfaceC77103i2.A00;
            if (!C24750yX.areEqual(strA00, C57152hC.A01) && !C24750yX.areEqual(strA00, C57152hC.A00)) {
                i = 0;
            }
        }
        c2ggA05.A2P(i);
        c2ggA05.A2T(drawable);
        c2ggA05.A27(obj);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c2ggA05.A0D();
        }
        C2GF c2gf = c2ggA05.A00;
        C169127vP c169127vP = c169157vS.A01;
        c169127vP.A01 = c2gf == null ? null : c2gf.makeShallowCopy();
        c169157vS.A02.set(0);
        c169157vS.A2L(emoji == null ? c41681s6.A0P(2132023594) : c41681s6.A0Q(2132023593, emoji.A00()));
        c169157vS.A2H(true);
        c169127vP.A00 = i2;
        c169127vP.A02 = c41681s6.A06(C1GE.A03, C168967v9.class, "AnimateHotLikeShortcut", null, -1860253019);
        return c169157vS.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A05};
    }
}
